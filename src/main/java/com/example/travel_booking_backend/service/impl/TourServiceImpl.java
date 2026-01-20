package com.example.travel_booking_backend.service.impl;

import com.example.travel_booking_backend.dto.request.tour.TourCreateDto;
import com.example.travel_booking_backend.dto.response.CategoryResponseDto;
import com.example.travel_booking_backend.dto.response.DestinationResponseDto;
import com.example.travel_booking_backend.dto.response.TourInfoResponseDto;
import com.example.travel_booking_backend.dto.response.tour.TourResponseDto;
import com.example.travel_booking_backend.entity.*;
import com.example.travel_booking_backend.enums.ErrorCode;
import com.example.travel_booking_backend.exception.AppException;
import com.example.travel_booking_backend.mapper.CategoryMapper;
import com.example.travel_booking_backend.mapper.DestinationMapper;
import com.example.travel_booking_backend.mapper.TourMapper;
import com.example.travel_booking_backend.repository.*;
import com.example.travel_booking_backend.service.TourService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class TourServiceImpl implements TourService {

    TourRepository tourRepository;
    TourSaleRepository tourSaleRepository;
    TourDestinationRepository tourDestinationRepository;
    TourCategoryRepository tourCategoryRepository;
    CategoryRepository categoryRepository;
    DestinationRepository destinationRepository;
    TourInfoRepository tourInfoRepository;
    ReviewRepository reviewRepository;
    TourItineraryRepository tourItineraryRepository;
    TourMapper tourMapper;
    ObjectMapper objectMapper;
    CategoryMapper categoryMapper;
    DestinationMapper destinationMapper;

    public Page<TourResponseDto> getList(String search, List<Integer> destinationIds, Pageable pageable) {

        // Search
        boolean hasDestination =
                destinationIds != null && !destinationIds.isEmpty();

        if (!hasDestination) {
            destinationIds = List.of(-1);
        }

        if (search != null && search.trim().isEmpty()) {
            search = null;
        }

        Page<Tour> tours = tourRepository.searchTours(destinationIds, search, pageable);
        // ==================================================================================

        List<Integer> tourIds = tours.getContent().stream().map(Tour::getId).toList();

        // Trả categories
        List<TourCategoryMap> tourCategoryMaps =
                tourCategoryRepository.findByTourIdIn(tourIds);

        Map<Integer, List<Integer>> tourIdToCategoryIds =
                tourCategoryMaps.stream()
                        .collect(Collectors.groupingBy(
                                TourCategoryMap::getTourId,
                                Collectors.mapping(
                                        TourCategoryMap::getCategoryId,
                                        Collectors.toList()
                                )
                        ));

        Set<Integer> categoryIds = tourCategoryMaps.stream()
                .map(TourCategoryMap::getCategoryId)
                .collect(Collectors.toSet());

        Map<Integer, CategoryResponseDto> categoryMap =
                categoryRepository.findByIdIn(new ArrayList<>(categoryIds))
                        .stream()
                        .map(categoryMapper::toResponse)
                        .collect(Collectors.toMap(
                                CategoryResponseDto::getId,
                                c -> c
                        ));
// ==================================================================================

        LocalDateTime today = LocalDateTime.now();
        Map<Integer, TourSale> saleMap = tourSaleRepository.findActiveSales(tourIds, today).stream().collect(Collectors.toMap(TourSale::getTourId, sale -> sale));

        return tours.map(tour -> {

            List<CategoryResponseDto> categories =
                    tourIdToCategoryIds
                            .getOrDefault(tour.getId(), List.of())
                            .stream()
                            .map(categoryMap::get)
                            .filter(Objects::nonNull)
                            .map(c -> new CategoryResponseDto(c.getId(), c.getName(), c.getDescription()))
                            .toList();

            TourResponseDto tourResponseDto = tourMapper.toResponse(tour);
            tourResponseDto.setSale(saleMap.get(tour.getId()));
            tourResponseDto.setCategories(categories);
            return tourResponseDto;
        });
    }

    @Transactional
    public Integer create(TourCreateDto request) {
        if (tourRepository.existsByCode(request.getCode())) throw new AppException(ErrorCode.INVALID_CODE);
        if (tourRepository.existsByName(request.getName())) throw new AppException(ErrorCode.INVALID_NAME);

        Tour tour = tourMapper.toEntity(request);

        // ImageUrls
        try {
            String json = objectMapper.writeValueAsString(request.getImageUrls());
            tour.setImageUrls(json);
        } catch (JsonProcessingException e) {
            throw new AppException(ErrorCode.JSON_CONVERT_FAILED);
        }

        Integer tourId = tourRepository.save(tour).getId();

        //
        List<TourDestinationMap> tourDestinationsRelationMaps = Collections.emptyList();
        if (request.getDestinations() != null && !request.getDestinations().isEmpty()) {
            tourDestinationsRelationMaps = request.getDestinations().stream().map(destination -> TourDestinationMap.builder().tourId(tourId).destinationId(destination.getId()).build()).toList();
        }

        // TourCategory
        List<TourCategoryMap> tourCategoriesRelations = Collections.emptyList();
        if (request.getCategories() != null && !request.getCategories().isEmpty()) {
            tourCategoriesRelations = request.getCategories().stream()
                    .map(category ->
                            TourCategoryMap.builder()
                                    .tourId(tourId)
                                    .categoryId(category.getId())
                                    .build())
                    .toList();
        }
        // TourItinerary
        List<TourItinerary> tourItineraries = new ArrayList<>();

        for (TourItinerary tourItinerary : request.getItineraries()) {

            TourItinerary tourItineraryEntity = TourItinerary.builder()
                    .tourId(tourId)
                    .dayNumber(tourItinerary.getDayNumber())
                    .content(tourItinerary.getContent())
                    .imageUrl(tourItinerary.getContent())
                    .imageCaption(tourItinerary.getImageCaption())
                    .build();

            tourItineraries.add(tourItineraryEntity);
        }
        tourItineraryRepository.saveAll(tourItineraries);


        // TourInfo
        if (request.getInfo() != null) {
            TourInfo tourInfo = TourInfo.builder()
                    .tourId(tourId)
                    .departure(request.getInfo().getDeparture())
                    .departureTime(request.getInfo().getDepartureTime())
                    .returnTime(request.getInfo().getReturnTime())
                    .map(request.getInfo().getMap())
                    .build();

            try {
                tourInfo.setIncluded(objectMapper.writeValueAsString(request.getInfo().getIncluded()));
                tourInfo.setNotIncluded(objectMapper.writeValueAsString(request.getInfo().getNotIncluded()));
            } catch (JsonProcessingException e) {
                throw new AppException(ErrorCode.JSON_CONVERT_FAILED);
            }

            tourInfoRepository.save(tourInfo);
        }

        tourDestinationRepository.saveAll(tourDestinationsRelationMaps);
        tourCategoryRepository.saveAll(tourCategoriesRelations);

        return tourId;
    }

    @Transactional
    public void delete(Integer id) {
        if (!tourRepository.existsById(id)) {
            throw new AppException(ErrorCode.NOT_EXISTED);
        }

        tourCategoryRepository.deleteByTourId(id);
        tourDestinationRepository.deleteByTourId(id);
        tourInfoRepository.deleteByTourId(id);
        tourItineraryRepository.deleteByTourId(id);
        tourRepository.deleteById(id);
    }

    public TourResponseDto detail(Integer id) {
        Tour tour = tourRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.NOT_EXISTED));

        List<TourCategoryMap> tourCategories = tourCategoryRepository.findByTourId(id);

        List<Integer> categoryIds = tourCategories.stream().map(TourCategoryMap::getCategoryId).toList();

        List<CategoryResponseDto> categories = categoryIds.isEmpty() ? List.of() : categoryRepository.findAllById(categoryIds).stream()
                .map(categoryMapper::toResponse)
                .toList();

        List<TourDestinationMap> tourDestinationMaps = tourDestinationRepository.findByTourId(id);

        List<Integer> destinationIds = tourDestinationMaps.stream().map(TourDestinationMap::getDestinationId).toList();

        List<DestinationResponseDto> destinations = destinationIds.isEmpty() ? List.of() : destinationRepository.findAllById(destinationIds).stream()
                .map(destinationMapper::toResponse)
                .toList();

        TourResponseDto response = tourMapper.toResponse(tour);

        //Set Review
        List<Review> reviews = reviewRepository.findByTourId(id);

        // TourItinerary
        List<TourItinerary> tourItineraries = tourItineraryRepository.findByTourId(id);

        //Set TourInfo
        TourInfo tourInfo = tourInfoRepository.findByTourId(id);
        TourInfoResponseDto tourInfoResponseDto = TourInfoResponseDto.builder()
                .tourId(tourInfo.getTourId())
                .id(tourInfo.getId())
                .departure(tourInfo.getDeparture())
                .departureTime(tourInfo.getDepartureTime())
                .returnTime((tourInfo.getReturnTime()))
                .map(tourInfo.getMap())
                .build();

        try {
            tourInfoResponseDto.setNotIncluded(objectMapper.readValue(
                    tourInfo.getNotIncluded(),
                    new TypeReference<>() {
                    }
            ));

            tourInfoResponseDto.setIncluded(objectMapper.readValue(
                    tourInfo.getIncluded(),
                    new TypeReference<>() {
                    }
            ));

            response.setImageUrls(objectMapper.readValue(
                    tour.getImageUrls(),
                    new TypeReference<>() {
                    }
            ));
        } catch (JsonProcessingException e) {
            throw new AppException(ErrorCode.JSON_CONVERT_FAILED);
        }

        response.setReviews(reviews);
        response.setInfo(tourInfoResponseDto);
        response.setCategories(categories);
        response.setDestinations(destinations);
        response.setItineraries(tourItineraries);

        return response;
    }
}

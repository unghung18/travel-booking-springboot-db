package com.example.travel_booking_backend.service.impl;

import com.example.travel_booking_backend.dto.request.destination.DestinationCreateRequestDto;
import com.example.travel_booking_backend.dto.request.destination.DestinationUpdateRequestDto;
import com.example.travel_booking_backend.dto.request.destination_section.DestinationSectionCreateRequestDto;
import com.example.travel_booking_backend.dto.response.DestinationResponseDto;
import com.example.travel_booking_backend.dto.response.DestinationSectionResponseDto;
import com.example.travel_booking_backend.entity.Destination;
import com.example.travel_booking_backend.entity.DestinationSection;
import com.example.travel_booking_backend.enums.ErrorCode;
import com.example.travel_booking_backend.exception.AppException;
import com.example.travel_booking_backend.mapper.DestinationMapper;
import com.example.travel_booking_backend.repository.DestinationRepository;
import com.example.travel_booking_backend.repository.DestinationSectionRepository;
import com.example.travel_booking_backend.service.DestinationService;
import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class DetinationServiceImpl implements DestinationService {

    DestinationRepository destinationRepository;
    DestinationSectionRepository destinationSectionRepository;
    DestinationMapper destinationMapper;

    public Page<Destination> getList(String search, Pageable pageable) {
        Page<Destination> destinations;

        if (search == null || search.isBlank()) destinations = destinationRepository.findAll(pageable);
        else destinations = destinationRepository.findByNameContaining(search, pageable);

        return destinations;
    }

    // Cần transactional để khi insert destination OK nhưng insert section FAIL → rollback
    @Transactional
    public Integer create(DestinationCreateRequestDto requestDto) {

        if (destinationRepository.existsByCode(requestDto.getCode())) throw new AppException(ErrorCode.INVALID_CODE);
        if (destinationRepository.existsByName(requestDto.getName())) throw new AppException(ErrorCode.INVALID_NAME);

        Destination destinationEntity = destinationMapper.toEntity(requestDto);

        Integer savedId = destinationRepository.save(destinationEntity).getId();

        List<DestinationSection> sections = new ArrayList<>();

        for (DestinationSectionCreateRequestDto section : requestDto.getSections()) {

            DestinationSection sectionEntity = DestinationSection.builder()
                    .title(section.getTitle())
                    .description(section.getDescription())
                    .url(section.getUrl())
                    .destinationId(savedId)
                    .build();

            sections.add(sectionEntity);
        }
        destinationSectionRepository.saveAll(sections);

        return savedId;
    }

    public Integer update(DestinationUpdateRequestDto requestDto) {
        Destination destinationEntity = destinationRepository.findById(requestDto.getId()).orElseThrow(() -> new AppException(ErrorCode.NOT_EXISTED));

        destinationMapper.updateFromDto(requestDto, destinationEntity);
        return destinationRepository.save(destinationEntity).getId();
    }

    ;

    @Transactional
    public void delete(Integer id) {
        if (destinationRepository.existsById(id)) {
            destinationRepository.deleteById(id);
            destinationSectionRepository.deleteByDestinationId(id);
        } else throw new AppException(ErrorCode.NOT_EXISTED);
    }

    public DestinationResponseDto detail(Integer id) {
        Destination destinationEntity = destinationRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.NOT_EXISTED));

        List<DestinationSection> sections = destinationSectionRepository.findByDestinationId(id);

        DestinationResponseDto response =
                destinationMapper.toResponse(destinationEntity);

        List<DestinationSectionResponseDto> sectionDtos = sections.stream()
                .map(destinationMapper::toDto)
                .toList();

        response.setSections(sectionDtos);

        return response;

    }

    ;
}

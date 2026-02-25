package com.example.demo4.apps;

import java.util.List;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

import com.example.demo4.apps.dto.NoteRequestDto;
import com.example.demo4.apps.dto.NoteResponseDto;
import com.example.demo4.apps.dto.NoteUpdateRequestDto;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface NoteMapper {

    @Mapping(target = "body", expression = "java(dto.body() == null || dto.body().isEmpty() ? \"Start here...\":dto.body())")
    Note toEntity(NoteRequestDto dto);

    NoteResponseDto toDto(Note note);

    List<NoteResponseDto> toDtos(List<Note> notes);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toEntityFromDto(NoteUpdateRequestDto dto, @MappingTarget Note note);
}

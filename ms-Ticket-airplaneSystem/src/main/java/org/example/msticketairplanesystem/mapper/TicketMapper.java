package org.example.msticketairplanesystem.mapper;

import org.example.msticketairplanesystem.dto.TicketRequestDto;
import org.example.msticketairplanesystem.dto.TicketResponseDto;
import org.example.msticketairplanesystem.entity.TicketEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TicketMapper {

    TicketResponseDto toDto(TicketEntity ticket);

    TicketEntity toEntity(TicketRequestDto dto);
}

package org.example.airplaneticketsystem.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserResponseDto {
    private Long id;
    private String name;
    private String surname;
    private String email;
    private String phoneNumber;
    private TicketResponseDto ticket;
}

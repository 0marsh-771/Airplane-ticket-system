package org.example.airplaneticketsystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserRequestDto {
    private String name;
    private String surname;
    private String email;
    private String phoneNumber;
    private Long ticketId;
}

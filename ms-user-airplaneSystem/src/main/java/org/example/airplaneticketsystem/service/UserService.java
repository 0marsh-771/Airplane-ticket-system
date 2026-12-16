package org.example.airplaneticketsystem.service;

import lombok.RequiredArgsConstructor;
import org.example.airplaneticketsystem.client.TicketClient;
import org.example.airplaneticketsystem.dto.UserRequestDto;
import org.example.airplaneticketsystem.dto.UserResponseDto;
import org.example.airplaneticketsystem.exception.EmailAlreadyExistsException;
import org.example.airplaneticketsystem.exception.NumberAlreadyExistsException;
import org.example.airplaneticketsystem.exception.UserNotFoundException;
import org.example.airplaneticketsystem.mapper.UserMapper;
import org.example.airplaneticketsystem.repository.UserRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
@Component
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final TicketClient ticketClient;

    public UserResponseDto getUserById(Long theId){
        var tempUser = userRepository.findById(theId).orElseThrow(() -> new UserNotFoundException("Could not find the User"));

       var dbUser = userMapper.toDto(tempUser);

       if(tempUser.getTicketId() != null){
           var ticket = ticketClient.getTicketById(tempUser.getTicketId());
           dbUser.setTicket(ticket);
       }

        return dbUser;
    }

    public void addUser(UserRequestDto dto){
        if(userRepository.existsByEmail(dto.getEmail())){
            throw new EmailAlreadyExistsException("The: " + dto.getEmail() + " already exists");
        }

        if(userRepository.existsByPhoneNumber(dto.getPhoneNumber())){
            throw new NumberAlreadyExistsException("The: " + dto.getPhoneNumber() + " already exists");
        }

        userRepository.save(userMapper.toEntity(dto));
    }
}

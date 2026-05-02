package com.example.library.service;

import com.example.library.dto.LoginUserRequestDto;
import com.example.library.dto.LoginUserResponseDto;
import com.example.library.dto.RegisterUserRequestDto;
import com.example.library.dto.RegisterUserResponseDto;
import com.example.library.helpers.JwtHelper;
import com.example.library.model.User;
import com.example.library.repository.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserApplicationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtHelper jwtHelper;

    public UserApplicationService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            JwtHelper jwtHelper
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtHelper = jwtHelper;
    }

    public Optional<RegisterUserResponseDto> register(RegisterUserRequestDto dto) {

        if (userRepository.findByUsername(dto.username()).isPresent()) {
            return Optional.empty();
        }

        User user = new User(
                dto.name(),
                dto.surname(),
                dto.email(),
                dto.username(),
                passwordEncoder.encode(dto.password())
        );

        userRepository.save(user);

        return Optional.of(new RegisterUserResponseDto(
                user.getUsername(),
                user.getName(),
                user.getSurname(),
                user.getEmail(),
                user.getRole()
        ));
    }

    public Optional<LoginUserResponseDto> login(LoginUserRequestDto dto) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        dto.username(),
                        dto.password()
                )
        );

        User user = userRepository.findByUsername(dto.username())
                .orElseThrow();

        String token = jwtHelper.generateToken(user);

        return Optional.of(new LoginUserResponseDto(
                token
        ));
    }

    public Optional<RegisterUserResponseDto> findByUsername(String username) {
        return userRepository.findByUsername(username)
                .map(user -> new RegisterUserResponseDto(
                        user.getUsername(),
                        user.getName(),
                        user.getSurname(),
                        user.getEmail(),
                        user.getRole()
                ));
    }
}
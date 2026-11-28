package SpringBoot2Application.Springboot2Application.Service.impl;

import SpringBoot2Application.Springboot2Application.Service.UserService;
import SpringBoot2Application.Springboot2Application.dtos.request.CreateUserDto;
import SpringBoot2Application.Springboot2Application.dtos.request.LoginRequest;
import SpringBoot2Application.Springboot2Application.dtos.response.CreateUserResponse;
import SpringBoot2Application.Springboot2Application.dtos.response.UserDetails;
import SpringBoot2Application.Springboot2Application.exception.BadRequestException;
import SpringBoot2Application.Springboot2Application.model.User;
import SpringBoot2Application.Springboot2Application.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.password.Pbkdf2PasswordEncoder;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor

public class UserServiceImpl implements UserService {
    private final UserRepository userRepository ;// We are injecting our repo(database)

    private final PasswordEncoder passwordEncoder =
            Pbkdf2PasswordEncoder.defaultsForSpringSecurity_v5_8();
    @Override
    public CreateUserResponse createUser(CreateUserDto request) {
        if(userRepository.existsByEmail(request.getEmail())){
            throw new BadRequestException("User already exists");
        }

        User user = User.builder()
                .email(request.getEmail())
                .id(UUID.randomUUID())
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .passwordHash(passwordEncoder.encode(request.getPassword()))
                .build();

        User savedUser = userRepository.save(user);
        return CreateUserResponse.builder()
                .id(savedUser.getId())
                .message("User saved successfully")
                .build();
    }

    @Override
    public UserDetails getUser(String email) {
        User user = userRepository.getByEmail(email);
        return mapToUserDetails(user);
    }

    @Override
    public List<UserDetails> getUsers() {

        List<User> users = userRepository.getAllUsers();
        return users.stream().map(user -> mapToUserDetails(user)).collect(Collectors.toList());
    }

    @Override
    public UUID login(LoginRequest request) {
        User user = userRepository.getByEmail(request.email());

        if (user == null || user.getPasswordHash() == null
                || !passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "Invalid email or password");
        }

        return user.getId();
    }


    private UserDetails mapToUserDetails(User user){
        return UserDetails.builder()
                .id(user.getId())
                .email(user.getEmail())
                .lastName(user.getLastName())
                .firstName(user.getFirstName())
                .build();
    }
}

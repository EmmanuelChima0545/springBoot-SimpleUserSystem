package SpringBoot2Application.Springboot2Application.Service;

import SpringBoot2Application.Springboot2Application.dtos.request.CreateUserDto;
import SpringBoot2Application.Springboot2Application.dtos.request.LoginRequest;
import SpringBoot2Application.Springboot2Application.dtos.response.CreateUserResponse;
import SpringBoot2Application.Springboot2Application.dtos.response.UserDetails;

import java.util.List;
import java.util.UUID;

public interface UserService {
    CreateUserResponse createUser (CreateUserDto request);

    UserDetails getUser(String email);

    List<UserDetails> getUsers();

    UUID login(LoginRequest request);
}

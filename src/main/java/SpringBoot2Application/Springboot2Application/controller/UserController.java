package SpringBoot2Application.Springboot2Application.controller;

import SpringBoot2Application.Springboot2Application.Service.UserService;
import SpringBoot2Application.Springboot2Application.dtos.request.CreateUserDto;
import SpringBoot2Application.Springboot2Application.dtos.request.LoginRequest;
import SpringBoot2Application.Springboot2Application.dtos.response.CreateUserResponse;
import SpringBoot2Application.Springboot2Application.dtos.response.UserDetails;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor

public class UserController {
    private final UserService userService;
    @PostMapping("/create")
    ResponseEntity<CreateUserResponse> createUser(@RequestBody @Valid CreateUserDto request){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(userService.createUser(request));

    }

    @PostMapping("/login")
    public ResponseEntity<Void> login(
            @RequestBody @Valid LoginRequest request,
            HttpServletRequest httpRequest) {

        UUID userId = userService.login(request);

        HttpSession session = httpRequest.getSession();
        httpRequest.changeSessionId();
        session.setAttribute("userId", userId);

        return ResponseEntity.ok().build();
    }

    @GetMapping("/{email}")
    ResponseEntity<UserDetails> getUser(@PathVariable String email){
        return ResponseEntity.ok().body(userService.getUser(email));
    }

    @GetMapping("/all-users")
    ResponseEntity<List<UserDetails>> getAllUsers(){
        return ResponseEntity.ok().body(userService.getUsers());
    }
}

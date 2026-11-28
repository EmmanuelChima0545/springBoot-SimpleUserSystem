package SpringBoot2Application.Springboot2Application.dtos.request;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor

//@NotNull(message = "Email is required")
//@NotEmpty(message = "Email is not expected to be empty")
//@Email(message = "Please supply a valid email")
public class CreateUserDto {

    private String email;
    private String firstName;
    private String lastName;
    private String password;

}

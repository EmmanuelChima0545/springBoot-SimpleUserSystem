package SpringBoot2Application.Springboot2Application.dtos.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LoginRequest(

            @NotBlank String email,
            @NotBlank @Size(max = 128) String password
                    )
{}

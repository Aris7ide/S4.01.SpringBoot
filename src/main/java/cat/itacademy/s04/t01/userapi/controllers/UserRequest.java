package cat.itacademy.s04.t01.userapi.controllers;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

public record UserRequest(
        @NotBlank String name,
        @NotBlank @Email String email) {
}

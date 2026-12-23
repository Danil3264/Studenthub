package com.studenthub.user.dto;

import com.studenthub.user.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CreateUserRequest {
    @NotBlank
    public String name;
    @NotBlank
    public String surname;
    @NotNull
    private Integer yearOfStudy;
    @NotBlank
    @Email
    private String email;
    private Role role;
}

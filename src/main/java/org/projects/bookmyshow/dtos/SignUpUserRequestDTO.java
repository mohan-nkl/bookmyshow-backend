package org.projects.bookmyshow.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SignUpUserRequestDTO {
    private String email;
    private String password;
}

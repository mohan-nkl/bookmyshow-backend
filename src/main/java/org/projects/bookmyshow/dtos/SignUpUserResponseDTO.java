package org.projects.bookmyshow.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SignUpUserResponseDTO {
    private Long userId;
    private String status;
    private String message;
}

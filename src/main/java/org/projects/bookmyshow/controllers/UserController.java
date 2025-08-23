package org.projects.bookmyshow.controllers;

import org.projects.bookmyshow.dtos.SignUpUserRequestDTO;
import org.projects.bookmyshow.dtos.SignUpUserResponseDTO;
import org.projects.bookmyshow.exceptions.UserAlreadyExistsException;
import org.projects.bookmyshow.models.User;
import org.projects.bookmyshow.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class UserController {
    private UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    public SignUpUserResponseDTO signUpUser(SignUpUserRequestDTO signUpUserRequestDTO) {

        String email = signUpUserRequestDTO.getEmail();
        String password = signUpUserRequestDTO.getPassword();

        SignUpUserResponseDTO signUpUserResponseDTO = new SignUpUserResponseDTO();

        User user;

        try {
            user = userService.signUpUser(email, password);
            signUpUserResponseDTO.setUserId(user.getId());
            signUpUserResponseDTO.setStatus("SUCCESS");
            signUpUserResponseDTO.setMessage("User has been successfully registered.");
        }
        catch (UserAlreadyExistsException userAlreadyExistsException) {
            signUpUserResponseDTO.setStatus("FAILURE");
            signUpUserResponseDTO.setMessage(userAlreadyExistsException.getMessage());
        }

        return signUpUserResponseDTO;
    }
}

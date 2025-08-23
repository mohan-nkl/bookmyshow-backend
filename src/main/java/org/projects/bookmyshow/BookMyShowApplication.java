package org.projects.bookmyshow;

import org.projects.bookmyshow.controllers.UserController;
import org.projects.bookmyshow.dtos.SignUpUserRequestDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class BookMyShowApplication implements CommandLineRunner {

    private UserController userController;

    @Autowired
    public BookMyShowApplication(UserController userController) {
        this.userController = userController;
    }
    @Override
    public void run(String... args) throws Exception {

        SignUpUserRequestDTO signUpUserRequestDTO = new SignUpUserRequestDTO();

        signUpUserRequestDTO.setEmail("lmnkamesh.codes@gmail.com");
        signUpUserRequestDTO.setPassword("iamcoding!");

        userController.signUpUser(signUpUserRequestDTO);

    }

    public static void main(String[] args) {
        SpringApplication.run(BookMyShowApplication.class, args);
    }

}

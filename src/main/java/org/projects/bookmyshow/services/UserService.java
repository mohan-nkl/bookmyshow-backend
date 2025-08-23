package org.projects.bookmyshow.services;

import org.projects.bookmyshow.exceptions.UserAlreadyExistsException;
import org.projects.bookmyshow.models.User;
import org.projects.bookmyshow.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User signUpUser(String email, String password) throws UserAlreadyExistsException {

        Optional<User> userExists = userRepository.findByEmail(email);

        if (userExists.isPresent()) {
            throw new UserAlreadyExistsException("A user already exists with the provided email address.");
        }

        User user = new User();
        user.setEmail(email);

        BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();
        String encryptedPassword = bCryptPasswordEncoder.encode(password);

        user.setPassword(encryptedPassword);

        User savedUser = userRepository.save(user);

        return savedUser;
    }
}

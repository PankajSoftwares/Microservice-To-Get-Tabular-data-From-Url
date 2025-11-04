package com.example.userdatamicroservice.service;

import com.example.userdatamicroservice.model.User;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.Arrays;
import java.util.List;

/**
 * Service class responsible for business logic related to users.
 * This class handles fetching user data from the external API.
 */
@Service
public class UserService {

    private final RestTemplate restTemplate;

    /**
     * Constructor to initialize RestTemplate.
     */
    public UserService() {
        this.restTemplate = new RestTemplate();
    }

    /**
     * Fetches a list of users from the external API.
     * @return List of User objects.
     */
    public List<User> getAllUsers() {
        String url = "https://jsonplaceholder.typicode.com/users";
        User[] usersArray = restTemplate.getForObject(url, User[].class);
        return Arrays.asList(usersArray);
    }

}

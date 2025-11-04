package com.example.userdatamicroservice.controller;

import com.example.userdatamicroservice.model.User;
import com.example.userdatamicroservice.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import java.util.List;

/**
 * Controller class for handling user-related endpoints.
 * This class exposes REST endpoints for fetching user data.
 */
@Controller
public class UserController {

    private final UserService userService;

    /**
     * Constructor to inject UserService.
     * @param userService The service for user operations.
     */
    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * Endpoint to get all users in JSON format.
     * @return List of User objects as JSON.
     */
    @GetMapping("/api/users")
    @ResponseBody
    public List<User> getUsersApi() {
        return userService.getAllUsers();
    }

    /**
     * Endpoint to display all users in an HTML table using Thymeleaf.
     * @param model The model to pass data to the view.
     * @return The name of the Thymeleaf template.
     */
    @GetMapping("/users")
    public String getUsersView(Model model) {
        List<User> users = userService.getAllUsers();
        model.addAttribute("users", users);
        return "users";
    }

}

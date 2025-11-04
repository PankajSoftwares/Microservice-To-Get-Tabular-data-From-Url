package com.example.userdatamicroservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Model class representing a User.
 * This class holds user-related information fetched from the external API.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    /**
     * The unique identifier for the user.
     */
    private int id;

    /**
     * The full name of the user.
     */
    private String name;

    /**
     * The username of the user.
     */
    private String username;

    /**
     * The email address of the user.
     */
    private String email;

    /**
     * The phone number of the user.
     */
    private String phone;

    /**
     * The website of the user.
     */
    private String website;

    /**
     * The address associated with the user.
     */
    private Address address;

}

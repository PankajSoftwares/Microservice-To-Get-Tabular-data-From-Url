package com.example.userdatamicroservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Model class representing an Address.
 * This class holds address-related information for a user.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Address {

    /**
     * The street name of the address.
     */
    private String street;

    /**
     * The suite or apartment number.
     */
    private String suite;

    /**
     * The city of the address.
     */
    private String city;

    /**
     * The zipcode of the address.
     */
    private String zipcode;

}

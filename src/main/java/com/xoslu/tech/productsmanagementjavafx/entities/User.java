package com.xoslu.tech.productsmanagementjavafx.entities;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class User {
    private int id;
    private String username;
    private String password;
    private String firstName;
    private String lastName;
}

package com.xoslu.tech.productsmanagementjavafx.services;

import com.xoslu.tech.productsmanagementjavafx.entities.User;

public interface UserService {
    boolean createUser(User user);
    User getUserByUsername(String username);
}

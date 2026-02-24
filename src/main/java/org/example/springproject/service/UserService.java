package org.example.springproject.service;


import org.example.springproject.dto.UserDTO;
import org.example.springproject.entity.User;

import java.util.List;
import java.util.Optional;


public interface UserService {
    UserDTO createUser(UserDTO user);
    List<UserDTO> fetchAllUsers();
    UserDTO fetchById(Long id);
    UserDTO udpateUser(Long id, UserDTO user);
    void deleteUser(Long id);

}

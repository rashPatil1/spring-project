package org.example.springproject.service.impl;

import jakarta.transaction.Transactional;
import org.example.springproject.dto.UserDTO;
import org.example.springproject.entity.User;
import org.example.springproject.exception.EmailAlreadyExistsException;
import org.example.springproject.exception.ResourceNotFoundException;
import org.example.springproject.mapper.UserMapper;
import org.example.springproject.repository.UserRepository;
import org.example.springproject.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Transactional
@Service
public class UserServiceImpl implements UserService {


    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository){
        this.userRepository = userRepository;
    }


    public UserDTO createUser(UserDTO userDTO) {
        //dto to entiy
        //save
        //entity to dto

        if(userRepository.existsByEmail(userDTO.getEmail())){
            throw new EmailAlreadyExistsException("Email already exists");
        }

        User user = UserMapper.maptoUserEntity(userDTO);
                User savedUser = userRepository.save(user);
                UserDTO savedUserDTO = UserMapper.mapToUserDTO(savedUser);
        return savedUserDTO;
    }


    public List<UserDTO> fetchAllUsers(){
        List<User> users =  userRepository.findAll();
        return users.stream().map(UserMapper::mapToUserDTO).toList();

    }

    public UserDTO fetchById(Long id){
        return UserMapper.mapToUserDTO(userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User", "Id", id)));
    }

    public UserDTO udpateUser(Long id, UserDTO userDTO) {


        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));

        existingUser.setFirstName(userDTO.getFirstName());
        existingUser.setLastName(userDTO.getLastName());
        existingUser.setEmail(userDTO.getEmail());
        return UserMapper.mapToUserDTO(existingUser);

    }

    public void deleteUser(Long id) {
        if(!userRepository.existsById(id)){
            throw new ResourceNotFoundException("User","id",id);
        }
        userRepository.deleteById(id);
    }
}

package com.project.TaskManagement.Service;

import com.project.TaskManagement.DTOs.UserCreate;
import com.project.TaskManagement.Enums.Role;
import com.project.TaskManagement.Models.User;
import com.project.TaskManagement.DTOs.UserUpdate;
import com.project.TaskManagement.Repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @Transactional
    public void createUser(UserCreate userCreate){
        if (userCreate.getRole() == null) {
            throw new IllegalArgumentException("Role cannot be null");
        }
        User user = new User();
        user.setName(userCreate.getName());
        user.setEmail(userCreate.getEmail());
        user.setRole(Role.valueOf(userCreate.getRole().toUpperCase()));
        userRepository.save(user);
    }

    public Optional<User> getUserById(Long id){
        return userRepository.findById(id);
    }

    @Transactional
    public void updateUser(UserUpdate user){
        if(user == null){
            throw new NullPointerException("User not found");
        }
        if (user.getRole() == null) {
            throw new IllegalArgumentException("Role must not be null");
        }

        User existingUser = userRepository.findById(user.getId())
                .orElseThrow(() -> new RuntimeException("No Such user"));

        existingUser.setName(user.getName());
        existingUser.setUpdatedAt(user.getUpdateAt());

        try {
            existingUser.setRole(
                    Role.valueOf(user.getRole().toUpperCase())
            );
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException("Invalid role");
        }
    }

    @Transactional
    public void deleteUser(Long id){
        if(id == null)
            throw new RuntimeException("Invalid id");
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new NullPointerException("No Such user"));
        existingUser.setActive(false);
    }

    public List<User> getAllUsers(){
       List<User> allUsers = userRepository.findAll();
       if(!allUsers.isEmpty()){
           return allUsers;
       }
       else{
           throw new NullPointerException("No Users Available");
       }
    }

}

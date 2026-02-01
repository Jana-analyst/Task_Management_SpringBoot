package com.project.TaskManagement.Controller;

import com.project.TaskManagement.DTOs.UserCreate;
import com.project.TaskManagement.Models.User;
import com.project.TaskManagement.DTOs.UserUpdate;
import com.project.TaskManagement.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {


    UserService userService;
    UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/")
    public ResponseEntity<String> createUser(@RequestBody UserCreate userCreate) {
        userService.createUser(userCreate);
        return ResponseEntity.ok("user created");
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<User>> getUserById(@PathVariable Long id) {
        Optional<User> user = userService.getUserById(id);
        if(user.isPresent()){
            return ResponseEntity.ok(user);
        }
        else
            return ResponseEntity.notFound().build();
    }

    @GetMapping("/")
    public ResponseEntity<List<User>> getUser() {
        List<User> userList = userService.getAllUsers();
        return ResponseEntity.ok(userList);
    }

    @PutMapping("/")
    public ResponseEntity<String> updateValues(@RequestBody UserUpdate user) {
        userService.updateUser(user);
        return ResponseEntity.ok("Values Updated");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok("Soft deleted");
    }

}

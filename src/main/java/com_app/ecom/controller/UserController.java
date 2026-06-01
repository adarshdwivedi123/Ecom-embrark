package com_app.ecom.controller;

import com_app.ecom.dto.UserRequest;
import com_app.ecom.dto.UserResponse;
import com_app.ecom.model.User;
import com_app.ecom.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController
{
    @Autowired
    private  final UserService userService;

    @GetMapping
    public ResponseEntity<List<UserResponse>> getAlluser(){

        return  ResponseEntity.ok(userService.fetchAllUsers());
    }
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getuser(@PathVariable Long id){
//        User user =userService.fetchUser(id);
//        if(user == null)
//        {
//         return ResponseEntity.notFound().build();
//        }
//        return ResponseEntity.ok(user);
        return  userService.fetchUser(id)
                .map(ResponseEntity::ok)
                .orElseGet(()->ResponseEntity.notFound().build());
    }
    @PostMapping
    public ResponseEntity<String> createUser(@RequestBody UserRequest userRequest){
        userService.addUser(userRequest);
        return  ResponseEntity.ok("User Added successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity<String>updateUser(@PathVariable Long id, @RequestBody UserRequest updateUserRequest){

        boolean updated=  userService.updateUser(id,updateUserRequest);
         if(updated)
             return  ResponseEntity.ok("User updated successfully");
         return  ResponseEntity.notFound().build();
    }




}

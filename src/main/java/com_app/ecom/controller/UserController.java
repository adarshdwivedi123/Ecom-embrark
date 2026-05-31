package com_app.ecom.controller;

import com_app.ecom.User;
import com_app.ecom.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController
{
    @Autowired
    private  final UserService userService;

    @GetMapping
    public ResponseEntity<List<User>> getAlluser(){

        return  ResponseEntity.ok(userService.fetchAllUsers());
    }
    @GetMapping("/{id}")
    public ResponseEntity<User> getuser(@PathVariable Long id){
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
    public ResponseEntity<String> createUser(@RequestBody User user ){
        userService.createUser(user);
        return  ResponseEntity.ok("User Added successfully");
    }
    @PutMapping("/{id}")
    public ResponseEntity<String>updateUser(@PathVariable Long id, @RequestBody User updateUser){

        boolean updated=  userService.updateUser(id,updateUser);
         if(updated)
             return  ResponseEntity.ok("User updated successfully");
         return  ResponseEntity.notFound().build();
    }




}

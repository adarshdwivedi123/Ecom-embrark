package com_app.ecom.service;

import com_app.ecom.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private List<User>userList  =new ArrayList<>();
    public List<User>fetchAllUsers(){
        return userList;
    }
    public List<User> createUser(User user ){
        userList.add(user);
        return userList;
    }

    public Optional<User> fetchUser(Long id) {
     return  userList.stream()
             .filter(user ->user.getId().equals(id))
             .findFirst();

    }
    public boolean updateUser(Long id ,User updatedUser){

    return userList.stream()
            .filter(user -> user.getId().equals(id))
            .findFirst()
            .map(existingUser ->{
                existingUser.setFirstName(updatedUser.getFirstName());
                existingUser.setFirstName(updatedUser.getLastName());
                return  true;
            }).orElse(false);
    }
}

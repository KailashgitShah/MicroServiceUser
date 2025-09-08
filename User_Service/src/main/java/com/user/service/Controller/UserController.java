package com.user.service.Controller;


import com.user.service.Entity.UserEntity;
import com.user.service.Service.UserService;
import com.user.service.ServiceImpl.UserServiceImpl;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import java.util.logging.Logger;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;




@PostMapping("/register")
    public ResponseEntity<UserEntity>createUser(@RequestBody UserEntity user){
       UserEntity user1=this.userService.saveUser(user);
       return ResponseEntity.status(HttpStatus.CREATED).body(user1);
    }




    @GetMapping("/")
    public ResponseEntity<List<UserEntity>>getAllUser(){
       List<UserEntity> AllUser=  this.userService.getAllUser();
        return ResponseEntity.ok(AllUser);
    }


    //get single user

    @GetMapping("/{UserId}")
    public ResponseEntity<UserEntity>getSingleUSer(@PathVariable String UserId){
         UserEntity user1=this.userService.getUser(UserId);
        return ResponseEntity.ok(user1);
    }

}

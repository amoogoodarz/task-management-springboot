package com.amoogoodarz.tms.controllers;

import com.amoogoodarz.tms.dtos.UserDto;
import com.amoogoodarz.tms.entities.User;
import com.amoogoodarz.tms.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor

@Controller
public class UserController {

    private UserRepository userRepository;

    @PostMapping("/adduser")
    public String addUser(@RequestBody List<UserDto> newUsers) {
//        System.out.println("function called");
        boolean allDone = true;

        for (UserDto user : newUsers) {
//            System.out.println(user.getName() + "  " + user.getEmail());
            List<User> result = userRepository.findByEmail(user.getEmail());
            if(result.isEmpty()) {
                User newUser = User.builder()
                        .name(user.getName())
                        .email(user.getEmail())
                        .build();
                userRepository.save(newUser);
            }
            allDone = false;
        }
        if(allDone)
            return "success";
        else
            return "fail";
    }

}

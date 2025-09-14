package com.demo.crud.controller;

import com.demo.crud.dto.UserDto;
import com.demo.crud.model.User;
//import com.demo.crud.service.UserService;
import org.apache.coyote.Response;
import org.hibernate.query.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.ResponseEntity.ok;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {

//    private final UserService userService;
//
//    public UserController(UserService userService) {
//        this.userService = userService;
//    }

    @GetMapping("/greet")
    public ResponseEntity<String> greet() {
        return ok("Welcome!!");
    }

//    @PostMapping("/addUser")
//    public ResponseEntity<UserDto> addUser(@RequestBody UserDto userDto) {
//        UserDto userDtoResponse = userService.addUser(userDto);
//        return ok(userDtoResponse);
//    }
//
//    @GetMapping("/getUsers")
//    public ResponseEntity<List<UserDto>> getUsers() {
//        List<UserDto> userDtoList = userService.getUsers();
//        return ok(userDtoList);
//    }
//
////    @GetMapping("/getUsers")
////    public ResponseEntity<List<UserDto>> getUsers(
////            @RequestParam(name = "page", required = false) Integer page,
////            @RequestParam(name = "size", required = false) Integer size
////    ) {
////        List<UserDto> userDtoList = userService.getUsers(page, size);
////        return ok(userDtoList);
////    }
//
//    @GetMapping("/getUserByFirstName/{firstName}")
//    public ResponseEntity<List<UserDto>> getUserByFirstName(@PathVariable(name = "firstName") String firstName) {
//        return ok(userService.getUserByFirstName(firstName));
//    }
}
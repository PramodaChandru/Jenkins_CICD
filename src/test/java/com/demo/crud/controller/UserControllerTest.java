//package com.demo.crud.controller;
//
//import com.demo.crud.dto.UserDto;
//import com.demo.crud.service.UserService;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.List;
//
//import static org.mockito.Mockito.when;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//
//@WebMvcTest(UserController.class)
//public class UserControllerTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @MockBean
//    private UserService userService;
//
//    @Autowired
//    ObjectMapper objectMapper;
//
//    @BeforeEach
//    void setup() {
//
//    }
//
//    @Test
//    void getGreetReturnsWelcomeMessage() throws Exception {
//        mockMvc.perform(get("/api/v1/user/greet"))
//                .andExpect(status().isOk())
//                .andExpect(content().string("Welcome!!"));
//    }
//
//    @Test
//    void getUsers() throws Exception {
//        List<UserDto> userDtoList = List.of(UserDto.builder()
//                .id(1L)
//                .firstName("Pramod")
//                .lastName("Chandru")
//                .build());
//        when(userService.getUsers()).thenReturn(userDtoList);
//
//        mockMvc.perform(get("/api/v1/user/getUsers"))
//                .andExpect(status().isOk())
//                .andExpect(content().json(objectMapper.writeValueAsString(userDtoList)));
//    }
//
//    @Test
//    void addUser() throws Exception {
//        UserDto userDtoRequest = UserDto.builder()
//                .firstName("Pramod")
//                .lastName("Chandru")
//                .build();
//
//        UserDto userResponse = UserDto.builder()
//                .id(1L)
//                .firstName("Pramod")
//                .lastName("Chandru")
//                .build();
//
//        when(userService.addUser(userDtoRequest)).thenReturn(userResponse);
//
//        mockMvc.perform(post("/api/v1/user/addUser")
//                .contentType("application/json")
//                .content(objectMapper.writeValueAsString(userDtoRequest)))
//                .andExpect(status().isOk())
//                .andExpect(content().json(objectMapper.writeValueAsString(userResponse)))
//                .andExpect(jsonPath("$.id").value(1L))
//                .andExpect(jsonPath("$.firstName").value("Pramod"));
//    }
//}

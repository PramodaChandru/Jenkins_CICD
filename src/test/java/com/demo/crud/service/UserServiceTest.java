//package com.demo.crud.service;
//
//
//import com.demo.crud.dto.UserDto;
//import com.demo.crud.model.User;
//import com.demo.crud.repository.UserRepository;
//import com.demo.crud.service.impl.UserServiceImpl;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.MockitoAnnotations;
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.mockito.Mockito.when;
//
//public class UserServiceTest {
//
//    @Mock
//    private UserRepository userRepository;
//
//    @InjectMocks
//    private UserServiceImpl userService;
//
//    @BeforeEach
//    void setup() {
//        MockitoAnnotations.openMocks(this);
//    }
//
//    @Test
//    void getUsersTest() {
//        List<User> userList = List.of(
//                User.builder()
//                        .id(1L)
//                        .firstName("Pramod")
//                        .lastName("Chandru")
//                        .build()
//        );
//
//        when(userRepository.findAll()).thenReturn(userList);
//
//        List<UserDto> users = userService.getUsers();
//
//        assertEquals(1, users.size());
//        UserDto userDto = users.get(0);
//        assertEquals(1L, userDto.getId());
//        assertEquals("Pramod", userDto.getFirstName());
//        assertEquals("Chandru", userDto.getLastName());
//    }
//}

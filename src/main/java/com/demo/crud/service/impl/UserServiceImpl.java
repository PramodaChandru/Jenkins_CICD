//package com.demo.crud.service.impl;
//
//import com.demo.crud.dto.UserDto;
//import com.demo.crud.exception.UserNotFoundException;
//import com.demo.crud.model.User;
//import com.demo.crud.repository.UserRepository;
//import com.demo.crud.service.UserService;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.PageRequest;
//import org.springframework.data.domain.Pageable;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//import static java.util.stream.Collectors.toList;
//
//@Service
//public class UserServiceImpl implements UserService {
//    private final UserRepository userRepository;
//
//    public UserServiceImpl(UserRepository userRepository) {
//        this.userRepository = userRepository;
//    }
//
//    public UserDto addUser(UserDto userDto) {
//        User user = new User();
//        user.setFirstName(userDto.getFirstName());
//        user.setLastName(userDto.getLastName());
//        User savedUser = userRepository.save(user);
//
//        return UserDto.builder()
//                .id(savedUser.getId())
//                .firstName(savedUser.getFirstName())
//                .lastName(savedUser.getLastName())
//                .build();
//    }
//
//    public List<UserDto> getUsers() {
//            List<User> userList = userRepository.findAll();
//            if (userList.isEmpty()) {
//                throw new UserNotFoundException("User not found");
//            }
//
//            return userList.stream()
//                    .map(user -> UserDto.builder()
//                            .id(user.getId())
//                            .firstName(user.getFirstName())
//                            .lastName(user.getLastName())
//                            .build())
//                    .toList();
//    }
//
//    public List<UserDto> getUsers(Integer page, Integer size) {
//        if(page != null && size != null) {
//            Pageable pageable = PageRequest.of(page, size);
//            Page<User> usersPage = userRepository.findAll(pageable);
//            if (usersPage.isEmpty()) {
//                throw new UserNotFoundException("User not found");
//            }
//
//            return usersPage.stream()
//                    .map(user -> UserDto.builder()
//                            .id(user.getId())
//                            .firstName(user.getFirstName())
//                            .lastName(user.getLastName())
//                            .build())
//                    .toList();
//        } else {
//            List<User> userList = userRepository.findAll();
//            if (userList.isEmpty()) {
//                throw new UserNotFoundException("User not found");
//            }
//
//            return userList.stream()
//                    .map(user -> UserDto.builder()
//                            .id(user.getId())
//                            .firstName(user.getFirstName())
//                            .lastName(user.getLastName())
//                            .build())
//                    .toList();
//        }
//    }
//
//    public List<UserDto> getUserByFirstName(String firstName) {
//        return userRepository.findUserByFirstName(firstName)
//                .stream()
//                .map(user ->
//                    UserDto.builder()
//                            .id(user.getId())
//                            .firstName(user.getFirstName())
//                            .lastName(user.getLastName())
//                            .build())
//                .toList();
//    }
//}
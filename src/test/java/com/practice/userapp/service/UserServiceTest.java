package com.practice.userapp.service;

import com.practice.userapp.entity.User;
import com.practice.userapp.exception.UserNotFoundException;
import com.practice.userapp.repository.UserRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @InjectMocks
    UserService userService;

    @Mock
    UserRepository userRepository;


    @Test
    public void testRegisterUser(){
        User input = new User();
        input.setName("Sandeep Singh");
        input.setAddress("Mohali");

        User saved = new User();
        saved.setId(1L);
        saved.setName("Sandeep Singh");
        saved.setAddress("Mohali");

        Mockito.when(userRepository.save(input)).thenReturn(saved);
        User result = userService.resiterUser(input);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1L,result.getId());
        Assertions.assertEquals("Sandeep Singh", result.getName());
        Assertions.assertEquals("Mohali", result.getAddress());
        Mockito.verify(userRepository,Mockito.times(1)).save(input);
    }


    @Test
    public void testUserById(){
        User user = new User();
        user.setId(1L);
        user.setName("Sandeep Singh");
        user.setAddress("Mohali");

        Mockito.when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        Optional<User> result = userService.getUserById(1L);

        Assertions.assertNotNull(result);
        Assertions.assertEquals(1L, result.get().getId());
        Assertions.assertEquals("Sandeep Singh", result.get().getName());
        Assertions.assertEquals("Mohali", result.get().getAddress());
        Mockito.verify(userRepository,Mockito.times(1)).findById(1L);

    }

    @Test
    public void testUserByIdNotFound() {
        Mockito.when(userRepository.findById(1L)).thenReturn(Optional.empty());
        Assertions.assertThrows(RuntimeException.class, () -> {
            userService.getUserById(1L);
        });
        Mockito.verify(userRepository,Mockito.times(1)).findById(1L);
    }
};

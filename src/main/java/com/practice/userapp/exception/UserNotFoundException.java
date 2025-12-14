package com.practice.userapp.exception;

import org.springframework.stereotype.Component;


public class UserNotFoundException  extends Exception{

    public UserNotFoundException(Long id){
        super("Could not find user "+id);
    }
}

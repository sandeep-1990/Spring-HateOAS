package com.practice.userapp.controller;


import com.practice.userapp.entity.User;
import com.practice.userapp.exception.UserNotFoundException;
import com.practice.userapp.payroll.UserModelAssembler;
import com.practice.userapp.service.UserService;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.IanaLinkRelations;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/v1/api/user")
public class UserController {

    private final UserService userService;
    private final UserModelAssembler userModelAssembler;

    public UserController(UserService userService, UserModelAssembler userModelAssembler){
        this.userService = userService;
        this.userModelAssembler = userModelAssembler;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody User userRequest){
        EntityModel<User> entityModel = userModelAssembler.toModel(userService.resiterUser(userRequest));
        return ResponseEntity.created(entityModel.getRequiredLink(IanaLinkRelations.SELF).toUri()).body(entityModel);
    }

    @GetMapping("/userById/{id}")
    public EntityModel<User> getUser(@PathVariable Long id) throws UserNotFoundException {
        return userModelAssembler.toModel(userService.getUserById(id).orElseThrow(() -> new UserNotFoundException(id)));
    }

    @GetMapping("/getAllUsers")
    public CollectionModel<EntityModel<User>> getAllUsers(){
        List<EntityModel<User>> users =  userService.getAllUsers().stream().map(userModelAssembler::toModel).collect(Collectors.toList());
        return CollectionModel.of(users, WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(UserController.class).getAllUsers()).withSelfRel());
    }
}

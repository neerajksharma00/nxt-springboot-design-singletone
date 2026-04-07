package com.springboot.design.b_controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.design.a_service.ServiceUser;

@RestController
public class ControllerUser
{
    @Autowired
    private ServiceUser obj_serviceuser;

    @GetMapping("/users")
    public String getUsers()
    {
    	obj_serviceuser.getUsers();
        return "Users fetched";
    }
}

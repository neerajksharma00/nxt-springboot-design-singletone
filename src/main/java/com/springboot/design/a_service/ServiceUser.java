package com.springboot.design.a_service;

import org.springframework.stereotype.Service;

@Service
public class ServiceUser
{
	public void getUsers()
	{
        System.out.println("Fetching users...");
    }
}

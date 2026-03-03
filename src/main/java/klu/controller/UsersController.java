package klu.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import klu.model.Users;
import klu.model.UsersManager;

@RestController
@RequestMapping("users")
@CrossOrigin("*")
public class UsersController {
	
	@Autowired
	UsersManager UM;
	
	@PostMapping("signup")
	public Map<String, String> signup(@RequestBody Users U)
	{
		return UM.signup(U);
	}
	
	@PostMapping("signin")
	public Map<String, String> signin(@RequestBody Users U)
	{
		return UM.signin(U);
	}
}

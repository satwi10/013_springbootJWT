package klu.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import klu.model.JwtManager;

@RestController
@RequestMapping("jwt")
public class JwtController {
	
	@Autowired
	JwtManager JM;
	
	@PostMapping("generate")
	public String generate(@RequestBody Map<String, String> data)
	{
		try
		{
			return JM.generateJWT(data.get("username"));
		}catch(Exception e)
		{
			return e.getMessage();
		}
	}
	
	@PostMapping("/validate")
	public String validate(@RequestBody Map<String, String> data)
	{
		try
		{
			return JM.validateJWT(data.get("token"));
		}catch(Exception e)
		{
			return e.getMessage();
		}
	}
}

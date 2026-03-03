package klu.model;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import klu.repository.UsersRepository;

@Service
public class UsersManager {

	@Autowired
	UsersRepository UR;
	
	@Autowired
	JwtManager JWT;
	
	//SIGNUP OPERATION
	public Map<String, String> signup(Users U)
	{
		Map<String, String> response = new HashMap<String, String>(); 
		try
		{
			UR.save(U); // INSERT
			response.put("code", "200");
			response.put("msg", "Registered Successfully");
		}catch(Exception e)
		{
			response.put("code", "401");
			response.put("msg", e.getMessage());
		}
		return response;
	}
	
	//SIGNIN OPERATION
	public Map<String, String> signin(Users U)
	{
		Map<String, String> response = new HashMap<String, String>(); 
		try
		{
			Users tmp = UR.findByEmailandPassword(U.getEmail(), U.getPassword());
			if(tmp == null)
				throw new Exception("Invalid Credentials!");
			
			String token = JWT.generateJWT(U.getEmail());
			response.put("code", "200");
			response.put("token", token);
		}catch(Exception e)
		{
			response.put("code", "401");
			response.put("msg", e.getMessage());
		}
		return response;
	}
}

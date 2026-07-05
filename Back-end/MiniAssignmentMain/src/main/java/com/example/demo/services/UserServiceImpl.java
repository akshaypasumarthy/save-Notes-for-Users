package com.example.demo.services;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.example.demo.dao.UsersRepo;
import com.example.demo.entities.Users;

import jakarta.annotation.PostConstruct;

@Component
@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UsersRepo usersRepo;

	List<Users> list = new ArrayList<>();

	//USERS LOGIN SERVICES
	@PostConstruct
	public void init() {
		if (usersRepo.count() == 0) {
			List<Users> list = createDummyData();
			usersRepo.saveAll(list);
		}
	}

	private Users createUser(long id, String email, String firstname, String password, String lastname) {
		return new Users(id, email, firstname, password, lastname);
	}

	private List<Users> createDummyData() {
		List<Users> dummyData = new ArrayList<>();
		dummyData.add(createUser(1, "pasumarthyakshay01@gmail.com", "Akshay", "Akshay2001@", "Pasumarthy"));
		dummyData.add(createUser(2, "NaveenBuddha@gmail.com", "Naveen", "Naveen2001@", "Buddha"));
		return dummyData;
	}

	@Override
	public List<Users> getAllUsers() {

		return (List<Users>) usersRepo.findAll();
	}

	@Override
	public Users getUser(long id) {
		return usersRepo.findById(id);
	}

	@Override
	public Users addUser(Users users) {
		System.out.println(list);
		list.add(users);
		return usersRepo.save(users);
	}

	@Override
	public Map<String, String> LoginUser(Users user) {
		Map<String, String> res = new HashMap<>();
		long id = user.getId();
		String email = user.getEmail();
		String password = user.getPassword();
		Users dataId = usersRepo.findById(id);

		res.put("message", "loginFailed");

		if (dataId != null && password.equals(dataId.getPassword()) && email.equals(dataId.getEmail())
				&& id == (dataId.getId())) {
			res.put("message", "loginSuccess");
			
			return res;
		}
		if (dataId == null) {
			return res;
		}

		return res;
	}	

}

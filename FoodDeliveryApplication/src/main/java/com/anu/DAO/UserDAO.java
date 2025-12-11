package com.anu.DAO;

import java.util.List;

import com.anu.model.User;

public interface UserDAO {

	User getUser(int userId);
	void addUser(User user);
	void updateUser(User user);
	void deleteUser(int userId);
    List<User> getAllUsers();
    User validateUser(String email, String password);

}

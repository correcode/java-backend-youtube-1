package service;

import model.User;

import java.util.ArrayList;
import java.util.List;

public class UserService {
    List<User> userList = new ArrayList<>();

    public void addUser(User user) {
        userList.add(user);
    }

    public List<User> listUser() {
        return userList;
    }

    public boolean updateUser(long id, User newUser) {
        for (User u : userList) {
            if (u.getId() == id) {
                u.setName(newUser.getName());
                u.setEmail(newUser.getEmail());
                u.setAge(newUser.getAge());
                return true;
            }
        }
        return false;
    }

    public boolean removerUser(long id) {
        return userList.removeIf(u -> u.getId() == id);
    }
}

package otus.example;


import otus.example.entity.User;
import otus.example.service.UserService;
import otus.example.service.UserServiceImpl;

import java.sql.SQLException;
import java.util.List;

public class Main {
    public static void main(String[] args) throws SQLException {
        UserService userService = new UserServiceImpl();
        List<User> users = userService.getAll();
        System.out.println("users = " + users);
        for (User user : users) {
            System.out.println("юзер по имени: "+user.getEmail()
                    +" являяется админом? \n"+
                    userService.isAdmin(user.getId()));
        }
    }
}
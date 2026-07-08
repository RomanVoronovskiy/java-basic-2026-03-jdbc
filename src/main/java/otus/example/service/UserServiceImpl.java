package otus.example.service;

import otus.example.entity.Role;
import otus.example.entity.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserServiceImpl implements UserService {
    private final Connection connection;
    private static final String DATABASE_URL = "jdbc:postgresql://localhost:5432/otus-db";
    public static final String DB_USER = "admin";
    public static final String DB_PASSWORD = "password";

    private static final String USERS_QUERY = "select * from users";
    private static final String USERS_ROLES_QUERY = """
            select r.id , r.name from roles r
            join users_to_roles ur ON r.id = ur.role_id
            where user_id=?
            """;
    private static final String IS_ADMIN_QUERY = """
            select count(1) from roles r
            join users_to_roles ur ON r.id = ur.role_id
            where user_id = ? and r.name like 'admin'
            """;

    public UserServiceImpl() throws SQLException {
        connection = DriverManager.getConnection(DATABASE_URL, DB_USER, DB_PASSWORD);
    }

    @Override
    public List<User> getAll() {
        List<User> allUsers = new ArrayList<>();
        try (Statement statement = connection.createStatement()) {
            try (ResultSet rs = statement.executeQuery(USERS_QUERY)) {
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String password = rs.getString(2);
                    String email = rs.getString(3);
                    User user = new User(id, password, email);
                    allUsers.add(user);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        try (PreparedStatement ps = connection.prepareStatement(USERS_ROLES_QUERY)) {
            for (User currentUser : allUsers) {
                ps.setInt(1, currentUser.getId());
                List<Role> currentRoles = new ArrayList<>();
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        int id = rs.getInt("id");
                        String name = rs.getString("name");
                        Role role = new Role(id, name);
                        currentRoles.add(role);
                    }
                }
                currentUser.setRoles(currentRoles);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return allUsers;
    }


    @Override
    public boolean isAdmin(int userId) {
        int flag = 0;
        try(PreparedStatement ps = connection.prepareStatement(IS_ADMIN_QUERY)){
            ps.setInt(1,userId);
            try(ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    flag = rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return flag == 1;
    }
}

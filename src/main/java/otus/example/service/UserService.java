package otus.example.service;

import otus.example.entity.User;

import java.util.List;

public interface UserService {
    /**
     *
     * @return все пользователи
     */
    List<User> getAll();

    /**
     *
     * @param userId ид юзера
     * @return есть роль админа?
     */
    boolean isAdmin(int userId);
}

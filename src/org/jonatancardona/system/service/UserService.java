package org.jonatancardona.system.service;

import java.sql.SQLException;
import org.jonatancardona.system.model.User;
import org.jonatancardona.system.repository.UserRepository;

public class UserService {

    private final UserRepository userRepository;

    public UserService() {
        this.userRepository = new UserRepository();
    }

    public boolean register(User user) throws SQLException {

        if (user == null) {
            return false;
        }

        if (isEmpty(user.getEmail())
                || isEmpty(user.getName())
                || isEmpty(user.getLastname())
                || isEmpty(user.getPassword())
                || isEmpty(user.getUsername())) {
            return false;
        }

        if (userRepository.findByUsername(user.getUsername()) != null) {
            return false;
        }

        if (userRepository.findByEmail(user.getEmail()) != null) {
            return false;
        }

        userRepository.create(user);

        return true;
    }

    public boolean login(String username, String password)
            throws SQLException {

        if (isEmpty(username) || isEmpty(password)) {
            return false;
        }

        User user = userRepository.findByUsername(username);

        if (user == null) {
            return false;
        }

        return user.getPassword().equals(password);
    }

    private boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }
}
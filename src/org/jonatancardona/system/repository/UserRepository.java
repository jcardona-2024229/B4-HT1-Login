package org.jonatancardona.system.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.jonatancardona.system.config.ConexionDB;
import org.jonatancardona.system.model.User;

public class UserRepository implements UserRepositoryInterface {

    private static final String INSERT_USER =
            "INSERT INTO users "
            + "(email, name, lastname, password, username) "
            + "VALUES (?, ?, ?, ?, ?)";

    private static final String FIND_BY_USERNAME =
            "SELECT id, email, name, lastname, password, username "
            + "FROM users WHERE username = ?";

    private static final String FIND_BY_EMAIL =
            "SELECT id, email, name, lastname, password, username "
            + "FROM users WHERE email = ?";

    @Override
    public void create(User user) throws SQLException {

        try (Connection connection = ConexionDB.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(INSERT_USER)) {

            statement.setString(1, user.getEmail());
            statement.setString(2, user.getName());
            statement.setString(3, user.getLastname());
            statement.setString(4, user.getPassword());
            statement.setString(5, user.getUsername());

            statement.executeUpdate();
        }
    }

    @Override
    public User findByUsername(String username) throws SQLException {

        try (Connection connection = ConexionDB.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(FIND_BY_USERNAME)) {

            statement.setString(1, username);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    return createUserFromResult(result);
                }
            }
        }

        return null;
    }

    @Override
    public User findByEmail(String email) throws SQLException {

        try (Connection connection = ConexionDB.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(FIND_BY_EMAIL)) {

            statement.setString(1, email);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    return createUserFromResult(result);
                }
            }
        }

        return null;
    }

    private User createUserFromResult(ResultSet result)
            throws SQLException {

        return new User(
                result.getInt("id"),
                result.getString("email"),
                result.getString("name"),
                result.getString("lastname"),
                result.getString("password"),
                result.getString("username")
        );
    }
}
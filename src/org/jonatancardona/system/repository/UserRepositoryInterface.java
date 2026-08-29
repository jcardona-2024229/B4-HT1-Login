package org.jonatancardona.system.repository;

import java.sql.SQLException;
import org.jonatancardona.system.model.User;

public interface UserRepositoryInterface {

    void create(User user) throws SQLException;

    User findByUsername(String username) throws SQLException;

    User findByEmail(String email) throws SQLException;
}
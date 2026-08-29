package org.jonatancardona.system.model;

public class User {

    private int id;
    private String email;
    private String name;
    private String lastname;
    private String password;
    private String username;

    public User() {
    }

    public User(String email, String name, String lastname,
                String password, String username) {
        this.email = email;
        this.name = name;
        this.lastname = lastname;
        this.password = password;
        this.username = username;
    }

    public User(int id, String email, String name, String lastname,
                String password, String username) {
        this.id = id;
        this.email = email;
        this.name = name;
        this.lastname = lastname;
        this.password = password;
        this.username = username;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    @Override
    public String toString() {
        return username + " - " + name + " " + lastname;
    }
}
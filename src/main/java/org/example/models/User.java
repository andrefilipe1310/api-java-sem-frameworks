package org.example.models;

public class User {

    private Long id;

    private String name;

    private String email;

    public User(String name, String email) {
        this.id = null;
        this.name = name;
        this.email = email;
    }

    public User() {
        this.id = null;
        this.name = null;
        this.email = null;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

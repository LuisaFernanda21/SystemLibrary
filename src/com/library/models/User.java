package com.library.models;

/**
 * Clase base que representa a un usuario del sistema.  Provee
 * información genérica que puede ser extendida por otras clases como
 * Customer o Librarian.  Esta abstracción facilita la herencia y la
 * reutilización de código.
 */
public class User {
    private final int id;
    private String name;
    private String email;

    public User(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public int getId() {
        return id;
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

    @Override
    public String toString() {
        return "User{" +
               "id=" + id +
               ", name='" + name + '\'' +
               ", email='" + email + '\'' +
               '}';
    }
}
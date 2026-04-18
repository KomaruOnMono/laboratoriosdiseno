package org.example.service;
import java.util.*;

import org.example.user.User;

public class UserService {

    private User cached = null;
    private List<User> users = new ArrayList<>();

    @Override
    public String toString() {
        return "\nUser Info:\n" +
                "ID: " + id + "\n" +
                "Name: " + name + "\n" +
                "Role: " + role + "\n" +
                "Preferences: " + preferencias + "\n";
    }

    public void addUser(User user) {
        users.add(user);
    }
    public User getUser(long userId) {
        if (cached != null && cached.getId() == userId) {
            System.out.println("¡Cache hit!");
            System.out.println(cached.toString());
            return cached;
        }

        System.out.println("Usuario no registrado en el caché. Cargando desde Base de Datos.");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("1...");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("2...");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("3...");

        for (User user : users) {
            if (user.getId() == userId) {
                cached = user;
                System.out.println(cached.toString());
                return user;
            }
        }
        System.out.println("Usuario no encontrado.");
        return null;
    }

    public void cacheUser(User user) {
        cached = user;
    }

}

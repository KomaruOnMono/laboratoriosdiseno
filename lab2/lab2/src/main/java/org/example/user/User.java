package org.example.user;
import java.util.List;

public class User {
    private long id;
    private String name;
    private String role;
    private List<String> preferencias;

    public User(long id, String name, String role,  List<String> preferencias) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.preferencias = preferencias;
    }

    public long getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getRole(){
        return role;
    }
    public List<String> getPreferencias(){
        return preferencias;
    }



}

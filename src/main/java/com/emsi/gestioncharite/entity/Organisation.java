package com.emsi.gestioncharite.entity;
public class Organisation {

    private Long id;
    private String name;
    private String email;

    public Organisation(Long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    // getters فقط (important pour Thymeleaf)
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
}
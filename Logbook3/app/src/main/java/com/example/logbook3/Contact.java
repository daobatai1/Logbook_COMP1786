package com.example.logbook3;


public class Contact {

    // Các thuộc tính (fields) của một Contact
    private int id;
    private String name;
    private String dob;
    private String email;
    private int avatarId;

    // --- Constructors  ---


    public Contact() {
    }

    // --- Getters and Setters ---


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAvatarId() {
        return avatarId;
    }

    public void setAvatarId(int avatarId) {
        this.avatarId = avatarId;
    }
}

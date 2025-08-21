package com.example.lab36712247018;

public abstract class User {
    private String name;
    private String password;
    private int age;

    public User() {
        this.name = "";
        this.password = "";
        this.age = 0;
    }

    public User(String name, String password, int age) {
        this.name = name;
        this.password = password;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public abstract void showRole();
}


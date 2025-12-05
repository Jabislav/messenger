package com.example.ru.itis503;

public class User {
    private String name;
    private String status;

    public User(String name, String status) {
        this.name = name;
        this.status = status;
}
    public String getName() {
        return name;
    }
    public String getStatus() {
        return status;
    }
    public String userInfo() {
        return "Имя: " + name + ", Статус: " + status;
    }
}

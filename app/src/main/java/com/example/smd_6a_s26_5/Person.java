package com.example.smd_6a_s26_5;

public class Person {
    private String name;
    private String phone;
    private String lastMsg;

    public Person() {
    }

    public Person(String name, String phone, String lastMsg) {
        this.name = name;
        this.phone = phone;
        this.lastMsg = lastMsg;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getLastMsg() {
        return lastMsg;
    }

    public void setLastMsg(String lastMsg) {
        this.lastMsg = lastMsg;
    }
}

package com.jecrc.model;

public class Student {

    private Integer id;
    private String name;
    private String email;
    private String mobile;
    private String course;
    private String address;

    // Constructor
    public Student(Integer id, String name, String email,
                   String mobile, String course, String address) {

        this.id = id;
        this.name = name;
        this.email = email;
        this.mobile = mobile;
        this.course = course;
        this.address = address;
    }

    // Getters and Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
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

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}

package com.example.kreedapreranascoutsports;

public class StudentModel {

    String name;
    String age;
    String sport;
    String category;

    private String id;

    public StudentModel() {

    }

    public StudentModel(String name,
                        String age,
                        String sport,
                        String category) {

        this.name = name;
        this.age = age;
        this.sport = sport;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public String getAge() {
        return age;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSport() {
        return sport;
    }

    public String getCategory() {
        return category;
    }
}
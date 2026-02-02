package com.Spark5.App;

public class Student {
    private int rollnum;
    private String name;
    private String sub;

    public Student(int rollnum, String name, String sub) {
        this.rollnum = rollnum;
        this.name = name;
        this.sub = sub;
    }

    public int getRollnum() {
        return rollnum;
    }

    public void setRollnum(int rollnum) {
        this.rollnum = rollnum;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSub() {
        return sub;
    }

    public void setSub(String sub) {
        this.sub = sub;
    }

}

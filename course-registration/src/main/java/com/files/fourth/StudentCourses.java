package com.files.fourth;
import java.util.List;

public class StudentCourses {

    private String rollNo;
    private String name;
    private List<String> courses;

    // setters
    public void setRollNo(String rollNo) {
        this.rollNo = rollNo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCourses(List<String> courses) {
        this.courses = courses;
    }

    // getters
    public String getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public List<String> getCourses() {
        return courses;
    }

    // print method (as per problem statement)
    public void print() {
        System.out.println(rollNo + " | " + name + " | courses = " + courses.size());
        for (String c : courses) {
            System.out.println(" - " + c);
        }
        System.out.println();
    }
}



package com.example.day2part2.controller;

import com.example.day2part2.model.StudentModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class home {
    @GetMapping("/")
    public List<StudentModel> getStudent(){
        List<StudentModel> students = new ArrayList<StudentModel>();
        students.add(new StudentModel(1, "Rajat", "rajat@gmail.com"));
        students.add(new StudentModel(2, "Amit", "amit@gmail.com"));
        students.add(new StudentModel(3, "Neha", "neha@gmail.com"));
        students.add(new StudentModel(4, "Priya", "priya@gmail.com"));
        students.add(new StudentModel(5, "Karan", "karan@gmail.com"));
        return students;
    }

    @GetMapping("/about")
    public String about(){
        return "This is the about page";
    }
}

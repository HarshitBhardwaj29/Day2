package com.example.day2part2.controller;

import com.example.day2part2.model.StudentModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@RestController
public class Home {
    @GetMapping("/")
    public StudentModel getStudent(){
        StudentModel student = new StudentModel(1,"Harshit","bhardwaj@gmail.com");
        return student;
    }
    @GetMapping("/print")
    public List<StudentModel> printStudent() {

        List<StudentModel> list = new ArrayList<>();

        list.add(new StudentModel(1,"Harshit","jjjh@gmail.com"));
        list.add(new StudentModel(2,"Har","jjja@gmail.com"));
        list.add(new StudentModel(3,"Harshi","jjjr@gmail.com"));
        list.add(new StudentModel(4,"Harsh","jjjs@gmail.com"));
        list.add(new StudentModel(5,"Hars","jjjh@gmail.com"));

        return list;
    }
}

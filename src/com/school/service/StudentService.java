package com.school.service;

import com.school.model.Student;
import java.util.ArrayList;

public class StudentService {
    ArrayList<Student> list = new ArrayList<>();

    public void addStudent(Student s){
        list.add(s);
    }

    public void showStudents(){
        for(Student s : list){
            s.display();
        }
    }
}

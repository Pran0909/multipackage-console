package com.school.main;

import com.school.model.Student;
import com.school.service.StudentService;

public class MainApp {
    public static void main(String[] args) {
        StudentService ss = new StudentService();
        ss.addStudent(new Student(1, "Ramesh", 20));
        ss.addStudent(new Student(2, "Radhika", 21));
        ss.showStudents();
    }
}

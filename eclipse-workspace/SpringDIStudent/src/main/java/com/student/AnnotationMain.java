package com.student;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class AnnotationMain {

    public static void main(String[] args) {

        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        Student student = context.getBean(Student.class);

        student.setStudentId(102);
        student.setName("Chandana");
        student.setCourse("Information Technology");
        student.setYear(4);

        student.displayStudent();
    }
}
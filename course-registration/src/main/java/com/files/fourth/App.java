package com.files.fourth;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.files.fourth.StudentCourses;

public class App {

    public static void main(String[] args) {

        ApplicationContext ctx = new ClassPathXmlApplicationContext("applicationcontext.xml");

        StudentCourses a = (StudentCourses) ctx.getBean("sc1");
        StudentCourses b = (StudentCourses) ctx.getBean("sc2");

        a.print();
        b.print();
    }
}



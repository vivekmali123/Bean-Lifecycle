package com.mbi.springboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class SpringBootApplicationMain {

    public static void main(String[] args) {
    	ClassPathXmlApplicationContext context =
                new ClassPathXmlApplicationContext("spring.xml");

        // Singleton Scope
        Student s1 = (Student) context.getBean("student1");
        Student s2 = (Student) context.getBean("student1");

        s1.display();

        System.out.println(s1 == s2); //true 

        System.out.println("----------------");

        // Prototype Scope
        Student p1 = (Student) context.getBean("student2");
        Student p2 = (Student) context.getBean("student2");

        p1.display();

        System.out.println(p1 == p2); //false

        context.close();

    }
}

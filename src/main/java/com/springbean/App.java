package com.springbean;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.springbean.config.AppConfig;
import com.springbean.pojo.Student;

public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context= new AnnotationConfigApplicationContext(AppConfig.class);
       Student student = (Student) context.getBean("student");
       
       System.out.println("Student Details: "+student.getRollNo()+" : "+student.getName());
   
    }
}

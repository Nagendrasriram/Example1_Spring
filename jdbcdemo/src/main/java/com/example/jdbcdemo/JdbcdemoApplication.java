package com.example.jdbcdemo;

import com.example.jdbcdemo.model.Student;
import com.example.jdbcdemo.repo.StudentRepo;
import com.example.jdbcdemo.service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class JdbcdemoApplication {

	public static void main(String[] args) {

		ApplicationContext context = SpringApplication.run(JdbcdemoApplication.class, args);
		Student s = context.getBean(Student.class);
		s.setRoll(101);
		s.setName("Nagendra");
		s.setMarks(100);

		StudentService service = context.getBean(StudentService.class);
		service.add(s);
		System.out.println("Hello");
	}

}

package com.jspiders.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Student {

	private int roll;
	private String name;
	private String email;
	private String contact;
	
	//No Args constructor with data annotation
	public static void main(String[] args) {
		Student s=new Student();
		s.setRoll(1);
		s.setName("Abi");
		s.setEmail("abi@gmail.com");
		s.setContact("8948480490");
		System.out.println(s.getName());
		
		Student s1=new Student(2,"Aryan","arya@gmail.com","9344064564");
		System.out.println(s1);
	}
}

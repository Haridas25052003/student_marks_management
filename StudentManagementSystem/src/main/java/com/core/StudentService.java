package com.core;

import java.util.*;

import com.dao.StudentDAO;
import com.demo.Student;

public class StudentService {
	
	StudentDAO dao=new StudentDAO();
	
	public void addStudent(Student s) {
		dao.insertStudent(s);
				//? " Student added " : " added ");
	}
	
	public void showAll() {
		List<Student> list=dao.fetchAllStudent();
		list.forEach(s ->
		System.out.println(s.getId()+" "+s.getName()+" "+s.getMarks()));
	}
	
	public void findById(int id) {
		Student s=dao.fetchStudentId(id);
		
		System.out.println(s!=null ? s.getName()+" "+s.getMarks() : "not found");
		
	}
	
	public void update(int id,int marks) {
		dao.updateMarks(id, marks) ;
	}

	public void delete(int id) {
		dao.deleteStudent(id) ;
	}
}

package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.demo.Student;
import com.model.DBConnection;

public class StudentDAO {
	
	//for inserting the student
	public void insertStudent(Student s) {
		
		int result=0;
		
		String sql="insert into student (id,name,marks) values (?,?,?)";
		
		try(Connection con=DBConnection.createConnection();
				PreparedStatement pst=con.prepareStatement(sql);){
			
			pst.setInt(1, s.getId());
			pst.setString(2, s.getName());
			pst.setInt(3, s.getMarks());
			
			result=pst.executeUpdate();
			
			System.out.println("user inserted successfully");
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		//return false;
	}
	
	//fetch all the student 
	
	public List<Student> fetchAllStudent() {
		
		int result=0;
		
		List<Student> list=new ArrayList<>();
		
		String sql="select * from student";
		
		try(Connection con=DBConnection.createConnection();
				PreparedStatement pst=con.prepareStatement(sql);
				ResultSet rs=pst.executeQuery();){
			
			 while (rs.next()) {
	                list.add(new Student(
	                    rs.getInt("id"),
	                    rs.getString("name"),
	                    rs.getInt("marks")
	                ));
	            }
			
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
	
	//fetching by id 
	
	public Student fetchStudentId(int id) {
		
		int result=0;
		
		String sql="select * from student where id=?";
		
		Student s=null;
		
		try(Connection con=DBConnection.createConnection();
				PreparedStatement pst=con.prepareStatement(sql);){
			
			pst.setInt(1, id);
			
			ResultSet rs=pst.executeQuery();
			
			while(rs.next()) {
				s=new Student(
						rs.getInt("id"),
	                    rs.getString("name"),
	                    rs.getInt("marks"));
			}
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
		return s;
	}
	
	//updating only marks 
	
	public void updateMarks(int id, int marks) {
		
		int result=0;
		
		String sql="update student set marks=? where id=? ";
		
		try(Connection con=DBConnection.createConnection();
				PreparedStatement pst=con.prepareStatement(sql);){
			
			pst.setInt(1,marks);
			pst.setInt(2,id);
			
			result=pst.executeUpdate();
			
			System.out.println("user updated sucessfully");
		}
		
		catch(SQLException e) {
			e.printStackTrace();
		}
		
		//return false;
	}
	
	//by the deleting the part
	
	public void deleteStudent(int id) {
		
		int result=0;
		
		String sql="delete from student where id=?";
		
		try(Connection con=DBConnection.createConnection();
				PreparedStatement pst=con.prepareStatement(sql);){
			
			pst.setInt(1,id);
			
			result=pst.executeUpdate();
			System.out.println("user deleted sucessfully");
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
		//return false;
	}

}

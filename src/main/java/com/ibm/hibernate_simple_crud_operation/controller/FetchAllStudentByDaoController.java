package com.ibm.hibernate_simple_crud_operation.controller;

import org.slf4j.LoggerFactory;

import java.util.List;

import org.slf4j.Logger;

import com.ibm.hibernate_simple_crud_operation.dao.StudentDao;
import com.ibm.hibernate_simple_crud_operation.entity.Student;

public class FetchAllStudentByDaoController {
	private static final Logger log = 			LoggerFactory.getLogger(FetchAllStudentByDaoController.class);
	 public static void main(String[] args) {
		try {
			List<Student> students = new StudentDao().getAllStudents();
			if(!students.isEmpty()) {
				for(Student student : students) {
					log.info("Student: {}", student);
				}
			} else {
				log.warn("No students found in the database");
			}
		} catch(Exception e) {
			 log.error("Unexpected error while fetching students", e);
		}
		
	}
}

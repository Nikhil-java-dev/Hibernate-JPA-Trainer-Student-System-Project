package com.ibm.hibernate_simple_crud_operation.controller;

import java.time.LocalDate;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.ibm.hibernate_simple_crud_operation.dao.StudentDao;
import com.ibm.hibernate_simple_crud_operation.entity.Student;

public class InsertStudentController {
	 private static final Logger log =
	            LoggerFactory.getLogger(InsertStudentController.class);
	public static void main(String[] args) {
		Student student = new Student();
		student.setId(4);
		student.setName("ns");
		student.setEmail("ns9@gmail.com");
		student.setPassword("ns464");
		student.setPhone(9279475264l);
		student.setDob(LocalDate.parse("1995-10-02"));
		try {
			new StudentDao().saveStudentDao(student);
		} catch(Exception e) {
			log.error("Failed To Insert Student", e);
		}
	}
}

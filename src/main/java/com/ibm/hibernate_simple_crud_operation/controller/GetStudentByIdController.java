package com.ibm.hibernate_simple_crud_operation.controller;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.ibm.hibernate_simple_crud_operation.dao.StudentDao;
import com.ibm.hibernate_simple_crud_operation.entity.Student;


public class GetStudentByIdController {
	private static final Logger log = LoggerFactory.getLogger(GetStudentByIdController.class);
	public static void main(String[] args) {
		try {
				Student student = new StudentDao().getStudentById(3);
				if(student != null) {
					log.info("Student fetched successfully: {}", student);
				} else {
					log.info("Student not found with id: {}", 3);
				}
			} catch (Exception e) {
				log.error("Unexpected error while fetching student by id: {}", 3, e);
			}
	}
}

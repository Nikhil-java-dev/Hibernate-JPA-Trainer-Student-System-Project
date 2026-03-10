package com.ibm.hibernate_simple_crud_operation.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.ibm.hibernate_simple_crud_operation.dao.StudentDao;
import com.ibm.hibernate_simple_crud_operation.entity.Student;

public class FetchStudentByEmailController {
	private static final Logger log = LoggerFactory.getLogger(FetchStudentByEmailController.class);
	public static void main(String[] args) {
		String email = "rs45@gmail.com";
		try {
			Student student = new StudentDao().fetchStudentByEmail(email);
			 if (student != null) {
	                log.info("Student fetched successfully: {}", student);
	            } else {
	                log.warn("Student not found with email: {}", email);
	            }

	        } catch (Exception e) {
	            log.error("Unexpected error while fetching student by email: {}", email, e);
	        }
	    }
	}


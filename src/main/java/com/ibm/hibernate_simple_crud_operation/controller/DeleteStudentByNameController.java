package com.ibm.hibernate_simple_crud_operation.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.ibm.hibernate_simple_crud_operation.dao.StudentDao;

public class DeleteStudentByNameController {
	private static final Logger log = LoggerFactory.getLogger(DeleteStudentByNameController.class);
	public static void main(String[] args) {
		String name = "rks";
		try {
			boolean deleted = new StudentDao().deleteStudentByName(name);
		
			 if (deleted) {
	                log.info("Student deleted successfully with name: {}", name);
	            } else {
	                log.warn("Student not found with name: {}", name);
	            }

	        } catch (Exception e) {
	            log.error("Unexpected error while deleting student with name: {}", name, e);
	        }
	    }
	}

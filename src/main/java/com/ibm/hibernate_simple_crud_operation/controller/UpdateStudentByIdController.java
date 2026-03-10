package com.ibm.hibernate_simple_crud_operation.controller;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

import com.ibm.hibernate_simple_crud_operation.dao.StudentDao;
import com.ibm.hibernate_simple_crud_operation.dao.StudentNotFoundException;

public class UpdateStudentByIdController {
	private static final Logger log = 	LoggerFactory.getLogger(UpdateStudentByIdController.class);
	public static void main(String[] args) {
		String name = "nkss";
		int id = 1;
		try {
			boolean isUpdated = new StudentDao().updateStudentById(id, name);
		if(isUpdated )
			log.info("Student updated successfully with id: {}", id);
		} catch (StudentNotFoundException e) {
            log.warn("Student not found with id: {}", id);
        } catch (Exception e) {
            log.error("Unexpected error while updating student with id: {}", id, e);
        }
    }
}
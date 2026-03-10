package com.ibm.hibernate_simple_crud_operation.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.ibm.hibernate_simple_crud_operation.dao.StudentDao;
import com.ibm.hibernate_simple_crud_operation.dao.StudentNotFoundException;

public class DeleteStudentByIdController {
	private static final Logger log = LoggerFactory.getLogger(DeleteStudentByIdController.class);
	public static void main(String[] args) {
		int id = 1;
		try {
			boolean isDeleted = new StudentDao().deleteStudentById(id);
			if(isDeleted)
				log.info("Student deleted successfully: {}", id);
		} catch (StudentNotFoundException e) {
            log.warn("Student not found with id: {}", id);
        } catch (Exception e) {
            log.error("Unexpected error while deleting student with id: {}", id, e);
        }
    }
}
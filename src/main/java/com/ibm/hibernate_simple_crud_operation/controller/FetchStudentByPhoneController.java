package com.ibm.hibernate_simple_crud_operation.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.ibm.hibernate_simple_crud_operation.dao.StudentDao;
import com.ibm.hibernate_simple_crud_operation.entity.Student;

public class FetchStudentByPhoneController {
	private static final Logger log = LoggerFactory.getLogger(FetchStudentByPhoneController.class);
	public static void main(String[] args) {
		long phone = 984736373L;
		try {
			Student student = new StudentDao().fetchStudentByPhone(phone);
			if (student != null) {
                log.info("Student fetched successfully: {}", student);
            } else {
                log.warn("Student not found with phone: {}", phone);
            }

        } catch (Exception e) {
            log.error("Unexpected error while fetching student by phone: {}", phone, e);
        }
    }
}


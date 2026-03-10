package com.ibm.hibernate_simple_crud_operation.dao;

@SuppressWarnings("serial")
public class StudentNotFoundException extends Exception {
	StudentNotFoundException(){
		
	}
	StudentNotFoundException(String msg){
		super(msg);
	}
}

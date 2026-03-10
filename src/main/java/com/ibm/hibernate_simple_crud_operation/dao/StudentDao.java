package com.ibm.hibernate_simple_crud_operation.dao;

import java.util.List;

import com.ibm.hibernate_simple_crud_operation.entity.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class StudentDao {
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("hibernate");
	
	/**
	 * Saves or updates an Student entity in the database.
	 * saveStudentDao(Student student)
	 * @return student
	 * @param student
	 * @return
	 */
	public Student saveStudentDao(Student student) {
		if (student == null) {
	        throw new IllegalArgumentException("Student must not be null");
	    }
		EntityManager em = emf.createEntityManager();
		EntityTransaction tx = null;
		try {
			tx = em.getTransaction();
			tx.begin();
			em.persist(student);
			tx.commit();
			return student;
		} catch(RuntimeException e) {
			if(tx != null && tx.isActive())
				tx.rollback();
			throw e;
		} finally {
			em.close();
		}
	}
	
	/**
	 * getStudentById
	 * return Student.class
	 * 
	 */
	public Student getStudentById(int id) {
		if (id <= 0) {
	        throw new IllegalArgumentException("Student id must be greater than zero");
	    }

		EntityManager em = emf.createEntityManager();
		try {
			return em.find(Student.class, id);
			// find() not throw exception, return null if not find student
		} finally {
			em.close();
		}
		
	}
	
	/**
	 * DeleteStudentById
	 * @param sId
	 * @return
	 */
	public boolean deleteStudentById(int sId) throws StudentNotFoundException {
		if (sId <= 0) {
	        throw new IllegalArgumentException("Student id must be greater than zero");
	    }

		EntityManager em = emf.createEntityManager();
		EntityTransaction tx = null;
		try {
		Student student = em.find(Student.class, sId);
			if(student == null) {
				throw new StudentNotFoundException("Student not found with id: " + sId);
			}
				tx = em.getTransaction();
				tx.begin();
				em.remove(student);
				tx.commit();
				return true;
			}catch(RuntimeException e) {
				if(tx != null && tx.isActive())
					tx.rollback();
				throw e;
			} finally {
				em.close();
			}
	}
	
	/**
	 * UpdateStudentDaoById
	 * @param sId
	 * @return
	 */
	public boolean updateStudentById(int sId, String sName) throws StudentNotFoundException {
		if (sId <= 0) {
	        throw new IllegalArgumentException("Student id must be greater than zero");
	    }

	    if (sName == null || sName.trim().isEmpty()) {
	        throw new IllegalArgumentException("Student name must not be empty");
	    }
		EntityManager em = emf.createEntityManager();
		EntityTransaction tx = null;
		try {
			 tx = em.getTransaction();
			 tx.begin();
			Student student = em.find(Student.class, sId);
			if(student == null) {
				throw new StudentNotFoundException("Student not found with id: " + sId);
			}
				student.setName(sName);
				em.merge(student);
				tx.commit();
			return true;
		} catch(Exception e) {
				if(tx != null && tx.isActive()) {
					tx.rollback();
				} 
				throw e;
		}finally {
					em.close();
			}
					
	}
	/**
	 * FetchAllStudentData
	 * @return List<Student>
	 */
	@SuppressWarnings("unchecked")
	public List<Student> getAllStudents() {
		EntityManager em = emf.createEntityManager();
		try {
			String displayAllStudent = "FROM Student";
			Query query = em.createQuery(displayAllStudent);
			return query.getResultList();
		} finally {
			em.close();
		}
	}
	
	/**
	 * FetchStudentByEmail
	 * @param email
	 * @return
	 * @throws IllegalAccessException 
	 */
	public Student fetchStudentByEmail(String email){
		if(email == null || email.trim().isEmpty())
			throw new IllegalArgumentException("Email must not be empty");
		EntityManager em = emf.createEntityManager();
		try {
			/**/
			String displayStudentByEmail = "SELECT s FROM Student s WHERE s.email = :sEmail";
			Query query = em.createQuery(displayStudentByEmail, Student.class);
			query.setParameter("sEmail", email);
			return (Student)query.getSingleResult();
		} catch(NoResultException e) {
				return null;
		} finally {
			em.close();
		}
	}
	
	/**
	 * FetchStudentByPhone
	 * @param phone
	 * @return
	 */
	public Student fetchStudentByPhone(long phone) {
		if (phone <= 0) {
	        throw new IllegalArgumentException("Phone number must be valid");
	    }
		EntityManager em = emf.createEntityManager();
		try {
			String displayStudentByPhone = "SELECT * FROM student WHERE phone = ?1";
			Query query = em.createNativeQuery(displayStudentByPhone, Student.class);
			query.setParameter(1, phone);
			return (Student)query.getSingleResult();
		} catch(NoResultException e) {
			return null;
		}finally {
			em.close();
		}
	}
	
	/**
	 * DeleteStudentByName
	 * @param name
	 * @return
	 */
	public boolean deleteStudentByName(String name) {
		if(name == null || name.trim().isEmpty())
			throw  new IllegalArgumentException("Name must not be empty");
		EntityManager em = emf.createEntityManager();
		EntityTransaction tx = null;
		try {
			String deleteQuery = "DELETE FROM Student s WHERE s.name = :sName";
			Query query = em.createQuery(deleteQuery);
			query.setParameter("sName", name);
			tx = em.getTransaction();
			tx.begin();
			int row = query.executeUpdate();
			tx.commit();
			return row > 0;
		} catch(RuntimeException e) {
			if(tx != null && tx.isActive())
				tx.rollback();
			throw e;
		} finally {
			em.close();
		}
	}
	
	/**
	 * UpdateStudentByName
	 * @param name
	 * @param email
	 * @param password
	 * @return
	 */
	public boolean updateStudentByName(String name, String email, String password){
		if (name == null || name.trim().isEmpty())
		    throw new IllegalArgumentException("Name must not be empty");

		if (email == null || email.trim().isEmpty())
		    throw new IllegalArgumentException("Email must not be empty");

		if (password == null || password.trim().isEmpty())
		    throw new IllegalArgumentException("Password must not be empty");
		EntityManager em = emf.createEntityManager();
		EntityTransaction tx = null;
		try {
			String updateStudent = "UPDATE Student s SET s.email = :newEmail, s.password = :sPass WHERE s.name = :sName";
			Query query = em.createQuery(updateStudent);
			query.setParameter("sName", name);
			query.setParameter("newEmail", email);
			query.setParameter("sPass", password);
			tx = em.getTransaction();
			tx.begin();
			
			int row = query.executeUpdate();
			
			tx.commit();
			return row > 0;
		} catch(Exception e) {
			 if(tx != null && tx.isActive())
				 tx.rollback();
			 throw e;
		} finally {
			em.close();
		}
	}
}

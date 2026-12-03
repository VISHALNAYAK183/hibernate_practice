package com.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.*;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        Configuration config = new Configuration();
        config.configure("hibernate.cfg.xml");
        config.addAnnotatedClass(Employee.class);
        config.addAnnotatedClass(Department.class);
        config.addAnnotatedClass(Laptop.class);
        config.addAnnotatedClass(Student.class);
        config.addAnnotatedClass(Course.class);

        // try(SessionFactory factory =config.buildSessionFactory();
        // Session session=factory.openSession()){
        // Transaction tx=session.beginTransaction();
        // try{
        // Employee emp=new Employee("Vishal",80000);
        // session.persist(emp);
        // tx.commit();
        // System.out.println("Employee saved successfully!");
        // System.out.println("Generated ID: " + emp.getId());
        // }catch(RuntimeException e){
        // if(tx.isActive()){
        // tx.rollback();
        // }
        // throw e;
        // }
        // }

        // try(SessionFactory factory =config.buildSessionFactory();
        // Session session=factory.openSession()){

        // Transaction tx = session.beginTransaction();
        // try{
        // Employee emp=session.find(Employee.class,1);
        // if(emp!=null){
        // System.out.println(emp.getName());
        // System.out.println(emp.getSalary());
        // emp.setSalary(10000);
        // System.out.println("New SAlary "+emp.getSalary());

        // }else{
        // System.out.println("Employee Details Not found");
        // }
        // tx.commit();
        // }catch(RuntimeException e){
        // if(tx.isActive()){
        // tx.rollback();
        // }
        // throw e;
        // }
        // }

        // try(SessionFactory factory=config.buildSessionFactory();
        // Session session=factory.openSession()){
        // Transaction tx=session.beginTransaction();
        // try{
        // Employee emp=session.find(Employee.class,1);
        // if(emp!=null){
        // session.remove(emp);
        // System.out.println("Employee marked for deletion");
        // }else{
        // System.out.println("Employee Not Found");

        // }
        // tx.commit();

        // }catch(RuntimeException e){
        // if(tx.isActive()){
        // tx.rollback();
        // }
        // throw e;
        // }
        // }

        // Transcient

        // try (SessionFactory factory = config.buildSessionFactory();
        // Session session = factory.openSession()) {
        // Employee emp = session.find(Employee.class, 2);
        // if (emp != null) {
        // System.out.println(emp.getName());
        // System.out.println(emp.getSalary());
        // System.out.println("Monthly Salary: " + emp.getSalary());
        // System.out.println("Annual Salary: " + emp.getAnnualSalary());

        // } else {
        // System.out.println("Employee Details Not found");
        // }
        // }

        // Embeded and Embedable

        // try (SessionFactory factory = config.buildSessionFactory();
        // Session session = factory.openSession()) {
        // Transaction tx = session.beginTransaction();
        // try {
        // Address address = new Address(
        // "Manipal",
        // "Udupi",
        // "Karnataka",
        // "576104");
        // Employee emp = new Employee("Vishal", 80000,address);
        // session.persist(emp);
        // tx.commit();
        // System.out.println("Employee saved successfully!");
        // System.out.println("Generated ID: " + emp.getId());
        // } catch (RuntimeException e) {
        // if (tx.isActive()) {
        // tx.rollback();
        // }
        // throw e;
        // }
        // }

        // try (SessionFactory factory = config.buildSessionFactory();
        // Session session = factory.openSession()) {
        // Employee emp = session.find(Employee.class, 6);
        // if (emp != null) {
        // System.out.println("Name: " + emp.getName());
        // System.out.println("Salary: " + emp.getSalary());

        // Address address = emp.getAddress();

        // System.out.println("Street: " + address.getStreet());
        // System.out.println("City: " + address.getCity());
        // System.out.println("State: " + address.getState());
        // System.out.println("Pincode: " + address.getPincode());
        // }
        // }

        // Attribute Override
        // try (SessionFactory factory = config.buildSessionFactory();
        // Session session = factory.openSession()) {
        // Transaction tx = session.beginTransaction();
        // try {
        // Address permanentAddress = new Address(
        // "Manchi",
        // "Udupi",
        // "Karnataka",
        // "576102");

        // Address currentAddress = new Address(
        // "BCIT",
        // "Bengaluru",
        // "Karnataka",
        // "560066");
        // Employee emp = new Employee("VishalNayak", 120000,permanentAddress,
        // currentAddress);
        // session.persist(emp);
        // tx.commit();
        // System.out.println("Employee saved successfully!");
        // System.out.println("Generated ID: " + emp.getId());
        // } catch (RuntimeException e) {
        // if (tx.isActive()) {
        // tx.rollback();
        // }
        // throw e;
        // }
        // }

        // RelationShip MApping

        // try (SessionFactory factory = config.buildSessionFactory();
        // Session session = factory.openSession()) {
        // Transaction tx = session.beginTransaction();
        // try {
        // Department dept = session.find(Department.class, 1);
        // if (dept != null) {
        // Employee emp = new Employee("Shashank", 74000);

        // dept.addEmployee(emp);

        // session.persist(emp);
        // tx.commit();
        // System.out.println("Employee saved successfully!");
        // System.out.println("Employee ID: " + emp.getId());
        // System.out.println("Department: " + dept.getDepartmentName());
        // } else {
        // System.out.println("Department not found!");
        // tx.rollback();
        // }
        // } catch (RuntimeException e) {
        // if (tx.isActive()) {
        // tx.rollback();
        // } else {
        // throw e;
        // }
        // }
        // }

        // try (SessionFactory factory = config.buildSessionFactory();
        // Session session = factory.openSession()) {

        // Employee emp = session.find(Employee.class, 8);

        // if (emp != null) {
        // System.out.println("Employee: " + emp.getName());
        // System.out.println("Salary: " + emp.getSalary());

        // Department dept = emp.getDepartment();

        // System.out.println("Department: " + dept.getDepartmentName());
        // }
        // }

        // try (SessionFactory factory = config.buildSessionFactory();
        // Session session = factory.openSession()) {

        // Department dept = session.find(Department.class, 1);

        // if (dept != null) {
        // System.out.println("Department: " + dept.getDepartmentName());

        // for (Employee emp : dept.getEmployees()) {
        // System.out.println(
        // emp.getId() + " | " +
        // emp.getName() + " | " +
        // emp.getSalary());
        // }
        // } else {
        // System.out.println("Department not found");
        // }
        // }

        // OneTo One MApping

        // try(SessionFactory factory=config.buildSessionFactory();
        // Session session=factory.openSession()){
        // Transaction tx = session.beginTransaction();

        // try{
        // Employee emp=new Employee("Vishal",95000);
        // Laptop laptop=new Laptop("Dell");

        // laptop.setEmployee(emp);
        // emp.setLaptop(laptop);
        // session.persist(laptop);
        // session.persist(emp);
        // tx.commit();
        // System.out.println("Employee saved: " + emp.getId());
        // System.out.println("Laptop saved: " + laptop.getId());
        // }catch(RuntimeException e){
        // if(tx.isActive()){
        // tx.rollback();
        // }
        // throw e;
        // }
        // }

        // try(SessionFactory factory=config.buildSessionFactory();
        // Session session=factory.openSession()){
        // try{
        // Employee emp=session.find(Employee.class,9);
        // if(emp!=null){
        // System.out.println("Employee: " + emp.getName());
        // Laptop laptop=emp.getLaptop();
        // if(laptop!=null){
        // System.out.println("Laptop: " + laptop.getLaptopName());
        // }
        // }
        // }catch(RuntimeException e){
        // throw e;
        // }
        // }

        // Lazy fetching
        // try (SessionFactory factory = config.buildSessionFactory();
        // Session session = factory.openSession()) {

        // For Laptop
        // Employee emp=session.find(Employee.class,9);
        // System.out.println("Employee"+emp.getName());
        // System.out.println("Accessing laptop now...");
        // Laptop laptop=emp.getLaptop();
        // System.out.println("Employee"+laptop.getLaptopName());

        // For Deprtament
        // Employee emp = session.find(Employee.class, 9);

        // System.out.println("Employee: " + emp.getName());

        // System.out.println("Accessing department now...");

        // Department dept = emp.getDepartment();

        // System.out.println("Department: " + dept.getDepartmentName());

        // }

        // Many to MAny

        // try (SessionFactory factory = config.buildSessionFactory();
        // Session session = factory.openSession()) {
        // Transaction tx = session.beginTransaction();
        // try {
        // Student student = new Student("Vinayak");

        // Course java = new Course("java");
        // Course python = new Course("python");
        // Course AI = new Course("AI");

        // student.addCourse(java);
        // student.addCourse(python);
        // student.addCourse(AI);

        // session.persist(java);
        // session.persist(python);
        // session.persist(AI);
        // session.persist(student);

        // tx.commit();
        // System.out.println("Student ID: " + student.getId());
        // System.out.println("Student: " + student.getStudentName());
        // } catch (RuntimeException e) {
        // if (tx.isActive()) {
        // tx.rollback();
        // }
        // throw e;
        // }
        // }

        // Many To Many fetch

        // try (SessionFactory factory = config.buildSessionFactory();
        // Session session = factory.openSession()) {
        // // Student student=session.find(Student.class,1);
        // // if(student!=null){
        // // System.out.println("Student: " + student.getStudentName());
        // // for(Course course:student.getCourses()){
        // // System.out.println(course.getId() + course.getCourseName());
        // // }
        // // }
        // // }

        // Course course = session.find(Course.class, 1);

        // if (course != null) {
        // System.out.println("Course: " + course.getCourseName());

        // for (Student student : course.getStudents()) {
        // System.out.println(student.getId() + " " + student.getStudentName());
        // }
        // }
        // }

        // L1 cache
        // try (SessionFactory factory = config.buildSessionFactory();
        // Session session = factory.openSession()) {
        // Employee emp1 = session.find(Employee.class, 6);

        // System.out.println("First fetch: " + emp1.getName());

        // Employee emp2 = session.find(Employee.class, 6);

        // System.out.println("Second fetch: " + emp2.getName());

        // System.out.println("Same object? " + (emp1 == emp2));

        // }

        // Test 2 for L1

        // Session 1
        // SessionFactory factory = config.buildSessionFactory();
        // try (Session session1 = factory.openSession()) {
        // Employee emp1 = session1.find(Employee.class, 6);
        // System.out.println("Session 1: " + emp1.getName());
        // }

        // // Session 2
        // try (Session session2 = factory.openSession()) {
        // Employee emp2 = session2.find(Employee.class, 6);
        // System.out.println("Session 2: " + emp2.getName());
        // }

        // L2 cache made Employee cachable and added dependency

        // SessionFactory factory = config.buildSessionFactory();
        // // Session 1
        // try (Session session1 = factory.openSession()) {
        // Employee emp1 = session1.find(Employee.class, 6);
        // System.out.println("Session 1: " + emp1.getName());
        // }

        // // Session 2
        // try (Session session2 = factory.openSession()) {
        // Employee emp2 = session2.find(Employee.class, 6);
        // System.out.println("Session 2: " + emp2.getName());
        // }

        // Update and fetch cache
        // SessionFactory factory = config.buildSessionFactory();
        // try (Session session1 = factory.openSession()) {
        // Transaction tx = session1.beginTransaction();
        // Employee emp = session1.find(Employee.class, 6);

        // emp.setSalary(12898);
        // tx.commit();

        // System.out.println("Updated salary: " + emp.getSalary());
        // }

        // try (Session session2 = factory.openSession()) {
        // Employee emp = session2.find(Employee.class, 6);

        // System.out.println("Salary from Session 2: " + emp.getSalary());
        // }

        // HQL Start

        // SessionFactory factory =config.buildSessionFactory();
        // try(Session session = factory.openSession()){
        // List<Employee>employees=session
        // .createQuery("FROM Employee", Employee.class)
        // .getResultList();

        // for(Employee emp:employees){
        // System.out.println(emp.getId() + "|" + emp.getName()+"|"+ emp.getSalary());
        // }
        // }

        // HQL with WHERE Condition

        // SessionFactory factory =config.buildSessionFactory();
        // try(Session session = factory.openSession()){
        // List<Employee>employees=session
        // .createQuery("FROM Employee WHERE salary > 75000", Employee.class)
        // .getResultList();

        // for(Employee emp:employees){
        // System.out.println(emp.getId() + "|" + emp.getName()+"|"+ emp.getSalary());
        // }
        // }

        // HQL with parameter

        // SessionFactory factory =config.buildSessionFactory();
        // try(Session session = factory.openSession()){
        // List<Employee>employees=session
        // .createQuery("FROM Employee WHERE name = :name ORDER BY salary DESC" ,
        // Employee.class)
        // .setParameter("name", "Vishal")
        // .getResultList();

        // for(Employee emp:employees){
        // System.out.println(emp.getId() + "|" + emp.getName()+"|"+ emp.getSalary());
        // }
        // }

        // SessionFactory factory =config.buildSessionFactory();
        // try(Session session = factory.openSession()){
        // List<Employee>employees=session
        // .createQuery("FROM Employee WHERE salary > :salary ORDER BY salary ASC" ,
        // Employee.class)
        // .setParameter("salary", 70000)
        // .getResultList();

        // for(Employee emp:employees){
        // System.out.println(emp.getId() + "|" + emp.getName()+"|"+ emp.getSalary());
        // }
        // }

        // HQL Aggreagater functions
        // SessionFactory factory = config.buildSessionFactory();
        // try (Session session = factory.openSession()) {
        // Long count = session
        // .createQuery("SELECT COUNT(e) FROM Employee e", Long.class)
        // .getSingleResult();

        // System.out.println("Count" + count);
        // }

        // SessionFactory factory = config.buildSessionFactory();
        // try (Session session = factory.openSession()) {
        // double avgSalary = session
        // .createQuery("SELECT AVG(salary) FROM Employee ", Double.class)
        // .getSingleResult();

        // System.out.println("Count" + avgSalary);
        // }

        // SessionFactory factory = config.buildSessionFactory();
        // try (Session session = factory.openSession()) {
        // double minSal = session
        // .createQuery("SELECT MIN(salary) FROM Employee ", Double.class)
        // .getSingleResult();

        // System.out.println("Min Sal" + minSal);
        // }

        // SessionFactory factory = config.buildSessionFactory();

        // try (Session session = factory.openSession()) {

        // List<Object[]> results = session
        // .createQuery(
        // "SELECT e.department, SUM(e.salary) " +
        // "FROM Employee e " +
        // "GROUP BY e.department",
        // Object[].class)
        // .getResultList();

        // for (Object[] row : results) {
        // Department department = (Department) row[0];
        // Double totalSalary = (Double) row[1];

        // System.out.println(
        // department.getDepartmentName() + " | " + totalSalary);
        // }
        // }

        // SessionFactory factory = config.buildSessionFactory();
        // try (Session session = factory.openSession()) {
        // List<Object[]> results = session
        // .createQuery(
        // "SELECT e.department, SUM(e.salary) " +
        // "FROM Employee e " +
        // "GROUP BY e.department HAVING SUM(e.salary)>75000",
        // Object[].class)
        // .getResultList();

        // for (Object[] row : results) {
        // Department department = (Department) row[0];
        // Double totalSalary = (Double) row[1];

        // System.out.println(
        // department.getDepartmentName() + " | " + totalSalary);
        // }
        // }

        // HQL Projection

        SessionFactory factory = config.buildSessionFactory();
        try (Session session = factory.openSession()) {
            List<String> names = session.createQuery("SELECT e.name FROM Employee e WHERE salary>70000", String.class)
                    .getResultList();

            for (String name : names) {
                System.out.println(name);
            }
        }
    }
}
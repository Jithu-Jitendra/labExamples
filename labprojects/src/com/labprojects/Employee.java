package com.labprojects;

public class Employee {

	static int id = 10;
	int emp_id =1;
	String emp_name;
	int salary;
	String dept;
	public static void main(String[] args) {
		
		int id = 30; // we can declare same variable name to both static and local variable or
					//	both instance and local variable. If we call a variable without a class name or 
					// without object reference then LOCAL VARIABLE will be called.
		
					// eg : System.out.println(id);                   o/p: 30
					//		System.out.println(Employee.id);		  o/p: 10
					//		System.out.println(emp1.id);				  o/p: 10
 		       
		Employee emp1 = new Employee();
//		emp1.emp_id = 1;
		emp1.emp_id++;
		emp1.emp_name = "Manish";
		emp1.salary = 100000;
		emp1.dept = "HR";
		System.out.println("emp1_id :"+ emp1.emp_id);
	       
		Employee emp2 = new Employee();
		System.out.println("emp2_id :"+ emp2.emp_id);
		Employee emp3 = new Employee();
		System.out.println("emp2_id :"+ emp3.emp_id);
//		System.out.println("emp_name :"+ emp1.emp_name);
//		System.out.println("emp_salary :"+ emp1.salary);
//		System.out.println("emp_Department :"+ emp1.dept);
//		System.out.println(emp1.id);
//		emp1.id = 20;
//		System.out.println(emp1.id);
//		System.out.println(id);
//		System.out.println(Employee.id);
	}

}

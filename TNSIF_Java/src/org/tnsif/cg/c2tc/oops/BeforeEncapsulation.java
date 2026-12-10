package org.tnsif.cg.c2tc.oops;
class Employee{
	String name;
	int id;
	double salary;
	void displayDetails()
	{
		System.out.println("Employee name:" +name);
		System.out.println("ID:" +id);
		System.out.println("Salary:" +salary);
	}
}
public class BeforeEncapsulation {

	public static void main(String[] args) {
		Employee emp1=new Employee();
		emp1.name="Dahood";
		emp1.id=101;
		emp1.salary=60000;
emp1.displayDetails();
	}

}

package CollectionsFrameworks;

import java.util.ArrayList;
import java.util.Collections;

class Employee
{
	private int id;
	private String name;
	private String department;
	private int salary;
	public Employee(int id, String name, String department, int salary) {
		super();
		this.id = id;
		this.name = name;
		this.department = department;
		this.salary = salary;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	@Override
	public String toString() {
		
		return id +" " + name +" "+ department +" "+ salary;
	}
	
}

public class SortingDemo {

	public static void main(String[] args) {
		Employee e1=new Employee(1, "muskan", "it", 100000);
		Employee e2=new Employee(2, "nafu", "it", 430900);
		Employee e3=new Employee(2, "gousu", "it", 400000);
		ArrayList al=new ArrayList();
		al.add(e1);
		al.add(e2);
		al.add(e3);
		Collections.sort(al);

	}

}

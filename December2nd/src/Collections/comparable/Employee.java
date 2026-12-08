package Collections.comparable;

import java.util.Objects;

public class Employee implements Comparable<Employee> {
	
	int id ;
	String name;
	double salary;
	
	public Employee(int id, String name, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	
	@Override
	public int compareTo(Employee e) {
		return Double.compare(this.salary, e.salary);
	}

	

	@Override
	public String toString() {
		return "Employee id=" + id + ", name=" + name + ", salary=" + salary ;
	}
	
	
}

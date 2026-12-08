package Collections.Comparator;

import java.util.ArrayList;
import java.util.Comparator;


public class EmployeeSort {

	public static void main(String[] args) {
		
ArrayList<Employee> e = new ArrayList<>();
		
		e.add(new Employee(101,"shashank",40000));
		e.add(new Employee(102,"ramesh",50000));
		e.add(new Employee(103,"suresh",25000));
		e.add(new Employee(104,"venky",55000));
		
		Comparator<Employee> emp = new Comparator<>() {
			@Override
			public int compare(Employee e1, Employee e2) {
				return e1.name.compareTo(e2.name);
			}
		};
		
		e.sort(emp);

		for(Employee employee : e) {
		    System.out.println(employee);
		}
	}

}

package Collections.comparable;
import java.util.*;
public class EmployeeSort {

	public static void main(String[] args) {
		
		ArrayList<Employee> e = new ArrayList<>();
		
		e.add(new Employee(101,"shashank",40000));
		e.add(new Employee(102,"ramesh",50000));
		e.add(new Employee(103,"suresh",25000));
		e.add(new Employee(104,"venky",55000));
		
		Collections.sort(e);
		
		System.out.println("Employees sorted by salary");
		
		for(Employee x: e) {
			System.out.println(x);
		}
	}

}

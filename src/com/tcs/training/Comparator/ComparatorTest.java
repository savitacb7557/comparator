package com.tcs.training.Comparator;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

class Employee{
	int empNo;
	double empSalary;
	int empAge;
	public Employee(int empNo, double empSalary,int empAge) {
		super();
		this.empNo = empNo;
		this.empSalary = empSalary;
		this.empAge=empAge;
	}

	public int getEmpNo() {
		return empNo;
	}
	public void setEmpNo(int empNo) {
		this.empNo = empNo;
	}
	public double getEmpSalary() {
		return empSalary;
	}
	public void setEmpSalary(double empSalary) {
		this.empSalary = empSalary;
	}
	public int getEmpAge() {
		return empAge;
	}
	public void setEmpAge(int empAge) {
		this.empAge = empAge;
	}

	@Override
	public String toString() {
		return "Employee [empNo=" + empNo + ", empSalary=" + empSalary + ", empAge=" + empAge + "]";
	}

	
}
public class ComparatorTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Employee> empList = Arrays.asList(new Employee (109,50000,50),
				new Employee (100,2000,35),
				new Employee (102,8000,50),
				new Employee (103,25000,18));
		
		//sorting elements based on one field(Here it is sorting based on empSalary by using getEmpSalary
      /* empList.stream().sorted(Comparator.comparingDouble(Employee::getEmpSalary))
       .forEach(System.out::println);

      //here it is sorting based on empAge by using getEmpAge
       empList.stream().sorted(Comparator.comparingInt(Employee::getEmpAge))
       .forEach(System.out::println);*/
       
		//we can sort elements by using multiple fields at a time, as like below
		empList.stream().sorted(Comparator.comparingInt(Employee::getEmpAge)
				.thenComparingDouble(Employee::getEmpSalary))
		.forEach(System.out::println);
		
		System.out.println("------------------------");
		List<Employee> empSortedList = empList.stream().sorted(Comparator.comparingInt(Employee::getEmpAge)
				.thenComparingDouble(Employee::getEmpSalary)).collect(Collectors.toList());
		
		
		empSortedList.stream()
		.sorted(Comparator.comparingInt(Employee::getEmpAge).reversed())
	       .forEach(System.out::println);
		
		System.out.println("------------------------");
       
		Optional<Employee> opt =  empSortedList.stream()
		.sorted(Comparator.comparingInt(Employee::getEmpAge).reversed()).findFirst();
		
		System.out.println(opt.get().getEmpAge());
		System.out.println("------------------------");
		
		Optional<Employee> opt1 =empSortedList.stream()
		.sorted(Comparator.comparingInt(Employee::getEmpAge)).findFirst();
		
		System.out.println(opt1.get().getEmpAge());
		
		System.out.println("------------------------");
		
		List<String> flowers = Arrays.asList("Jasmin","Rose","Marigold","Hibiscus","Lilly");
		flowers.stream().sorted().forEach(System.out::println);
		
		System.out.println("------------------------");
		List<Integer> numbers = Arrays.asList(12,35,10,15,89,45,98);
		numbers.stream().sorted().forEach(System.out::println);
	 
       List<Integer> list2 = Arrays.asList(1,2,3,4,6,5,6,4,3,2,1,0);
       list2.stream().distinct().forEach(System.out::println);
       
	}

}

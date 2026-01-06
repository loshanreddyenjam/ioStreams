package dynamicInputApporaches.scanner;

import java.util.Scanner;

public class Test2 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.print("employee id :");
		int id=sc.nextInt();
		
		System.out.print("employee name :");
		String name=sc.next();
		
		System.out.print("employee salary  :");
		float sal=sc.nextFloat();
		
		System.out.print("employee address :");
		String address=sc.next();
		
	
		
		System.out.println("employee information");
		System.out.println("--------------------------");
		System.out.println("employee id  :"+id);
		System.out.println("employee name :"+name);
		System.out.println("employee address :"+address);
		System.out.println("employee salary :"+sal);
		

	}

}

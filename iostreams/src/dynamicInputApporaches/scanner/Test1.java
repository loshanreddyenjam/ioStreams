package dynamicInputApporaches.scanner;

import java.util.Scanner;

public class Test1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.print("enter data:");
		String data1=sc.nextLine();
		System.out.print("enter same data: ");
		String data2=sc.next();
		
		System.out.println(data1);
		System.out.println(data2);

	}

}

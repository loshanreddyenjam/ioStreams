package serializationAndDeserialization;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Employee implements Serializable {
	String empid;
	String empname;
	String empaddress;
	long esal;

	public Employee(String empid, String empname, String empaddress, long esal) {

		this.empid = empid;
		this.empname = empname;
		this.empaddress = empaddress;
		this.esal = esal;
	}

	public void getEmployeeDetails() {

		System.out.println("employee details");
		System.out.println("----------------------");
		System.out.println("employee id  :" + empid);
		System.out.println("employee name :" + empname);
		System.out.println("employee address :" + empaddress);
		System.out.println("employee salary :" + esal);
	}

}

public class Test1 {

	public static void main(String[] args) throws Exception {

		// serialization
		System.out.println("serialization :");
		System.out.println("==============");
		Employee emp = new Employee("111", "prabhas", "hyderabad", 600000);

		FileOutputStream fos = new FileOutputStream("emp.txt");
		ObjectOutputStream oos = new ObjectOutputStream(fos);
		oos.writeObject(emp);
		emp.getEmployeeDetails();
		System.out.println();
		
		
		// deserialization
System.out.println("deserialization :");
System.out.println("==============");
		FileInputStream fis = new FileInputStream("emp.txt");
		ObjectInputStream ois = new ObjectInputStream(fis);
		Employee emp1 =  (Employee) ois.readObject();
		emp1.getEmployeeDetails();

	}

}

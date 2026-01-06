package dynamicInputApporaches.bufferedreader;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Test1 {

	public static void main(String[] args) throws Exception {
	BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
	
	System.out.print("enter data :");
	String first=br.readLine();
System.out.print("'enter same data :");
int second=br.read();

System.out.println("readline()  :"  +first);
System.out.println("read() :"+second+"("+(char)second+")");



	}

}

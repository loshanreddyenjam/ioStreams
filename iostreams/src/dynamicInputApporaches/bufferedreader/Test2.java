package dynamicInputApporaches.bufferedreader;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Test2 {

	public static void main(String[] args) throws Exception {
		BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
		
		System.out.print("first value  :");
		String first=br.readLine();
		
		System.out.print("second value  :");
		String second=br.readLine();
		
		System.out.println("adding  :"+(first+second));
		
	//using wraper class	
		int fval=Integer.parseInt(first);
		int sval=Integer.parseInt(second);
		System.out.println("Add = "+(fval+sval));
		System.out.println("sub  ="+(fval-sval));
		System.out.println("mul  ="+(fval*sval));
		System.out.println("division= "+(fval/sval));
		System.out.println("mod_div  ="  +(fval%sval));
	}

}

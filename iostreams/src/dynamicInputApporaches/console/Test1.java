//package dynamicInputApporaches.console;

import java.io.Console;


//eclipse ide is not supported for console (use cmd)
public class Test1 {

	public static void main(String[] args)throws Exception {
	Console c=System.console( );

	String uname=c.readLine("enter username   :   ");
	char[]pwd=c.readPassword("enter password   :  ");
	
	String upwd=new String(pwd);
	//System.out.println(uname);
//	System.out.println(upwd);
	if(uname.equals("prabhas")&&upwd.equals("prabhas")) {
		System.out.println("user login successfully");
	}else {
		System.out.println("user login failure");
	}
	}

}

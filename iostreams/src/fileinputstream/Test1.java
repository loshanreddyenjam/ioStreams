package fileinputstream;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class Test1 {

	public static void main(String[] args) throws Exception {
		FileInputStream fis=new FileInputStream("D:\\iostreams\\examples\\spirit.txt");
		int size=fis.available();
		byte [] bytes=new byte[size];
		fis.read(bytes);
		String str=new String(bytes);
		System.out.println(str);
		fis.close();

	}

}

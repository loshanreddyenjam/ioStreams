package fileoutputstream;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;

public class Test1 {

	public static void main(String[] args) throws Exception {
		FileOutputStream fos=new FileOutputStream("D:\\iostreams\\examples\\spirit.txt",false);
		String data=" HERO=prabhas  \nDIRECTOR=sandeepreddy vanga\nMOVIE NAME=spirit";
		byte []bytes=data.getBytes();
		fos.write(bytes);
		System.out.println("data stored sucessfully");
		fos.close();
	}

}

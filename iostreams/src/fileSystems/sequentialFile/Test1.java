package fileSystems.sequentialFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Test1 {

	public static void main(String[] args) throws Exception {

		File file = new File("D:\\iostreams\\examples\\bahubali.txt");
		System.out.println("file is created in heap memory    :" + file.isFile());
		file.createNewFile();
		System.out.println("file is created in file system    :" + file.isFile());

		System.out.println("file name  :" + file.getName());
		System.out.println("file parent name  :" + file.getParent());
		System.out.println("file path   :" + file.getAbsolutePath());
		
		FileOutputStream fos=new FileOutputStream(file);
		String data="HERO=PRABHAS\n DIRECTOR=RAJAMOULI";
		byte[]bytes=data.getBytes();
		fos.write(bytes);
		
		
		FileInputStream  fis=new FileInputStream(file);
		int size=fis.available();
		byte[]bytes1=new byte[size];
		fis.read(bytes1);
		String data1=new String(bytes1);
		System.out.println(data1);

	}

}

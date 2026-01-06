package fileSystems.sequentialFile;

import java.io.File;

public class Test2 {

	public static void main(String[] args) {
		File file = new File("D:\\iostreams\\prabhas");
		System.out.println("directory is created or not  :" + file.isDirectory());
		file.mkdir();
		System.out.println("directory is created or not  :" + file.isDirectory());
		
		System.out.println("directory name  :"+file.getName());
		System.out.println("file parent name  :" + file.getParent());
		System.out.println("file path   :" + file.getAbsolutePath());

	}

}

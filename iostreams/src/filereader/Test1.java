package filereader;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class Test1 {

	public static void main(String[] args) throws Exception {
FileReader fr=new FileReader("D:\\iostreams\\examples\\rajasaab.txt");
		
		int val=fr.read();
		String str=" ";
		while(val!=-1) {
			str=str+(char)val;
			val=fr.read();
		}
		System.out.println(str);
	}

}

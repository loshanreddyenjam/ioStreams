package filewriter;

import java.io.FileWriter;
import java.io.IOException;

public class Test1 {

	public static void main(String[] args) throws Exception {
		FileWriter fw=new FileWriter("D:\\iostreams\\examples\\rajasaab.txt",false);
		String data="Directed by	Maruthi,"
			+	"\nWritten by	Maruthi,"
				+"\nProduced by	T. G. Vishwa Prasad"
				
			+	"\nStarring::"
				+ "\nPrabhas"
			+	"\nSanjay Dutt"
			+"	\nBoman Irani"
				+"\nMalavika Mohanan"
				+"\nNidhhi Agerwal"
				+"\nRiddhi Kumar"
				+"\nZarina Wahab"
				
				+"\nMusic by	Thaman S"
				
			+"	\nLanguage ::	Telugu"
				+"\nBudget  ::	₹400–450 crore";
		char []chars=data.toCharArray();
		fw.write(chars);
		System.out.println("successfully added!!!");
		fw.close();
	}

}

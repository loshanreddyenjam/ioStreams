package fileSystems.randomAccessFile;

import java.io.FileNotFoundException;
import java.io.RandomAccessFile;

public class Test1 {

	public static void main(String[] args) throws Exception {
	RandomAccessFile raf=new RandomAccessFile("D:\\iostreams\\randomfile\\prabhas.txt","rw");
	
	raf.writeInt(999);
	raf.writeUTF("prabhas");
	raf.writeFloat(500000f);
	raf.writeUTF("Bheemavaram");
	raf.writeUTF("Hero");
	raf.seek(0);
	
	System.out.println("Actor id  :"+raf.readInt());
	System.out.println("Actor name :"+raf.readUTF());
	System.out.println("Actor salary  :"+raf.readFloat());
	System.out.println("Actor Address  :"+raf.readUTF());
	System.out.println("Actor Role  :"+raf.readUTF());
	
	}

}

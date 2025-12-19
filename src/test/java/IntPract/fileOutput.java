package IntPract;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class fileOutput {

	public static void main(String[] args) throws IOException {

		String s = "Shakthi";
		
		byte [] data = s.getBytes();
		
		FileOutputStream f = new FileOutputStream("TestingtheFilScenario.txt");
		
		
		f.write(data);

		System.out.println(f);
		
	}

}

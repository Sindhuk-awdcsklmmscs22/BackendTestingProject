package serialization;

import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class Run2_deserializationTest {

	public static void main(String[] args) throws Throwable {
		FileInputStream fis = new FileInputStream("./testData/serializationJavaToBinary.txt");
		ObjectInputStream ois = new ObjectInputStream(fis);
		NFSGame user1obj =  (NFSGame) ois.readObject(); 
		
		System.out.println(user1obj.name);
		System.out.println(user1obj.level);
		System.out.println(user1obj.life);
		System.out.println(user1obj.score);
	}
}

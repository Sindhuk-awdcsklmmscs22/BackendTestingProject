package serialization;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class NFSGame implements Serializable{
	String name;
	int level;
	long score;
	int life;
	public NFSGame(String name, int level, long score, int life) {
		super();
		this.name = name;
		this.level = level;
		this.score = score;
		this.life = life;
	}
}

public class Run1_serializationTest {
	public static void main(String[] args) throws Throwable {
		NFSGame user1obj = new NFSGame("Sindhu", 11, 60000, 2);
		FileOutputStream fos = new FileOutputStream("./testData/serializationJavaToBinary.txt");
		
		ObjectOutputStream oos = new ObjectOutputStream(fos);
		oos.writeObject(user1obj);
		System.out.println("=====END=====");
	}
}

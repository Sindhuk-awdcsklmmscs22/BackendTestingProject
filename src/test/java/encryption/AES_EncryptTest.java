package encryption;

import org.testng.annotations.Test;

//private key : Ac03tEam@j!tu #1

public class AES_EncryptTest {

	@Test
	public void sampleTest() throws Throwable {
		String privateKey = "Ac03tEam@j!tu #1";
		//String data = "deepak";
		String data1 = "{\r\n"
				+ "\"name\" : \"sindhu\",\r\n"
				+ "\"id\" : \"tp01\r\n"
				+ "}";
		
		EncrypAndDecryptUtility ed = new EncrypAndDecryptUtility();
		
		//encrypt the data
		System.out.println(ed.encrypt(data1, privateKey));
		//decrypt the data
		System.out.println(ed.decrypt("Cdn+Ok+TeI+TUimftVTA6Mso322LhZhuo7BwqWQD2qQsJ9RETZ08Fk/rHYAQch3I", privateKey));
	}
}

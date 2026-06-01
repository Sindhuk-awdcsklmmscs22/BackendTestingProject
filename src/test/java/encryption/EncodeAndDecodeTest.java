package encryption;

import java.util.Base64;

import org.testng.annotations.Test;

public class EncodeAndDecodeTest {

	@Test
	public void sampletest() {
		
		String encodedData = new String(Base64.getEncoder().encode("rmgyantra : rmgy@9999".getBytes()));
		System.out.println(encodedData);
		
		String decodedData = new String(Base64.getDecoder().decode(encodedData.getBytes()));
		System.out.println(decodedData);
	}
}

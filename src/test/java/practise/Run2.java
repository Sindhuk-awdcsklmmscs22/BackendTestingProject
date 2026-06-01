package practise;

import org.testng.annotations.Test;

import com.backEnd.testing.B;

public class Run2 {
	
	@Test
	public void SampleTest() {
		B b = new B();
		b.a().b().c().given();
	}

}

package panCardMock;

import org.mockito.Mockito;

class PANCard{
	public String isvalid(String panCard) {
		if(panCard.matches("[A-Z]{5}[0-9]{4}[A-Z]{1}") == true) {
			return "VALID PANCARD";
		}else {
			return "INVALID PANCARD";
		}
	}
	public static PANCard getMockObject() {
		PANCard mocObj = Mockito.mock(PANCard.class);
		Mockito.when(mocObj.isvalid("XZYTH6720J")).thenReturn("VALID PAN CARD");
		Mockito.when(mocObj.isvalid("JKSTF3276I")).thenReturn("VALID PAN CARD");
		Mockito.when(mocObj.isvalid("LOSTF3276I")).thenReturn("INVALID PAN CARD");
		return mocObj;
	}
}

public class MockingTest {

	public static void main(String[] args) {
		
		PANCard obj = PANCard.getMockObject();
		System.out.println(obj.isvalid("LOSTF3276I"));
		//System.out.println(PANCard.isvalid("ABCDE1234C"));
	}
}

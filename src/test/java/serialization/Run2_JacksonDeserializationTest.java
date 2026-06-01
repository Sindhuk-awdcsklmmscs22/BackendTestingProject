package serialization;
import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Run2_JacksonDeserializationTest {

	public static void main(String[] args) throws Throwable, DatabindException, IOException {
		ObjectMapper objMap  = new ObjectMapper();
		Project pobj = objMap.readValue(new File("./testData/serializationJavaToJackson.json"), Project.class);
		
		System.out.println(pobj.getProjectName());
		System.out.println(pobj.getCreatedBy());
		System.out.println(pobj.getStatus());
		System.out.println(pobj.getTeamSize());
	}
}

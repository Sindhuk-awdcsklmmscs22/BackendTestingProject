package serialization;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

@JsonPropertyOrder(
	value = {"createdBy" ,
			"projectName",
			"teamSize",
			"status"}
		)

@JsonIgnoreProperties(value = {
		"teamSize"
		},allowSetters = true
		)

class Project{ //POJO class (Plain old java Object)
	private String projectName;
	@JsonProperty(value ="created By")
	private String createdBy;
	private int teamSize; // now application is telling that teamsize is 0 while creation of project
	private String status;
	private Project() {}
	
	public Project(String projectName, String createdBy, int teamSize, String status) {
		super();
		this.projectName = projectName;
		this.createdBy = createdBy;
		this.teamSize = teamSize;
		this.status = status;
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public int getTeamSize() {
		return teamSize;
	}

	public void setTeamSize(int teamSize) {
		this.teamSize = teamSize;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	
}

public class Run1_JacksonSerializationTest {
	public static void main(String[] args) throws Throwable, DatabindException, IOException {
		Project proj = new Project("Mango", "Kai", 0, "Created");
		ObjectMapper objmap = new ObjectMapper();
		objmap.writeValue(new File("./testData/serializationJavaToJackson.json"), proj);
		System.out.println("=====END=====");
	}
}

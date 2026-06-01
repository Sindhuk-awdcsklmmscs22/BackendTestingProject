package serialization;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;
   
class ProjectPOJO{

   String projectName;
   String projectStatus;
   int teamSize;
   List<String> teamMembers;
   List<ProjectManager> projectManager;

    public ProjectPOJO(String projectName, String projectStatus, int teamSize, List<String> teamMembers,
    		List<ProjectManager> projectManager) {
	super();
	this.projectName = projectName;
	this.projectStatus = projectStatus;
	this.teamSize = teamSize;
	this.teamMembers = teamMembers;
	this.projectManager = projectManager;
}
    
	public void setProjectName(String projectName) {
        this.projectName = projectName;
    }
    public String getProjectName() {
        return projectName;
    }
    
    public void setProjectStatus(String projectStatus) {
        this.projectStatus = projectStatus;
    }
    public String getProjectStatus() {
        return projectStatus;
    }
    
    public void setTeamSize(int teamSize) {
        this.teamSize = teamSize;
    }
    public int getTeamSize() {
        return teamSize;
    }
    
    public void setTeamMembers(List<String> teamMembers) {
        this.teamMembers = teamMembers;
    }
    public List<String> getTeamMembers() {
        return teamMembers;
    }
    
    public void setProjectManager(List<ProjectManager> projectManager) {
        this.projectManager = projectManager;
    }
    public List<ProjectManager> getProjectManager() {
        return projectManager;
    }
    
}
class ProjectManager {

   String name;
   String id;

    public ProjectManager(String name, String id) {
	super();
	this.name = name;
	this.id = id;
}
	public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    public String getId() {
        return id;
    }
    
}

public class Run3_POJO{
	public static void main(String[] args) throws Throwable, DatabindException, IOException {
		
		List<String> list = new ArrayList<String>();
		list.add("john");
		list.add("david");
		list.add("stev");
		
		ProjectManager pm = new ProjectManager("Hagrid", "tpo1");
		ProjectManager pm1 = new ProjectManager("Chan", "tpo2");
		
		List<ProjectManager> listpm = new ArrayList<ProjectManager>();
		listpm.add(pm);
		listpm.add(pm1);
		
		ProjectPOJO projectObj = new ProjectPOJO("Ferari", "Created", 0, list, listpm);
		
		System.out.println(projectObj.projectName);
		
		ObjectMapper objMap = new ObjectMapper();
		objMap.writeValue(new File("./Run3_POJO.json"), projectObj);
	}
}

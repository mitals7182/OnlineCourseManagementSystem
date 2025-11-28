package onlinecoursemanagementsystem;

public class Instructor {

    private String InstructorId;
    private String Instructorname;
    private String Instructornumber;
	
    
    
    
    public Instructor(String instructorId, String instructorname, String instructornumber) {
	
		InstructorId = instructorId;
		Instructorname = instructorname;
		Instructornumber = instructornumber;
	}




	public String getInstructorId() {
		return InstructorId;
	}




	public void setInstructorId(String instructorId) {
		InstructorId = instructorId;
	}




	public String getInstructorname() {
		return Instructorname;
	}




	public void setInstructorname(String instructorname) {
		Instructorname = instructorname;
	}




	public String getInstructornumber() {
		return Instructornumber;
	}




	public void setInstructornumber(String instructornumber) {
		Instructornumber = instructornumber;
	}


	 public void displaySummary() {
	        System.out.println("Instructor: " + Instructorname + " (" + InstructorId + ")");
	    }




	 @Override
	 public String toString() {
		return "Instructor [InstructorId=" + InstructorId + ", Instructorname=" + Instructorname
				+ ", Instructornumber=" + Instructornumber + "]";
	 }
	 
}
package onlinecoursemanagementsystem;

public  abstract class Course implements Enrollable  {
	
      
	private  String courseId;
	private  String name;
	private  float price;
	private  String Type;
	
	
	
	public Course(String courseId, String name, float price, String type) {
		
		this.courseId = courseId;
		this.name = name;
		this.price = price;
		Type = type;
	}



	public String getCourseId() {
		return courseId;
	}



	public void setCourseId(String courseId) {
		this.courseId = courseId;
	}



	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	public float getPrice() {
		return price;
	}



	public void setPrice(float price) {
		this.price = price;
	}



	public String getType() {
		return Type;
	}



	public void setType(String type) {
		Type = type;
	}

	public void displayAllCourse() {
		System.out.println("Course ID: " + courseId +
				", Name: " + name +
				", Price: " + price +
				", Type: " + Type);
	}



	@Override
	public String toString() {
		return "Course [courseId=" + courseId + ", name=" + name + ", price=" + price + ", Type=" + Type + "]";
	}
       abstract void showDetails();



	   void ShowDetails() {
		// TODO Auto-generated method stub
		
	   }

}

import java.util.ArrayList;
import java.util.HashMap;

public class Program extends AcademicEntity {
	private String departmentName;
	private String degreeLevel;
	private int totalCredits;
	private ArrayList<Course> courses = new ArrayList<>();

	public Program(String code,String name,String description,String departmentName,String degreeLevel,int totalCredits) {
		super(code,name,description);
		this.departmentName = departmentName;
		this.degreeLevel = degreeLevel;
		this.totalCredits = totalCredits;
	}

	public String getDepartmentName() {
		return departmentName;
	}

	public String getDegreeLevel() {
		return degreeLevel;
	}

	public int getTotalCredits() {
		return totalCredits;
	}
	
	//Registers a new course as part of this academic program.
	public void addCourse(Course course) {
		courses.add(course);
	}
	
	
	@Override
	public String toString() {
		String myString = ("Program Code: " + getCode() + "\nName: " + getName() + "\nDepartment: "+ getDepartmentName()+
				"\nDegree Level: " + getDegreeLevel() + "\nRequired Credits: "+ getTotalCredits());
		String myString2 = "\nCourses: ";
		String myString3 = "- ";
		String myString4 =  "";
		int i = 0;
		for(Course course : courses) {
			myString3 = "{";
			i++;
			if (courses.size() != i) {
				myString4 += course.getCode() + ",";
			}
			else {
				myString4 += course.getCode() + "}";
			}
		}
		return myString + myString2 + myString3 + myString4;
		
	}

}

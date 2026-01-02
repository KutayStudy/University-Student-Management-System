import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class Student extends Person implements GPACalculator,Reportable{
	private HashMap<Course, String> completedCourses = new HashMap<>();
	private ArrayList<Course> enrolledCourses = new ArrayList<>();

	
	public Student(int id, String name, String email, String department) {
		super(id,name,email,department);
	}
	
	//Marks a course as completed with the given grade and removes it from active enrolled courses
	public void addCompletedCourse(Course course, String grade) {
	    completedCourses.put(course, grade);
	    enrolledCourses.remove(course);
	}
	
	//Calculates the student's GPA based on completed courses and a grade-to-point mapping.
	@Override
	public double calculateGPA(Map<String, Double> gradePoints) {
		double totalPoints = 0.0;
		double totalCredits = 0.0;
		for(Map.Entry<Course, String> entry : completedCourses.entrySet()) {
			Course course = entry.getKey();
	        String grade = entry.getValue();
	        double point = gradePoints.getOrDefault(grade, 0.0);
	        totalPoints += point * course.getCredits();
	        totalCredits += course.getCredits();
		}
		 return totalCredits == 0 ? 0.0 : totalPoints / totalCredits;
	}
	
	//Enrolls the student in a new course.
	public void enrollCourse(Course course) {
	    enrolledCourses.add(course);
	}
	public ArrayList<Course> getEnrolledCourses() {
	    return enrolledCourses;
	}
	
	public HashMap<Course, String> getCompletedCourses() {
		return completedCourses;
	}
	
	@Override
	public String toString() {
		return ("Student ID: " + getId() +
				"\nName: " + getName() +
				"\nEmail: "+ getEmail() +
				"\nMajor: " + getDepartment()+  "\nStatus: Active");
	}
	
	//Outputs a formatted report including student info, GPA, enrolled and completed courses
	@Override
	public void outputReport(Map<String,Double> gradeDistribution) {
		Main.getOutput().write(toString());
		Main.getOutput().write("");
		Main.getOutput().write("");
		Main.getOutput().write("Enrolled Courses:");
		for(Course enrolledCourse : getEnrolledCourses()) {
			Main.getOutput().write("- " + enrolledCourse.getName() + " (" + enrolledCourse.getCode() + ")");
		}
		Main.getOutput().write("");
		Main.getOutput().write("Completed Courses:");
		ArrayList<Map.Entry<Course, String>> sortedCompleted = new ArrayList<>(getCompletedCourses().entrySet());
		sortedCompleted.sort(Comparator.comparing(e -> e.getKey().getCode()));

		for (Map.Entry<Course, String> entry : sortedCompleted) {
			Main.getOutput().write("- " + entry.getKey().getName() + " (" + entry.getKey().getCode() + "): " + entry.getValue());
		}
		Main.getOutput().write("");
		Main.getOutput().write("GPA: " + String.format("%.2f", calculateGPA(gradeDistribution)));
	}
}

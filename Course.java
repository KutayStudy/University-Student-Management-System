import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Course extends AcademicEntity implements GPACalculator,Reportable{
	int credits;
	String departmentName,semester;
	Program program;
	private AcademicMember instructor;
	private ArrayList<Student> enrolledStudents = new ArrayList<>();
	private HashMap<Student, String> studentGrades = new HashMap<>();
	
	public Course(String code,String name,String departmentName,int credits, String semester, Program program) {
		super(code,name,"");
		this.departmentName = departmentName;
		this.credits = credits;
		this.semester = semester;
		this.program = program;
		program.addCourse(this);
		
	}

	public String getDepartmentName() {
		return departmentName;
	}

	public int getCredits() {
		return credits;
	}

	public String getSemester() {
		return semester;
	}

	public Program getProgram() {
		return program;
	}
	
	public AcademicMember getInstructor() {
	    return instructor;
	}

	public void setInstructor(AcademicMember instructor) {
	    this.instructor = instructor;
	}
	
	//Adds a student to the course's enrolled student list
	public void addStudent(Student student) {
	    enrolledStudents.add(student);
	}
	
	
	public ArrayList<Student> getEnrolledStudents() {
	    return enrolledStudents;
	}
	
	public HashMap<Student, String> getStudentGrades() {
	    return studentGrades;
	}
	
	//Records a grade for a student in the course
	public void addStudentGrade(Student student, String grade) {
	    studentGrades.put(student, grade);
	}
	
	//Calculates the average GPA of all students enrolled in this course, based on provided grade point values.
	@Override
	public double calculateGPA(Map<String,Double> GradePoints) {
		Map<String, Integer> allGradesDistribution = new HashMap<>();
		for(String grade : getStudentGrades().values()) {
			allGradesDistribution.put(grade,allGradesDistribution.getOrDefault(grade, 0)+1);
		}
		List<String> sortedGrades = new ArrayList<>(allGradesDistribution.keySet());
	    Collections.sort(sortedGrades);
	    
	    double total_grade = 0.00;
	    for (String grade : getStudentGrades().values()) {
	    	total_grade += GradePoints.get(grade);
	    }
	    double average_grade = total_grade / getStudentGrades().values().size();
	    return average_grade;
	}
	
	
	
	@Override
	public String toString() {
		return ("Course Code: " + getCode() + "\nName: " + getName() + "\nDepartment: " + getDepartmentName() + 
				"\nCredits: " + getCredits() + "\nSemester: " + getSemester());
	}
	
	//Outputs a detailed report of the course including instructor, enrolled students, and average GPA.
	@Override
	public void outputReport(Map<String, Double> gradeDistribution) {
		Main.getOutput().write(toString());
		Main.getOutput().write("");
		if (getInstructor() != null) {
		    Main.getOutput().write("Instructor: " + getInstructor().getName());
		} else {
		    Main.getOutput().write("Instructor: Not assigned");
		}
		Main.getOutput().write("");
		Main.getOutput().write("Enrolled Students:");
		for (Student student : getEnrolledStudents()) {
			Main.getOutput().write("- " + student.getName() + " (ID: " + student.getId() + ")");
		}
		Main.getOutput().write("");
		Main.getOutput().write("Grade Distribution:");
		if (getStudentGrades().isEmpty()) {
			Main.getOutput().write("");
		    Main.getOutput().write("Average Grade: 0.00");
		}
		else {
			Map<String, Integer> allGradesDistribution = new HashMap<>();
			for(String grade : getStudentGrades().values()) {
				allGradesDistribution.put(grade,allGradesDistribution.getOrDefault(grade, 0)+1);
			}
			List<String> sortedGrades = new ArrayList<>(allGradesDistribution.keySet());
		    Collections.sort(sortedGrades);
		    
		    for (String grade : sortedGrades) {
		        Main.getOutput().write(grade + ": " + allGradesDistribution.get(grade));
		    }
		    Main.getOutput().write("");
		    Main.getOutput().write("Average Grade: " + String.format("%.2f",calculateGPA(gradeDistribution)));
		}
		
		
	}
	
	
}

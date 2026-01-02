import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Main {
	private static OutputManager output;
	
	public static void main(String[] args) {
		if (args.length != 7) {
		    System.out.println("You have to write in this syntax: java Main persons.txt departments.txt programs.txt courses.txt assignments.txt grades.txt output.txt");
		    return;
		}
		
		String peopleFile = args[0];
		String departmentsFile = args[1];
		String programsFile = args[2];
		String coursesFile = args[3];
		String assignmentsFile = args[4];
		String gradesFile = args[5];
		String outputFile = args[6];
		
		try {
			output = new OutputManager(outputFile);
		
			StudentManagementSystem.createPeopleList(peopleFile);
			StudentManagementSystem.createDepartmentsList(departmentsFile);
			StudentManagementSystem.createProgramsList(programsFile);
			StudentManagementSystem.createCoursesList(coursesFile);
			StudentManagementSystem.createAssignmentsList(assignmentsFile);
			StudentManagementSystem.createGradesList(gradesFile);
			StudentManagementSystem.listAcademicMembers();
			StudentManagementSystem.listStudents();
			StudentManagementSystem.listDepartments();
			StudentManagementSystem.listPrograms();
			StudentManagementSystem.listCourses();
			StudentManagementSystem.writeCoursesReports();
			StudentManagementSystem.writeStudentsReports();
			
			
	        output.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}
	
	public static OutputManager getOutput() {
		return output;
	}
	
	public static class OutputManager {
		 // Class for managing output operations
		 private PrintWriter outputWriter;
		 
		 public OutputManager(String fileName) throws IOException {
			 this.outputWriter = new PrintWriter(new FileWriter(fileName));
		 }
		 
		 //Writes a line with newline
		 public void write(String msg) {
			 outputWriter.println(msg);
		 }
		 
		 //Writes a line without adding newline
		 public void writewln(String msg) {
			 outputWriter.print(msg);
		 }
		 
		 
		 public void close() {
			 outputWriter.close();
		 }
		 
		 
	 }
	
	
	
}

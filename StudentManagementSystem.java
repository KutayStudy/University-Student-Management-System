import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;
import java.util.Map.Entry;

public class StudentManagementSystem {
	private static Map<String, Double> gradeDistribution = new HashMap<>();
	//Entity storage for fast access and lookups
	private static Map<Integer, Student> studentMap = new HashMap<>();
	private static Map<Integer, AcademicMember> academicMemberMap = new HashMap<>();
	private static Map<String, Department> departmentMap = new HashMap<>();
	private static Map<String, Program> programMap = new HashMap<>();
	private static Map<String, Course> courseMap = new HashMap<>();
	
	// Grade-to-GPA mapping initializer
	static {
		gradeDistribution.put("A1", 4.00);
		gradeDistribution.put("A2", 3.50);
		gradeDistribution.put("B1", 3.00);
		gradeDistribution.put("B2", 2.50);
		gradeDistribution.put("C1", 2.00);
		gradeDistribution.put("C2", 1.50);
		gradeDistribution.put("D1", 1.00);
		gradeDistribution.put("D2", 0.50);
		gradeDistribution.put("F3", 0.00);
	}
	
	//Reads and creates Person (Student and AcademicMember) objects from a input file.
	public static void createPeopleList(String filename) {
		 List<String[]> people = InputReader.readTxt(filename);
		 Main.getOutput().write("Reading Person Information ");
	        for (String[] person : people) {
	        	switch(person[0]) {
	        	case "S":
	        		Student student = new Student(Integer.parseInt(person[1]),person[2],person[3],person[4]);
	        		addStudent(student);
	        		break;
	        	case "F":
	        		AcademicMember academicMember = new AcademicMember(Integer.parseInt(person[1]),person[2],person[3],person[4]);
	        		addAcademicMember(academicMember);
	        		break;
	        	default:
	        		Main.getOutput().write("Invalid Person Type");
	        		break;
	        	}
	        }
	        
	 }
	//Reads and creates Department objects from a input file.
	public static void createDepartmentsList(String filename) {
		 List<String[]> departments = InputReader.readTxt(filename);
		 Main.getOutput().write("Reading Departments ");
	        for (String[] department : departments) {
        		AcademicMember head = findAcademicMemberById(Integer.parseInt(department[3]));
        		if (head == null) {
        			Main.getOutput().write("Academic Member Not Found with ID " + department[3]);
        		}
        		Department dept = new Department(department[0],department[1],department[2],head);
	        	departmentMap.put(department[0], dept);
	        }
	        
	 }
	
	//Reads and creates Program objects, associating them with existing departments.
	public static void createProgramsList(String filename) {
		List<String[]> programs = InputReader.readTxt(filename);
		 Main.getOutput().write("Reading Programs ");
	        for (String[] program : programs) {
				boolean temp=false;
				for (String a : departmentMap.keySet()){
					if(Objects.equals(departmentMap.get(a).getName(), program[3])){
						temp=true;
					}
				}
				if (!temp) {
					Main.getOutput().write("Department " + program[3] + " Not Found");
					continue;
				}
				Program prog = new Program(program[0],program[1],program[2],program[3],program[4],Integer.parseInt(program[5]));
				programMap.put(program[0], prog);
	        }
		
	}
	
	//Reads and creates Course objects and linking them to existing programs.
	public static void createCoursesList(String filename) {
	    List<String[]> courses = InputReader.readTxt(filename);
	    Main.getOutput().write("Reading Courses ");
	    for (String[] course : courses) {
    		Program program = findProgramByCode(course[5]);
    		if (program == null) {
    		    Main.getOutput().write("Program " + course[5] + " Not Found");
    		    continue;
    		}
    		Course c = new Course(course[0],course[1],course[2],Integer.parseInt(course[3]),course[4],program);
	        courseMap.put(course[0],c);
	    }
	}
	
	//Assigns students or academicMembers to courses based on input file. If person is academic member , academic member will be the instructor. If person is student, student will be enrolled the program
	public static void createAssignmentsList(String filename) {
		 List<String[]> assignments = InputReader.readTxt(filename);
		 Main.getOutput().write("Reading Course Assignments ");
	        for (String[] assignment : assignments) {
	        	switch(assignment[0]) {
	        	case "S":
	        		Student student = findStudentById(Integer.parseInt(assignment[1]));
	        		Course courseS = findCourseByCode(assignment[2]);
	        		
	        		if (student == null) {
	                    Main.getOutput().write("Student Not Found with ID " + assignment[1]);
	                    continue;
	                }

	                if (courseS == null) {
	                    Main.getOutput().write("Course " + assignment[2] + " Not Found");
	                    continue;
	                }
	                
	        		courseS.addStudent(student);
	        		student.enrollCourse(courseS);
	        		break;
	        	case "F":
	        		AcademicMember academicMember = findAcademicMemberById(Integer.parseInt(assignment[1]));
	        		Course courseA = findCourseByCode(assignment[2]);
	        		
	        		if (academicMember == null) {
	                    Main.getOutput().write("Academic Member Not Found with ID " + assignment[1]);
	                    continue;
	                }

	                if (courseA == null) {
	                    Main.getOutput().write("Course " + assignment[2] + " Not Found");
	                    continue;
	                }
	        		courseA.setInstructor(academicMember);
	        		break;
	        	default:
	        		Main.getOutput().write("Invalid Person Type");
	        		break;
	        	}
	        }
	        
	 }
	
	//Reads grades from input file and updates both Student and Course records.
	public static void createGradesList(String filename) {
	    List<String[]> grades = InputReader.readTxt(filename);
	    Main.getOutput().write("Reading Grades ");

	    for (String[] gradeEntry : grades) {
	        String letterGrade = gradeEntry[0];             
	        int studentId = Integer.parseInt(gradeEntry[1]); 
	        String courseCode = gradeEntry[2];               
	        Student student = findStudentById(studentId);
	        Course course = findCourseByCode(courseCode);
	        if (student == null) {
                Main.getOutput().write("Student Not Found with ID " + gradeEntry[1]);
                continue;
            }

            if (course == null) {
                Main.getOutput().write("Course " + gradeEntry[2] + " Not Found");
                continue;
            }
            if (!(gradeDistribution.containsKey(letterGrade))) {
	        	Main.getOutput().write("The grade " + letterGrade + " is not valid");
	        	continue;
	        }
	        student.addCompletedCourse(course, letterGrade);
	        course.addStudentGrade(student, letterGrade);
	    }
	}
	
	//Adds an academic member to lookup map
	 public static void addAcademicMember(AcademicMember person) {
		 academicMemberMap.put(person.getId(), person);
	 }
	 
	//Finds academic member by ID
	 public static AcademicMember findAcademicMemberById(int id) {
		 return academicMemberMap.get(id);
	 }
	 
	//Adds a student to lookup map
	 public static void addStudent(Student person) {
		 studentMap.put(person.getId(), person);
	 }
	 
	//Finds student by ID
	 public static Student findStudentById(int id) {
		 return studentMap.get(id);
	 }
	 
	 //Finds department by code
	 public static Department findDepartmentByCode(String code) {
		 return departmentMap.get(code);
	 }
	 
	 //Finds program by code
	 public static Program findProgramByCode(String code) {
		 return programMap.get(code);
	 }
	 
	 //Find course by code
	 public static Course findCourseByCode(String code) {
		 return courseMap.get(code);
	 }
	
	 
	 
	 //Outputs all academic members 
	public static void listAcademicMembers() {
		Main.getOutput().write("----------------------------------------");
		Main.getOutput().write("            Academic Members");
		Main.getOutput().write("----------------------------------------");
		for (AcademicMember academicMember : academicMemberMap.values()) {
			Main.getOutput().write(academicMember.toString());
			Main.getOutput().write("");
		}
		Main.getOutput().write("----------------------------------------");
		Main.getOutput().write("");
		
	}
	
	//Outputs all students
	public static void listStudents() {
		Main.getOutput().write("----------------------------------------");
		Main.getOutput().write("                STUDENTS");
		Main.getOutput().write("----------------------------------------");
		for (Student student : studentMap.values()) {
			Main.getOutput().write(student.toString());
			Main.getOutput().write("");
		}
		Main.getOutput().write("----------------------------------------");
		Main.getOutput().write("");
		
	}
	
	//Outputs all departments 
	public static void listDepartments() {
		Main.getOutput().write("---------------------------------------");
		Main.getOutput().write("              DEPARTMENTS");
		Main.getOutput().write("---------------------------------------");
		for (Department department : departmentMap.values()) {
			Main.getOutput().write(department.toString());
			Main.getOutput().write("");
		}
		Main.getOutput().write("----------------------------------------");
		Main.getOutput().write("");
		
	}
	
	//Outputs all programs 
	public static void listPrograms() {
		Main.getOutput().write("--------------------------------------");
		Main.getOutput().write("                PROGRAMS");
		Main.getOutput().write("---------------------------------------");
		for (Program program : programMap.values()) {
			Main.getOutput().write(program.toString());
			Main.getOutput().write("");
		}
		Main.getOutput().write("----------------------------------------");
		Main.getOutput().write("");
		
	}
	
	 //Outputs all courses, sorted by program and course code
	public static void listCourses() {
		Main.getOutput().write("---------------------------------------");
		Main.getOutput().write("                COURSES");
		Main.getOutput().write("---------------------------------------");
		ArrayList<Course> sortedCourses = new ArrayList<>(courseMap.values());
		Collections.sort(sortedCourses, new Comparator<Course>() {
		    @Override
		    public int compare(Course c1, Course c2) {
		        int programCompare = c1.getProgram().getCode().compareTo(c2.getProgram().getCode());
		        if (programCompare != 0) {
		            return programCompare;
		        }
		        return c1.getCode().compareTo(c2.getCode());
		    }
		});
		for (Course course : sortedCourses) {
			Main.getOutput().write(course.toString());
			Main.getOutput().write("");
		}
		Main.getOutput().write("----------------------------------------");
		Main.getOutput().write("");
		
	}
	
	
	//Outputs detailed course reports including instructors, students, and grade distribution.
	public static void writeCoursesReports() {
		Main.getOutput().write("----------------------------------------");
		Main.getOutput().write("             COURSE REPORTS");
		Main.getOutput().write("----------------------------------------");
		ArrayList<Course> sortedCourses = new ArrayList<>(courseMap.values());
		Collections.sort(sortedCourses, new Comparator<Course>() {
		    @Override
		    public int compare(Course c1, Course c2) {
		        int programCompare = c1.getProgram().getCode().compareTo(c2.getProgram().getCode());
		        if (programCompare != 0) {
		            return programCompare;
		        }
		        return c1.getCode().compareTo(c2.getCode());
		    }
		});
		int count = 0;
		int total = sortedCourses.size();
		for (Course course : sortedCourses) {
			course.outputReport(gradeDistribution);
			count++;
			  if (count == total) {
			        Main.getOutput().write("");
			    }
			Main.getOutput().write("");
			Main.getOutput().write("----------------------------------------");
			Main.getOutput().write("");
			
			
		}
		
	} 	
	
	
	//Outputs detailed student reports including enrolled courses, completed courses, and GPA.
	public static void writeStudentsReports() {
		Main.getOutput().write("----------------------------------------");
		Main.getOutput().write("            STUDENT REPORTS");
		Main.getOutput().write("----------------------------------------");
		int count = 0;
		int total = studentMap.values().size();
		for (Student student : studentMap.values()) {
			student.outputReport(gradeDistribution);
			count++;
			  if (count == total) {
			        Main.getOutput().write("");
			    }
			Main.getOutput().write("----------------------------------------");
			Main.getOutput().write("");
		}
	}
	
	
	
	
	public static class InputReader {
		 //Class for reading input and executing commands in it
		 
		 //Reads a text file and returns list of string arrays
		 public static List<String[]> readTxt(String input) {
		        List<String[]> data = new ArrayList<>();
		        
		        try (BufferedReader br = new BufferedReader(new FileReader(input))) {
		            String line;
		            while ((line = br.readLine()) != null) {
		                String[] parts = line.split(","); 
		                data.add(parts);  
		            }
		        } catch (IOException e) {
		            e.printStackTrace();
		        }
		        
		        return data;
		 }
		 
	}

}

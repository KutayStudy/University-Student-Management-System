# University Student Management System (File-Based GPA & Reports)

A file-driven student information system implemented in Java.  
It imports university data from CSV-like text files (people, departments, programs, courses, assignments, grades) and generates structured listings + detailed reports (student GPA, course grade distribution & average) into an output file.

## Features
- OOP model for academic structures:
  - `Department`, `Program`, `Course`
  - `Student`, `AcademicMember`
- Enrollment and instructor assignment via input files
- Grade import with validation
- GPA calculation:
  - Student GPA (weighted by course credits)
  - Course average grade point (based on enrolled students' grades)
- Report generation to a single output file:
  - Lists: Academic Members, Students, Departments, Programs, Courses
  - Reports: Course Reports, Student Reports

## Grade Scale
The system uses the following letter-grade to point mapping:
- A1 → 4.00
- A2 → 3.50
- B1 → 3.00
- B2 → 2.50
- C1 → 2.00
- C2 → 1.50
- D1 → 1.00
- D2 → 0.50
- F3 → 0.00

(You can change this mapping in `StudentManagementSystem` static initializer.)

## Input Files (CSV format)
All input files are read line-by-line and split by comma (`,`).

### 1) People File
Format:
`Type,ID,Name,Email,DepartmentName`

Examples:
- `S,1001,Alice Smith,alice@uni.edu,Computer Engineering`
- `F,2001,Dr. John Doe,jdoe@uni.edu,Computer Engineering`

### 2) Departments File
Format:
`DeptCode,DeptName,Description,HeadFacultyID`

Example:
- `CENG,Computer Engineering,Engineering department,2001`

### 3) Programs File
Format:
`ProgramCode,ProgramName,Description,DepartmentName,DegreeLevel,TotalCredits`

Example:
- `CENG-BSc,Computer Engineering BSc,Undergraduate program,Computer Engineering,BSc,240`

### 4) Courses File
Format:
`CourseCode,CourseName,DepartmentName,Credits,Semester,ProgramCode`

Example:
- `CENG101,Intro to Programming,Computer Engineering,4,Fall,CENG-BSc`

### 5) Assignments File
Used for enrolling students and assigning instructors.

Format:
`Type,PersonID,CourseCode`

Examples:
- `S,1001,CENG101`  (enroll student)
- `F,2001,CENG101`  (assign instructor)

### 6) Grades File
Format:
`LetterGrade,StudentID,CourseCode`

Example:
- `A1,1001,CENG101`


public class AcademicMember extends Person {
	
	public AcademicMember(int id, String name, String email, String department) {
		super(id,name,email,department);
	}
	
	
	@Override
	public String toString() {
		return ("Faculty ID: " + getId() +
				"\nName: " + getName() +
				"\nEmail: "+ getEmail() +
				"\nDepartment: " + getDepartment());
	}
}

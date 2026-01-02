/**
 *Abstract base class representing a person (such as a student or academic member)
 *Encapsulates common metadata shared across all people and create common constructor for them.
 */
public abstract class Person{
	private String name,email,department;
	private int id;
	
	public Person(int id,String name,String email,String department) {
		this.id = id;
		this.name = name;
		this.email = email;
		this.department = department;
	}
	
	public int getId() {
		return id;
	}
	
	public String getName() {
		return name;
	}
	
	public String getEmail() {
		return email;
	}
	
	public String getDepartment() {
		return department;
	}
}

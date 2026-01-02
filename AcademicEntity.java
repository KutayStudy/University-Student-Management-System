/**
 *Abstract base class representing a general academic entity (such as a course, department, or program)
 *Encapsulates common metadata shared across all academic structures and create common constructor.
 */
public abstract class AcademicEntity {
	private String code,name,description;
	
	public AcademicEntity(String code,String name,String description) {
		this.code = code;
		this.name = name;
		this.description = description;
	}

	public String getCode() {
		return code;
	}

	public String getName() {
		return name;
	}

	public String getDescription() {
		return description;
	}
	
	
}

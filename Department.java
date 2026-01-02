
public class Department extends AcademicEntity {
	private AcademicMember head;
	
	public Department(String code, String name, String description,AcademicMember head) {
		super(code,name,description);
		this.head = head;
	}
	
	public AcademicMember getHead() {
        return head;
    }
	
	@Override
	public String toString() {
		String my_string = ("Department Code: " + getCode() + "\nName: " + getName() + "\nHead: ") ;
		String my_string2 = "Not assigned";
		if (head instanceof AcademicMember) {
			my_string2 = getHead().getName();
		}
		return my_string + my_string2;
	}
}

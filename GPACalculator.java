import java.util.Map;

/**
 *Interface for classes that support GPA calculation based on a set of Grade-to-point mappings.
 */
public interface GPACalculator {
	//Calculates the GPA using the provided mapping of letter grades to numerical grade points.
	double calculateGPA(Map<String,Double> GradePoints);
}
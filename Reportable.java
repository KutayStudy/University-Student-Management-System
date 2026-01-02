import java.util.Map;
/**
 * Interface for classes that are capable of generating and outputting a formatted report, typically containing statistical or summary information.
 */
public interface Reportable {
	//Generates a report with information about the class in which it is used
	void outputReport(Map<String, Double> gradeDistribution);
}

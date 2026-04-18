import java.util.Scanner;

public class ScholarshipChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("--- Scholarship Eligibility Checker ---");
        System.out.print("Enter your GPA (0.0 - 4.0): ");

        
        if (input.hasNextDouble()) {
            double gpa = input.nextDouble();

            
            if (gpa >= 0.0 && gpa <= 4.0) {
                String grade;

                
                if (gpa >= 3.7) {
                    grade = "A";
                } else if (gpa >= 3.0) {
                    grade = "B";
                } else if (gpa >= 2.0) {
                    grade = "C";
                } else if (gpa >= 1.0) {
                    grade = "D";
                } else {
                    grade = "F";
                }

                
                System.out.println("Grade: " + grade);
                displayEligibility(gpa);

            } else {
                System.out.println("Error: GPA must be between 0.0 and 4.0.");
            }
        } else {
            System.out.println("Error: Invalid input. Please enter a numerical value.");
        }
        
        input.close();
    }

    public static void displayEligibility(double gpa) {
        if (gpa >= 3.5) {
            System.out.println("Status: Eligible for Full Scholarship!");
        } else if (gpa >= 3.0) {
            System.out.println("Status: Eligible for Partial Scholarship.");
        } else {
            System.out.println("Status: Not eligible for scholarship at this time.");
        }
    }
}
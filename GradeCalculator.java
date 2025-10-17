import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Fixed number of subjects
        int numSubjects = 6;
        
        // Array to store marks
        int[] marks = new int[numSubjects];
        int totalMarks = 0;
        
        // Input marks for each subject
        for (int i = 0; i < numSubjects; i++) {
            System.out.print("Enter marks for subject " + (i + 1) + " (out of 100): ");
            marks[i] = scanner.nextInt();
            
            // Validate marks
            while (marks[i] < 0 || marks[i] > 100) {
                System.out.print("Invalid marks! Please enter marks between 0 and 100: ");
                marks[i] = scanner.nextInt();
            }
            totalMarks += marks[i];
        }
        
        // Calculate average percentage
        double averagePercentage = (double) totalMarks / numSubjects;
        
        // Determine grade
        String grade;
        if (averagePercentage >= 90) {
            grade = "A+";
        } else if (averagePercentage >= 80) {
            grade = "A";
        } else if (averagePercentage >= 70) {
            grade = "B";
        } else if (averagePercentage >= 60) {
            grade = "C";
        } else if (averagePercentage >= 50) {
            grade = "D";
        } else {
            grade = "F";
        }
        
        // Display results
        System.out.println("\nResults:");
        System.out.println("Total Marks: " + totalMarks);
        System.out.printf("Average Percentage: %.2f%%\n", averagePercentage);
        System.out.println("Grade: " + grade);
        
        scanner.close();
    }
}


// C:\Users\sneha\Desktop\CodeSoft>javac GradeCalculator.java

// C:\Users\sneha\Desktop\CodeSoft>java GradeCalculator
// Enter marks for subject 1 (out of 100): 90
// Enter marks for subject 2 (out of 100): 89
// Enter marks for subject 3 (out of 100): 78
// Enter marks for subject 4 (out of 100): 67
// Enter marks for subject 5 (out of 100): 78
// Enter marks for subject 6 (out of 100): 90

// Results:
// Total Marks: 492
// Average Percentage: 82.00%
// Grade: A
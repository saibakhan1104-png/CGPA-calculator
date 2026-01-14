import java.util.Scanner;

public class CgpaCalculate {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Student ID: ");
        String studentID = sc.nextLine();

        System.out.print("No. of Courses: ");
        int numCourses = sc.nextInt();

        float totalCredits = 0;
        float totalWeightedGPA = 0;
        float creditEarned = 0;

        for (int i = 1; i <= numCourses; i++) {
            System.out.println("Course " + i + ":");

            System.out.print("Credit (Max 3): ");
            float credit = sc.nextFloat();   // changed from int to float

            System.out.print("CT (Max 30): ");
            int ct = sc.nextInt();

            System.out.print("AT (Max 10): ");
            int at = sc.nextInt();

            System.out.print("FE (Max 60): ");
            int fe = sc.nextInt();

            int totalMarks = ct + at + fe;
            float gpa = calculateGPA(totalMarks);

            totalCredits += credit;
            totalWeightedGPA += gpa * credit;

            if (gpa > 0.0) {
                creditEarned += credit;
            }
        }

        float cgpa = totalWeightedGPA / totalCredits;
        String grade = calculateGrade(cgpa);

        // Output
        System.out.println("\nStudent ID: " + studentID);
        System.out.printf("Credit Taken: %.2f\n", totalCredits);   // show float properly
        System.out.printf("Credit Earned: %.2f\n", creditEarned);  // show float properly
        System.out.printf("CGPA: %.2f\n", cgpa);
        System.out.println("Grade: " + grade);
    }

    public static float calculateGPA(int marks) {
        if (marks >= 80) return 4.0f;
        else if (marks >= 75) return 3.75f;
        else if (marks >= 70) return 3.5f;
        else if (marks >= 65) return 3.25f;
        else if (marks >= 60) return 3.0f;
        else if (marks >= 55) return 2.75f;
        else if (marks >= 50) return 2.5f;
        else if (marks >= 45) return 2.25f;
        else if (marks >= 40) return 2.0f;
        else return 0.0f;
    }

    public static String calculateGrade(float cgpa) {
        if (cgpa >= 4.0) return "A+";
        else if (cgpa >= 3.75) return "A";
        else if (cgpa >= 3.5) return "A-";
        else if (cgpa >= 3.25) return "B+";
        else if (cgpa >= 3.0) return "B";
        else if (cgpa >= 2.75) return "B-";
        else if (cgpa >= 2.5) return "C+";
        else if (cgpa >= 2.25) return "C";
        else if (cgpa >= 2.0) return "D";
        else return "F";
    }
}


import java.util.Scanner;

class Student {
    String usn;
    String name;
    int[] credits;
    int[] marks;
    int subjectCount;

    
    void acceptDetails() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter USN: ");
        usn = sc.nextLine();
        System.out.print("Enter Name: ");
        name = sc.nextLine();
        System.out.print("Enter number of subjects: ");
        subjectCount = sc.nextInt();

        credits = new int[subjectCount];
        marks = new int[subjectCount];

        for (int i = 0; i < subjectCount; i++) {
            System.out.println("Subject " + (i + 1) + ":");
            System.out.print("  Credit: ");
            credits[i] = sc.nextInt();
            System.out.print("  Marks: ");
            marks[i] = sc.nextInt();
        }
    }

    
    void displayDetails() {
        System.out.println("USN: " + usn);
        System.out.println("Name: " + name);
        System.out.println("Subjects: " + subjectCount);
        System.out.println("Credits and Marks:");
        for (int i = 0; i < subjectCount; i++) {
            System.out.println("  Subject " + (i + 1) + ": Credit = " + credits[i] + ", Marks = " + marks[i]);
        }
    }

    int getGradePoint(int marks){
        if(marks>=90 && marks<=100){
            return 10;
        }
        else if(marks>=80 && marks<90){
            return 9;
        }
        else if(marks>=70 && marks<80){
            return 8;
        }
        else if(marks>=60 && marks<70){
            return 7;
        }
        else if(marks>=50 && marks<60){
            return 6;
        }
        else if(marks>=45 && marks<50){
            return 5;
        }
        else if(marks>=40 && marks<45){
            return 4;
        }
        else{
            return 0;
        }

          
    }
    double calculateSGPA() {
        int totalCredits = 0;
        double totalPoints = 0;
        for (int i = 0; i < subjectCount; i++) {
            int gradePoint = getGradePoint(marks[i]);
            totalCredits += credits[i];
            totalPoints += gradePoint * credits[i];
        }
        return totalPoints / totalCredits;
    }

}

public class StudentA {
    public static void main(String[] args) {
        Student s = new Student();
        s.acceptDetails();
        System.out.println("\nStudent Details:");
        s.displayDetails();
        double sgpa = s.calculateSGPA();
        System.out.printf("SGPA: %.2f\n", sgpa);
    }
}

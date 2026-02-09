package Constructors;
public class StudentDetails {
         int studentId;
         String studentName;
         String grade;

    public StudentDetails() {
        this.studentId = 0;
        this.studentName = "";
        this.grade = "";
    }

    public StudentDetails(int studentId, String studentName, String grade) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.grade = grade;
    }

    public StudentDetails(StudentDetails other) {
        this.studentId = other.studentId;
        this.studentName = other.studentName;
        this.grade = other.grade;
    }

    public void display() {
        System.out.println("ID: " + studentId + ", Name: " + studentName + ", Grade: " + grade);
    }

    public static void main(String[] args) {
        StudentDetails student1 = new StudentDetails();
        StudentDetails student2 = new StudentDetails(47, "Karthik", "A");
        StudentDetails student3 = new StudentDetails(student2);

        student1.display();
        student2.display();
        student3.display();
    }
}

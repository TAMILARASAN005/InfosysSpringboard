package classesAndObjects;

import java.util.Scanner;

class Student{
    int studentId;
    String name;
    float qualifyExamMarks;
    char residentialStatus;
    int yearOfEngg;

    public Student(int studentId, String name, float qualifyExamMarks, char residentialStatus, int yearOfEngg) {
        this.studentId = studentId;
        this.name = name;
        this.qualifyExamMarks = qualifyExamMarks;
        this.residentialStatus = residentialStatus;
        this.yearOfEngg = yearOfEngg;
    }
    public Student() {}

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getQualifyExamMarks() {
        return qualifyExamMarks;
    }

    public void setQualifyExamMarks(float qualifyExamMarks) {
        this.qualifyExamMarks = qualifyExamMarks;
    }

    public char getResidentialStatus() {
        return residentialStatus;
    }

    public void setResidentialStatus(char residentialStatus) {
        this.residentialStatus = residentialStatus;
    }

    public int getYearOfEngg() {
        return yearOfEngg;
    }

    public void setYearOfEngg(int yearOfEngg) {
        this.yearOfEngg = yearOfEngg;
    }
    public String getResidentalStatusWord(char letter) {
        String status="";
        if(letter == 'D' || letter== 'H') {
            status = (letter == 'D') ? "Day Scholar" : "Hosteller";
        }
        return status;
    }
}
public class StudentTester {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Student s=new Student();
        System.out.println("Enter your student ID: ");
        s.setStudentId(input.nextInt());
        System.out.println("Enter your student name: ");
        s.setName(input.next());
        System.out.println("Enter your student qualify exam marks: ");
        s.setQualifyExamMarks(input.nextFloat());
        System.out.println("Enter your student residential status: ");
        s.setResidentialStatus(input.next().charAt(0));
        System.out.println("Enter your student year of engg: ");
        s.setYearOfEngg(input.nextInt());
        System.out.print("Student ID : "+s.getStudentId()+"\nStudent Name:"+s.getName()+"\nQualifying Marks:"+s.getQualifyExamMarks()+"\nYear of Engineering:"+s.getYearOfEngg()+"\nResidental Status:"+s.getResidentalStatusWord(s.getResidentialStatus()));




    }
}

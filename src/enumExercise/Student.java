package enumExercise;

import java.util.Scanner;

enum Grades{
    A,B,C,D,E
}
public class Student {

    int studentID;
    String name;
    Grades grade;
    int scholarshipAmount;
    int totalMarks;
    Student(int studentID, String name,int totalMarks) {
        this.studentID = studentID;
        this.name = name;
        this.totalMarks = totalMarks;
    }

  void   calculateGrade(){
        if(totalMarks>=250){
            grade=Grades.A;
        }
        else if(totalMarks>=200 && totalMarks<250){
            grade=Grades.B;
        }
        else if(totalMarks>=175 && totalMarks<200){
            grade=Grades.C;
        }
        else if(totalMarks>=150 && totalMarks<175){
            grade=Grades.D;
        }
        else{
            grade=Grades.E;
        }
    }
    void  calculateScholarshipAmount(){
        switch(grade){
            case A:
                scholarshipAmount=5000;
                break;
                case B:
                    scholarshipAmount=4000;
                    break;
                    case C:
                        scholarshipAmount=3000;
                        break;
                        case D:
                            scholarshipAmount=2000;
                            break;
            default:
                scholarshipAmount=0;
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Student ID");
        int studentID=sc.nextInt();
        System.out.println("Enter Student Name");
        String name=sc.next();
        System.out.println("Enter Total Marks");
        int totalMarks=sc.nextInt();
        Student student=new Student(studentID,name,totalMarks);
        student.calculateGrade();
        student.calculateScholarshipAmount();
        System.out.println("Student Details:");
        System.out.println("Student Id:"+student.studentID+"\nStudent Name:"+student.name+"\nStudent Grade :"+student.grade+"\nScholarship amount:"+student.scholarshipAmount);
    }
}


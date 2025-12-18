import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc= new Scanner(System.in);
        StudentService studentService = new StudentService();
        while (true) {
            System.out.println("====== STUDENT EXAM SYSTEM ======\n" +
                    "1. Add student\n" +
                    "2. Add exam to student\n" +
                    "3. Show all students\n" +
                    "4. Show pass/fail status\n" +
                    "5. Show top student\n"+
                    "0. Exit\n" +

                    "Choose option:");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 0) {
                break;
            }
            if (choice == 1) {
                System.out.println("Enter student name:");
                String name= sc.nextLine();
                studentService.addStudent(name);
            } else if (choice==2) {
                System.out.println("Enter student id");
                int id= sc.nextInt();
                sc.nextLine();
                System.out.println("Enter subject name:");
                String subjectName= sc.nextLine();
                System.out.println("Enter exam score:");
                Double score= sc.nextDouble();

                Student student= studentService.findStudentById(id);
                Exam exam= new Exam(subjectName, score);
                student.addExam(exam);
            }else if(choice==3) {
                System.out.println(studentService.students);
            }else if(choice==4) {
                studentService.printStudentsWithStatus();
            }else if(choice==5) {
                Student student= studentService.findTopStudent();
                System.out.println(student.toString());
            }
        }
        System.out.println(studentService.students);

    }
}
package university;

import java.util.List;
import java.util.Scanner;

public class UniversityConsole {

    private final University university;
    private final Scanner input;

    public UniversityConsole(University university, Scanner input) {
        this.university = university;
        this.input = input;
    }

/*  1  List students
    2  List courses
    3  Enrol a student on a course
    4  Withdraw a student from a course
    5  Show a student's transcript
    0  Quit
*/

    public void run() {
        boolean running = true;

        do {
            this.printMenu();
            int userInput = this.input.nextInt();

            switch (userInput) {
                case 1: {
                    List<Student> studentList = this.university.getStudents();
                    for (Student s : studentList) {
                        System.out.println(s);
                    }
                    break;
                }

                case 2: {
                    List<Course> courseList = this.university.getCourses();
                    for (Course c : courseList) {
                        System.out.println(c);
                    }
                    break;
                }

                case 3: {
                    System.out.println("Insert student ID: ");
                    String studentId = this.input.next();

                    System.out.println("Insert course code: ");
                    String courseCode = this.input.next();

                    if (this.university.enrol(studentId, courseCode)) {
                        System.out.println("Student " + studentId + " enrolled on " + courseCode + ".");
                    } else {
                        System.out.println("Could not enrol student " + studentId + " on " + courseCode + ".");
                    }
                    break;
                }

                case 4: {
                    System.out.println("Insert student ID: ");
                    String studentId = this.input.next();

                    System.out.println("Insert course code: ");
                    String courseCode = this.input.next();

                    if (this.university.withdraw(studentId, courseCode)) {
                        System.out.println("Student " + studentId + " withdrawn from " + courseCode + ".");
                    } else {
                        System.out.println("Student " + studentId + " is not enrolled on " + courseCode + ".");
                    }
                    break;
                }

                case 5: {
                    System.out.println("Insert student ID: ");
                    String studentId = this.input.next();

                    Student student = this.university.findStudent(studentId);
                    if (student == null) {
                        System.out.println("No student with ID " + studentId + ".");
                        break;
                    }

                     System.out.println("Transcript for " + student.getName());
                     for (Course c : student.getCourses()) {
                         System.out.println("  " + c);
                      }
                     break;
                }

                case 0: {
                    System.out.println("Goodbye.");
                    running = false;
                    break;
                }

                 default: {
                    System.out.println("Unknown option.");
                    break;
                }
            }
            System.out.println();

        } while (running);
    } 

    public void printMenu() {
        System.out.println("1. List students");
        System.out.println("2. List courses");
        System.out.println("3. Enrol a student on a course");
        System.out.println("4. Withdraw a student from a course");
        System.out.println("5. Show a student's transcript");
        System.out.println("0. Quit");
    }
}
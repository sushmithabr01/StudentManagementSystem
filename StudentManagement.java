import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Scanner;

public class StudentManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> studentNames = new ArrayList<>();
        ArrayList<Integer> studentMarks = new ArrayList<>();
        LinkedList<String> attendance = new LinkedList<>();

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student Marks");
            System.out.println("5. Remove Student");
            System.out.println("6. Add Student Attendance");
            System.out.println("7. Display Attendance");
            System.out.println("8. Remove Attendance");
            System.out.println("9. Display Student Statistics");
            System.out.println("10. Sort Student Names");
            System.out.println("11. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Student Name: ");
                    String name = sc.next();

                    System.out.print("Enter Student Marks: ");
                    int marks = sc.nextInt();

                    if (marks >= 0 && marks <= 100) {
                        studentNames.add(name);
                        studentMarks.add(marks);
                        System.out.println("Student Added Successfully!");
                    } else {
                        System.out.println("Invalid Marks!");
                    }
                    break;

                case 2:
                    if (studentNames.isEmpty()) {
                        System.out.println("No Student Records Found!");
                    } else {
                        System.out.println("Student Name\tMarks");

                        for (int i = 0; i < studentNames.size(); i++) {
                            System.out.println(studentNames.get(i) + "\t\t"
                                    + studentMarks.get(i));
                        }

                        System.out.println("Total Students: "
                                + studentNames.size());
                    }
                    break;

                case 3:
                    System.out.print("Enter Student Name: ");
                    String search = sc.next();

                    int index = studentNames.indexOf(search);

                    if (studentNames.contains(search)) {
                        System.out.println("Student Found!");
                        System.out.println("Name: " + studentNames.get(index));
                        System.out.println("Marks: " + studentMarks.get(index));
                    } else {
                        System.out.println("Student Not Found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Student Name: ");
                    String update = sc.next();

                    int updateIndex = studentNames.indexOf(update);

                    if (updateIndex != -1) {
                        System.out.print("Enter New Marks: ");
                        int newMarks = sc.nextInt();

                        if (newMarks >= 0 && newMarks <= 100) {
                            studentMarks.set(updateIndex, newMarks);
                            System.out.println("Marks Updated Successfully!");
                        } else {
                            System.out.println("Invalid Marks!");
                        }
                    } else {
                        System.out.println("Student Not Found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter Student Name: ");
                    String remove = sc.next();

                    int removeIndex = studentNames.indexOf(remove);

                    if (removeIndex != -1) {
                        studentNames.remove(removeIndex);
                        studentMarks.remove(removeIndex);
                        System.out.println("Student Removed Successfully!");
                    } else {
                        System.out.println("Student Not Found!");
                    }
                    break;

                case 6:
                    System.out.print("Enter Student Name: ");
                    String present = sc.next();

                    if (studentNames.contains(present)) {
                        System.out.println("1. Add at Beginning");
                        System.out.println("2. Add at End");
                        System.out.print("Enter Your Choice: ");
                        int attendanceChoice = sc.nextInt();

                        if (attendanceChoice == 1) {
                            attendance.addFirst(present);
                            System.out.println("Attendance Added!");
                        } else if (attendanceChoice == 2) {
                            attendance.addLast(present);
                            System.out.println("Attendance Added!");
                        } else {
                            System.out.println("Invalid Choice!");
                        }
                    } else {
                        System.out.println("Student Not Found!");
                    }
                    break;

                case 7:
                    if (attendance.isEmpty()) {
                        System.out.println("No Attendance Records!");
                    } else {
                        for (int i = 0; i < attendance.size(); i++) {
                            System.out.println(attendance.get(i));
                        }
                        System.out.println("Total Present Students: "
                                + attendance.size());
                    }
                    break;

                case 8:
                    System.out.print("Enter Student Name: ");
                    String absent = sc.next();

                    if (attendance.contains(absent)) {
                        attendance.remove(absent);
                        System.out.println("Attendance Removed Successfully!");
                    } else {
                        System.out.println("Student Not Found in Attendance!");
                    }
                    break;

                case 9:
                    if (studentMarks.isEmpty()) {
                        System.out.println("No Student Records Found!");
                    } else {
                        int highest = Collections.max(studentMarks);
                        int lowest = Collections.min(studentMarks);
                        int total = 0;
                        int above75 = 0;

                        for (int i = 0; i < studentMarks.size(); i++) {
                            total = total + studentMarks.get(i);

                            if (studentMarks.get(i) > 75) {
                                above75++;
                            }
                        }

                        double average = (double) total / studentMarks.size();

                        System.out.println("Total Students: "
                                + studentMarks.size());
                        System.out.println("Highest Marks: " + highest);
                        System.out.println("Lowest Marks: " + lowest);
                        System.out.println("Average Marks: " + average);
                        System.out.println("Students Above 75: " + above75);
                    }
                    break;

                case 10:
                    if (studentNames.isEmpty()) {
                        System.out.println("No Student Records Found!");
                    } else {
                        Collections.sort(studentNames);
                        System.out.println("Alphabetical Order: " + studentNames);

                        Collections.reverse(studentNames);
                        System.out.println("Reverse Order: " + studentNames);

                        Collections.reverse(studentNames);
                    }
                    break;

                case 11:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 11);

        sc.close();
    }
}

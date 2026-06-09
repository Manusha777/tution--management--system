import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Scanner;
/*
 * This is simple console based student management system.
 * It allows users to:
 *  -Add students
 *  -Mark Attendance
 *  -Record Fee Payment
 *  -Search,Display,Delete Students
 */

public class Student_Management_System {
//Stores all information related to a student

    static class Student {
        private final int id;
        private final String name;
        private String status;
        private LocalDate AttendanceDate;
        private LocalDate PaymentDate;
        private double amount;


        Student(String name, int id) {
            this.id = id;
            this.name = name;

        }

        // Getters for student ID,Name
        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        //Setters for student status(absent/present),Attendance date,Amount,Payment Date
        public void setStatus(String status) {
            this.status = status;
        }

        public void setAttendanceDate(LocalDate AttendanceDate) {
            this.AttendanceDate = AttendanceDate;
        }

        public void setAmount(double amount) {
            this.amount = amount;
        }


        public void setPaymentDate(LocalDate PaymentDate) {
            this.PaymentDate = PaymentDate;
        }


        // Converts student object into formatted string Used when displaying student records

        public String toString() {
            return String.format(
                    "%-15s %-8d %-10s %-18s  %-10.2f %-20s",
                    name,
                    id,
                    status == null ? "-" : status,
                    AttendanceDate == null ? "-" : AttendanceDate,
                    amount,
                    PaymentDate == null ? "-" : PaymentDate);

        }
    }


    // ArrayList to store all student objects
    static List<Student> C = new ArrayList<>();

    //Main Method,Handles login authentication
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Student Management System\n___________________________________________");


        int i = 1;
        while (i <= 3) {

            try {
                System.out.print("Enter password:");
                int password = scanner.nextInt();
                scanner.nextLine();

                System.out.print("Enter Username: ");
                String username = scanner.nextLine();


                if (username.equals("admin") && (password == 1234)) {
                    menu(scanner);
                    break;

                } else {
                    System.out.println("Please try again");
                }


            } catch (Exception e) {
                System.out.println("Invalid input!");
                scanner.nextLine();

            }


            i++;

        }
        System.out.println("All Attempts Are Failed! ");
    }
    // Display Menu for Users and let users choose
    public static void menu(Scanner scanner) {


        System.out.println();
        System.out.println("--------Menu--------");
        System.out.println("1.Add Student");
        System.out.println("2.Mark Attendance");
        System.out.println("3.Record Fee Payment");
        System.out.println("4.Search students");
        System.out.println("5.Display students");
        System.out.println("6.Delete Student");
        System.out.println("7.Exit");
        System.out.print("\nEnter Your Choice:");

        int Choice;
        Choice = scanner.nextInt();
        try {
            switch (Choice) {

                case 1:
                    Add_Students(scanner);
                    break;
                case 2:
                    Mark_attendance(scanner);
                    break;

                case 3:
                    Record_fee_payment(scanner);
                    break;

                case 4:
                    Search_students(scanner);
                    break;

                case 5:
                    Display_students(scanner);
                    break;

                case 6:
                    Delete_Student(scanner);
                    break;

                case 7:
                    System.out.println("Exiting....");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Try Again! Invalid Input!");
                    menu(scanner);
                    break;

            }
        } catch (Exception e) {
            System.out.println("Invalid Input!Please Choose Number Between 1-7");
            scanner.nextLine();
            menu(scanner);
        }


    }

    //Add new students to the system
    public static void Add_Students(Scanner scanner) {
        System.out.println("\n-----Add Students-----");

        System.out.print("How Many Students Are Going To Add:");
        int add = scanner.nextInt();


        int i = 1;
        while (add >= i) {
            try {
                boolean exist = false;

                System.out.print("1.Enter Student Id:");
                int id = scanner.nextInt();
                scanner.nextLine();


                ListIterator<Student> li = C.listIterator();
                while (li.hasNext()) {
                    Student s = li.next();

// Check for duplicate student ID
                    if (s.getId() == id) {
                        System.out.println("Student With This Id Number Already Exist!");
                        exist = true;
                        menu(scanner);
                        break;

                    }
                }

// Add student if ID does not exist
                if (!exist) {

                    System.out.print("2.Enter Student Name:");
                    String name = scanner.nextLine();

                    C.add(new Student(name, id));
                }

            } catch (Exception e) {
                System.out.println("Invalid Input!Please Enter Valid Input!");
                scanner.nextLine();
                menu(scanner);
            }

            i++;
        }
        System.out.println("Student/Students Are Added Successfully!");
        menu(scanner);
    }

    // Mark Student Attendance
    public static void Mark_attendance(Scanner scanner) {

        System.out.println("\n-----Mark Attendance-----");

        boolean marked = false;
        System.out.print("1.Enter Student Id:");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("2.Enter Student Name:");
        String name = scanner.nextLine();


        ListIterator<Student> li = C.listIterator();

        while (li.hasNext()) {
            Student s = li.next();

            if (s.getId() == id && s.getName().equals(name)) {

                System.out.print("3.Present/Absent:");
                String status = scanner.nextLine();

                LocalDate AttendanceDate = LocalDate.now();
                s.setStatus(status);
                s.setAttendanceDate(AttendanceDate);

                System.out.println("Student Marked Successfully!");
                marked = true;
                break;

            }
        }
        if (!marked) {
            System.out.println("Record Not Found");

        }
        menu(scanner);
    }

    //Record Fee Payment details
    public static void Record_fee_payment(Scanner scanner) {
        System.out.println("\n-----Record fee payment-----");

        boolean found = false;

        System.out.print("1.Enter Student Id:");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("2.Enter Student Name:");
        String name = scanner.nextLine();

        ListIterator<Student> li = C.listIterator();
        while (li.hasNext()) {
            Student s = li.next();


            if (s.getId() == id && s.getName().equals(name)) {

                System.out.print("3.Enter Fee Amount:");
                double amount = scanner.nextDouble();
                scanner.nextLine();

                s.setAmount(amount);
                LocalDate PaymentDate = LocalDate.now();
                s.setPaymentDate(PaymentDate);
                found = true;
                break;

            }}


        if (!found) {
            System.out.println("Record Not Found");
        } else {
            System.out.println("Record Updated Successfully");
        }



        menu(scanner);
    }




    //Search student details using ID and Name
    public static void Search_students(Scanner scanner) {
        System.out.println("\n-----Search Students-----");

        boolean found = false;
        System.out.print("1.Enter Student Id:");
        int id = scanner.nextInt(); scanner.nextLine();

        System.out.print("2.Enter Student Name:");
        String name = scanner.nextLine();


        for (Student s : C) {
            if(s.getId()==id && s.getName().equals(name)){
                System.out.printf(
                        "%-15s %-8s %-10s %-18s  %-10s  %-20s%n",
                        "Name", "ID", "Status", "Attendance Date","Amount","Payment Date"

                );
                System.out.println("-------------------------------------------------------------------------------------");
                System.out.println(s);
                System.out.println("-------------------------------------------------------------------------------------");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.print("Record Not Found");

        }
        menu(scanner);
    }



    //Display All Student Records
    public static void Display_students(Scanner scanner) {

        System.out.println("\n-----Display Students-----");

        System.out.println(" ");
        System.out.printf(
                "%-15s %-8s %-10s %-18s  %-10s  %-20s%n",
                "Name", "ID", "Status", "Attendance Date","Amount","Payment Date"

        );

        System.out.println("-------------------------------------------------------------------------------------");

        for (Student s : C) {
            System.out.println(s);
            System.out.println("-------------------------------------------------------------------------------------");
        }

        menu(scanner);
    }



    public static void Delete_Student(Scanner scanner) {

        System.out.println("\n-----Delete Students-----");

        boolean found = false;
        System.out.print("1.Enter Student Id:");
        int id = scanner.nextInt();scanner.nextLine();

        System.out.print("2.Enter Student name:");
        String name = scanner.nextLine();

        ListIterator<Student> li = C.listIterator();

        while (li.hasNext()){
            Student s= li.next();
            if(s.getId()==id && s.getName().equals(name)){
                li.remove();
                found=true;
            }
        }


        if (!found) {
            System.out.println("Record Not Found");
        } else {
            System.out.println("Record Deleted Successfully");

        }

        menu(scanner);

    }
}


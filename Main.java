import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    // ---------------- BOOK CLASS ----------------
    static class Book {
        int id;
        String title;
        String author;
        boolean issued;
        int issuedToStudentId;

        Book(int id, String title, String author) {
            this.id = id;
            this.title = title;
            this.author = author;
            this.issued = false;
            this.issuedToStudentId = -1;
        }
    }

    // ---------------- STUDENT CLASS ----------------
    static class Student {
        int id;
        String name;
        String department;

        Student(int id, String name, String department) {
            this.id = id;
            this.name = name;
            this.department = department;
        }
    }

    // ---------------- LIBRARY DATA ----------------
    static ArrayList<Book> books = new ArrayList<>();
    static ArrayList<Student> students = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    // ---------------- ADD BOOK ----------------
    static void addBook() {
        System.out.println("\n===== ADD BOOK =====");

        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Book Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Author Name: ");
        String author = sc.nextLine();

        books.add(new Book(id, title, author));

        System.out.println("Book added successfully!");
    }

    // ---------------- VIEW BOOKS ----------------
    static void viewBooks() {
        System.out.println("\n===== BOOK LIST =====");

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        System.out.printf("%-10s %-30s %-25s %-15s%n",
                "Book ID", "Title", "Author", "Status");

        System.out.println("--------------------------------------------------------------------------");

        for (Book b : books) {
            String status;

            if (b.issued) {
                status = "Issued";
            } else {
                status = "Available";
            }

            System.out.printf("%-10d %-30s %-25s %-15s%n",
                    b.id, b.title, b.author, status);
        }
    }

    // ---------------- SEARCH BOOK ----------------
    static void searchBook() {
        System.out.println("\n===== SEARCH BOOK =====");

        sc.nextLine();

        System.out.print("Enter book title or author: ");
        String search = sc.nextLine().toLowerCase();

        boolean found = false;

        for (Book b : books) {

            if (b.title.toLowerCase().contains(search)
                    || b.author.toLowerCase().contains(search)) {

                System.out.println("\nBook ID : " + b.id);
                System.out.println("Title   : " + b.title);
                System.out.println("Author  : " + b.author);
                System.out.println("Status  : "
                        + (b.issued ? "Issued" : "Available"));

                found = true;
            }
        }

        if (!found) {
            System.out.println("Book not found.");
        }
    }

    // ---------------- ADD STUDENT ----------------
    static void addStudent() {
        System.out.println("\n===== ADD STUDENT =====");

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        students.add(new Student(id, name, department));

        System.out.println("Student added successfully!");
    }

    // ---------------- VIEW STUDENTS ----------------
    static void viewStudents() {
        System.out.println("\n===== STUDENT LIST =====");

        if (students.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }

        System.out.printf("%-15s %-25s %-20s%n",
                "Student ID", "Name", "Department");

        System.out.println("------------------------------------------------------------");

        for (Student s : students) {
            System.out.printf("%-15d %-25s %-20s%n",
                    s.id, s.name, s.department);
        }
    }

    // ---------------- ISSUE BOOK ----------------
    static void issueBook() {
        System.out.println("\n===== ISSUE BOOK =====");

        System.out.print("Enter Book ID: ");
        int bookId = sc.nextInt();

        System.out.print("Enter Student ID: ");
        int studentId = sc.nextInt();

        Book selectedBook = null;
        Student selectedStudent = null;

        // Find book
        for (Book b : books) {
            if (b.id == bookId) {
                selectedBook = b;
                break;
            }
        }

        // Find student
        for (Student s : students) {
            if (s.id == studentId) {
                selectedStudent = s;
                break;
            }
        }

        if (selectedBook == null) {
            System.out.println("Book not found.");
            return;
        }

        if (selectedStudent == null) {
            System.out.println("Student not found.");
            return;
        }

        if (selectedBook.issued) {
            System.out.println("Book is already issued.");
            return;
        }

        selectedBook.issued = true;
        selectedBook.issuedToStudentId = studentId;

        System.out.println("Book issued successfully!");
        System.out.println("Book: " + selectedBook.title);
        System.out.println("Student: " + selectedStudent.name);
    }

    // ---------------- RETURN BOOK ----------------
    static void returnBook() {
        System.out.println("\n===== RETURN BOOK =====");

        System.out.print("Enter Book ID: ");
        int bookId = sc.nextInt();

        Book selectedBook = null;

        for (Book b : books) {
            if (b.id == bookId) {
                selectedBook = b;
                break;
            }
        }

        if (selectedBook == null) {
            System.out.println("Book not found.");
            return;
        }

        if (!selectedBook.issued) {
            System.out.println("This book is not currently issued.");
            return;
        }

        System.out.print("Enter number of late days: ");
        int lateDays = sc.nextInt();

        int finePerDay = 2;
        int fine = lateDays * finePerDay;

        selectedBook.issued = false;
        selectedBook.issuedToStudentId = -1;

        System.out.println("\nBook returned successfully!");

        if (fine > 0) {
            System.out.println("Late days : " + lateDays);
            System.out.println("Fine      : $" + fine);
        } else {
            System.out.println("No fine.");
        }
    }

    // ---------------- MAIN METHOD ----------------
    public static void main(String[] args) {

        // Sample books
        books.add(new Book(101, "Java Programming", "James Gosling"));
        books.add(new Book(102, "Python Basics", "Guido van Rossum"));
        books.add(new Book(103, "Database Management", "Raghu Ramakrishnan"));

        // Sample students
        students.add(new Student(1, "Boomika", "AI & Data Science"));
        students.add(new Student(2, "Anu", "Computer Science"));

        int choice;

        do {

            System.out.println("\n");
            System.out.println("==============================================");
            System.out.println("       LIBRARY MANAGEMENT SYSTEM");
            System.out.println("==============================================");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Add Student");
            System.out.println("5. View Students");
            System.out.println("6. Issue Book");
            System.out.println("7. Return Book");
            System.out.println("8. Exit");
            System.out.println("==============================================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addBook();
                    break;

                case 2:
                    viewBooks();
                    break;

                case 3:
                    searchBook();
                    break;

                case 4:
                    addStudent();
                    break;

                case 5:
                    viewStudents();
                    break;

                case 6:
                    issueBook();
                    break;

                case 7:
                    returnBook();
                    break;

                case 8:
                    System.out.println("\nThank you for using Library Management System!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 8);

        sc.close();
    }
}
import java.util.ArrayList;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;


public class StudentManagement {

    static ArrayList<Student> Students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        while (true) {

            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewAll();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

   static void addStudent() {
	   
	   
        System.out.print("Enter Roll No: ");
        int rollno = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Year: ");
        int year = sc.nextInt();

        String query= "INSERT INTO students VALUES("+rollno+",'"+name+"','"+department+"',"+year+")";
        DBUtils.executeQuery(query);

        Students.add(new Student(rollno, name, department, year));
        System.out.println("Student added successfully!");
    }
   
   
   static void viewAll() {

        if (Students.isEmpty()) {
            System.out.println("No students found.");
            return;
            }
        System.out.println("Roll NO | Name  | Department |Year|");
		System.out.println("-------------------------------------------------\n");
        for (Student s : Students) {
            s.display();
            }
        }
   
   
   static void searchStudent() {

        System.out.print("Enter Roll No to search: ");
        int roll = sc.nextInt();

        for (Student s : Students) {
            if (s.rollno == roll) {
            	System.out.println("\n Student found:");
                s.display();
                return;
            }
        }
        System.out.println("Student not found.");
    }

   
   static void updateStudent() {
	   System.out.print("\n  Update Student ");
	   System.out.print("Enter Roll No to update: ");
       int roll = sc.nextInt();
       
       for (Student s : Students) {
    	   if (s.rollno == roll) {
    		   sc.nextLine();
    		   
               System.out.print("Enter new Name: ");
               s.name = sc.nextLine();
              
               System.out.print("Enter new Department: ");
               s.department = sc.nextLine();

               System.out.print("Enter new Year: ");
               s.year = sc.nextInt();

               System.out.println("Student updated successfully!");
               return;
            }
        }

        System.out.println("Student not found.");
    }

   static void deleteStudent() {

       System.out.println("Delete student"); 
	   System.out.print("Enter Roll No to delete: ");
        int roll = sc.nextInt();

        for (Student s : Students) {
        	if (s.rollno == roll) {
        		Students.remove(s);
                System.out.println("Student deleted successfully!");
                return;
            }
        }

        System.out.println("Student not found.");
    }




static void saveToFile() {
	try {
		BufferedWriter bw = new BufferedWriter(new FileWriter("students.txt"));
		for (Student s : Students) {
			bw.write(s.rollno + "," + s.name + "," + s.department + "," + s.year);
            bw.newLine();
        }
        bw.close();
    } 
	catch (IOException e) {
		System.out.println("Error saving file.");
    }
}


static void loadFromDB() {
	Students.clear();
	try {
		ResultSet rs=DBUtils.executeQueryGetResult("SELECT * FROM students");
		
		while (rs.next()) {
			int rollno = rs.getInt("rollno");
			String name = rs.getString("name");
			String department = rs.getString("department");
			int year = rs.getInt("year");
			
			Students.add(new Student(rollno, name, department, year));
		    }
	    }
	catch(SQLException e) {
		e.printStackTrace();
	    }
	}




}


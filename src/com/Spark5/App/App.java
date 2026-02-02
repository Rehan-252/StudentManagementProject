package com.Spark5.App;

import java.sql.*;
import java.util.Scanner;

public class App {
    public static final String url = "jdbc:postgresql://localhost/studentmanagement";
    public static final String username = "root";
    public static final String password = "Rehan@2003";

    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        loadDriver();
        Connection connection = DriverManager.getConnection(url,username,password);
        Scanner in = new Scanner(System.in);

        while (true){
                System.out.println("===== PROGRAM START HERE =====");
                System.out.println("1: Add Student");
                System.out.println("2: Change Subject");
                System.out.println("3: Search Student");
                System.out.println("4: Delete Student");
                System.out.println("5: Exit");
                System.out.println("Enter your choice");
                int choice = in.nextInt();

            switch (choice){
                case 1:
                    System.out.println("Enter Student Roll Number ");
                    int rollNumAdd = in.nextInt();
                    in.nextLine();
                    System.out.println("Enter Student Name");
                    String name = in.nextLine();
                    System.out.println("Enter Student Subject");
                    String subject = in.nextLine();
                    int insertOutput = addStudent(rollNumAdd,name,subject,connection);
                    if(insertOutput > 0) System.out.println("Insert Successful");
                    else System.out.println("Insert Fail");
                    break;
                case 2:
                    System.out.println("Enter Student Roll Number For Update Subject");
                    int rollNumUpdate = in.nextInt();
                    in.nextLine();
                    System.out.println("Enter Subject Name");
                    String updateSub = in.nextLine();
                    int update = updateSubject(rollNumUpdate,updateSub,connection);
                    if(update > 0) System.out.println("Update Successful");
                    else System.out.println("Update Fail");
                    break;
                case 3:
                    System.out.println("Enter Search Roll Number");
                    int rollNumSearch = in.nextInt();
                    searchStudent(rollNumSearch,connection);
                    break;
                case 4:
                    System.out.println("Enter Delete Student Roll Number ");
                    int rollNumDelete = in.nextInt();
                    int deleteOutput = deleteStudent(rollNumDelete,connection);
                    if(deleteOutput > 0) System.out.println("Student Delete Successful");
                    else System.out.println("Student Deleted");
                    break;
                case 5:
                    System.out.print("Exit");
                    System.exit(0);
                default:
                    System.out.println("Enter valid input");
            }
        }

    }

    public static void loadDriver() throws ClassNotFoundException{
        try {
            Class.forName("org.postgresql.Driver");

        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            System.out.println("Driver Not Load Successfully");
        }
    }

    public static int addStudent(int rollnum, String name, String subject,Connection connection) throws SQLException {
        PreparedStatement ps = connection.prepareStatement("INSERT INTO student VALUES (?,?,?)");
        ps.setInt(1,rollnum);
        ps.setString(2,name);
        ps.setString(3,subject);

        return ps.executeUpdate();
    }

    public static int updateSubject (int rollnum, String updateSub, Connection connection) throws SQLException {
        PreparedStatement pr = connection.prepareStatement("UPDATE student set std_sub = ? where stu_roll = ?");
        pr.setString(1, updateSub);
        pr.setInt(2,rollnum);

        return pr.executeUpdate();
    }

    public static void searchStudent(int rollnum,Connection connection) throws SQLException {
        PreparedStatement pr = connection.prepareStatement("SELECT * FROM student WHERE stu_roll = ?");
        pr.setInt(1,rollnum);
        ResultSet rs = pr.executeQuery();

        if (rs.next()) System.out.println("Roll Number " + rs.getInt(1) + " | Name " + rs.getString(2) + " | Subject " + rs.getString(3));
        else System.out.println("Student Not Found...");
    }

    public static int deleteStudent(int rollnum, Connection connection) throws SQLException {
        PreparedStatement pr = connection.prepareStatement("DELETE FROM student WHERE stu_roll = ?");
        pr.setInt(1,rollnum);
        return pr.executeUpdate();
    }
}

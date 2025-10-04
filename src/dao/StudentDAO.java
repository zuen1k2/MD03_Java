package dao;

import entity.Student;
import util.ConnectionDB;

import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    public static List<Student> getStudents() {
        Connection conn = null;
        CallableStatement callSt = null;
        List<Student> listStudents = null;
        try {
            conn = ConnectionDB.openConnection();
            callSt = conn.prepareCall("{call get_all_students()}");
            ResultSet rs = callSt.executeQuery();
            listStudents = new ArrayList<>();
            while (rs.next()) {
                Student student = new Student();
                student.setStudentId(rs.getInt("student_id"));
                student.setStudentName(rs.getString("student_name"));
                student.setStudentEmail(rs.getString("student_email"));
                student.setPhoneNumber(rs.getString("phone_number"));
                student.setRegisterDate(LocalDate.parse(rs.getString("register_date"),
                        DateTimeFormatter.ofPattern("yyyy-MM-dd")));
                student.setStatus(rs.getBoolean("status"));
                listStudents.add(student);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn, callSt);
        }
        return listStudents;
    }
    public static boolean addStudent(Student student) {
        Connection conn = null;
        CallableStatement callSt = null;
        boolean rs = false;
        try {
            conn = ConnectionDB.openConnection();
            callSt = conn.prepareCall("{call add_student(?,?,?,?,?)}");
            callSt.setString(1, student.getStudentName());
            callSt.setString(2, student.getStudentEmail());
            callSt.setString(3, student.getPhoneNumber());
            callSt.setDate(4, java.sql.Date.valueOf(student.getRegisterDate()));
            callSt.setBoolean(5, student.isStatus());
            callSt.executeUpdate();
            rs = true;
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            ConnectionDB.closeConnection(conn,callSt);
        }
        return rs;
    }
    public static boolean updateStudent(Student student) {
        Connection conn = null;
        CallableStatement callSt = null;
        boolean rs = false;
        try {
            conn = ConnectionDB.openConnection();
            callSt = conn.prepareCall("{call update_student(?,?,?,?,?,?)}");
            callSt.setInt(1, student.getStudentId());
            callSt.setString(2, student.getStudentName());
            callSt.setString(3, student.getStudentEmail());
            callSt.setString(4, student.getPhoneNumber());
            callSt.setDate(5, java.sql.Date.valueOf(student.getRegisterDate()));
            callSt.setBoolean(6, student.isStatus());

            callSt.executeUpdate();
            rs = true;
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            ConnectionDB.closeConnection(conn,callSt);
        }
        return rs;
    }
    public static boolean deleteStudent(int studentId) {
        Connection conn = null;
        CallableStatement callSt = null;
        boolean rs = false;
        try {
            conn = ConnectionDB.openConnection();
            callSt = conn.prepareCall("{call delete_student(?)}");
            callSt.setInt(1, studentId);
            callSt.executeUpdate();
            rs = true;
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            ConnectionDB.closeConnection(conn,callSt);
        }
        return rs;
    }
    public static Student findById(int studentId) {
        Connection conn = null;
        CallableStatement callSt = null;
        Student student = null;
        try {
            conn = ConnectionDB.openConnection();
            callSt = conn.prepareCall("{call find_student_by_id(?)}");
            callSt.setInt(1, studentId);
            ResultSet rs = callSt.executeQuery();
            if (rs.next()) {
                student = new Student();
                student.setStudentId(rs.getInt("student_id"));
                student.setStudentName(rs.getString("student_name"));
                student.setStudentEmail(rs.getString("student_email"));
                student.setPhoneNumber(rs.getString("phone_number"));
                student.setRegisterDate(LocalDate.parse(rs.getString("register_date"),
                        DateTimeFormatter.ofPattern("yyyy-MM-dd")));
                student.setStatus(rs.getBoolean("status"));
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            ConnectionDB.closeConnection(conn,callSt);
        }
        return student;
    }
    public static List<Student> findByName(String studentName) {
        Connection conn = null;
        CallableStatement callSt = null;
        List<Student> listStudents = null;
        try {
            conn = ConnectionDB.openConnection();
            callSt = conn.prepareCall("{call find_student_by_name(?)}");
            callSt.setString(1, studentName);
            ResultSet rs = callSt.executeQuery();
            listStudents = new ArrayList<>();
            while (rs.next()) {
                Student student = new Student();
                student.setStudentId(rs.getInt("student_id"));
                student.setStudentName(rs.getString("student_name"));
                student.setStudentEmail(rs.getString("student_email"));
                student.setPhoneNumber(rs.getString("phone_number"));
                student.setRegisterDate(LocalDate.parse(rs.getString("register_date"),
                        DateTimeFormatter.ofPattern("yyyy-MM-dd")));
                student.setStatus(rs.getBoolean("status"));
                listStudents.add(student);
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            ConnectionDB.closeConnection(conn,callSt);
        }
        return listStudents;
    }
    public static int checkEmailExist(String studentEmail) {
       Connection conn = null;
       CallableStatement callSt = null;
       int cntEmail = 0;
       try {
            conn = ConnectionDB.openConnection();
            callSt = conn.prepareCall("{call check_email_exist(?,?)}");
            callSt.setString(1, studentEmail);
            callSt.registerOutParameter(2, Types.INTEGER);
            callSt.execute();
            cntEmail = callSt.getInt(2);
       }catch (Exception e){
           e.printStackTrace();
       }finally {
           ConnectionDB.closeConnection(conn,callSt);
       }
       return cntEmail;
    }


    
}

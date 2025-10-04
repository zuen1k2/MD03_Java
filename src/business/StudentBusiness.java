package business;

import dao.StudentDAO;
import entity.Student;


import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class StudentBusiness {
    public static void displayListStudent() {
        List<Student> listStudents = StudentDAO.getStudents();
        listStudents.forEach(System.out::println);
    }

    public static void addStudent(Scanner scanner) {
        Student student = new Student();
        student.inputData(scanner);
        boolean result = StudentDAO.addStudent(student);
        if (result) {
            System.out.println("Them moi sinh vien thanh cong");
        } else {
            System.err.println("Co loi trong qua trinh them moi");
        }
    }

    public static void updateStudent(Scanner scanner) {
        System.out.println("Nhap vao ma sinh vien can cap nhat:");
        int studentId = Integer.parseInt(scanner.nextLine());
        Student student = StudentDAO.findById(studentId);
        if (student != null) {
            boolean isExist = true;
            do {
                System.out.println("1.Cap nhat ten sinh vien.");
                System.out.println("2.Cap nhat email sinh vien.");
                System.out.println("3.Cap nhat sdt sinh vien.");
                System.out.println("4.Cap nhat ngay dang ky sinh vien.");
                System.out.println("5.Cap nhat trang thai sinh vien.");
                System.out.println("6.Thoat");
                System.out.println("Lua chon cua ban:");
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        student.setStudentName(student.inputName(scanner));
                        break;
                    case 2:
                        student.setStudentEmail(student.inputEmail(scanner));
                        break;
                    case 3:
                        student.setPhoneNumber(student.inputPhone(scanner));
                        break;
                    case 4:
                        student.setRegisterDate(student.inputDate(scanner));
                        break;
                    case 5:
                        System.out.println("Trang thai moi cua sinh vien:");
                        student.setStatus(Boolean.parseBoolean(scanner.nextLine()));
                        break;
                    case 6:
                        isExist = false;
                        break;
                    default:
                        System.err.println("Vui long chon tu 1-6");

                }
            } while (isExist);
            boolean result = StudentDAO.updateStudent(student);
            if (result) {
                System.out.println("Cap nhat sinh vien thanh cong.");
            } else {
                System.err.println("Co loi trong qua trinh cap nhat.");
            }
        }else {
            System.err.println("Khong tim thay sinh vien voi ma SV la: " + studentId);
        }
    }
    public static void deleteStudent(Scanner scanner) {
        System.out.println("Nhap vao ma sinh vien can xoa:");
        int studentId = Integer.parseInt(scanner.nextLine());
       Student student = StudentDAO.findById(studentId);
       if (student != null) {
           boolean result = StudentDAO.deleteStudent(studentId);
           if (result) {
               System.out.println("Xoa sinh vien thanh cong.");
           }else {
               System.err.println("Co loi trong qua trinh xoa sinh vien.");
           }

       }else {
           System.err.println("Ma SV khong ton tai.");
       }
    }
    public static void findAllStudents(Scanner scanner) {
        System.out.println("Nhap vao ten sinh vien can tm kiem:");
        String nameSearch = scanner.nextLine();
        List<Student> students = StudentDAO.findByName(nameSearch);
       if (students.isEmpty()) {
           System.err.println("Khong tim thay ten sinh vien phu hop.");

       }else {
           System.out.println("Danh sach sinh vien tim thay la:");
           students.forEach(System.out::println);
       }
    }
    public static void sortStudentByDateDesc() {
        List<Student> listStudents = StudentDAO.getStudents();
        System.out.println("Danh sach sinh vien sap xep theo ngay giam dan la:");
        listStudents.stream().sorted(Comparator.comparing(Student::getRegisterDate).reversed()).forEach(System.out::println);
    }

}

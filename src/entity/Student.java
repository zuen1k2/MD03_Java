package entity;

import dao.StudentDAO;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Student {
    private int studentId;
    private String studentName;
    private String studentEmail;
    private String phoneNumber;
    private LocalDate registerDate;
    private boolean status;

    public Student() {
    }
    public Student(int studentId, String studentName, String studentEmail, String phoneNumber, LocalDate registerDate, boolean status) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.studentEmail = studentEmail;
        this.phoneNumber = phoneNumber;
        this.registerDate = registerDate;
        this.status = status;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public LocalDate getRegisterDate() {
        return registerDate;
    }

    public boolean isStatus() {
        return status;
    }

    public String getStudentEmail() {
        return studentEmail;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setRegisterDate(LocalDate registerDate) {
        this.registerDate = registerDate;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void setStudentEmail(String studentEmail) {
        this.studentEmail = studentEmail;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    @Override
    public String toString() {
        return String.format("Ma SV: %d - Ten SV: %s - Email: %s - Phone Number: %s\n"+ ""
              + "Ngay Dang ky: %s - Trang thai SV: %s", this.studentId, this.studentName,this.studentEmail,
                this.phoneNumber, this.registerDate, this.status);
    }
    public void inputData(Scanner scanner){
        this.studentName = inputName(scanner);
        this.studentEmail = inputEmail(scanner);
        this.phoneNumber = inputPhone(scanner);
        this.registerDate = inputDate(scanner);
        this.status = true;
    }
    public String inputName(Scanner scanner){
        System.out.println("Nhap vao ten sinh vien:");
        do {
            String name = scanner.nextLine();
            if (name.isBlank()){
                System.err.println("Ten sinh vien khong duoc de trong!");
            }else {
                return name;
            }

        }while (true);
    }
    public String inputEmail(Scanner scanner){
        System.out.println("Nhap vao email sinh vien:");
        do {
            String regexEmail =  "[A-Za-z0-9]{3,}@[A-Za-z0-9]{3,5}\\.[A-Za-z0-9]{2,4}";
            String email = scanner.nextLine();
            if (email.matches(regexEmail)){
                int cntEmail = StudentDAO.checkEmailExist(email);
                if (cntEmail > 0){
                    System.err.println("Email da ton tai");
                }else {
                    return email;
                }
            }else {
                System.err.println("Email khong dung dinh dang");
            }
        }while (true);
    }
    public String inputPhone(Scanner scanner){
        System.out.println("Nhap vao sdt sinh vien:");
        do {
            String regexPhone = "(09|03|07|08|05)[\\d]{8,9}";
            String phone = scanner.nextLine();
            if (phone.matches(regexPhone)){
                return phone;
            }else  {
                System.err.println("SDT phai bat dau la 09,03,07,08,05 va toi da 11 chu so.");
            }
        }while (true);
    }
    public LocalDate inputDate(Scanner scanner){
        System.out.println("Nhap vao ngay dang ky sinh vien:");
        do {
            String date = scanner.nextLine();
            if (date.isBlank()){
                System.err.println("Ngay dang ky sinh vien khong duoc de trong!");
            }else {
                return LocalDate.parse(date, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            }
        }while (true);

    }


}


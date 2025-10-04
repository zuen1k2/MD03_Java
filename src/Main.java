import business.StudentBusiness;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("**********STUDENT MANAGEMENT**********");
            System.out.println("1.Danh sach sinh vien");
            System.out.println("2.Them sinh vien");
            System.out.println("3.Cap nhat sinh vien");
            System.out.println("4.Xoa sinh vien");
            System.out.println("5.Tim kiem sinh vien theo ten");
            System.out.println("6.Sap xep sinh vien theo ngay dang ky");
            System.out.println("7.Thoat");
            System.out.print("Lua chon cua ban:");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    StudentBusiness.displayListStudent();
                    break;
                case 2:
                    StudentBusiness.addStudent(scanner);
                    break;
                case 3:
                    StudentBusiness.updateStudent(scanner);
                    break;
                case 4:
                    StudentBusiness.deleteStudent(scanner);
                    break;
                case 5:
                    StudentBusiness.findAllStudents(scanner);
                    break;
                case 6:
                    StudentBusiness.sortStudentByDateDesc();
                    break;
                    case 7:
                        System.exit(0);
                default:
                    System.err.println("Vui long chon tu 1-7");
            }


        } while (true);

    }
}

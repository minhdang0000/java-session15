package luyentap2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SubjectManager<Subject> manager = new SubjectManager<>();
        int choice = -1;

        while (choice != 0) {
            System.out.println("\n===== QUẢN LÝ MÔN HỌC =====");
            System.out.println("1. Hiển thị danh sách môn học");
            System.out.println("2. Thêm môn học");
            System.out.println("3. Xóa môn học");
            System.out.println("4. Tìm kiếm môn học theo tên");
            System.out.println("5. Lọc môn học theo tín chỉ (>3)");
            System.out.println("0. Thoát");
            System.out.print("Nhập lựa chọn của bạn: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số!");
                continue;
            }

            switch (choice) {
                case 1:
                    manager.displaySubjects();
                    break;

                case 2:
                    System.out.print("Nhập mã môn học (code): ");
                    String code = scanner.nextLine();

                    System.out.print("Nhập tên môn học (name): ");
                    String name = scanner.nextLine();

                    int credits = 0;
                    boolean validCredits = false;

                    while (!validCredits) {
                        System.out.print("Nhập số tín chỉ (credits): ");
                        try {
                            credits = Integer.parseInt(scanner.nextLine());
                            if (credits < 0 || credits > 10) {
                                throw new IllegalArgumentException("Số tín chỉ phải từ 0 đến 10. Vui lòng nhập lại!");
                            }
                            validCredits = true;
                        } catch (NumberFormatException e) {
                            System.out.println("Lỗi: Số tín chỉ phải là một số nguyên!");
                        } catch (IllegalArgumentException e) {
                            System.out.println("Lỗi: " + e.getMessage());
                        }
                    }

                    System.out.print("Nhập ngày bắt đầu (VD: dd/MM/yyyy): ");
                    String startDate = scanner.nextLine();

                    manager.addSubject(new Subject(code, name, credits, startDate));
                    break;

                case 3:
                    System.out.print("Nhập mã môn học cần xóa: ");
                    String deleteCode = scanner.nextLine();
                    manager.removeSubject(deleteCode);
                    break;

                case 4:
                    System.out.print("Nhập tên môn học cần tìm kiếm: ");
                    String searchName = scanner.nextLine();
                    manager.searchByName(searchName);
                    break;

                case 5:
                    manager.filterByCredits();
                    break;

                case 0:
                    System.out.println("Đã thoát chương trình.");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng thử lại!");
            }
        }
        scanner.close();
    }
}

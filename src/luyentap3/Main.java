package luyentap3;

import luyentap1.MovieManager;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ManagerShop manager = new ManagerShop();
        do {
            System.out.println("""
                    ==================== MENU ======================
                    1. Thêm sản phẩm
                    2. Xóa sản phẩm
                    3. Hiển thị sản phẩm
                    4. Tạo đơn hàng
                    5. Thêm sản phẩm vào đơn hàng
                    6. Hiển thị đơn hàng
                    0. Thoát
                    Nhập lựa chọn của bạn : 
                    """);
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1: {
                    manager.addProduct(scanner);
                    break;
                }
                case 2: {
                    manager.deleteProduct(scanner);
                    break;
                }
                case 3: {
                    manager.displayListProduct();
                    break;
                }
                case 4 : {
                    manager.addOrder(scanner);
                    break;
                }
                case 5: {
                    manager.addProductIntoOrder(scanner);
                    break;
                }
                case 6: {
                    manager.displayListOrder();
                    break;
                }
                case 0: {
                    System.exit(0);
                    break;
                }
                default: {
                    System.out.println("Lựa chọn không đúng");
                }
            }
        }while (true);
    }
}


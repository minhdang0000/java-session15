package luyentap1;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MovieManager manager = new MovieManager();
        do {
            System.out.println("""
                    ==================== Quản Lý Phim ======================
                    1. Thêm mới phim
                    2. Sửa Phim
                    3. Hiển thị danh sách phim
                    4. Xóa phim
                    5. Tìm kiếm phim theo tên
                    6. Lọc phim theo rating
                    7. Thoát
                    Nhập lựa chọn của bạn : 
                    """);
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1: {
                    manager.addMovie(scanner);
                    break;
                }
                case 2: {
                    manager.updateMovie(scanner);
                    break;
                }
                case 3: {
                    manager.display();
                    break;
                }
                case 4 : {
                    manager.deleteMovie(scanner);
                    break;
                }
                case 5: {
                    manager.searchByMovieName(scanner);
                    break;
                }
                case 6: {
                    manager.filterByRating(scanner);
                    break;
                }
                case 7: {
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

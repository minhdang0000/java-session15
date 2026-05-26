package luyentap1;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MovieManager {
    private ArrayList<Movie> movies = new ArrayList<>();

    public void addMovie(Scanner scanner) {
        int id ;
        String title , director ;
        LocalDate releaseDate;
        double rating ;
        do {
            try {
                id = GetInputData.getNumber(scanner,"Nhập id phim");
                boolean existed = false ;
                for (Movie movie : movies) {
                    if(movie.getId() == id){
                        existed = true;
                        System.out.println("Id phim đã tồn tại");
                        break;
                    }
                }
                if (!existed){
                    break;
                }
            }catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập vào số nguyên");
            }
        }while(true);

        title = GetInputData.getString(scanner,"Nhập tiêu đề phim :");
        director = GetInputData.getString(scanner,"Nhập tên đạo diễn :");

        releaseDate = GetInputData.getDate(scanner,"Nhập ngày ra mắt : ");
        rating = GetInputData.getDouble(scanner,"Nhập đánh giá phim : ");

        movies.add(new Movie(id, title, director, releaseDate, rating));
        System.out.println("Thêm mới phim thành công");
    }

    public void updateMovie(Scanner scanner) {
        int id = GetInputData.getNumber(scanner,"Nhập id phim muốn sửa : ");
        int index = findIndexById(id);
        if (index != -1){
            String title = GetInputData.getString(scanner,"Nhập tiêu đề phim :");
            String director = GetInputData.getString(scanner,"Nhập tên đạo diễn :");

            LocalDate releaseDate = GetInputData.getDate(scanner,"Nhập ngày ra mắt : ");
            double rating = GetInputData.getDouble(scanner,"Nhập đánh giá phim : ");
            movies.set(index,new Movie(id,title,director,releaseDate,rating));
        }else {
            System.out.println("Không tìm thấy phim có id như vậy !");
        }
    }

    public int findIndexById(int id){
        for(int i = 0 ; i < movies.size() ; i++){
            if (movies.get(i).getId() == id){
                return i;
            }
        }
        return -1;
    }

    public void display(){
        if(movies.isEmpty()){
            System.out.println("Danh sách phim trống : ");
            return;
        }
        System.out.println("Danh sách phim ");
        for (Movie movie : movies) {
            System.out.println(movie.toString());
        }
    }

    public void deleteMovie(Scanner scanner){
        int id = GetInputData.getNumber(scanner,"Nhập vào id phim muốn xóa : ");
        int index = findIndexById(id);
        if (index != -1){
            movies.remove(index);
        }else {
            System.out.println("Không tìm thấy phim có id như vậy");
        }
    }

    public void searchByMovieName(Scanner scanner){
        String searchName = GetInputData.getString(scanner,"Nhập tiêu đề phim muốn tìm : ");
        boolean found = false ;
        for (Movie movie : movies) {
            if(movie.getTitle().contains(searchName)){
                found = true;
                System.out.println(movie.toString());
            }
        }
        if (!found){
            System.out.println("Không tìm thấy phim có tiêu đề như vậy");
        }
    }

    public void filterByRating(Scanner scanner){
        double rating = GetInputData.getDouble(scanner,"Nhập vào rating tối thiểu để lọc phim : ");
        boolean found = false ;
        for (Movie movie : movies) {
            if (movie.getRating() >= rating){
                found = true;
                System.out.println(movie.toString());
            }
        }
        if (!found){
            System.out.println("Không có phim nào rating tooiis thiểu = " + rating);
        }
    }

}

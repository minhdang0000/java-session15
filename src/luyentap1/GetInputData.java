package luyentap1;


import java.time.LocalDate;
import java.util.Scanner;

public class GetInputData {
    public static int getNumber(Scanner scanner , String suggestion){
        do {
            try {
                return Integer.parseInt(getString(scanner, suggestion));
            }catch (Exception ex){
                System.out.println("Vui lòng nhập vào số nguyên");
            }
        }while(true);
    }

    public static double getDouble(Scanner scanner , String suggestion){
        do {
            try {
                return  Double.parseDouble(getString(scanner, suggestion));
            }catch (Exception ex){
                System.out.println("Vui lòng nhập số thực");
            }
        }while (true);
    }

    public static String getString(Scanner scanner , String suggestion){
        do {
            System.out.println(suggestion);
            String input = scanner.nextLine();
            if (!input.isEmpty()){
                return input;
            }
            System.out.println("Vui lòng không để trống");
        }while (true);
    }

    public static LocalDate getDate(Scanner scanner , String suggestion){
        do {
            try {
                String inputDate = getString(scanner, suggestion);
                return LocalDate.parse(inputDate);
            }catch (Exception e) {
                System.out.println("Vui lòng nhập đúng định dạng yyyy-MM-dd : ");
            }
        }while(true);
    }
}
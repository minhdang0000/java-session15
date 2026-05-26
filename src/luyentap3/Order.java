package luyentap3;

import luyentap1.GetInputData;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Order {
    private int id ;
    private List<Product> products = new ArrayList<>();

    public Order() {
    }

    public Order(int id, List<Product> products) {
        this.id = id;
        this.products = products;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public void addProduct(Scanner scanner , List<Product> products){
        for (Product product : products){
            System.out.println(product.toString());
        }
        int id = GetInputData.getNumber(scanner,"Nhập id sản phẩm muốn thêm : ");
        boolean found = false;
        for (Product product : products){
            if (product.getId() == id){
                found = true;
                this.products.add(product);
                System.out.println("Thêm sản phẩm vào đơn hàng thành công");
                break;
            }
        }
        if (!found){
            System.out.println("Không tìm thấy sản phẩm có id như vậy");
        }

    }

    public void calculatorTotalMoney(){
        double sumMoney = 0;
        for (Product product : products){
            sumMoney += product.getPrice();
        }
        System.out.println("Tổng tiền của đơn hàng là : " + sumMoney);
    }


}
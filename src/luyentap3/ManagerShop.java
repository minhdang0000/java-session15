package luyentap3;


import luyentap1.GetInputData;
import luyentap3.Order;
import luyentap3.Product;

import java.util.*;

public class ManagerShop {
    private List<Product> products = new ArrayList<>();
    private Map<String , Order> orders = new HashMap<>();

    public void addProduct(Scanner scanner){
        int productId = GetInputData.getNumber(scanner,"Nhập tên sản phẩm : ");
        String productName = GetInputData.getString(scanner,"Nhập tên sản phẩm : ");
        double price = GetInputData.getDouble(scanner,"Nhập giá sản phẩm : ") ;
        products.add(new Product(productId, productName, price));
        System.out.println("Thêm mới sản phẩm thành công");
    }

    public void deleteProduct(Scanner scanner){
        int id = GetInputData.getNumber(scanner,"Nhập vào id sản phẩm muốn xóa : ");
        boolean found = false;
        for (Product product : products){
            if (product.getId() == id){
                found = true;
                products.remove(product);
                System.out.println("Xóa sản phẩm thành công ");
                break;
            }
        }
        if (!found){
            System.out.println("Id sản phẩm không tồn tại");
        }
    }

    public void displayListProduct(){
        if (products.isEmpty()){
            System.out.println("Danh sách sản phẩm trống ");
            return;
        }
        System.out.println("Danh sách sản phẩm : ");
        for (Product product : products){
            System.out.println(product.toString());
        }
    }

    public void addOrder(Scanner scanner){
        String userId = GetInputData.getString(scanner,"Nhập mã người dùng : ");
        int id = GetInputData.getNumber(scanner,"Nhập vào mã đơn hàng : ");
        Order newOrder = new Order();
        newOrder.setId(id);
        orders.put(userId, newOrder);
        System.out.println("Thêm mới đơn hàng thành công");
    }

    public void addProductIntoOrder(Scanner scanner){
        String userId = GetInputData.getString(scanner,"Nhập user id để tìm hóa đơn : ");
        boolean found = false;
        for(Map.Entry<String, Order> order : orders.entrySet()){
            if(order.getKey().equals(userId)){
                found = true;
                order.getValue().addProduct(scanner,products);
                System.out.println("Thêm sản phẩm thành công");
            }
        }
        if (!found){
            System.out.println("Không tìm thấy hóa đơn của người dùng trên");
        }
    }

    public void displayListOrder(){
        if (orders.isEmpty()){
            System.out.println("Danh sách đơn hàng trống : ");
            return;
        }
        System.out.println("Danh sách đơn hàng");
        for (Map.Entry<String, Order> order : orders.entrySet()){
            System.out.println("User Id : " + order.getKey());
            for (Product product : order.getValue().getProducts()){
                System.out.println(product.toString());
            }
            order.getValue().calculatorTotalMoney();
        }
    }
}

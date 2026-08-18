package com.example.productmanagement;

import org.springframework.stereotype.Service;

import java.util.ArrayList;


@Service
public class ProductService {
    private final ArrayList<Product> products = new ArrayList<>();
    Product product = new Product(1,  "Laptop Dell", 1500.0);
    Product product2 = new Product(2, "Iphone 15", 999.0);
    Product product3 = new Product(3, "Tai nghe sony", 199.0);

    public ProductService() {
        products.add(product);
        products.add(product2);
        products.add(product3);
    }
    // PHƯƠNG THỨC LẤY RA TẤT CẢ SẢN PHẨM CÓ TRONG DANH SÁCH
    public ArrayList<Product>  getAllProduct() {
        return products;
    }

    // PHƯƠNG THỨC THÊM MOI 1 SẢN PHẨM
    public Product addProduct(Product product) {
        products.add(product);
        return product;
    }

    // PHƯƠNG THỨC CHỈNH SỬA THÔNG TIN 1 SẢN PHẨM THEO ID
    public Product updateProduct(int id, Product product) {
        for (Product p : products) {
            if (p.getId() == id) {
                p.setName(product.getName());
                p.setPrice(product.getPrice());
                return p;
            }
        }
        return null;
    }

    // PHƯƠNG THỨC XÓA 1 SẢN PHẨM KHỎI LIST XÓA THEO ID
    public boolean deleteProduct (int id) {
//        for (Product p : products) {
//            if (p.getId() == id) {
//                products.remove(p);
//            }
//        }
        return products.removeIf(p -> p.getId() == id);
    }

}

package com.zhulling.example.model;

/**
 * @Project Example_Spring
 * @Author Juling
 * @Description TODO
 * @Date 2020/9/4 01:25
 **/
public class Product {
    private String product_name;
    private Double product_price;

    public String getProduct_name() {
        return product_name;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public Double getProduct_price() {
        return product_price;
    }

    public void setProduct_price(Double product_price) {
        this.product_price = product_price;
    }

    @Override
    public String toString() {
        return "Product{" +
                "product_name='" + product_name + '\'' +
                ", product_price=" + product_price +
                '}';
    }
}

package com.demomvc.service;

import com.demomvc.model.Product;

import java.util.ArrayList;
import java.util.List;

public class ProductService implements IProductService<Product> {
    private List<Product> productList = new ArrayList<>();

    public ProductService() {
        productList.add(new Product(1, "Bánh mì", 7000, "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSy7Ywox2oul9-HXeX1J2QOlv7qB6kYSPDlzw&s"));
        productList.add(new Product(2, "Kẹo", 6000, "https://media.istockphoto.com/id/923865600/vi/anh/v%C3%B2ng-xo%C3%A1y-k%E1%BA%B9o-c%E1%BA%A7u-v%E1%BB%93ng-%C4%91%E1%BA%A7y-m%C3%A0u-s%E1%BA%AFc.jpg?s=612x612&w=0&k=20&c=NMzCnKW4vP03zFeJNB28my8PHS-yvBXUbmV7FB2JM4Q="));
    }

    @Override
    public void add(Product product) {
        productList.add(product);
    }

    @Override
    public List<Product> findAll() {
        return productList;
    }

    @Override
    public void edit(int id, Product product) {
        int index = findIndexById(id);
        productList.set(index, product);
    }

    @Override
    public void delete(int id) {
        int index = findIndexById(id);
        productList.remove(index);
    }

    @Override
    public int findIndexById(int id) {
        for (int i = 0; i < productList.size(); i++) {
            if (productList.get(i).getId() == id) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public Product findById(int id) {
        int index = findIndexById(id);
        return productList.get(index);
    }
}

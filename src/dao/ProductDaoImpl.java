package dao;

import model.Product;

import java.util.*;

public class ProductDaoImpl implements ProductDao {
    private final Map<String, Product> products = new HashMap<>();

    @Override
    public Product save(Product product) {
        products.put(product.getSku(), product);
        return product;
    }

    @Override
    public Optional<Product> findBySku(String sku) {
        return Optional.ofNullable(products.get(sku));
    }

    @Override
    public List<Product> findAll() {
        return List.copyOf(products.values());
    }

    @Override
    public boolean deleteBySku(String sku) {
        return products.remove(sku) != null;
    }
}

package service;

import dao.ProductDao;
import model.Product;

import java.util.List;

public class ProductServiceImpl implements ProductService {
    private final ProductDao productDao;

    public ProductServiceImpl(ProductDao productDao) {
        this.productDao = productDao;
    }

    @Override
    public Product create(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }

        if (product.getSku() == null || product.getSku().isBlank()) {
            throw new IllegalArgumentException("SKU cannot be null or blank.");
        }

        if (product.getName() == null || product.getName().isBlank()) {
            throw new IllegalArgumentException("Product name cannot be null or blank.");
        }

        if (product.getPrice() == null || product.getPrice() <= 0) {
            throw new IllegalArgumentException("Price cannot be null and must be greater than zero.");
        }

        if (product.getQuantity() < 0) {
            throw new IllegalArgumentException("Quantity cannot be less than zero.");
        }

        if (productDao.findBySku(product.getSku()).isPresent()) {
            throw new IllegalArgumentException("Product with this SKU already exists.");
        }

        return productDao.save(product);
    }

    @Override
    public Product getRequired(String sku) {
        if (sku == null || sku.isBlank()) {
            throw new IllegalArgumentException("SKU cannot be null or blank.");
        }

        return productDao.findBySku(sku).orElseThrow(() -> new IllegalArgumentException("Product with sku: " + sku + " not found."));
    }

    @Override
    public List<Product> list() {
        return productDao.findAll();
    }

    @Override
    public Product restock(String sku, int quantityToAdd) {
        if (quantityToAdd <= 0) {
            throw new IllegalArgumentException("Restock quantity must be greater than zero.");
        }

        Product product = getRequired(sku);
        product.setQuantity(quantityToAdd + product.getQuantity());

        return productDao.save(product);
    }

    @Override
    public Product purchase(String sku, int quantityToBuy) {
        if (quantityToBuy <= 0) {
            throw new IllegalArgumentException("Purchase quantity must be greater than zero.");
        }

        Product product = getRequired(sku);

        if (quantityToBuy > product.getQuantity()) {
            throw new IllegalArgumentException("Purchase exceeds available stock. Available: " + product.getQuantity());
        }

        product.setQuantity(product.getQuantity() - quantityToBuy);

        return productDao.save(product);
    }

    @Override
    public boolean delete(String sku) {
        if (sku == null || sku.isBlank()) {
            throw new IllegalArgumentException("SKU cannot be null or blank.");
        }

        return productDao.deleteBySku(sku);
    }
}

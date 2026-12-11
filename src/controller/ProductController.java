package controller;

import model.CreateProductRequest;
import model.Product;
import service.ProductService;

import java.util.List;

public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    public String handleCreate(CreateProductRequest request) {
        Product product = new Product(request.getSku(), request.getName(), request.getPrice(), request.getQuantity());

        return "Product created: " + productService.create(product);
    }

    public String handleGet(String sku) {
        Product product = productService.getRequired(sku);
        return "Product found: " + product;
    }

    public String handleList() {
        List<Product> products = productService.list();

        if (products.isEmpty()) {
            return "No products found.";
        }

        StringBuilder result = new StringBuilder("Product Listing:\n");

        for (Product product : products) {
            result.append(product).append("\n");
        }

        return result.toString();
    }

    public String handleRestock(String sku, int quantityToAdd) {
        Product product = productService.restock(sku, quantityToAdd);

        return "Restock successful. Added " + quantityToAdd + " books. Updated inventory: " + product.getQuantity();
    }

    public String handlePurchase(String sku, int quantityToBuy) {
        Product product = productService.purchase(sku, quantityToBuy);

        return "Purchase successful. Purchased " + quantityToBuy + " books. Remaining inventory: " + product.getQuantity();
    }

    public String handleDelete(String sku) {
        boolean deleted = productService.delete(sku);

        if (deleted) {
            return "Product with SKU " + sku + " was successfully deleted.";
        }

        return "Product with SKU " + sku + " was not found.";
    }
}

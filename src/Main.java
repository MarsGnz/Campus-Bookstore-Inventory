import controller.ProductController;
import dao.ProductDao;
import dao.ProductDaoImpl;
import model.CreateProductRequest;
import service.ProductService;
import service.ProductServiceImpl;

public class Main {

    public static void main(String[] args) {

        ProductDao productDao = new ProductDaoImpl();
        ProductService productService = new ProductServiceImpl(productDao);
        ProductController productController = new ProductController(productService);

        // Successful product creation.
        System.out.println("\nSuccessful product creation:");
        CreateProductRequest book1 = new CreateProductRequest("B101","Harry Potter",9.99, 10);
        CreateProductRequest book2 = new CreateProductRequest("B102","One Piece",9.99, 10);
        CreateProductRequest book3 = new CreateProductRequest("B103","Batman",9.99, 10);
        System.out.println(productController.handleCreate(book1));
        productController.handleCreate(book2);
        productController.handleCreate(book3);

        // Duplicate-SKU rejection:
        System.out.println("\nDuplicate-SKU rejection:");
        try {
            CreateProductRequest duplicate = new CreateProductRequest("B101","Harry Potter",9.99, 10);
            System.out.println(productController.handleCreate(duplicate));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Product retrieval and listing:
        System.out.println("\nProduct retrieval and listing:");
        System.out.println(productController.handleGet("B101") + "\n");
        System.out.println(productController.handleList());

        // Successful restocking:
        System.out.println("Successful restocking:");
        System.out.println(productController.handleRestock("B101", 5));

        // Successful purchasing:
        System.out.println("\nSuccessful purchasing:");
        System.out.println(productController.handlePurchase("B101", 3));

        // Insufficient-stock rejection without changing inventory:
        System.out.println("\nInsufficient-stock rejection without changing inventory:");
        try {
            System.out.println(productController.handlePurchase("B101", 20));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println(productController.handleGet("B101"));

        // Product deletion and an attempt to delete a missing product:
        System.out.println("\nProduct deletion and an attempt to delete a missing product:");
        System.out.println(productController.handleDelete("B101"));
        System.out.println(productController.handleDelete("B101"));
        System.out.println("\n" + productController.handleList());
    }
}
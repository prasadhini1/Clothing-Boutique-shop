package controller;

import model.ProductDAO;
import model.Product;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ProductController {

    private ProductDAO productDAO;

    public ProductController() {
        this.productDAO = new ProductDAO();
    }

    // 1. ADD PRODUCT
    public void addProduct(String name, String category, String size, double price, int stock) {
        Product product = new Product(0, name, category, size, price, stock);
        boolean success = productDAO.addProduct(product);
        
        if (success) {
            JOptionPane.showMessageDialog(null, "Product Added Successfully!");
        } else {
            JOptionPane.showMessageDialog(null, "Error: Could not add product.");
        }
    }

    // 2. LOAD ALL PRODUCTS (For the Table)
    public void loadAllProducts(DefaultTableModel tableModel) {
        // Clear existing rows
        tableModel.setRowCount(0);
        
        List<Product> products = productDAO.getAllProducts();
        
        for (Product p : products) {
            Object[] row = {
                p.getId(), p.getName(), p.getCategory(),
                p.getSize(), p.getPrice(), p.getStockQuantity()
            };
            tableModel.addRow(row);

            // Warning for low stock
            if (p.getStockQuantity() < 10) {
                // Note: Showing a dialog for every low stock item might be annoying if there are many.
                // It's better to just let the Renderer handle the visual warning (Red color).
                // But keeping the original logic's intent if desired, or maybe just once.
                // For now, I'll rely on the Table Renderer for visual feedback to avoid spamming popups,
                // or just log it. The original code had it, but iterating through a list and showing popup for each is bad UX.
                // I will keep it but maybe only if it was requested specifically. 
                // The previous code did show it. Let's keep the popup but maybe limit it? 
                // Actually, the previous code showed it inside the loop, so it would popup for EACH item. 
                // I will replicate that behavior but it is not ideal.
                JOptionPane.showMessageDialog(null, "Warning: Low Stock for " + p.getName());
            }
        }
    }

    // 3. SEARCH PRODUCTS
    public void searchProducts(DefaultTableModel tableModel, String keyword) {
        tableModel.setRowCount(0);
        
        List<Product> products = productDAO.searchProducts(keyword);
        
        for (Product p : products) {
            Object[] row = {
                p.getId(), p.getName(), p.getCategory(),
                p.getSize(), p.getPrice(), p.getStockQuantity()
            };
            tableModel.addRow(row);
        }
    }
}

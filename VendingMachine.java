
import java.util.ArrayList;
 
public class VendingMachine {
    private ArrayList<Product> products;
    private Product selectedProduct;
    private double cash;
 
    public VendingMachine() {
        products = new ArrayList<>();
        cash = 0;
        selectedProduct = null;
 
        loadProducts();
    }
 
    private void loadProducts() {
        products.add(new Product(1, "Coke", 25, 5));
        products.add(new Product(2, "Chips", 20, 5));
        products.add(new Product(3, "Water", 15, 5));
        products.add(new Product(4, "Juice", 20, 5));
    }
 
    public void selectProduct(int id) {
        for (Product p : products) {
            if (p.getId() == id) {
                selectedProduct = p;
                return;
            }
        }
    }
 
    public Product getSelectedProduct() {
        return selectedProduct;
    }
 
    public void insertMoney(double amount) {
        if (amount > 0) {
            cash += amount;
        }
    }
 
    public double getCash() {
        return cash;
    }

    public ArrayList<Product> getProducts() {
        return products;
    }
 
    public String purchase() {
        if (selectedProduct == null) {
            return "Please select a product first.";
        }
 
        if (selectedProduct.getStock() <= 0) {
            return "Out of stock.";
        }
 
        if (cash < selectedProduct.getPrice()) {
            return "Insufficient money.";
        }
 
        double change = cash - selectedProduct.getPrice();
        String name = selectedProduct.getName();
 
        selectedProduct.reduceStock();
        cash = 0;
        selectedProduct = null;
 
        return "Purchased " + name + " | Change: P" + change;
    }
 
    public void clear() {
        cash = 0;
        selectedProduct = null;
    }
}
 
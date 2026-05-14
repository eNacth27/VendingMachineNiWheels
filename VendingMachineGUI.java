
import java.awt.*;
import javax.swing.*;
 
public class VendingMachineGUI {
 
    public static void main(String[] args) {
 
        VendingMachine machine = new VendingMachine();
 
        JFrame frame = new JFrame("Vending Machine");
        frame.setSize(800, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
 
        JPanel mainPanel = new JPanel(new BorderLayout());
 
        JLabel title = new JLabel("CCIT VENDING MACHINE", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        mainPanel.add(title, BorderLayout.NORTH);
 
        JPanel centerPanel = new JPanel(new GridLayout(1, 3));
 
        // LEFT PANEL - PRODUCTS
        JPanel productPanel = new JPanel(new GridLayout(1, 4, 10, 10));
        productPanel.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createTitledBorder("Select Item"),
        BorderFactory.createEmptyBorder(10, 10, 10, 10)
));
        // MIDDLE PANEL - TRANSACTION
        JPanel transactionPanel = new JPanel(new GridLayout(5, 1));
        transactionPanel.setBorder(BorderFactory.createTitledBorder("Transaction"));
 
        JLabel selectedLbl = new JLabel("Selected: None");
        JLabel priceLbl = new JLabel("Price: P0");
        JLabel cashLbl = new JLabel("Cash: P0");
        JLabel changeLbl = new JLabel("Change: P0");
 
        transactionPanel.add(selectedLbl);
        transactionPanel.add(priceLbl);
        transactionPanel.add(cashLbl);
        transactionPanel.add(changeLbl);
 
        // RIGHT PANEL - COINS
        JPanel coinPanel = new JPanel(new GridLayout(4, 2));
        coinPanel.setBorder(BorderFactory.createTitledBorder("Coins"));
 
        JButton c5 = new JButton("5");
        JButton c10 = new JButton("10");
        JButton c20 = new JButton("20");
        JButton c50 = new JButton("50");
        JButton c100 = new JButton("100");
        JButton c200 = new JButton("200");
        JButton c500 = new JButton("500");
        JButton c1000 = new JButton("1000");
 
        coinPanel.add(c5);
        coinPanel.add(c10);
        coinPanel.add(c20);
        coinPanel.add(c50);
        coinPanel.add(c100);
        coinPanel.add(c200);
        coinPanel.add(c500);
        coinPanel.add(c1000);
 
        centerPanel.add(productPanel);
        centerPanel.add(transactionPanel);
        centerPanel.add(coinPanel);
 
        mainPanel.add(centerPanel, BorderLayout.CENTER);
 
        // BOTTOM PANEL
        JPanel bottomPanel = new JPanel(new GridLayout(2, 1));
 
        JLabel messageLbl = new JLabel("Select an item.", JLabel.CENTER);
 
        JPanel buttonPanel = new JPanel();
        JButton buyBtn = new JButton("BUY");
        JButton clearBtn = new JButton("CLEAR");
        JButton cancelBtn = new JButton("CANCEL");
 
        buttonPanel.add(buyBtn);
        buttonPanel.add(clearBtn);
        buttonPanel.add(cancelBtn);
 
        bottomPanel.add(messageLbl);
        bottomPanel.add(buttonPanel);
 
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
 
        frame.add(mainPanel);

        // ==========================
        // Stock Labels
        // ==========================

        JLabel cokeStockLabel = new JLabel("Stock: 5");
        JLabel chipStockLabel = new JLabel("Stock: 5");
        JLabel waterStockLabel = new JLabel("Stock: 5");
        JLabel juiceStockLabel = new JLabel("Stock: 5");

        JPanel cokeCard = ProductCards.createProductCard("IMAGES/coke.png", "Coke", "25", cokeStockLabel);
        JPanel chipCard = ProductCards.createProductCard("IMAGES/lays.png", "Chips", "20", chipStockLabel);
        JPanel waterCard = ProductCards.createProductCard("IMAGES/water.png", "Water", "15", waterStockLabel);
        JPanel juiceCard = ProductCards.createProductCard("IMAGES/juice.png", "Juice", "20", juiceStockLabel);

        JButton cokeButton = (JButton) cokeCard.getComponent(1);
        JButton chipButton = (JButton) chipCard.getComponent(1);
        JButton waterButton = (JButton) waterCard.getComponent(1);
        JButton juiceButton = (JButton) juiceCard.getComponent(1);

        productPanel.add(cokeCard);
        productPanel.add(chipCard);
        productPanel.add(waterCard);
        productPanel.add(juiceCard);
        // ==========================
        // 🎯 EVENT CONNECTIONS
        // ==========================
 
        // PRODUCT BUTTONS
        cokeButton.addActionListener(e -> {
            machine.selectProduct(1);
            Product p = machine.getSelectedProduct();
            selectedLbl.setText("Selected: " + p.getName());
            priceLbl.setText("Price: P" + p.getPrice());
        });
 
        chipButton.addActionListener(e -> {
            machine.selectProduct(2);
            Product p = machine.getSelectedProduct();
            selectedLbl.setText("Selected: " + p.getName());
            priceLbl.setText("Price: P" + p.getPrice());
        });
 
        waterButton.addActionListener(e -> {
            machine.selectProduct(3);
            Product p = machine.getSelectedProduct();
            selectedLbl.setText("Selected: " + p.getName());
            priceLbl.setText("Price: P" + p.getPrice());
        });
 
        juiceButton.addActionListener(e -> {
            machine.selectProduct(4);
            Product p = machine.getSelectedProduct();
            selectedLbl.setText("Selected: " + p.getName());
            priceLbl.setText("Price: P" + p.getPrice());
        });
 
        // COINS
        c5.addActionListener(e -> { machine.insertMoney(5); cashLbl.setText("Cash: P" + machine.getCash()); });
        c10.addActionListener(e -> { machine.insertMoney(10); cashLbl.setText("Cash: P" + machine.getCash()); });
        c20.addActionListener(e -> { machine.insertMoney(20); cashLbl.setText("Cash: P" + machine.getCash()); });
        c50.addActionListener(e -> { machine.insertMoney(50); cashLbl.setText("Cash: P" + machine.getCash()); });
        c100.addActionListener(e -> { machine.insertMoney(100); cashLbl.setText("Cash: P" + machine.getCash()); });
        c200.addActionListener(e -> { machine.insertMoney(200); cashLbl.setText("Cash: P" + machine.getCash()); });
        c500.addActionListener(e -> { machine.insertMoney(500); cashLbl.setText("Cash: P" + machine.getCash()); });
        c1000.addActionListener(e -> { machine.insertMoney(1000); cashLbl.setText("Cash: P" + machine.getCash()); });
 
        // BUY
        buyBtn.addActionListener(e -> {

            Product selected = machine.getSelectedProduct();

            double change = machine.getCash() - selected.getPrice();
            String result = machine.purchase();
            messageLbl.setText(result);

            if (selected != null ) {
                if (selected.getId() == 1) {
                cokeStockLabel.setText("Stock: " + machine.getProducts().get(0).getStock());
                } else if (selected.getId() == 2) {
                    chipStockLabel.setText("Stock: " + machine.getProducts().get(1).getStock());
                } else if (selected.getId() == 3) {
                    waterStockLabel.setText("Stock: " + machine.getProducts().get(2).getStock());
                } else if (selected.getId() == 4 ) {
                    juiceStockLabel.setText("Stock: " + machine.getProducts().get(3).getStock());
                }
            }

            cashLbl.setText("Cash: P" + machine.getCash());
            selectedLbl.setText("Selected: None");
            priceLbl.setText("Price: P0");
            changeLbl.setText("Change: P" + change);
        });
 
        // CLEAR
        clearBtn.addActionListener(e -> {
            machine.clear();
            cashLbl.setText("Cash: P0");
            messageLbl.setText("Cleared.");
            changeLbl.setText("Change: P0");
        });
 
        // CANCEL
        cancelBtn.addActionListener(e -> {
            machine.clear();
            selectedLbl.setText("Selected: None");
            priceLbl.setText("Price: P0");
            cashLbl.setText("Cash: P0");
            messageLbl.setText("Cancelled.");
        });
 
        frame.setVisible(true);
    }
}
import java.awt.*;
import javax.swing.*;

public class ProductCards {
    
    public static JPanel createProductCard(
        String imagePath, 
        String name, 
        String price, 
        JLabel stockLabel) {

    JLabel nameLbl = new JLabel(name);
    JLabel priceLbl = new JLabel(price);

    JPanel card = new JPanel();
    card.setPreferredSize(new Dimension(80, 120));

    card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
    card.setBorder(BorderFactory.createLineBorder(Color.GRAY));

    ImageIcon icon = new ImageIcon(imagePath);

    Image img = icon.getImage().getScaledInstance(70, 70, Image.SCALE_SMOOTH);
    icon = new ImageIcon(img);

    JButton imageBtn = new JButton(icon);
    imageBtn.setBorderPainted(false);
    imageBtn.setContentAreaFilled(false);
    imageBtn.setFocusPainted(false);

    imageBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
    nameLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
    priceLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
    stockLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

    nameLbl.setFont(new Font("Arial", Font.BOLD, 14));
    priceLbl.setFont(new Font("Arial", Font.BOLD, 13));
    priceLbl.setForeground(Color.RED);

    stockLabel.setFont(new Font("Arial", Font.PLAIN, 12));
    
    card.add(Box.createVerticalStrut(5));
        card.add(imageBtn);
        card.add(Box.createVerticalStrut(5));
        card.add(nameLbl);
        card.add(priceLbl);
        card.add(Box.createVerticalStrut(5));
        card.add(stockLabel);
        return card;
    }

    public static void StyleButton(
        JButton btn,
        Color color
    ) {
        btn.setBackground(color);

        btn.setFont(new Font("Arial", Font.BOLD, 24));

        btn.setFocusPainted(false);
    }

    public static void updateCash(
            VendingMachine machine,
            double amount,
            JTextField field) {

        machine.insertMoney(amount);

        field.setText("₱" + machine.getCash());
    }
}
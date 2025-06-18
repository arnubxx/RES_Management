package Restaurant_Management;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Index extends JFrame {
    JLabel l1, l2, l3, l4;
    JButton bt1, bt2;

    Index() {
        super("Index");
        setLocation(450, 250);
        setSize(500, 350);  // Slightly taller for spacing
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Initialize components
        l1 = new JLabel("Foodie");
        l2 = new JLabel("Admin Login");
        l3 = new JLabel("Employee Login");

        l1.setHorizontalAlignment(JLabel.CENTER);
        l1.setFont(new Font("Arial", Font.BOLD, 28));
        l1.setBorder(new EmptyBorder(15, 0, 15, 0));  // Top padding

        bt1 = new JButton("Login");
        bt2 = new JButton("Login");

        // Load and scale image
        ImageIcon ic = new ImageIcon(ClassLoader.getSystemResource("Restaurant_Management/Icon/Index.jpg"));
        Image img = ic.getImage().getScaledInstance(130, 100, Image.SCALE_SMOOTH);
        ImageIcon ic1 = new ImageIcon(img);
        l4 = new JLabel(ic1);

        // Layout setup
        setLayout(new BorderLayout());

        // Top panel for title
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(l1, BorderLayout.CENTER);

        // Center panel for login options
        JPanel centerPanel = new JPanel(new GridLayout(2, 2, 10, 15));
        centerPanel.setBorder(new EmptyBorder(10, 30, 10, 30)); // Padding inside grid

        l2.setFont(new Font("Arial", Font.PLAIN, 16));
        l3.setFont(new Font("Arial", Font.PLAIN, 16));
        bt1.setFont(new Font("Arial", Font.PLAIN, 14));
        bt2.setFont(new Font("Arial", Font.PLAIN, 14));

        centerPanel.add(l2);
        centerPanel.add(bt1);
        centerPanel.add(l3);
        centerPanel.add(bt2);

        // Bottom panel for image
        JPanel imagePanel = new JPanel();
        imagePanel.setBorder(new EmptyBorder(15, 0, 10, 0)); // Spacing from center panel
        imagePanel.add(l4);

        // Add all to frame
        add(topPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(imagePanel, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Index().setVisible(true);
        });
    }
}

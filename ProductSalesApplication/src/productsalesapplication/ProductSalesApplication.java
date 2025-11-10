import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class ProductSalesApplication extends JFrame implements ActionListener {

    private JTextArea textArea;
    private JLabel lblYearsProcessed;
    private final int SALES_LIMIT = 500;
    private JMenuItem loadMenuItem, saveMenuItem, clearMenuItem, exitMenuItem;

    public ProductSalesApplication() {
        setTitle("Product Sales Application");
        setSize(400, 350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // --- MENU BAR ---
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenu toolsMenu = new JMenu("Tools");

        exitMenuItem = new JMenuItem("Exit");
        loadMenuItem = new JMenuItem("Load Product Data");
        saveMenuItem = new JMenuItem("Save Product Data");
        clearMenuItem = new JMenuItem("Clear");

        fileMenu.add(exitMenuItem);
        toolsMenu.add(loadMenuItem);
        toolsMenu.add(saveMenuItem);
        toolsMenu.add(clearMenuItem);

        menuBar.add(fileMenu);
        menuBar.add(toolsMenu);
        setJMenuBar(menuBar);

        // --- BUTTONS PANEL ---
        JPanel buttonPanel = new JPanel();
        JButton btnLoad = new JButton("Load Product Data");
        JButton btnSave = new JButton("Save Product Data");
        buttonPanel.add(btnLoad);
        buttonPanel.add(btnSave);

        // --- TEXT AREA ---
        textArea = new JTextArea(10, 30);
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);

        // --- LABEL ---
        lblYearsProcessed = new JLabel("Years Processed: ");

        // --- ADD COMPONENTS ---
        add(buttonPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(lblYearsProcessed, BorderLayout.SOUTH);

        // --- ACTION LISTENERS ---
        btnLoad.addActionListener(this);
        btnSave.addActionListener(this);
        loadMenuItem.addActionListener(this);
        saveMenuItem.addActionListener(this);
        clearMenuItem.addActionListener(this);
        exitMenuItem.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();

        if (source == loadMenuItem || source instanceof JButton && ((JButton) source).getText().equals("Load Product Data")) {
            loadProductData();
        } else if (source == saveMenuItem || source instanceof JButton && ((JButton) source).getText().equals("Save Product Data")) {
            saveProductData();
        } else if (source == clearMenuItem) {
            clearData();
        } else if (source == exitMenuItem) {
            System.exit(0);
        }
    }

    private void loadProductData() {
        // Sample sales data
        int[][] sales = {
                {300, 150, 700}, // Year 1
                {250, 200, 600}  // Year 2
        };

        int totalSales = 0;
        int count = 0;
        int overLimit = 0;
        int underLimit = 0;

        for (int[] year : sales) {
            for (int value : year) {
                totalSales += value;
                count++;
                if (value >= SALES_LIMIT) {
                    overLimit++;
                } else {
                    underLimit++;
                }
            }
        }

        int avgSales = totalSales / count;
        int yearsProcessed = sales.length;

        String result = "Total Sales: " + totalSales + "\n"
                + "Average Sales: " + avgSales + "\n"
                + "Sales over limit: " + overLimit + "\n"
                + "Sales under limit: " + underLimit;

        textArea.setText(result);
        lblYearsProcessed.setText("Years Processed: " + yearsProcessed);
    }

    private void saveProductData() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("data.txt"))) {
            writer.println("DATA LOG");
            writer.println("**********************");
            writer.println(textArea.getText());
            writer.println("**********************");
            JOptionPane.showMessageDialog(this, "Data saved to data.txt successfully!");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error saving file: " + ex.getMessage());
        }
    }

    private void clearData() {
        textArea.setText("");
        lblYearsProcessed.setText("Years Processed: ");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ProductSalesApplication::new);
    }
}

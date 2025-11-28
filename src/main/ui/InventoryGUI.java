package ui;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.EventLog;
import model.Inventory;
import model.Product;
import persistence.JsonReader;
import persistence.JsonWriter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import model.Event;

// code referenced from example applications: AlaramSystem
//                      youtube videos: https://www.youtube.com/watch?v=5o3fMLPY7qY 
//                                      https://www.youtube.com/watch?v=Kmgo00avvEw
//                      websites: https://www.geeksforgeeks.org/java/java-swing-jlist-with-examples 
//                                https://ggi.code.blog/java-swing-tutorial-how-to-create-a-gui-application-in-java
//                                https://docs.oracle.com/javase/tutorial/uiswing/components/
//                                https://www.youtube.com/watch?v=ntirmRhy6FwV
@ExcludeFromJacocoGeneratedReport
public class InventoryGUI {
    private JFrame frame;
    private JPanel mainPanel;

    private JButton addButton;
    private JButton removeButton;
    private JButton saveButton;
    private JButton loadButton;

    private DefaultListModel<Product> productListModel;
    private JList<Product> productList;

    private Inventory inventory;
    private ButtonHandler buttonHandler;

    private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    private static final String JSON_STORE = "./data/inventory.json";

    // EFFECTS: constructs and initializes the main window for the inventory GUI.
    // creates the application frame, main panel, and bottom button panel.
    public InventoryGUI() {
        inventory = new Inventory();
        buttonHandler = new ButtonHandler();

        initFrame();
        initMainPanel();
        initInventoryPanel();
        initButtonsPanel();
        frame.setVisible(true);

        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
    }

    // EFFECTS: creates the main frame and sets the
    // default close operation so that the application exits when the
    // window is closed
    private void initFrame() {
        frame = new JFrame("Inventory Manager");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // what happens when close button is pressed
        frame.setSize(700, 400);
        frame.setLocationRelativeTo(null); // centres window on screen
        // creates new WindowAdapter and overrides to only deal with when window closess
        WindowAdapter windowAdapter = new WindowAdapter() { 
            @Override
            public void windowClosing(WindowEvent e) {
                printLog(EventLog.getInstance());
            }
        };
        // attatches frame to window listener
        frame.addWindowListener(windowAdapter);
        
    }
    
    // EFFECTS: prints all events in the given event log to the console
    private void printLog(EventLog el) {
        for (Event next : el) {
            System.out.println(next.toString());
        }
    }

    // EFFECTS: creates the main Panel
    private void initMainPanel() {
        mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        frame.setContentPane(mainPanel);

        // creates header for GUI + centres it
        JLabel title = new JLabel("Inventory Manager", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        mainPanel.add(title, BorderLayout.NORTH);
    }

    // EFFECTS: creates an empty JList using the DefaultListModel to display
    // all products in the inventory
    private void initInventoryPanel() {
        JPanel inventoryPanel = new JPanel(new BorderLayout());
        JLabel header = new JLabel("Products");
        header.setHorizontalAlignment(SwingConstants.LEFT);
        inventoryPanel.add(header, BorderLayout.NORTH);
        // create empty list
        productListModel = new DefaultListModel<>();
        productList = new JList<>(productListModel);
        // only allow one item to be pressed at a time
        productList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        inventoryPanel.add(productList, BorderLayout.CENTER);

        // add this panel to the main panel and centre left
        mainPanel.add(inventoryPanel, BorderLayout.WEST);
    }

    // EFFECTS: creates a the panel for the buttons that adds the
    // buttons to the panel from left to right at the bottom of the main panel
    private void initButtonsPanel() {
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 5, 10, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        addButton = new JButton("Add Product");
        removeButton = new JButton("Remove Product");
        saveButton = new JButton("Save");
        loadButton = new JButton("Load");

        buttonPanel.add(addButton);
        buttonPanel.add(removeButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(loadButton);

        // put buttons in the bottom panel of the main panel
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        addButton.addActionListener(buttonHandler);
        removeButton.addActionListener(buttonHandler);
        saveButton.addActionListener(buttonHandler);
        loadButton.addActionListener(buttonHandler);

    }

    // REQUIRES: ./data/image.png exists
    // MODIFIES: this
    // EFFECTS: shows image to confirm that a product was added
    // referenced from https://mkyong.com/swing/java-swing-how-to-make-a-simple-dialog/
    private void addImage() {
        ImageIcon icon = new ImageIcon("./data/image.png");
        JLabel label = new JLabel(icon);
        JOptionPane.showMessageDialog(frame, label, "Product Added", JOptionPane.PLAIN_MESSAGE);
    }

    // MODIFIES: this, inventory
    // EFFECTS: asks the user for a name and amount to creates a Product that gets
    // added to the inventory
    private void handleAddProduct() {
        // create popups for the user to enter their value
        String name = JOptionPane.showInputDialog(frame, "Product name:");
        String amount = JOptionPane.showInputDialog(frame, "Stock amount:");
        int stock = Integer.parseInt(amount);
        Product p = new Product(name, stock);
        inventory.addProduct(p);
        productListModel.addElement(p);
        addImage();
    }
    
    // REQUIRES: inventory != null
    // MODIFIES: this, inventory
    // EFFECTS; asks user for a product name and removes it from inventory and the list
    private void handleRemoveProduct() {
        String name = JOptionPane.showInputDialog(frame, "Name of product to remove:"); // create the popup 
        inventory.removeProduct(name);
        for (int i = 0; i < productListModel.getSize(); i++) {
            Product product = productListModel.get(i);
            String productName = product.getProductName();
            if (productName.equals(name)) {
                productListModel.remove(i);
                break;
            }
        }
    }

    // REQUIRES: inventory not null
    // MODIFIES: this
    // EFFECTS: saves inventory and shows a message when done or if an error occurs
    private void handleSaveInventory() {
        try {
            jsonWriter.open();
            jsonWriter.write(inventory);
            jsonWriter.close();
            inventory.logSaved();
            JOptionPane.showMessageDialog(frame, "Inventory Saved!");
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(frame, "Unable to save to file");
        }
    }

    // MODIFIES: this
    // EFFECTS: loads inventory from file  and updates the product list on screen
    private void handleLoadInventory() {
        try {
            inventory = jsonReader.read();
            inventory.logLoaded();
            for (Product p : inventory.getProducts()) {
                productListModel.addElement(p);
            }
            JOptionPane.showMessageDialog(frame, "Inventory Loaded!");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(frame, "Unable to load from file");
        }
    }

    // code referenced from AlaramSystem KeyPadUI
    // handles button clicks for the inventory GUI
    private class ButtonHandler implements ActionListener {
        @Override
        // EFFECTS: checks which button is clicked 
        public void actionPerformed(ActionEvent e) {
            Object src = e.getSource(); // gets the button that was clicked

            if (src == addButton) {
                handleAddProduct();
            } else if (src == removeButton) {
                handleRemoveProduct();
            } else if (src == saveButton) {
                handleSaveInventory();
            } else if (src == loadButton) {
                handleLoadInventory();
            }
        }
    }
}

import javax.swing.*;
import java.awt.*;

public class ShoppingListApp extends JFrame {

    private JTextField itemInput;
    private JButton addButton;
    private JButton deleteButton;
    private JList<String> itemsList;

    private DefaultListModel<String> listModel;

    public ShoppingListApp() {
        setTitle("Lista Zakupów");
        setSize(400,300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        listModel = new DefaultListModel<>();

        itemInput = new JTextField(15);
        addButton = new JButton("Dodaj");
        deleteButton = new JButton("Usuń zaznaczone");
        itemsList = new JList<>(listModel);

        JScrollPane scrollPane = new JScrollPane(itemsList);

        JPanel topPanel = new JPanel();
        topPanel.add(itemInput);
        topPanel.add(addButton);

        setLayout(new BorderLayout());
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(deleteButton, BorderLayout.SOUTH);

        addButton.addActionListener(e -> {
            String text = itemInput.getText();

            if(!text.isEmpty()) {
                listModel.addElement(text);
                itemInput.setText("");
            }
        });

        deleteButton.addActionListener(e -> {
            int selectedIndex = itemsList.getSelectedIndex();

            if(selectedIndex != -1) {
                listModel.remove(selectedIndex);
            } else {
                JOptionPane.showMessageDialog(this, "Zaznacz element!");
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new ShoppingListApp();
    }
}
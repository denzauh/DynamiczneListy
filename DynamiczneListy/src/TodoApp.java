import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class TodoApp extends JFrame {

    private JTextField taskInput;
    private JButton addButton;
    private JButton deleteButton;
    private JList<String> taskList;
    private JLabel counterLabel;

    private DefaultListModel<String> listModel;

    public TodoApp() {
        setTitle("To-Do List");
        setSize(400,350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        listModel = new DefaultListModel<>();

        taskInput = new JTextField(15);
        addButton = new JButton("Dodaj");
        deleteButton = new JButton("Usuń zaznaczone");
        taskList = new JList<>(listModel);
        counterLabel = new JLabel("Zadań: 0");

        JScrollPane scrollPane = new JScrollPane(taskList);

        JPanel topPanel = new JPanel();
        topPanel.add(taskInput);
        topPanel.add(addButton);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(deleteButton, BorderLayout.CENTER);
        bottomPanel.add(counterLabel, BorderLayout.SOUTH);

        setLayout(new BorderLayout());
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> {
            String text = taskInput.getText();

            if(text.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Zadanie nie może być puste!");
                return;
            }

            listModel.addElement(text);
            taskInput.setText("");
            updateCounter();
        });

        deleteButton.addActionListener(e -> {
            int index = taskList.getSelectedIndex();

            if(index != -1) {
                listModel.remove(index);
                updateCounter();
            }
        });

        taskList.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if(e.getClickCount() == 2) {
                    int index = taskList.locationToIndex(e.getPoint());

                    if(index != -1) {
                        listModel.remove(index);
                        updateCounter();
                    }
                }
            }
        });

        setVisible(true);
    }

    private void updateCounter() {
        counterLabel.setText("Zadań: " + listModel.getSize());
    }

    public static void main(String[] args) {
        new TodoApp();
    }
}
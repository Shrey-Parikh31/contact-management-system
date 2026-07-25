import java.awt.*;
import javax.swing.*;

public class ContactManagerGUI extends JFrame {
    private Contact root;
    private JTextArea displayArea;

    public ContactManagerGUI() {
        setTitle("Contact Management System");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        displayArea = new JTextArea();
        displayArea.setEditable(false);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 5, 5, 5));

        JButton addButton = new JButton("Add Contact");
        JButton searchButton = new JButton("Search Contact");
        JButton displayButton = new JButton("Display All Contacts");
        JButton deleteButton = new JButton("Delete Contact");
        JButton exitButton = new JButton("Exit");

        buttonPanel.add(addButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(displayButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(exitButton);

        add(buttonPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addContactDialog());
        searchButton.addActionListener(e -> searchContactDialog());
        displayButton.addActionListener(e -> displayContacts(root));
        deleteButton.addActionListener(e -> deleteContactDialog());
        exitButton.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    private Contact createContact(String name, String phone, String email) {
        return new Contact(name, phone, email);
    }

    public Contact insertContact(Contact root, String name, String phone, String email) {
        if (root == null) {
            return createContact(name, phone, email);
        }

        if (name.compareTo(root.name) < 0) {
            root.left = insertContact(root.left, name, phone, email);
        } else if (name.compareTo(root.name) > 0) {
            root.right = insertContact(root.right, name, phone, email);
        } else {
            JOptionPane.showMessageDialog(this, "Contact with name " + name + " already exists.");
        }
        return root;
    }

    public Contact searchContact(Contact root, String name) {
        if (root == null || root.name.equals(name)) {
            return root;
        }
        if (name.compareTo(root.name) < 0) {
            return searchContact(root.left, name);
        } else {
            return searchContact(root.right, name);
        }
    }

    public void displayContacts(Contact root) {
        displayArea.setText("");
        displayContactsInOrder(root);
    }

    private void displayContactsInOrder(Contact root) {
        if (root != null) {
            displayContactsInOrder(root.left);
            displayArea.append("Name: " + root.name + "\nPhone: " + root.phone + "\nEmail: " + root.email + "\n\n");
            displayContactsInOrder(root.right);
        }
    }

    private Contact minValueNode(Contact node) {
        Contact current = node;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }

    public Contact deleteContact(Contact root, String name) {
        if (root == null) {
            return null;
        }

        if (name.compareTo(root.name) < 0) {
            root.left = deleteContact(root.left, name);
        } else if (name.compareTo(root.name) > 0) {
            root.right = deleteContact(root.right, name);
        } else {
            if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            }

            Contact temp = minValueNode(root.right);
            root.name = temp.name;
            root.phone = temp.phone;
            root.email = temp.email;
            root.right = deleteContact(root.right, temp.name);
        }
        return root;
    }

    private void addContactDialog() {
        JTextField nameField = new JTextField();
        JTextField phoneField = new JTextField();
        JTextField emailField = new JTextField();

        Object[] message = {
                "Name:", nameField,
                "Phone:", phoneField,
                "Email:", emailField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Add Contact", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            String name = nameField.getText();
            String phone = phoneField.getText();
            String email = emailField.getText();

            root = insertContact(root, name, phone, email);
            JOptionPane.showMessageDialog(this, "Contact added successfully!");
        }
    }

    private void searchContactDialog() {
        String name = JOptionPane.showInputDialog(this, "Enter Name to Search:");
        if (name != null) {
            Contact contact = searchContact(root, name);
            if (contact != null) {
                JOptionPane.showMessageDialog(this, "Contact found:\nName: " + contact.name +
                        "\nPhone: " + contact.phone + "\nEmail: " + contact.email);
            } else {
                JOptionPane.showMessageDialog(this, "Contact not found.");
            }
        }
    }

    private void deleteContactDialog() {
        String name = JOptionPane.showInputDialog(this, "Enter Name to Delete:");
        if (name != null) {
            root = deleteContact(root, name);
            JOptionPane.showMessageDialog(this, "Contact deleted (if it existed).");
            displayContacts(root);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ContactManagerGUI::new);
    }
}
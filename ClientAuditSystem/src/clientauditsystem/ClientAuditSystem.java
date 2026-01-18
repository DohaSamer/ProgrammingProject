package clientauditsystem;

import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

/* ================= BASE CLASS (INHERITANCE) ================= */
class Person {
    private String name; // Encapsulation

    public Person(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}

/* ================= CLIENT CLASS ================= */
class Client extends Person {
    private int clientId;
    private int riskLevel;

    public Client(int clientId, String name, int riskLevel) {
        super(name);
        this.clientId = clientId;
        this.riskLevel = riskLevel;
    }

    public int getClientId() { return clientId; }
    public int getRiskLevel() { return riskLevel; }

    public void setRiskLevel(int riskLevel) {
        this.riskLevel = riskLevel;
    }

    @Override
    public String toString() {
        return clientId + " | " + getName() + " | Risk: " + riskLevel;
    }
}

/* ================= MANAGER CLASS (CRUD + LIST + SORT) ================= */
class ClientManager {
    private List<Client> clients = new ArrayList<>();

    public void addClient(Client c) {
        clients.add(c);
    }

    public List<Client> getClients() {
        return clients;
    }

    public void updateClient(int id, int newRisk) {
        for (Client c : clients) {
            if (c.getClientId() == id) {
                c.setRiskLevel(newRisk);
            }
        }
    }

    public void deleteClient(int id) {
        clients.removeIf(c -> c.getClientId() == id);
    }

    public void bubbleSort() {
        for (int i = 0; i < clients.size(); i++) {
            for (int j = 0; j < clients.size() - 1; j++) {
                if (clients.get(j).getRiskLevel() > clients.get(j + 1).getRiskLevel()) {
                    Client temp = clients.get(j);
                    clients.set(j, clients.get(j + 1));
                    clients.set(j + 1, temp);
                }
            }
        }
    }
}

/* ================= MAIN GUI CLASS (EVENT DRIVEN) ================= */
public class ClientAuditSystem {

    public static void main(String[] args) {

        ClientManager manager = new ClientManager();

        JFrame frame = new JFrame("Client Audit System");
        frame.setSize(450, 350);

        JTextField idField = new JTextField(5);
        JTextField nameField = new JTextField(8);
        JTextField riskField = new JTextField(5);

        JButton addBtn = new JButton("Add");
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");
        JButton sortBtn = new JButton("Sort");

        JTextArea output = new JTextArea(10, 35);
        output.setEditable(false);

        JPanel panel = new JPanel();
        panel.add(new JLabel("ID"));
        panel.add(idField);
        panel.add(new JLabel("Name"));
        panel.add(nameField);
        panel.add(new JLabel("Risk"));
        panel.add(riskField);

        panel.add(addBtn);
        panel.add(updateBtn);
        panel.add(deleteBtn);
        panel.add(sortBtn);

        panel.add(new JScrollPane(output));

        /* ========== EVENTS WITH TRY-CATCH ========== */

        // ADD
        addBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                int risk = Integer.parseInt(riskField.getText());
                String name = nameField.getText();

                manager.addClient(new Client(id, name, risk));
                output.setText(manager.getClients().toString());

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame,
                        "Please enter valid numeric values for ID and Risk.",
                        "Input Error",
                        JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame,
                        "An unexpected error occurred.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        // UPDATE
        updateBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                int risk = Integer.parseInt(riskField.getText());

                manager.updateClient(id, risk);
                output.setText(manager.getClients().toString());

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame,
                        "ID and Risk must be numbers.",
                        "Input Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        // DELETE
        deleteBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());

                manager.deleteClient(id);
                output.setText(manager.getClients().toString());

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame,
                        "Please enter a valid numeric ID.",
                        "Input Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        // SORT
        sortBtn.addActionListener(e -> {
            try {
                manager.bubbleSort();
                output.setText(manager.getClients().toString());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame,
                        "Error while sorting data.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        frame.add(panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

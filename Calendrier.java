import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;
import java.awt.*;

public class Calendrier extends JFrame implements ActionListener {

    JButton okButton = new JButton("OK");
    JButton cancelButton = new JButton("Annuler");
    JTable table;
    DefaultTableModel model;
    private Connection connexion;
    private String clubUtilisateur;

    public Calendrier(String clubUtilisateur) {
        super("Calendrier des événements");
        this.clubUtilisateur = clubUtilisateur;

        setSize(600, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        String[] colonnes = { "Nom", "Type", "Date" };
        model = new DefaultTableModel(colonnes, 0);
        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(okButton);
        buttonPanel.add(cancelButton);

        okButton.addActionListener(this);
        cancelButton.addActionListener(this);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.add(scrollPane);
        mainPanel.add(buttonPanel);

        setContentPane(mainPanel);
        connecterBase();
        chargerActivites();
    }
    private void connecterBase() {
    try {
        connexion = DriverManager.getConnection("jdbc:sqlite:club.db");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Erreur connexion DB : " + e.getMessage());
    }
    }

    private void chargerActivites() {
        model.setRowCount(0);
        String sql = "SELECT nom, type, date FROM activites WHERE club=?";
            try(PreparedStatement pst = connexion.prepareStatement(sql)){
                pst.setString(1, clubUtilisateur);
                try(ResultSet rs = pst.executeQuery()){
                    while (rs.next()) {
                        model.addRow(new Object[] {
                            rs.getString("nom"),
                            rs.getString("type"),
                            rs.getString("date")
                });
            }
        }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erreur chargement : " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == okButton) {
            JOptionPane.showMessageDialog(this, "Événement confirmé !");
        } else if (e.getSource() == cancelButton) {
            dispose();
        }
    }

    
}
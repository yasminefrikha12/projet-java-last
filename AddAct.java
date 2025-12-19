import javax.swing.*;

import java.awt.event.*;
import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class AddAct extends JFrame implements ActionListener {

    JLabel la = new JLabel("Activity");
    JTextField ta = new JTextField(20);
    JLabel lt = new JLabel("Type");
    JTextField tt = new JTextField(20);
    JLabel ld = new JLabel("Date (yyyy-MM-dd)");
    JTextField td = new JTextField(20);

    JButton boi7 = new JButton("OK");
    JButton bai7 = new JButton("Annuler");
    JButton bi7 = new JButton("Voir la liste");

    private Connection connexion;
    private String clubUtilisateur;

    public AddAct(String clubUtilisateur) {
        super("Add Activity");
        this.clubUtilisateur = clubUtilisateur;

        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        Theme.applyFrame(this);

        try 
        {
            connexion = DriverManager.getConnection
                ("jdbc:mysql://localhost:3306/clubdb?useSSL=false&serverTimezone=UTC",
                "root",
                ""
            );
            
        } 
        catch (SQLException e) 
        {
            JOptionPane.showMessageDialog(this, "Erreur connexion DB : " + e.getMessage());
            e.printStackTrace();
        }

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        JPanel actPanel = new JPanel();
        actPanel.add(la);
        actPanel.add(ta);

        JPanel typePanel = new JPanel();
        typePanel.add(lt);
        typePanel.add(tt);

        JPanel datePanel = new JPanel();
        datePanel.add(ld);
        datePanel.add(td);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(boi7);
        buttonPanel.add(bai7);
        buttonPanel.add(bi7);

        boi7.addActionListener(this);
        bai7.addActionListener(this);
        bi7.addActionListener(this);

        mainPanel.add(actPanel);
        mainPanel.add(typePanel);
        mainPanel.add(datePanel);
        mainPanel.add(buttonPanel);

        setContentPane(mainPanel);
    }

    @Override
    public void actionPerformed(ActionEvent e) 
    {

        if (e.getSource() == boi7) {

            String activity = ta.getText().trim();
            String type = tt.getText().trim();
            String dateStr = td.getText().trim();

            if (activity.isEmpty() || type.isEmpty() || dateStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Tous les champs doivent être remplis",
                        "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                LocalDate date = LocalDate.parse(
                        dateStr, DateTimeFormatter.ofPattern("yyyy-MM-dd"));

                if (!date.isAfter(LocalDate.now())) {
                    JOptionPane.showMessageDialog(this, "La date doit être future !",
                            "Erreur", JOptionPane.ERROR_MESSAGE);
                    return;
                }

            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(this,
                        "Format de date invalide (yyyy-MM-dd)",
                        "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String sql = "INSERT INTO activites (nom, type, date, club) VALUES (?, ?, ?, ?)";
            try (PreparedStatement pst = connexion.prepareStatement(sql)) {

                pst.setString(1, activity);
                pst.setString(2, type);
               pst.setDate(3, java.sql.Date.valueOf(dateStr));
                pst.setString(4, clubUtilisateur);

                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Activité ajoutée avec succès !");

                ta.setText("");
                tt.setText("");
                td.setText("");

            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Erreur insertion : " + ex.getMessage());
                ex.printStackTrace();
            }

        } else if (e.getSource() == bai7) {
            dispose();

        } else if (e.getSource() == bi7) {
            setVisible(false);
            new Calendrier(clubUtilisateur).setVisible(true);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new AddAct("Informatique").setVisible(true));
    }
}

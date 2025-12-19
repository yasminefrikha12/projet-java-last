import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.table.DefaultTableModel;
public class User extends JFrame implements ActionListener {

    JTable table;
    JButton b1 = new JButton("annuler");
    JButton b2 = new JButton("Back");
    private Connection connexion;
    private String clubUtilisateur;

    public User(String clubUtilisateur) {
        super("Users");
        this.clubUtilisateur = clubUtilisateur;

        setTitle("Users");
        setSize(500, 300);
        setLocationRelativeTo(null);
        Theme.applyFrame(this);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        try {
            connexion = DriverManager.getConnection
                ("jdbc:mysql://localhost:3306/clubdb?useSSL=false&serverTimezone=UTC",
                "root",
                ""
            );
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erreur connexion DB : " + e.getMessage());
        }

        String[] columns = {"Nom", "Prenom", "Email"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);

        chargerUsers(model);
    
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.add(sp, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(b1);
        buttonPanel.add(b2);

        b1.addActionListener(this);
        b2.addActionListener(this);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.add(tablePanel);
        mainPanel.add(buttonPanel);

        setContentPane(mainPanel);
    }
    private void chargerUsers(DefaultTableModel model) {
    model.setRowCount(0);
    try {
        String sql = "SELECT nom , prenom , email , club FROM utilisateurs ";
        PreparedStatement pst = connexion.prepareStatement(sql);
        
        ResultSet rs = pst.executeQuery();

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getString("nom"),
                rs.getString("prenom"),
                rs.getString("email"),
                rs.getString("club")
             });
            }
        }catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erreur chargement users : " + e.getMessage());
        }
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1) {
            dispose();
        }

        if (e.getSource() == b2) {
            new ChoixRadioDirect(clubUtilisateur).setVisible(true);
            dispose(); 
        }
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new User("Microsoft").setVisible(true));
    }

    
}



import javax.swing.*;
import java.awt.event.*;

public class Bienvenue extends JFrame implements ActionListener
{
    JRadioButton inscription = new JRadioButton("S'inscrire");
    JRadioButton connecter = new JRadioButton("Se connecter");
    JButton ok = new JButton("OK");
    JButton annuler = new JButton("Annuler");


    public Bienvenue() {
        super("Bienvenue");

        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        Theme.applyFrame(this);

    
        

        JPanel radioPanel = new JPanel();
        radioPanel.add(inscription);
        radioPanel.add(connecter);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(ok);
        buttonPanel.add(annuler);

        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));
        add(radioPanel);
        add(buttonPanel);

        ok.addActionListener(this);
        annuler.addActionListener(this);
    }
    @Override
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource()==ok)
        {
            if (inscription.isSelected()) 
            {
                dispose();
                new Inscription().setVisible(true);
            }
             else if (connecter.isSelected()) 
            {
                dispose();
                new Login().setVisible(true);
            } 
            else 
            {
                JOptionPane.showMessageDialog(this, "Veuillez sélectionner une option");
            }

        }
        
        if(e.getSource()==annuler)
        {
            dispose();
        }

        

       
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Bienvenue().setVisible(true));
    }
}

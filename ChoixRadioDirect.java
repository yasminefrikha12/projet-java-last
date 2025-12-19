import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ChoixRadioDirect extends JFrame implements ActionListener{

    JRadioButton b1JRadioButton = new JRadioButton("Voir Users");
    JRadioButton b2JRadioButton = new JRadioButton("Ajouter activity");
    JRadioButton b3JRadioButton = new JRadioButton("Voir la liste");

    private String clubUtilisateur;

    public ChoixRadioDirect(String clubUtilisateur) {
        super("Choix");
        this.clubUtilisateur = clubUtilisateur;

        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());
        setLocationRelativeTo(null);
        Theme.applyFrame(this);

        ButtonGroup group = new ButtonGroup();
        group.add(b1JRadioButton);
        group.add(b2JRadioButton);
        group.add(b3JRadioButton);

        add(b1JRadioButton);
        add(b2JRadioButton);
        add(b3JRadioButton);

        b1JRadioButton.addActionListener(this);
        b2JRadioButton.addActionListener(this);
        b3JRadioButton.addActionListener(this);
    }
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource()==b1JRadioButton)
        {
            setVisible(false);
            new User(clubUtilisateur).setVisible(true);
        }
        else if(e.getSource()==b2JRadioButton)
        {
            setVisible(false);
            new AddAct(clubUtilisateur).setVisible(true);

        }
        else if(e.getSource()==b3JRadioButton)
        {
            setVisible(false);
            new Calendrier(clubUtilisateur).setVisible(true);
        }
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ChoixRadioDirect("Microsoft").setVisible(true));
    }

        

    }

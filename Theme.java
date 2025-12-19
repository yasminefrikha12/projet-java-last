import javax.swing.*;
import java.awt.*;

public class Theme {

    
    public static final Color BLUE_DARK  = new Color(33, 97, 140);  
    public static final Color BLUE_MAIN  = new Color(52, 152, 219);  
    public static final Color BLUE_LIGHT = new Color(235, 245, 255); 
    public static final Color TEXT_DARK  = new Color(60, 60, 60);


    public static void applyFrame(JFrame frame) {
        frame.getContentPane().setBackground(BLUE_LIGHT);
    }

    public static void stylePanel(JPanel panel) {
        panel.setBackground(BLUE_LIGHT);
    }
    public static void stylePrimaryButton(JButton b) {
        b.setBackground(BLUE_MAIN);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setOpaque(true);
    }
    public static void styleSecondaryButton(JButton b) {
        b.setBackground(BLUE_DARK);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setOpaque(true);
    }
    public static void styleRadio(JRadioButton r) {
        r.setBackground(BLUE_LIGHT);
        r.setForeground(TEXT_DARK);
        r.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        r.setFocusPainted(false);
    }
    public static void styleLabel(JLabel l) {
        l.setForeground(TEXT_DARK);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    }
    public static void styleTextField(JTextField t) {
        t.setBackground(Color.WHITE);
        t.setForeground(TEXT_DARK);
        t.setBorder(BorderFactory.createLineBorder(BLUE_MAIN, 1));
    }

    public static void stylePasswordField(JPasswordField p) {
        p.setBackground(Color.WHITE);
        p.setForeground(TEXT_DARK);
        p.setBorder(BorderFactory.createLineBorder(BLUE_MAIN, 1));
    }

    public static void styleTable(JTable table) {
        table.getTableHeader().setBackground(BLUE_MAIN);
        table.getTableHeader().setForeground(Color.WHITE);
        table.setSelectionBackground(BLUE_LIGHT);
        table.setSelectionForeground(TEXT_DARK);
    }
}

import java.sql.*;
import java.io.FileWriter;
import java.io.IOException;

public class ExportSQLiteToMySQL {
    public static void main(String[] args) {
        String sqliteURL = "jdbc:sqlite:club.db"; // chemin vers ton fichier SQLite
        try (Connection conn = DriverManager.getConnection(sqliteURL)) {
            if (conn != null) {
                System.out.println("Connexion SQLite OK !");
                try (FileWriter fw = new FileWriter("club_mysql.sql")) {

                    // Exemple pour la table utilisateurs
                    ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM utilisateurs");
                    while (rs.next()) {
                        String sql = String.format(
                                "INSERT INTO utilisateurs (nom, prenom, email, password, club) VALUES ('%s','%s','%s','%s','%s');\n",
                                rs.getString("nom"),
                                rs.getString("prenom"),
                                rs.getString("email"),
                                rs.getString("password"),
                                rs.getString("club"));
                        fw.write(sql);
                    }

                    System.out.println("Fichier club_mysql.sql généré !");
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

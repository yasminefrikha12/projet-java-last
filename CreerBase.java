import java.sql.*;
public class CreerBase {
    public static void main(String[] args) {
        String url = "jdbc:sqlite:club.db";
        try (Connection conn = DriverManager.getConnection(url)) {
            if (conn != null) {
                Statement stmt = conn.createStatement();

                
                stmt.execute("CREATE TABLE IF NOT EXISTS utilisateurs (" +
                             "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                             "nom TEXT NOT NULL," +
                             "prenom TEXT NOT NULL," +
                             "email TEXT UNIQUE NOT NULL," +
                             "password TEXT NOT NULL," +
                             "club TEXT NOT NULL);");

                
                stmt.execute("CREATE TABLE IF NOT EXISTS activites (" +
                             "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                             "nom TEXT NOT NULL," +
                             "type TEXT NOT NULL," +
                             "date TEXT NOT NULL," +
                             "club TEXT NOT NULL);");

                System.out.println("Base et tables créées avec succès !");
            }
        } catch (SQLException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}

package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connexion {
    private Connection con;

    public Connexion() {
        try {
            // Charger le driver JDBC MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");

            // URL de connexion, user et mot de passe
            String url = "jdbc:mysql://localhost:3306/pingPong?serverTimezone=UTC";
            String user = "root";
            String password = "";

            // Établir la connexion
            con = DriverManager.getConnection(url, user, password);

            if (con != null) {
                System.out.println("Connexion réussie !");
            } else {
                System.out.println("Erreur : la connexion est null !");
            }

        } catch (ClassNotFoundException e) {
            System.out.println("Driver JDBC non trouvé !");
            e.printStackTrace();
            con = null; // s'assurer que con reste null en cas d'erreur
        } catch (SQLException e) {
            System.out.println("Erreur de connexion à la base !");
            e.printStackTrace();
            con = null;
        }
    }

    public Connection getConnection() {
        return con;
    }

    public void closeConnection() {
        try {
            if (con != null && !con.isClosed()) {
                con.close();
                System.out.println("Connexion fermée.");
            }
        } catch (SQLException e) {
            System.out.println("Erreur lors de la fermeture de la connexion !");
            e.printStackTrace();
        }
    }
}
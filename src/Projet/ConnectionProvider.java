
package Projet;

import gestionstg.DatabaseConnection;
import java.sql.Connection;
import java.sql.SQLException;

public class ConnectionProvider {

    public static Connection getCon() {
        try {
            return DatabaseConnection.getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}

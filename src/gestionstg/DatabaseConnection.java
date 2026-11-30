
package gestionstg;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL =
            System.getenv("GESTIONSTG_DB_URL");

    private static final String USER =
            System.getenv("GESTIONSTG_DB_USER");

    private static final String PASSWORD =
            System.getenv("GESTIONSTG_DB_PASSWORD");

    public static Connection getConnection() throws SQLException {

        if (URL == null || USER == null || PASSWORD == null
                || URL.isBlank() || USER.isBlank() || PASSWORD.isBlank()) {
            throw new SQLException(
                    "Configuration Oracle manquante. Vérifiez les variables d'environnement."
            );
        }

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}

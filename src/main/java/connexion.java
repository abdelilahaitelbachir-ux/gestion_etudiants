
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class connexion {

    public static Connection getConnection() throws SQLException {

        String url = "jdbc:sqlserver://localhost:1433;"
                + "databaseName=gestion_etudiants;"
                + "encrypt=true;"
                + "trustServerCertificate=true;"
                + "integratedSecurity=false;";

        String user = "java_user";
        String password = "Java@2026Strong!";

        return DriverManager.getConnection(url, user, password);
    }
}

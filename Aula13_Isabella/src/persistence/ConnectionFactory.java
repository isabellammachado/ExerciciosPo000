// ConnectionFactory.java
package persistence;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    private static final String url = "jdbc:postgresql://localhost:5432/aula9";
    private static final String usuario = "postgres";
    private static final String senha = "postgres";

    public static Connection conectar() {
        System.out.println("Conectando no banco de dados.....");
        try {
            Connection connection = DriverManager.getConnection(url, usuario, senha);
            System.out.println("Conectado com sucesso!");
            return connection;
        } catch (SQLException e) {
            System.err.println("Não foi possível conectar...");
            e.printStackTrace();
            return null;
        }
    }
}

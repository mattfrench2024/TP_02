import java.sql.*;

public class Conexao {
    private static Connection conn;

    public static Connection getConnection() throws SQLException, ClassNotFoundException {
        if (conn == null || conn.isClosed()) {
            // Carregar driver JDBC
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            // Conexão com autenticação Windows
            String url = "jdbc:sqlserver://localhost:1433;databaseName=hospital;integratedSecurity=true;";
            conn = DriverManager.getConnection(url);
        }
        return conn;
    }
}

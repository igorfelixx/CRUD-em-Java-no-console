import java.sql.*;

public class Conexao {
    private static final String URL = "jdbc:mysql://localhost:3306/escola";
    private static final String user = "root";
    private static final String password = "root";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, user, password);
    }
}

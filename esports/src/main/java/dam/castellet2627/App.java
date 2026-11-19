package dam.castellet2627;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
// Cadena de connexió JDBC
        String url = "jdbc:postgresql://localhost:5432/esports";
        String user = "admin@admin.com";
        String password = "admin";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            if (conn != null) {
                System.out.println("Connexió establerta amb èxit a PostgreSQL!");


            String sql = "SELECT d.nombre AS deportista, " +
                        "CASE " +
                        "   WHEN de.nombre IS NULL OR TRIM(de.nombre) = '' THEN 'Cap esport assignat' " +
                        "   ELSE de.nombre " +
                        "END AS deporte " +
                        "FROM deportistas d " +
                        "LEFT JOIN deportes de ON d.cod_deporte = de.cod";
                    PreparedStatement pstmt = conn.prepareStatement(sql);

                    ResultSet rs = pstmt.executeQuery();

                    while (rs.next()) {
                        String nombre = rs.getString("deportista");
                        String deporte = rs.getString("deporte");
                        System.out.println( "Deportista: " + nombre+"Deporte: "+deporte);
                        // bucle per recórrer els resultats de la consulta
                    }
                
            }
        } catch (SQLException e) {
            System.err.println("Error de connexió: " + e.getMessage());
        }    }
}

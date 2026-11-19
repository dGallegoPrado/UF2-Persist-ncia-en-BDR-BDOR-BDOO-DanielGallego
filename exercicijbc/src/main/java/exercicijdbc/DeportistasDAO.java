package exercicijdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DeportistasDAO implements DAO<Deportistas> {

    private Connection conn;

    public DeportistasDAO(Connection conn) {
        this.conn = conn;
    }

   @Override
    public void add(Deportistas item) {
        if (conn == null) return;

            String sql = "INSERT INTO deportistas (nombre, cod_deporte) VALUES (?, ?)";      
              try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, item.getnNomDeporista());
            ps.setInt(2, item.getcodEsport());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Deportistas> getAll() {
        List<Deportistas> llista = new ArrayList<>();
        if (conn == null) return llista;

        String sql = "SELECT cod, nombre, cod_deporte FROM deportistas ORDER BY cod";
        try (PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
llista.add(new Deportistas(rs.getInt("cod"), rs.getString("nombre"), rs.getInt("cod_deporte")));            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return llista;
    }

    public List<Deportistas> getByEsport(int idEsport) {
        List<Deportistas> llista = new ArrayList<>();
        if (conn == null) return llista;

        String sql = "SELECT cod, nombre, cod_deporte FROM deportistas WHERE cod_deporte = ? ORDER BY nombre";        
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEsport);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
llista.add(new Deportistas(rs.getInt("cod"), rs.getString("nombre"), rs.getInt("cod_deporte")));                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return llista;
    }
}

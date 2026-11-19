package exercicijdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EsportsDAO implements DAO<Esports> {
    private Connection conn;

    public EsportsDAO(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void add(Esports item) {
        if (conn == null) return;

        String sql = "INSERT INTO deportes (nombre) VALUES (?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, item.getNomEsport());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Esports> getAll() {
        List<Esports> llista = new ArrayList<>();
        if (conn == null) return llista;

            String sql = "SELECT cod, nombre FROM deportes ORDER BY cod";        
            try (PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                llista.add(new Esports(rs.getInt("cod"), rs.getString("nombre")));            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return llista;
    }
}
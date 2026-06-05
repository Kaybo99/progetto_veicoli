package Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.betacom.veicoli.models.Bici;
import com.betacom.veicoli.singleton.DbConnection;
import com.betacom.veicoli.singleton.QueryLoader;

public class BiciDAO {

    // =========================
    // FIND ALL
    // =========================
    public List<Bici> findAll() throws Exception {

        List<Bici> list = new ArrayList<>();

        Connection conn = DbConnection.getConnection();

        String sql = QueryLoader.get("bici.findAll");

        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Bici b = Bici.builder()
                    .id(rs.getInt("id_veicolo"))
                    .tipoVeicolo(rs.getString("tipo_veicolo"))
                    .numeroRuote(rs.getInt("numero_ruote"))

                    .idAlimentazione(rs.getInt("id_alimentazione"))
                    .idColore(rs.getInt("id_colore"))
                    .idMarca(rs.getInt("id_marca"))

                    .categoria(rs.getString("categoria"))
                    .annoProduzione(rs.getInt("anno_produzione"))
                    .modello(rs.getString("modello"))

                    .elettrica(rs.getBoolean("elettrica"))
                    .numeroMarce(rs.getInt("numero_marce"))
                    .build();

            list.add(b);
        }

        return list;
    }

    // =========================
    // FIND BY ID
    // =========================
    public Bici findById(int id) throws Exception {

        Connection conn = DbConnection.getConnection();

        String sql = QueryLoader.get("bici.findById");

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            return Bici.builder()
                    .id(rs.getInt("id_veicolo"))
                    .tipoVeicolo(rs.getString("tipo_veicolo"))
                    .numeroRuote(rs.getInt("numero_ruote"))

                    .idAlimentazione(rs.getInt("id_alimentazione"))
                    .idColore(rs.getInt("id_colore"))
                    .idMarca(rs.getInt("id_marca"))

                    .categoria(rs.getString("categoria"))
                    .annoProduzione(rs.getInt("anno_produzione"))
                    .modello(rs.getString("modello"))

                    .elettrica(rs.getBoolean("elettrica"))
                    .numeroMarce(rs.getInt("numero_marce"))
                    .build();
        }

        return null;
    }

    // =========================
    // INSERT
    // =========================
    public void insert(Bici b) throws Exception {

        Connection conn = DbConnection.getConnection();
        conn.setAutoCommit(false);

        try {

            // VEICOLO
            String sqlV = QueryLoader.get("bici.insert.veicolo");

            PreparedStatement psV =
                    conn.prepareStatement(sqlV, Statement.RETURN_GENERATED_KEYS);

            psV.setString(1, "BICI");
            psV.setInt(2, b.getNumeroRuote());

            psV.setInt(3, b.getIdAlimentazione());
            psV.setInt(4, b.getIdColore());
            psV.setInt(5, b.getIdMarca());

            psV.setString(6, b.getCategoria());
            psV.setInt(7, b.getAnnoProduzione());
            psV.setString(8, b.getModello());

            psV.executeUpdate();

            ResultSet rs = psV.getGeneratedKeys();
            rs.next();
            int id = rs.getInt(1);

            // BICI
            String sqlB = QueryLoader.get("bici.insert.bici");

            PreparedStatement psB = conn.prepareStatement(sqlB);

            psB.setInt(1, id);
            psB.setBoolean(2, b.isElettrica());
            psB.setInt(3, b.getNumeroMarce());

            psB.executeUpdate();

            conn.commit();

        } catch (Exception e) {
            conn.rollback();
            throw e;
        }
    }

    // =========================
    // UPDATE
    // =========================
    public void update(Bici b) throws Exception {

        Connection conn = DbConnection.getConnection();
        conn.setAutoCommit(false);

        try {

            String sqlV = QueryLoader.get("bici.update.veicolo");

            PreparedStatement psV = conn.prepareStatement(sqlV);

            psV.setInt(1, b.getNumeroRuote());
            psV.setInt(2, b.getIdAlimentazione());
            psV.setInt(3, b.getIdColore());
            psV.setInt(4, b.getIdMarca());

            psV.setString(5, b.getCategoria());
            psV.setInt(6, b.getAnnoProduzione());
            psV.setString(7, b.getModello());
            psV.setInt(8, b.getId());

            psV.executeUpdate();

            String sqlB = QueryLoader.get("bici.update.bici");

            PreparedStatement psB = conn.prepareStatement(sqlB);

            psB.setBoolean(1, b.isElettrica());
            psB.setInt(2, b.getNumeroMarce());
            psB.setInt(3, b.getId());

            psB.executeUpdate();

            conn.commit();

        } catch (Exception e) {
            conn.rollback();
            throw e;
        }
    }

    // =========================
    // DELETE
    // =========================
    public void delete(int id) throws Exception {

        Connection conn = DbConnection.getConnection();
        conn.setAutoCommit(false);

        try {

            
            PreparedStatement psB = conn.prepareStatement(
                    QueryLoader.get("bici.delete.bici")
            );
            psB.setInt(1, id);
            psB.executeUpdate();

       
            PreparedStatement psV = conn.prepareStatement(
                    QueryLoader.get("bici.delete.veicolo")
            );
            psV.setInt(1, id);
            psV.executeUpdate();

            conn.commit();

        } catch (Exception e) {
            conn.rollback();
            throw e;
        }
    }
}
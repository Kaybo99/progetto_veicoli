package Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.betacom.veicoli.models.Moto;
import com.betacom.veicoli.singleton.DbConnection;
import com.betacom.veicoli.singleton.QueryLoader;

public class MotoDAO {

    // =========================
    // FIND ALL
    // =========================
    public List<Moto> findAll() throws Exception {

        List<Moto> list = new ArrayList<>();
        Connection conn = DbConnection.getConnection();

        String sql = QueryLoader.get("moto.findAll");

        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Moto m = Moto.builder()
                    .id(rs.getInt("id_veicolo"))
                    .tipoVeicolo(rs.getString("tipo_veicolo"))
                    .numeroRuote(rs.getInt("numero_ruote"))

                    .idAlimentazione(rs.getInt("id_alimentazione"))
                    .idColore(rs.getInt("id_colore"))
                    .idMarca(rs.getInt("id_marca"))

                    .categoria(rs.getString("categoria"))
                    .annoProduzione(rs.getInt("anno_produzione"))
                    .modello(rs.getString("modello"))

                    .targa(rs.getString("targa"))
                    .cilindrata(rs.getInt("cilindrata"))
                    .build();

            list.add(m);
        }

        return list;
    }

    // =========================
    // FIND BY ID
    // =========================
    public Moto findById(int id) throws Exception {

        Connection conn = DbConnection.getConnection();

        String sql = QueryLoader.get("moto.findById");

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            return Moto.builder()
                    .id(rs.getInt("id_veicolo"))
                    .tipoVeicolo(rs.getString("tipo_veicolo"))
                    .numeroRuote(rs.getInt("numero_ruote"))

                    .idAlimentazione(rs.getInt("id_alimentazione"))
                    .idColore(rs.getInt("id_colore"))
                    .idMarca(rs.getInt("id_marca"))

                    .categoria(rs.getString("categoria"))
                    .annoProduzione(rs.getInt("anno_produzione"))
                    .modello(rs.getString("modello"))

                    .targa(rs.getString("targa"))
                    .cilindrata(rs.getInt("cilindrata"))
                    .build();
        }

        return null;
    }

    // =========================
    // INSERT
    // =========================
    public void insert(Moto m) throws Exception {

        Connection conn = DbConnection.getConnection();
        conn.setAutoCommit(false);

        try {

            String sqlV = QueryLoader.get("moto.insert.veicolo");

            PreparedStatement psV =
                    conn.prepareStatement(sqlV, Statement.RETURN_GENERATED_KEYS);

            psV.setString(1, "MOTO");
            psV.setInt(2, m.getNumeroRuote());

            psV.setInt(3, m.getIdAlimentazione());
            psV.setInt(4, m.getIdColore());
            psV.setInt(5, m.getIdMarca());

            psV.setString(6, m.getCategoria());
            psV.setInt(7, m.getAnnoProduzione());
            psV.setString(8, m.getModello());

            psV.executeUpdate();

            ResultSet rs = psV.getGeneratedKeys();
            rs.next();
            int id = rs.getInt(1);

            String sqlM = QueryLoader.get("moto.insert.moto");

            PreparedStatement psM = conn.prepareStatement(sqlM);

            psM.setInt(1, id);
            psM.setString(2, m.getTarga());
            psM.setInt(3, m.getCilindrata());

            psM.executeUpdate();

            conn.commit();

        } catch (Exception e) {
            conn.rollback();
            throw e;
        }
    }

    // =========================
    // UPDATE
    // =========================
    public void update(Moto m) throws Exception {

        Connection conn = DbConnection.getConnection();
        conn.setAutoCommit(false);

        try {

            String sqlV = QueryLoader.get("moto.update.veicolo");

            PreparedStatement psV = conn.prepareStatement(sqlV);

            psV.setInt(1, m.getNumeroRuote());
            psV.setInt(2, m.getIdAlimentazione());
            psV.setInt(3, m.getIdColore());
            psV.setInt(4, m.getIdMarca());
            psV.setString(5, m.getCategoria());
            psV.setInt(6, m.getAnnoProduzione());
            psV.setString(7, m.getModello());
            psV.setInt(8, m.getId());

            psV.executeUpdate();

            String sqlM = QueryLoader.get("moto.update.moto");

            PreparedStatement psM = conn.prepareStatement(sqlM);

            psM.setString(1, m.getTarga());
            psM.setInt(2, m.getCilindrata());
            psM.setInt(3, m.getId());

            psM.executeUpdate();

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

       
            PreparedStatement psM = conn.prepareStatement(
                    QueryLoader.get("moto.delete.moto")
            );
            psM.setInt(1, id);
            psM.executeUpdate();

       
            PreparedStatement psV = conn.prepareStatement(
                    QueryLoader.get("moto.delete.veicolo")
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
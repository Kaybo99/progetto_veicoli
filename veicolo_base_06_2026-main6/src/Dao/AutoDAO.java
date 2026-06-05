package Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.betacom.veicoli.models.Auto;
import com.betacom.veicoli.singleton.DbConnection;
import com.betacom.veicoli.singleton.QueryLoader;

public class AutoDAO {


    // FIND ALL
    
    public List<Auto> findAll() throws Exception {

        List<Auto> list = new ArrayList<>();
        Connection conn = DbConnection.getConnection();

        String sql = QueryLoader.get("auto.findAll");

        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Auto a = Auto.builder()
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
                    .numeroPorte(rs.getInt("numero_porte"))
                    .build();

            list.add(a);
        }

        return list;
    }

    // =========================
    // FIND BY ID
    // =========================
    public Auto findById(int id) throws Exception {

        Connection conn = DbConnection.getConnection();

        String sql = QueryLoader.get("auto.findById");

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            return Auto.builder()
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
                    .numeroPorte(rs.getInt("numero_porte"))
                    .build();
        }

        return null;
    }

    // =========================
    // INSERT
    // =========================
    public void insert(Auto a) throws Exception {

        Connection conn = DbConnection.getConnection();
        conn.setAutoCommit(false);

        try {

            String sqlV = QueryLoader.get("auto.insert.veicolo");

            PreparedStatement psV =
                    conn.prepareStatement(sqlV, Statement.RETURN_GENERATED_KEYS);

            psV.setString(1, "AUTO");
            psV.setInt(2, a.getNumeroRuote());
            psV.setInt(3, a.getIdAlimentazione());
            psV.setInt(4, a.getIdColore());
            psV.setInt(5, a.getIdMarca());
            psV.setString(6, a.getCategoria());
            psV.setInt(7, a.getAnnoProduzione());
            psV.setString(8, a.getModello());

            psV.executeUpdate();

            ResultSet rs = psV.getGeneratedKeys();
            rs.next();
            int id = rs.getInt(1);

            String sqlA = QueryLoader.get("auto.insert.auto");

            PreparedStatement psA = conn.prepareStatement(sqlA);

            psA.setInt(1, id);
            psA.setString(2, a.getTarga());
            psA.setInt(3, a.getCilindrata());
            psA.setInt(4, a.getNumeroPorte());

            psA.executeUpdate();

            conn.commit();

        } catch (Exception e) {
            conn.rollback();
            throw e;
        }
    }

    // =========================
    // UPDATE
    // =========================
    public void update(Auto a) throws Exception {

        Connection conn = DbConnection.getConnection();
        conn.setAutoCommit(false);

        try {

            String sqlV = QueryLoader.get("auto.update.veicolo");

            PreparedStatement psV = conn.prepareStatement(sqlV);

            psV.setInt(1, a.getNumeroRuote());
            psV.setInt(2, a.getIdAlimentazione());
            psV.setInt(3, a.getIdColore());
            psV.setInt(4, a.getIdMarca());
            psV.setString(5, a.getCategoria());
            psV.setInt(6, a.getAnnoProduzione());
            psV.setString(7, a.getModello());
            psV.setInt(8, a.getId());

            psV.executeUpdate();

            String sqlA = QueryLoader.get("auto.update.auto");

            PreparedStatement psA = conn.prepareStatement(sqlA);

            psA.setString(1, a.getTarga());
            psA.setInt(2, a.getCilindrata());
            psA.setInt(3, a.getNumeroPorte());
            psA.setInt(4, a.getId());

            psA.executeUpdate();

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

         
            PreparedStatement psA = conn.prepareStatement(
                    QueryLoader.get("auto.delete.auto")
            );
            psA.setInt(1, id);
            psA.executeUpdate();

            
            PreparedStatement psV = conn.prepareStatement(
                    QueryLoader.get("auto.delete.veicolo")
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
    

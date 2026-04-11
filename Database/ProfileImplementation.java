package IHM.Database;

import IHM.Database.ProfilDAO;
import IHM.Profile;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Map;

public class ProfileImplementation implements ProfilDAO {

    private Connection con;

    public ProfileImplementation() {
        con = DataBaseConnection.makeConnection();
    }

    @Override
    public boolean insertProfil(Profile p) {
        // Correction: 5 colonnes = 5 paramètres
        String sql = "INSERT INTO profil(nom, prenom, cycle, annee, semestre) VALUES(?,?,?,?,?)";
        PreparedStatement ps = null;
        ResultSet generatedKeys = null;

        try {
            ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, p.getNom());
            ps.setString(2, p.getPrenom());
            ps.setString(3, p.getCycle());
            ps.setString(4, p.getAnnee());
            ps.setString(5, p.getSemestre());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                generatedKeys = ps.getGeneratedKeys();
                if (generatedKeys.next()) {
                    int profilId = generatedKeys.getInt(1);

                    for (Map.Entry<String, Integer> entry : p.getLangues().entrySet()) {
                        String sqlLang = "INSERT INTO langue(langue, niveau, profil_id) VALUES(?,?,?)";
                        PreparedStatement psLang = con.prepareStatement(sqlLang);

                        psLang.setString(1, entry.getKey());
                        psLang.setInt(2, entry.getValue());
                        psLang.setInt(3, profilId);

                        psLang.executeUpdate();
                        psLang.close();
                    }
                }
                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            // Nettoyage des ressources
            try {
                if (generatedKeys != null) generatedKeys.close();
                if (ps != null) ps.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return false;
    }
}
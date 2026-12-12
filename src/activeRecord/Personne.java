package activeRecord;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
public class Personne {

    private int id;
    private String nom;
    private String prenom;

    public Personne(int id,String nom, String prenom){
        this.id=id;
        this.nom=nom;
        this.prenom=prenom;
    }
    public Personne(String nom, String prenom) {
        this.id = -1;
        this.nom = nom;
        this.prenom = prenom;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public static ArrayList<Personne> findAll() throws SQLException, ClassNotFoundException {
        ArrayList<Personne> personnes = new ArrayList<>();
        Connection connect = DBConnection.getConnection();

        String sql = "SELECT id, nom, prenom FROM personne";
        try (Statement stmt = connect.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Personne p = new Personne(rs.getInt("id"), rs.getString("nom"), rs.getString("prenom"));
                personnes.add(p);
            }
        }
        return personnes;
    }
    public static Personne findById(int id) throws SQLException, ClassNotFoundException {
        Connection connect = DBConnection.getConnection();
        String sql = "SELECT id, nom, prenom FROM personne WHERE id = ?";

        try (PreparedStatement pstmt = connect.prepareStatement(sql)) {
            pstmt.setInt(1, id);//evite la concatenation de l'id
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Personne(rs.getInt("id"), rs.getString("nom"), rs.getString("prenom"));
                }
            }
        }
        return null;
    }

    public static ArrayList<Personne> findByName(String nom) throws SQLException, ClassNotFoundException {
        ArrayList<Personne> personnes = new ArrayList<>();
        Connection connect = DBConnection.getConnection();
        String sql = "SELECT id, nom, prenom FROM personne WHERE nom = ?";

        try (PreparedStatement pstmt = connect.prepareStatement(sql)) {
            pstmt.setString(1, nom);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    personnes.add(new Personne(rs.getInt("id"), rs.getString("nom"), rs.getString("prenom")));
                }
            }
        }
        return personnes;
    }

}
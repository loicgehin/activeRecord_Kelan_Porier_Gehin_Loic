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


    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public static ArrayList<Personne> findAll() throws SQLException {
        ArrayList<Personne> personnes = new ArrayList<>();
        Connection connect=null;
        try {
            connect = DBConnection.getConnection();
        }catch (ClassNotFoundException e) {
            System.err.println(e.getMessage());
            return null;
        }
        String sql = "SELECT id, nom, prenom FROM Personne";
        try (Statement stmt = connect.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Personne p = new Personne(rs.getInt("id"), rs.getString("nom"), rs.getString("prenom"));
                personnes.add(p);
            }
        }
        return personnes;
    }
    public static Personne findById(int id) throws SQLException {
        Connection connect=null;
        try {
            connect = DBConnection.getConnection();
        }catch (ClassNotFoundException e) {
            System.err.println(e.getMessage());
            return null;
        }
        String sql = "SELECT id, nom, prenom FROM Personne WHERE id = ?";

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

    public static ArrayList<Personne> findByName(String nom) throws SQLException {
        ArrayList<Personne> personnes = new ArrayList<>();
        Connection connect=null;
        try {
            connect = DBConnection.getConnection();
        }catch (ClassNotFoundException e) {
            System.err.println(e.getMessage());
            return null;
        }
        String sql = "SELECT id, nom, prenom FROM Personne WHERE nom = ?";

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

    public static void createTable() throws SQLException {
        Connection connect=null;
        try {
            connect = DBConnection.getConnection();
        }catch (ClassNotFoundException e) {
            System.err.println(e.getMessage());
            return;
        }
        String sql = "CREATE TABLE IF NOT EXISTS Personne ("
                + "id int(11) NOT NULL AUTO_INCREMENT, "
                + "nom varchar(40) NOT NULL, "
                + "prenom varchar(40) NOT NULL, "
                + "PRIMARY KEY (id)"
                + ") ENGINE=InnoDB DEFAULT CHARSET=latin1";
        try (Statement stmt = connect.createStatement()) {
            stmt.executeUpdate(sql);
        }
    }

    public static void deleteTable() throws SQLException {
        Connection connect=null;
        try {
            connect = DBConnection.getConnection();
        }catch (ClassNotFoundException e) {
            System.err.println(e.getMessage());
            return;
        }        String sql = "DROP TABLE IF EXISTS Personne";
        try (Statement stmt = connect.createStatement()) {
            stmt.executeUpdate(sql);
        }
    }

    public void save() throws SQLException {
        if (this.id == -1) {
            saveNew();
        } else {
            update();
        }
    }

    private void saveNew() throws SQLException {
        Connection connect=null;
        try {
            connect = DBConnection.getConnection();
        }catch (ClassNotFoundException e) {
            System.err.println(e.getMessage());
            return;
        }

        String sql = "INSERT INTO Personne (nom, prenom) VALUES (?, ?)";

        try (PreparedStatement pstmt = connect.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, this.nom);
            pstmt.setString(2, this.prenom);
            pstmt.executeUpdate();
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    this.id = rs.getInt(1);
                }
            }
        }
    }

    private void update() throws SQLException{
        Connection connect=null;
        try {
            connect = DBConnection.getConnection();
        }catch (ClassNotFoundException e) {
            System.err.println(e.getMessage());
            return;
        }
        String sql = "UPDATE Personne SET nom = ?, prenom = ? WHERE id = ?";

        try (PreparedStatement pstmt = connect.prepareStatement(sql)) {
            pstmt.setString(1, this.nom);
            pstmt.setString(2, this.prenom);
            pstmt.setInt(3, this.id);
            pstmt.executeUpdate();
        }
    }

    public void delete() throws SQLException {
        if (this.id == -1) {
            return;
        }
        Connection connect=null;
        try {
            connect = DBConnection.getConnection();
        }catch (ClassNotFoundException e) {
            System.err.println(e.getMessage());
            return;
        }
        String sql = "DELETE FROM Personne WHERE id = ?";

        try (PreparedStatement pstmt = connect.prepareStatement(sql)) {
            pstmt.setInt(1, this.id);
            pstmt.executeUpdate();
        }
        this.id = -1;
    }

    @Override
    public String toString() {
        return "Personne{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                '}';
    }
}
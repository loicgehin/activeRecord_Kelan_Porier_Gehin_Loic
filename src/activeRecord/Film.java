package activeRecord;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class Film {

    private String titre;
    private int id;
    private int id_rea;

    public Film(String titre, Personne realisateur) {
        this.id = -1;
        this.titre = titre;
        this.id_rea = (realisateur != null) ? realisateur.getId() : -1;
    }

    private Film(int id, String titre, int id_rea) {
        this.id = id;
        this.titre = titre;
        this.id_rea = id_rea;
    }

    public String getTitre() {
        return titre;
    }

    public int getId() {
        return id;
    }

    public int getId_rea() {
        return id_rea;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public void setRealisateur(Personne realisateur) {
        this.id_rea = (realisateur != null) ? realisateur.getId() : -1;
    }

    public static void createTable() throws SQLException {
        Connection connect=null;
        try {
            connect = DBConnection.getConnection();
        }catch (ClassNotFoundException e) {
            System.err.println(e.getMessage());
            return;
        }
        String sql = "CREATE TABLE IF NOT EXISTS Film ("
                + "id int(11) NOT NULL AUTO_INCREMENT, "
                + "titre varchar(40) NOT NULL, "
                + "id_rea int(11) DEFAULT NULL, "
                + "PRIMARY KEY (id), "
                + "KEY id_rea (id_rea), "
                + "CONSTRAINT film_ibfk_1 FOREIGN KEY (id_rea) REFERENCES Personne (id)"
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
        }
        String sql = "DROP TABLE IF EXISTS Film";
        try (Statement stmt = connect.createStatement()) {
            stmt.executeUpdate(sql);
        }
    }

    public static Film findById(int id) throws SQLException {
        Connection connect=null;
        try {
            connect = DBConnection.getConnection();
        }catch (ClassNotFoundException e) {
            System.err.println(e.getMessage());
            return null;
        }
        String sql = "SELECT id, titre, id_rea FROM Film WHERE id = ?";

        try (PreparedStatement pstmt = connect.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Film(rs.getInt("id"), rs.getString("titre"), rs.getInt("id_rea"));
                }
            }
        }
        return null;
    }

    public static ArrayList<Film> findAll() throws SQLException {
        ArrayList<Film> films = new ArrayList<>();
        Connection connect=null;
        try {
            connect = DBConnection.getConnection();
        }catch (ClassNotFoundException e) {
            System.err.println(e.getMessage());
            return null;
        }
        String sql = "SELECT id, titre, id_rea FROM Film";

        try (Statement stmt = connect.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                films.add(new Film(rs.getInt("id"), rs.getString("titre"), rs.getInt("id_rea")));
            }
        }
        return films;
    }

    public static ArrayList<Film> findByRealisateur(Personne p) throws SQLException {
        ArrayList<Film> films = new ArrayList<>();
        if (p == null || p.getId() == -1) {
            return films;
        }
        Connection connect=null;
        try {
            connect = DBConnection.getConnection();
        }catch (ClassNotFoundException e) {
            System.err.println(e.getMessage());
            return null;
        }
        String sql = "SELECT id, titre, id_rea FROM Film WHERE id_rea = ?";

        try (PreparedStatement pstmt = connect.prepareStatement(sql)) {
            pstmt.setInt(1, p.getId());
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    films.add(new Film(rs.getInt("id"), rs.getString("titre"), rs.getInt("id_rea")));
                }
            }
        }
        return films;
    }

    public Personne getRealisateur() throws SQLException {
        if (this.id_rea == -1) {
            return null;
        }
        return Personne.findById(this.id_rea);
    }

    public void save() throws SQLException, RealisateurAbsentException {
        if (this.id_rea == -1) {
            throw new RealisateurAbsentException();
        }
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
        String sql = "INSERT INTO Film (titre, id_rea) VALUES (?, ?)";

        try (PreparedStatement pstmt = connect.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, this.titre);
            pstmt.setInt(2, this.id_rea);
            pstmt.executeUpdate();
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    this.id = rs.getInt(1);
                }
            }
        }
    }

    private void update() throws SQLException {
        Connection connect=null;
        try {
            connect = DBConnection.getConnection();
        }catch (ClassNotFoundException e) {
            System.err.println(e.getMessage());
            return;
        }
        String sql = "UPDATE Film SET titre = ?, id_rea = ? WHERE id = ?";

        try (PreparedStatement pstmt = connect.prepareStatement(sql)) {
            pstmt.setString(1, this.titre);
            pstmt.setInt(2, this.id_rea);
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

        String sql = "DELETE FROM Film WHERE id = ?";

        try (PreparedStatement pstmt = connect.prepareStatement(sql)) {
            pstmt.setInt(1, this.id);
            pstmt.executeUpdate();
        }
        this.id = -1;
    }

    @Override
    public String toString() {
        return "Film{" +
                "titre='" + titre + '\'' +
                ", id=" + id +
                ", id_rea=" + id_rea +
                '}';
    }
}
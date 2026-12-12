package activeRecord;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class TestFilm {

    private Personne spielberg;
    private Personne scott;
    private Personne kubrick;
    private Personne fincher;

    @BeforeEach
    void setUp() throws SQLException, RealisateurAbsentException {
        Personne.createTable();
        Film.createTable();

        spielberg = new Personne("Spielberg", "Steven");
        scott = new Personne("Scott", "Ridley");
        kubrick = new Personne("Kubrick", "Stanley");
        fincher = new Personne("Fincher", "David");
        spielberg.save();
        scott.save();
        kubrick.save();
        fincher.save();

        new Film("Arche perdue", spielberg).save();
        new Film("Alien", scott).save();
        new Film("Temple Maudit", spielberg).save();
        new Film("Blade Runner", scott).save();
        new Film("Alien3", fincher).save();
        new Film("Fight Club", fincher).save();
        new Film("Orange Mecanique", kubrick).save();
    }

    @AfterEach
    void tearDown() throws SQLException {
        Film.deleteTable();
        Personne.deleteTable();
    }

    @Test
    void testFindByIdAndGetRealisateur() throws SQLException {
        Film f = Film.findById(1);
        assertNotNull(f);
        assertEquals("Arche perdue", f.getTitre());
        Personne r = f.getRealisateur();
        assertNotNull(r);
        assertEquals("Spielberg", r.getNom());
    }

    @Test
    void testFindByRealisateur() throws SQLException {
        ArrayList<Film> films = Film.findByRealisateur(spielberg);
        assertEquals(2, films.size());
    }

    @Test
    void testSaveRealisateurAbsent() {
        Personne horsBase = new Personne("Nolan", "Christopher");
        Film f = new Film("Inception", horsBase);
        assertThrows(RealisateurAbsentException.class, f::save);
    }

    @Test
    void testUpdateAndDelete() throws SQLException, RealisateurAbsentException {
        Film f = Film.findById(2);
        assertNotNull(f);
        f.setTitre("Alien modifie");
        f.save();
        assertEquals("Alien modifie", Film.findById(2).getTitre());

        f.delete();
        assertEquals(-1, f.getId());
        assertNull(Film.findById(2));
    }
}
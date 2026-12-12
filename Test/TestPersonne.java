import activeRecord.DBConnection;
import activeRecord.Personne;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.sql.SQLException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class TestPersonne {

    @BeforeEach
    void setUp() throws SQLException {
        DBConnection.setNomDB("testpersonne");
    }

    @Test
    void testFindAll() throws SQLException, ClassNotFoundException {
        ArrayList<Personne> personnes = Personne.findAll();
        assertNotNull(personnes);
        assertEquals(4, personnes.size());
        assertEquals("Spielberg", personnes.get(0).getNom());
        assertEquals("Steven", personnes.get(0).getPrenom());
        assertEquals(1, personnes.get(0).getId());
    }

    @Test
    void testFindByIdTrue() throws SQLException, ClassNotFoundException {
        Personne p = Personne.findById(2);
        assertNotNull(p);
        assertEquals(2, p.getId());
        assertEquals("Scott", p.getNom());
        assertEquals("Ridley", p.getPrenom());
    }

    @Test
    void testFindByIdFalse() throws SQLException, ClassNotFoundException {
        Personne p = Personne.findById(999);
        assertNull(p);
    }

    @Test
    void testFindByNameTrue() throws SQLException, ClassNotFoundException {
        ArrayList<Personne> personnes = Personne.findByName("Kubrick");
        assertNotNull(personnes);
        assertEquals(1, personnes.size());
        assertEquals(3, personnes.get(0).getId());
        assertEquals("Stanley", personnes.get(0).getPrenom());
    }
    @Test
    void testFindByNameInexistantFalse() throws SQLException, ClassNotFoundException {
        ArrayList<Personne> personnes = Personne.findByName("Tarantino");
        assertNotNull(personnes);
        assertTrue(personnes.isEmpty());
    }
}
package activeRecord;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.sql.SQLException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class TestPersonne {

    @BeforeEach
    void setUp() throws SQLException {
        DBConnection.setNomDB("testpersonne");
        Personne.createTable();
        new Personne("Spielberg", "Steven").save();
        new Personne("Scott", "Ridley").save();
        new Personne("Kubrick", "Stanley").save();
        new Personne("Fincher", "David").save();
    }

    @AfterEach
    void after() throws SQLException {
        Personne.deleteTable();
    }

    @Test
    void testFindAll() throws SQLException {
        ArrayList<Personne> personnes = Personne.findAll();
        assertNotNull(personnes);
        assertEquals(4, personnes.size());
        assertEquals("Spielberg", personnes.get(0).getNom());
        assertEquals("Steven", personnes.get(0).getPrenom());
        assertEquals(1, personnes.get(0).getId());
    }

    @Test
    void testFindByIdTrue() throws SQLException {
        Personne p = Personne.findById(2);
        assertNotNull(p);
        assertEquals(2, p.getId());
        assertEquals("Scott", p.getNom());
        assertEquals("Ridley", p.getPrenom());
    }

    @Test
    void testFindByIdFalse() throws SQLException {
        Personne p = Personne.findById(999);
        assertNull(p);
    }

    @Test
    void testFindByNameTrue() throws SQLException {
        ArrayList<Personne> personnes = Personne.findByName("Kubrick");
        assertNotNull(personnes);
        assertEquals(1, personnes.size());
        assertEquals(3, personnes.get(0).getId());
        assertEquals("Stanley", personnes.get(0).getPrenom());
    }

    @Test
    void testFindByNameInexistantFalse() throws SQLException {
        ArrayList<Personne> personnes = Personne.findByName("Tarantino");
        assertNotNull(personnes);
        assertTrue(personnes.isEmpty());
    }

    @Test
    void testSaveFind() throws SQLException {
        Personne p = new Personne("Cameron", "James");
        p.save();
        assertNotEquals(-1, p.getId());
        assertNotNull(Personne.findById(p.getId()));
    }

    @Test
    void testUpdate() throws SQLException {
        ArrayList<Personne> res = Personne.findByName("Kubrick");
        assertEquals(1, res.size());
        Personne k = res.get(0);
        k.setPrenom("Stanley2");
        k.save();
        assertEquals("Stanley2", Personne.findById(k.getId()).getPrenom());
    }

    @Test
    void testDelete() throws SQLException {
        Personne p = Personne.findById(1);
        assertNotNull(p);
        p.delete();
        assertEquals(-1, p.getId());
        assertNull(Personne.findById(1));
    }
}
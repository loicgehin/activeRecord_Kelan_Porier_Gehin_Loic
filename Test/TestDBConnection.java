import activeRecord.DBConnection;
import org.junit.jupiter.api.Test;
import java.sql.Connection;
import static org.junit.jupiter.api.Assertions.*;

class TestDBConnection {

    @Test
    void testSingletonEtChangementBase() throws Exception {
        Connection c1 = DBConnection.getConnection();
        Connection c2 = DBConnection.getConnection();

        assertNotNull(c1);
        if (c1!=c2){
            System.out.println("les deux connexxion doivent etre parreil");
        }
        assertEquals("testpersonne", c1.getCatalog());

        DBConnection.setNomDB("testpersonne2");
        Connection c3 = DBConnection.getConnection();

        assertNotNull(c3);
        assertNotSame(c1, c3);
        assertEquals("testpersonne2", c3.getCatalog());

        DBConnection.setNomDB("testpersonne");
    }
}
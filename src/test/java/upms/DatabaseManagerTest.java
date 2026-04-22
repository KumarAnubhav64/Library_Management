package upms;

import org.junit.jupiter.api.Test;
import upms.db.DatabaseManager;
import java.sql.Connection;
import static org.junit.jupiter.api.Assertions.*;

public class DatabaseManagerTest {
    @Test
    public void testConnection() throws Exception {
        DatabaseManager.init();
        Connection conn = DatabaseManager.getConnection();
        assertNotNull(conn);
    }
}

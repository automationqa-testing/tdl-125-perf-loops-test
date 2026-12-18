package demo;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

/** POSITIVE: database query inside a loop. Expect db-in-for (for-each and counter forms). */
public class DbInFor {
    public void loadEach(Statement st, List<String> ids) throws SQLException {
        for (String id : ids) {
            ResultSet rs = st.executeQuery("SELECT * FROM users WHERE id = '" + id + "'");
            rs.close();
        }
    }

    public void loadByIndex(Statement st, List<String> ids) throws SQLException {
        for (int i = 0; i < ids.size(); i++) {
            ResultSet rs = st.executeQuery("SELECT * FROM orders WHERE id = '" + ids.get(i) + "'");
            rs.close();
        }
    }
}

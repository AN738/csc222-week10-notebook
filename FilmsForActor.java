import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class FilmsForActor {
    public static void main(String[] args) {
        int actorId = 5; // Try changing this number

        String sql = """
            SELECT f.title
            FROM film f
            JOIN film_actor fa ON f.film_id = fa.film_id
            WHERE fa.actor_id = ?
            ORDER BY f.title;
        """;

        try (Connection conn = DB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, actorId);
            try (ResultSet rs = ps.executeQuery()) {
                System.out.println("Films for actor ID " + actorId + ":");
                System.out.println("-----------------------");
                while (rs.next()) {
                    System.out.println(rs.getString("title"));
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

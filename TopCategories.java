import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TopCategories {
    public static void main(String[] args) {
        String sql = """
            SELECT c.name AS category, COUNT(*) AS film_count
            FROM category c
            JOIN film_category fc ON c.category_id = fc.category_id
            GROUP BY c.name
            ORDER BY film_count DESC;
        """;

        try (Connection conn = DB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.printf("%-15s %s%n", "Category", "Film Count");
            System.out.println("-----------------------------");
            while (rs.next()) {
                System.out.printf("%-15s %d%n",
                        rs.getString("category"),
                        rs.getInt("film_count"));
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

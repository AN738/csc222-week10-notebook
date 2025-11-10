import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class FilmsByCategory {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a category (e.g., Action): ");
        String category = input.nextLine();

        String sql = """
            SELECT f.title
            FROM film f
            JOIN film_category fc ON f.film_id = fc.film_id
            JOIN category c ON fc.category_id = c.category_id
            WHERE c.name = ?
            ORDER BY f.title;
        """;

        try (Connection conn = DB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, category);

            try (ResultSet rs = ps.executeQuery()) {
                System.out.println("Films in category: " + category);
                System.out.println("--------------------------------");
                while (rs.next()) {
                    System.out.println(rs.getString("title"));
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

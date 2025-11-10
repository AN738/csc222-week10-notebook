import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TopCustomers {
    public static void main(String[] args) {
        String sql = """
            SELECT c.customer_id,
                   CONCAT(c.first_name, ' ', c.last_name) AS full_name,
                   COUNT(r.rental_id) AS rentals
            FROM customer c
            JOIN rental r ON c.customer_id = r.customer_id
            GROUP BY c.customer_id, full_name
            ORDER BY rentals DESC
            LIMIT 10;
        """;

        try (Connection conn = DB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.printf("%-6s %-25s %s%n", "ID", "Customer", "Rentals");
            System.out.println("----------------------------------------------");
            while (rs.next()) {
                System.out.printf("%-6d %-25s %d%n",
                        rs.getInt("customer_id"),
                        rs.getString("full_name"),
                        rs.getInt("rentals"));
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

import java.sql.*;
import java.util.Scanner;

public class InsertStudent {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Id: ");   int id = Integer.parseInt(sc.nextLine());
        System.out.print("Name: "); String name = sc.nextLine();
        System.out.print("Roll: "); int roll = Integer.parseInt(sc.nextLine());

        String sql = "INSERT INTO studentinfo(id, name, roll) VALUES (?, ?, ?)";
        try (Connection con = DriverManager.getConnection(
                     "jdbc:mysql://localhost:3306/cosmos", "student", "java123");
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, roll);
            int n = ps.executeUpdate();
            System.out.println(n + " record inserted");
        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Id " + id + " already exists");
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

 // ✅ Use the same package name as your other files
import Project.ConnectionProvider;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MedicineDAO {

    // ✅ 1. Add new medicine to the database
    public static void addMedicine(Medicine m) {
        String sql = "INSERT INTO medicine (name, manufacturer, batch_no, expiry_date, quantity, price, notes) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try {
            Connection con = ConnectionProvider.getCon();
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, m.getName());
            pst.setString(2, m.getManufacturer());
            pst.setString(3, m.getBatchNo());
            pst.setDate(4, Date.valueOf(m.getExpiryDate()));
            pst.setInt(5, m.getQuantity());
            pst.setDouble(6, m.getPrice());
            pst.setString(7, m.getNotes());
            pst.executeUpdate();
            System.out.println("✅ Medicine added successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ 2. Get all medicines from database (for table view)
    public static List<Medicine> getAllMedicines() {
        List<Medicine> list = new ArrayList<>();
        String sql = "SELECT * FROM medicine ORDER BY name";
        try {
            Connection con = ConnectionProvider.getCon();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                Medicine m = new Medicine();
                m.setId(rs.getInt("id"));
                m.setName(rs.getString("name"));
                m.setManufacturer(rs.getString("manufacturer"));
                m.setBatchNo(rs.getString("batch_no"));
                m.setExpiryDate(rs.getDate("expiry_date").toLocalDate());
                m.setQuantity(rs.getInt("quantity"));
                m.setPrice(rs.getDouble("price"));
                m.setNotes(rs.getString("notes"));
                list.add(m);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // ✅ 3. Delete a medicine by ID
    public static void deleteMedicine(int id) {
        String sql = "DELETE FROM medicine WHERE id=?";
        try {
            Connection con = ConnectionProvider.getCon();
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, id);
            pst.executeUpdate();
            System.out.println("🗑️ Medicine deleted successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ 4. Get a single medicine by ID
    public static Medicine getMedicineById(int id) {
        Medicine m = null;
        String sql = "SELECT * FROM medicine WHERE id=?";
        try {
            Connection con = ConnectionProvider.getCon();
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                m = new Medicine();
                m.setId(rs.getInt("id"));
                m.setName(rs.getString("name"));
                m.setManufacturer(rs.getString("manufacturer"));
                m.setBatchNo(rs.getString("batch_no"));
                m.setExpiryDate(rs.getDate("expiry_date").toLocalDate());
                m.setQuantity(rs.getInt("quantity"));
                m.setPrice(rs.getDouble("price"));
                m.setNotes(rs.getString("notes"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return m;
    }

    // ✅ 5. Update medicine details
    public static void updateMedicine(Medicine m) {
        String sql = "UPDATE medicine SET name=?, manufacturer=?, batch_no=?, expiry_date=?, quantity=?, price=?, notes=? WHERE id=?";
        try {
            Connection con = ConnectionProvider.getCon();
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, m.getName());
            pst.setString(2, m.getManufacturer());
            pst.setString(3, m.getBatchNo());
            pst.setDate(4, Date.valueOf(m.getExpiryDate()));
            pst.setInt(5, m.getQuantity());
            pst.setDouble(6, m.getPrice());
            pst.setString(7, m.getNotes());
            pst.setInt(8, m.getId());
            pst.executeUpdate();
            System.out.println("✏️ Medicine updated successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

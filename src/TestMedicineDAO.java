

import java.time.LocalDate;
import java.util.List;

public class TestMedicineDAO {
    public static void main(String[] args) {
        try {
            // ✅ Add a new medicine
            Medicine m = new Medicine("Paracetamol", "ABC Pharma", "B100", LocalDate.of(2026, 12, 31), 50, 2.5, "Pain relief");
            MedicineDAO.addMedicine(m);
            System.out.println("Medicine added!");

            // ✅ Get all medicines
            List<Medicine> list = MedicineDAO.getAllMedicines();
            for (Medicine med : list) {
                System.out.println(med);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

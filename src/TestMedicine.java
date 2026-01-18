import java.time.LocalDate;

public class TestMedicine {
    public static void main(String[] args) {
        Medicine m = new Medicine("Panadol", "GSK", "B2025",
                                  LocalDate.of(2026, 12, 31),
                                  100, 2.5, "Pain relief");
        System.out.println(m);
    }
}
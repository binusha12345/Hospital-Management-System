

import java.time.LocalDate;
import java.util.Objects;

public class Medicine {

    private int id;
    private String name;
    private String manufacturer;
    private String batchNo;
    private LocalDate expiryDate;
    private int quantity;
    private double price;
    private String notes;

    public Medicine() {}

    public Medicine(String name, String manufacturer, String batchNo,
                    LocalDate expiryDate, int quantity, double price, String notes) {
        this.name = name;
        this.manufacturer = manufacturer;
        this.batchNo = batchNo;
        this.expiryDate = expiryDate;
        this.quantity = quantity;
        this.price = price;
        this.notes = notes;
    }

    public Medicine(int id, String name, String manufacturer, String batchNo,
                    LocalDate expiryDate, int quantity, double price, String notes) {
        this.id = id;
        this.name = name;
        this.manufacturer = manufacturer;
        this.batchNo = batchNo;
        this.expiryDate = expiryDate;
        this.quantity = quantity;
        this.price = price;
        this.notes = notes;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getManufacturer() { return manufacturer; }
    public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; }

    public String getBatchNo() { return batchNo; }
    public void setBatchNo(String batchNo) { this.batchNo = batchNo; }

    public LocalDate getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDate expiryDate) { this.expiryDate = expiryDate; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) {
        if (quantity < 0) throw new IllegalArgumentException("quantity must be >= 0");
        this.quantity = quantity;
    }

    public double getPrice() { return price; }
    public void setPrice(double price) {
        if (price < 0) throw new IllegalArgumentException("price must be >= 0");
        this.price = price;
    }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public java.sql.Date getExpiryAsSqlDate() {
        return expiryDate == null ? null : java.sql.Date.valueOf(expiryDate);
    }

    public void setExpiryFromSqlDate(java.sql.Date sqlDate) {
        this.expiryDate = (sqlDate == null ? null : sqlDate.toLocalDate());
    }

    @Override
    public String toString() {
        return "Medicine{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", manufacturer='" + manufacturer + '\'' +
                ", batchNo='" + batchNo + '\'' +
                ", expiryDate=" + expiryDate +
                ", quantity=" + quantity +
                ", price=" + price +
                ", notes='" + notes + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Medicine)) return false;
        Medicine medicine = (Medicine) o;
        return id == medicine.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}


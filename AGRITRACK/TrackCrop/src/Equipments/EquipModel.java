package Equipments;

public class EquipModel {
    private int id;
    private String name;
    private int quantity;
    private String status;
    private int userId;

    // Constructor for inserting new equipment (no id yet)
    public EquipModel(String name, int quantity, String status, int userId) {
        this.name = name;
        this.quantity = quantity;
        this.status = status;
        this.userId = userId;
    }

    // Constructor for updating existing equipment (with id)
    public EquipModel(int id, String name, int quantity, String status, int userId) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.status = status;
        this.userId = userId;
        
    }

    // Getters & setters
    public int getId() {return id;}
    public void setId(int id) { this.id = id; }

    public String getName() {return name;}
    public void setName(String name) { this.name = name; }

    public int getQuantity() {return quantity;}
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getStatus() {return status;}
    public void setStatus(String status) { this.status = status; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

}

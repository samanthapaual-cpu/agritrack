package CropsPack;

import java.sql.Date;

public class CropModel {
    private int id;
    private int userId;
    private String name;
    private String type;
    private int quantity;
    private Date datePlanted;   
    private Date dateHarvest;  
    private String status;

    // Constructor with ID (for updates)
    public CropModel(int id, int userId, String name, String type, int quantity, Date datePlanted, Date dateHarvest, String status) {
        this.id = id;
        this.userId = userId;
        this.name = name;
        this.type = type;
        this.quantity = quantity;
        this.datePlanted = datePlanted;
        this.dateHarvest = dateHarvest;
        this.status = status;
    }

    // Constructor without ID (for inserts)
    public CropModel(int userId, String name, String type, int quantity, Date datePlanted, Date dateHarvest, String status) {
        this.userId = userId;
        this.name = name;
        this.type = type;
        this.quantity = quantity;
        this.datePlanted = datePlanted;
        this.dateHarvest = dateHarvest;
        this.status = status;
    }

    // Getters and Setters
    public int getId() { return id; }
    public int getUserId() { return userId; }
    public String getName() { return name; }
    public String getType() { return type; }
    public int getQuantity() { return quantity; }
    public Date getDatePlanted() { return datePlanted; }
    public Date getDateHarvest() { return dateHarvest; }
    public String getStatus() { return status; }

    public void setId(int id) { this.id = id; }
    public void setUserId(int userId) { this.userId = userId; }
    public void setName(String name) { this.name = name; }
    public void setType(String type) { this.type = type; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setDatePlanted(Date datePlanted) { this.datePlanted = datePlanted; }
    public void setDateHarvest(Date dateHarvest) { this.dateHarvest = dateHarvest; }
    public void setStatus(String status) { this.status = status; }

    
}

 



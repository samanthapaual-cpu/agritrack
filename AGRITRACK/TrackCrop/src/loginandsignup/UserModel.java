/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package loginandsignup;

/**
 *
 * @author Ella Mhay Paual
 */
public class UserModel {
    private int userId;
    private String fullName;

    public UserModel(int userId, String fullName, String email, String password) {
        this.userId = userId;
        this.fullName = fullName;
    }

    public int getUserId() {
        return userId;
   }

    public String getFullName() {
        return fullName;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
        }
}


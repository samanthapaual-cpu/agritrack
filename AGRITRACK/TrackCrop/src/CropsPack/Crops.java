package CropsPack;

import Equipments.Equipment;
import java.awt.HeadlessException;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import loginandsignup.Login;


     
public final class Crops extends javax.swing.JFrame {
    
   private final CropDao cropDao; 
   private final int userId;
 
   public Crops(int userId) throws SQLException, ClassNotFoundException{
    initComponents();
    this.userId = userId;
    setLocationRelativeTo(null);
    cropDao = new CropDao();
        
        
        
    statusComBox.setModel(new DefaultComboBoxModel<>(new String[] {
    "Planted", "Growing", "Harvested", "Pending"
    }));

    loadCropsIntoTable(); 
    

   cropTab.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && cropTab.getSelectedRow() != -1) {
                int row = cropTab.getSelectedRow();
                idField.setText(cropTab.getValueAt(row, 0).toString());
                cnameField.setText(cropTab.getValueAt(row, 1).toString());
                ctypeField.setText(cropTab.getValueAt(row, 2).toString());
                try {
                    qtySpinner.setValue(Integer.parseInt(cropTab.getValueAt(row, 3).toString()));
                } catch (NumberFormatException ex) {
                    qtySpinner.setValue(0);
                }
                datePlanted.setText(cropTab.getValueAt(row, 4).toString());
                dateHarvest.setText(cropTab.getValueAt(row, 5).toString());
                statusComBox.setSelectedItem(cropTab.getValueAt(row, 6).toString());
            }
        });
    }
   
    private void loadCropsIntoTable() throws SQLException, ClassNotFoundException{
        List<CropModel> crops = cropDao.getAllCrops(this.userId);
            DefaultTableModel model = (DefaultTableModel) cropTab.getModel();
            model.setRowCount(0);
        
        for (CropModel c : crops){
            model.addRow(new Object[]{
                c.getId(),
                c.getName(),
                c.getType(),
                c.getQuantity(),
                c.getDatePlanted(),
                c.getDateHarvest(),
                c.getStatus()
        });
        }
    }

    private void clearFields() {
        idField.setText("");
        cnameField.setText("");
        ctypeField.setText("");
        qtySpinner.setValue(0);
        datePlanted.setText("");
        dateHarvest.setText("");
        statusComBox.setSelectedIndex(0);
        cropTab.clearSelection();
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        addbtn = new javax.swing.JButton();
        clearBtn = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        dateHarvest = new javax.swing.JTextField();
        idField = new javax.swing.JTextField();
        cnameField = new javax.swing.JTextField();
        qtySpinner = new javax.swing.JSpinner();
        ctypeField = new javax.swing.JTextField();
        datePlanted = new javax.swing.JTextField();
        statusComBox = new javax.swing.JComboBox<>();
        delbtn = new javax.swing.JButton();
        upbtn = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        cropTab = new javax.swing.JTable();
        equipbtn = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(235, 235, 216));
        jPanel1.setPreferredSize(new java.awt.Dimension(1022, 643));
        jPanel1.setLayout(null);

        jLabel1.setBackground(new java.awt.Color(0, 102, 102));
        jLabel1.setFont(new java.awt.Font("Serif", 1, 12)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText(" A G R I T R A C K:  An Inventory Management System");
        jLabel1.setOpaque(true);
        jPanel1.add(jLabel1);
        jLabel1.setBounds(0, 0, 1030, 20);

        addbtn.setText("ADD ");
        addbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addbtnActionPerformed(evt);
            }
        });
        jPanel1.add(addbtn);
        addbtn.setBounds(780, 500, 90, 30);

        clearBtn.setText("CLEAR");
        clearBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearBtnActionPerformed(evt);
            }
        });
        jPanel1.add(clearBtn);
        clearBtn.setBounds(880, 540, 90, 30);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel2.setText("Quantity");
        jPanel1.add(jLabel2);
        jLabel2.setBounds(760, 240, 50, 30);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel3.setText("ID");
        jPanel1.add(jLabel3);
        jLabel3.setBounds(760, 30, 37, 16);

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel4.setText("Crop Type");
        jPanel1.add(jLabel4);
        jLabel4.setBounds(760, 170, 60, 16);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel5.setText("Date Planted");
        jPanel1.add(jLabel5);
        jLabel5.setBounds(760, 290, 80, 16);

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel6.setText("Date to Harvest");
        jPanel1.add(jLabel6);
        jLabel6.setBounds(760, 360, 90, 20);

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel7.setText("Status");
        jPanel1.add(jLabel7);
        jLabel7.setBounds(770, 440, 37, 16);

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel8.setText("Crop Name");
        jPanel1.add(jLabel8);
        jLabel8.setBounds(760, 100, 70, 16);

        dateHarvest.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dateHarvestActionPerformed(evt);
            }
        });
        jPanel1.add(dateHarvest);
        dateHarvest.setBounds(760, 380, 240, 40);

        idField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                idFieldActionPerformed(evt);
            }
        });
        jPanel1.add(idField);
        idField.setBounds(760, 50, 240, 40);

        cnameField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cnameFieldActionPerformed(evt);
            }
        });
        jPanel1.add(cnameField);
        cnameField.setBounds(760, 120, 240, 40);

        qtySpinner.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                qtySpinnerStateChanged(evt);
            }
        });
        jPanel1.add(qtySpinner);
        qtySpinner.setBounds(820, 240, 64, 30);

        ctypeField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ctypeFieldActionPerformed(evt);
            }
        });
        jPanel1.add(ctypeField);
        ctypeField.setBounds(760, 190, 240, 40);

        datePlanted.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                datePlantedActionPerformed(evt);
            }
        });
        jPanel1.add(datePlanted);
        datePlanted.setBounds(760, 310, 240, 40);

        statusComBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        statusComBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                statusComBoxActionPerformed(evt);
            }
        });
        jPanel1.add(statusComBox);
        statusComBox.setBounds(810, 430, 140, 40);

        delbtn.setText("DELETE");
        delbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                delbtnActionPerformed(evt);
            }
        });
        jPanel1.add(delbtn);
        delbtn.setBounds(780, 540, 90, 30);

        upbtn.setText("UPDATE");
        upbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                upbtnActionPerformed(evt);
            }
        });
        jPanel1.add(upbtn);
        upbtn.setBounds(880, 500, 90, 30);

        jScrollPane1.setBackground(new java.awt.Color(198, 244, 198));

        cropTab.setBackground(new java.awt.Color(198, 244, 198));
        cropTab.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        cropTab.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Crop Name", "Crop Type", "Quantity", "Date Planted", "Date to Harvest", "Status"
            }
        ));
        jScrollPane1.setViewportView(cropTab);

        jPanel1.add(jScrollPane1);
        jScrollPane1.setBounds(20, 20, 720, 590);

        equipbtn.setText("Equipment");
        equipbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                equipbtnActionPerformed(evt);
            }
        });
        jPanel1.add(equipbtn);
        equipbtn.setBounds(130, 630, 130, 30);

        jButton1.setBackground(new java.awt.Color(0, 102, 102));
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Log Out");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1);
        jButton1.setBounds(30, 630, 90, 30);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 1025, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 681, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void addbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addbtnActionPerformed
       try {
        String name = cnameField.getText().trim();
        String type = ctypeField.getText().trim();
        int quantity = (Integer) qtySpinner.getValue();
        String planted = datePlanted.getText().trim();
        String harvest = dateHarvest.getText().trim();
        String status = (String) statusComBox.getSelectedItem();

        if (name.isEmpty() || type.isEmpty() || planted.isEmpty() || harvest.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        java.sql.Date plantedDate;
        java.sql.Date harvestDate;
        try {
            plantedDate = new java.sql.Date(sdf.parse(planted).getTime());
            harvestDate = new java.sql.Date(sdf.parse(harvest).getTime());
        } catch (java.text.ParseException ex) {
            JOptionPane.showMessageDialog(this, "Invalid date format! Use yyyy-MM-dd, e.g., 2025-11-29", "Date Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        CropModel crop;
           crop = new CropModel(this.userId, name, type, quantity, plantedDate, harvestDate, status);
            boolean success = cropDao.insertCrop(crop);

        if (success) {
            JOptionPane.showMessageDialog(this, "Crop added successfully!");
            clearFields();
            loadCropsIntoTable();
            
        } else {
            JOptionPane.showMessageDialog(this, "Failed to add crop.", "Error", JOptionPane.ERROR_MESSAGE);
        }
        } catch (HeadlessException | ClassNotFoundException | SQLException e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_addbtnActionPerformed

    private void dateHarvestActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dateHarvestActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_dateHarvestActionPerformed

    private void idFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_idFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_idFieldActionPerformed

    private void cnameFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cnameFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cnameFieldActionPerformed

    private void ctypeFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ctypeFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ctypeFieldActionPerformed

    private void datePlantedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_datePlantedActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_datePlantedActionPerformed

    private void clearBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearBtnActionPerformed
       clearFields();
    }//GEN-LAST:event_clearBtnActionPerformed

    private void qtySpinnerStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_qtySpinnerStateChanged

    }//GEN-LAST:event_qtySpinnerStateChanged

    private void statusComBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_statusComBoxActionPerformed


    }//GEN-LAST:event_statusComBoxActionPerformed

    private void upbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_upbtnActionPerformed
        try {
        String idText = idField.getText().trim();
        if (idText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select a crop to update.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

            int id = Integer.parseInt(idText);
            String name = cnameField.getText().trim();
            String type = ctypeField.getText().trim();
            int quantity = (Integer) qtySpinner.getValue();
            String planted = datePlanted.getText().trim();
            String harvest = dateHarvest.getText().trim();
            String status = (String) statusComBox.getSelectedItem();

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            java.sql.Date plantedDate;
            java.sql.Date harvestDate;
        try {
            plantedDate = new java.sql.Date(sdf.parse(planted).getTime());
            harvestDate = new java.sql.Date(sdf.parse(harvest).getTime());
        } catch (java.text.ParseException ex) {
            JOptionPane.showMessageDialog(this, "Invalid date format! Use yyyy-MM-dd, e.g., 2025-11-29", "Date Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        CropModel crop = new CropModel(id,this.userId, name, type, quantity, plantedDate, harvestDate, status);
        boolean success = cropDao.updateCrop(crop);


        if (!success) {
            JOptionPane.showMessageDialog(this, "Failed to update crop.", "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Crop updated successfully!");
            clearFields();
            loadCropsIntoTable();
          
        }
        } catch (HeadlessException | ClassNotFoundException | NumberFormatException | SQLException e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_upbtnActionPerformed

    private void delbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_delbtnActionPerformed
        String idText = idField.getText().trim();
        if (idText.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Select a crop to delete.", "Validation Error", JOptionPane.WARNING_MESSAGE);
        return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this crop?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        try {
            int cropId = Integer.parseInt(idText);
            boolean success = cropDao.deleteCrop(cropId,this.userId);

        if (success) {
            JOptionPane.showMessageDialog(this, "Crop deleted successfully!");
            clearFields();
            loadCropsIntoTable();
         
        } else {
            JOptionPane.showMessageDialog(this, "Failed to delete crop.", "Error", JOptionPane.ERROR_MESSAGE);
        }
        } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Invalid crop ID.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException | ClassNotFoundException e) {
        JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_delbtnActionPerformed

    private void equipbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_equipbtnActionPerformed
         try {
            Equipment equipFrame = new Equipment(userId);
            equipFrame.setVisible(true);
            equipFrame.pack();
            equipFrame.setLocationRelativeTo(null);
            this.dispose();
        } catch (SQLException | ClassNotFoundException ex) {
            Logger.getLogger(Equipment.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_equipbtnActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        int confirm = JOptionPane.showConfirmDialog(this,
        "Are you sure you want to logout?", "Logout Confirmation",
        JOptionPane.YES_NO_OPTION);

    if (confirm == JOptionPane.YES_OPTION) {
        try {
            // Open login screen
            Login loginFrame = new Login();
            loginFrame.setSize(800, 500);
            loginFrame.setVisible(true);
            loginFrame.pack();
            loginFrame.setLocationRelativeTo(null);

            // Close current window
            this.dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error opening login: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }}
    }//GEN-LAST:event_jButton1ActionPerformed

 

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addbtn;
    private javax.swing.JButton clearBtn;
    private javax.swing.JTextField cnameField;
    private javax.swing.JTable cropTab;
    private javax.swing.JTextField ctypeField;
    private javax.swing.JTextField dateHarvest;
    private javax.swing.JTextField datePlanted;
    private javax.swing.JButton delbtn;
    private javax.swing.JButton equipbtn;
    private javax.swing.JTextField idField;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSpinner qtySpinner;
    private javax.swing.JComboBox<String> statusComBox;
    private javax.swing.JButton upbtn;
    // End of variables declaration//GEN-END:variables

    
    }


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.library.librarymanegmentsystem;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class Manage_Member extends javax.swing.JPanel {

    private static final Logger logger = Logger.getLogger(Manage_Member.class.getName());
    public Manage_Member() {
        initComponents();
        this.removeAll();
        buildResponsiveUI();
        this.revalidate();
        this.repaint();
        loadMemberTable();
    }
    
    private void buildResponsiveUI() {
        setLayout(new BorderLayout(15, 15));
        setBorder(new EmptyBorder(20, 20, 20, 20));

        // 1. TOP HEADER PANEL
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setOpaque(false);

        jLabel7.setFont(new Font("Segoe UI", Font.BOLD, 20));
        jLabel7.setText("MANAGE MEMBERS");
        topPanel.add(jLabel7);

        add(topPanel, BorderLayout.NORTH);

        // 2. CENTER PANEL (Form Section on Left, Table on Right - Split Responsive Layout)
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Form Fields Container
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setOpaque(false);

        jLabel2.setFont(new Font("Segoe UI", Font.BOLD, 12));
        jLabel2.setText("MEMBER ID:");
        jLabel3.setFont(new Font("Segoe UI", Font.BOLD, 12));
        jLabel3.setText("NAME:");
        jLabel4.setFont(new Font("Segoe UI", Font.BOLD, 12));
        jLabel4.setText("EMAIL:");
        jLabel5.setFont(new Font("Segoe UI", Font.BOLD, 12));
        jLabel5.setText("CONTACT:");
        jLabel6.setFont(new Font("Segoe UI", Font.BOLD, 12));
        jLabel6.setText("ADDRESS:");

        jTextField5.setPreferredSize(new Dimension(140, 30));
        jTextField1.setPreferredSize(new Dimension(240, 30));
        jTextField2.setPreferredSize(new Dimension(240, 30));
        jTextField3.setPreferredSize(new Dimension(240, 30));
        jTextField4.setPreferredSize(new Dimension(240, 30));

        // Row 1: Member ID + Search
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        formPanel.add(jLabel2, gbc);

        JPanel idSearchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        idSearchPanel.setOpaque(false);
        idSearchPanel.add(jTextField5);

        jButton5.setText("SEARCH");
        jButton5.setPreferredSize(new Dimension(90, 30));
        idSearchPanel.add(jButton5);

        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1.0;
        formPanel.add(idSearchPanel, gbc);

        // Row 2: Name
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        formPanel.add(jLabel3, gbc);
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 1.0;
        formPanel.add(jTextField1, gbc);

        // Row 3: Email
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        formPanel.add(jLabel4, gbc);
        gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 1.0;
        formPanel.add(jTextField2, gbc);

        // Row 4: Contact
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0;
        formPanel.add(jLabel5, gbc);
        gbc.gridx = 1; gbc.gridy = 3; gbc.weightx = 1.0;
        formPanel.add(jTextField3, gbc);

        // Row 5: Address
        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0;
        formPanel.add(jLabel6, gbc);
        gbc.gridx = 1; gbc.gridy = 4; gbc.weightx = 1.0;
        formPanel.add(jTextField4, gbc);

        // Row 6: Action Buttons (Add, Clear, Delete)
        JPanel formBtnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        formBtnPanel.setOpaque(false);

        jButton1.setText("ADD");
        jButton3.setText("CLEAR");
        jButton4.setText("DELETE");

        formBtnPanel.add(jButton1);
        formBtnPanel.add(jButton3);
        formBtnPanel.add(jButton4);

        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2; gbc.insets = new Insets(12, 0, 0, 0);
        formPanel.add(formBtnPanel, gbc);

        // Table Customization
        jTable1.setRowHeight(26);
        jTable1.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));

        // Split Layout Grid Setup
        GridBagConstraints splitGbc = new GridBagConstraints();
        splitGbc.gridx = 0; splitGbc.gridy = 0;
        splitGbc.fill = GridBagConstraints.BOTH;
        splitGbc.weightx = 0.45; splitGbc.weighty = 1.0;
        splitGbc.insets = new Insets(0, 0, 0, 15);
        centerPanel.add(formPanel, splitGbc);

        splitGbc.gridx = 1; splitGbc.gridy = 0;
        splitGbc.weightx = 0.55; splitGbc.weighty = 1.0;
        splitGbc.insets = new Insets(0, 0, 0, 0);
        centerPanel.add(jScrollPane1, splitGbc);

        add(centerPanel, BorderLayout.CENTER);

        // 3. BOTTOM PANEL (BACK TO DASHBOARD Button)
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setOpaque(false);

        JButton btnBack = new JButton("BACK TO DASHBOARD");
        btnBack.setPreferredSize(new Dimension(180, 35));
        btnBack.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        btnBack.addActionListener(evt -> goBackToDashboard());

        bottomPanel.add(btnBack);
        add(bottomPanel, BorderLayout.SOUTH);

        // Event Listeners Re-binding
        //jButton1.addActionListener(this::jButton1ActionPerformed);
        //jButton2.addActionListener(this::jButton2ActionPerformed);
        //jButton3.addActionListener(this::jButton3ActionPerformed);
        //jButton4.addActionListener(this::jButton4ActionPerformed);
        //jButton5.addActionListener(this::jButton5ActionPerformed);

        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
    }

    public void loadMemberTable() {
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);

        String sql = "SELECT * FROM MEMBER";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("MEMBER_ID"),
                    rs.getString("NAME"),
                    rs.getString("EMAIL"),
                    rs.getString("CONTACT_NO"),
                    rs.getString("ADDRESS")
                });
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error loading member table", e);
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jTextField5 = new javax.swing.JTextField();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jTextField4 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();

        jLabel2.setText("Member ID");

        jLabel3.setText("Name");

        jLabel4.setText("Email");

        jLabel5.setText("Contact");

        jLabel6.setText("Address");

        jButton1.setText("ADD");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jButton2.setText("CANCEL");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        jButton3.setText("CLEAR");
        jButton3.addActionListener(this::jButton3ActionPerformed);

        jButton4.setText("DELETE");
        jButton4.addActionListener(this::jButton4ActionPerformed);

        jButton5.setText("SEARCH");
        jButton5.addActionListener(this::jButton5ActionPerformed);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Member ID", "Name", "Email", "Contact", "Address"
            }
        ));
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        jLabel7.setText("MANAGE MEMBERS");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jButton1)
                                .addGap(18, 18, 18)
                                .addComponent(jButton2)
                                .addGap(18, 18, 18)
                                .addComponent(jButton3)
                                .addGap(18, 18, 18)
                                .addComponent(jButton4))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 72, Short.MAX_VALUE))
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, 72, Short.MAX_VALUE)
                                        .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(116, 116, 116)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addGroup(layout.createSequentialGroup()
                                                .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(18, 18, 18)
                                                .addComponent(jButton5))
                                            .addComponent(jTextField1)))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(75, 75, 75)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel1)))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addGap(116, 116, 116)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(jTextField4, javax.swing.GroupLayout.DEFAULT_SIZE, 170, Short.MAX_VALUE)
                                            .addComponent(jTextField3)
                                            .addComponent(jTextField2, javax.swing.GroupLayout.Alignment.TRAILING))))))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addComponent(jLabel1)
                        .addGap(36, 36, 36))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2)
                            .addComponent(jButton5))))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(jButton2)
                    .addComponent(jButton3)
                    .addComponent(jButton4))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 294, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(75, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
    String memberId = jTextField5.getText().trim();
    String name = jTextField1.getText().trim();
    String email = jTextField2.getText().trim();
    String contact = jTextField3.getText().trim();
    String address = jTextField4.getText().trim();

    // 1. Fields  
    if (memberId.isEmpty() || name.isEmpty() || email.isEmpty() || contact.isEmpty() || address.isEmpty()) {
    JOptionPane.showMessageDialog(this, "All fields (Member ID, Name, Email, Contact, Address) are required!", "Validation Warning", JOptionPane.WARNING_MESSAGE);
    return;
}

    // 2. Name Validation 
    if (!name.matches("[a-zA-Z\\s]+")) {
        JOptionPane.showMessageDialog(this, "Name should contain only letters!", "Validation Error", JOptionPane.WARNING_MESSAGE);
        return;
    }

    // 3. Email Validation 
    if (!email.isEmpty() && !email.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
        JOptionPane.showMessageDialog(this, "Please enter a valid Email address!", "Validation Error", JOptionPane.WARNING_MESSAGE);
        return;
    }

    // 4. Contact Validation 
    if (!contact.matches("0\\d{9}")) {
        JOptionPane.showMessageDialog(this, "Contact Number must be 10 digits starting with 0!", "Validation Error", JOptionPane.WARNING_MESSAGE);
        return;
    }

    // Database 
    String sql = "INSERT INTO MEMBER (MEMBER_ID, NAME, EMAIL, CONTACT_NO, ADDRESS) VALUES (?, ?, ?, ?, ?)";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql)) {

        pst.setString(1, memberId);
        pst.setString(2, name);
        pst.setString(3, email);
        pst.setString(4, contact);
        pst.setString(5, address);

        int rows = pst.executeUpdate();
        if (rows > 0) {
            JOptionPane.showMessageDialog(this, "Member Added Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearFields();
            loadMemberTable();
        }

    } catch (SQLIntegrityConstraintViolationException e) {
        JOptionPane.showMessageDialog(this, "Member ID already exists!", "Duplicate Error", JOptionPane.ERROR_MESSAGE);
    } catch (Exception e) {
        logger.log(Level.SEVERE, "Error adding member", e);
        JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }


    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        clearFields();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        clearFields();
        jTable1.clearSelection();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        String memberId = jTextField5.getText().trim();

    if (memberId.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please enter or search a Member ID to delete!", "Warning", JOptionPane.WARNING_MESSAGE);
        return;
    }

    int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete Member ID: " + memberId + "?", 
            "Confirm Delete", JOptionPane.YES_NO_OPTION);

    if (confirm == JOptionPane.YES_OPTION) {
        String query = "DELETE FROM MEMBER WHERE MEMBER_ID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setString(1, memberId);
            int rowsDeleted = pst.executeUpdate();

            if (rowsDeleted > 0) {
                JOptionPane.showMessageDialog(this, "Member Deleted Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields();
                loadMemberTable();
            } else {
                JOptionPane.showMessageDialog(this, "Member ID not found!", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error deleting member", e);
            JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        String memberId = jTextField5.getText().trim();

    if (memberId.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please enter a Member ID to search!", "Warning", JOptionPane.WARNING_MESSAGE);
        return;
    }

    String query = "SELECT * FROM MEMBER WHERE MEMBER_ID = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(query)) {

        pst.setString(1, memberId);
        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            jTextField1.setText(rs.getString("NAME"));
            jTextField2.setText(rs.getString("EMAIL"));
            jTextField3.setText(rs.getString("CONTACT_NO"));
            jTextField4.setText(rs.getString("ADDRESS"));
                DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
                boolean foundInTable = false;
                for (int i = 0; i < model.getRowCount(); i++) {
                    if (model.getValueAt(i, 0).toString().equalsIgnoreCase(memberId)) {
                        jTable1.setRowSelectionInterval(i, i);
                        foundInTable = true;
                        break;
                    }
                }
                if (!foundInTable) {
                    jTable1.clearSelection();
                }

            } else {
                clearFieldsExceptId();
                jTable1.clearSelection();
                JOptionPane.showMessageDialog(this, "Member ID not found!", "Information", JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error fetching member details", e);
            JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_jButton5ActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
    int selectedRow = jTable1.getSelectedRow();

    if (selectedRow != -1) {
        // Table  columns  Text Fields  Auto-fill:
        jTextField5.setText(model.getValueAt(selectedRow, 0) != null ? model.getValueAt(selectedRow, 0).toString() : ""); // Member ID
        jTextField1.setText(model.getValueAt(selectedRow, 1) != null ? model.getValueAt(selectedRow, 1).toString() : ""); // Name
        jTextField2.setText(model.getValueAt(selectedRow, 2) != null ? model.getValueAt(selectedRow, 2).toString() : ""); // Email
        jTextField3.setText(model.getValueAt(selectedRow, 3) != null ? model.getValueAt(selectedRow, 3).toString() : ""); // Contact
        jTextField4.setText(model.getValueAt(selectedRow, 4) != null ? model.getValueAt(selectedRow, 4).toString() : ""); // Address
    }
    }//GEN-LAST:event_jTable1MouseClicked
    

    private void clearFields() {
        jTextField5.setText("");
        jTextField1.setText("");
        jTextField2.setText("");
        jTextField3.setText("");
        jTextField4.setText("");
    }

    private void clearFieldsExceptId() {
        jTextField1.setText("");
        jTextField2.setText("");
        jTextField3.setText("");
        jTextField4.setText("");
    }
    private void goBackToDashboard() {
        clearFields();
        java.awt.Container parent = this.getParent();
        while (parent != null && !(parent.getLayout() instanceof java.awt.CardLayout)) {
            parent = parent.getParent();
        }

        if (parent != null && parent.getLayout() instanceof java.awt.CardLayout) {
            java.awt.CardLayout cl = (java.awt.CardLayout) parent.getLayout();
            cl.show(parent, "Dashboard");

            java.awt.Window topWindow = javax.swing.SwingUtilities.getWindowAncestor(this);
            if (topWindow instanceof MainDashboard) {
                ((MainDashboard) topWindow).refreshDashboardData();
            }
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField5;
    // End of variables declaration//GEN-END:variables
}

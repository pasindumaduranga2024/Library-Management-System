package com.library.librarymanegmentsystem;

import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Edit_Admin extends javax.swing.JPanel {

    private static final Logger logger = Logger.getLogger(Edit_Admin.class.getName());

    public Edit_Admin() {
        initComponents(); // NetBeans GUI Builder Call

        // NetBeans Default Layout Override Issue_List Layout 
        this.removeAll();
        buildStandardClassicUI();
        this.revalidate();
        this.repaint();
    }

    private void buildStandardClassicUI() {
        setLayout(new BorderLayout(15, 15));
        setBorder(new EmptyBorder(20, 20, 20, 20));

        // 1. TOP HEADER PANEL (Issue_List  Title style )
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setOpaque(false);

        JLabel lblTitle = new JLabel("ADMIN MANAGEMENT");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        topPanel.add(lblTitle);

        add(topPanel, BorderLayout.NORTH);

        // 2. CENTER FORM PANEL (Standard Controls)
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        jLabel1.setFont(new Font("Segoe UI", Font.BOLD, 13));
        jLabel1.setText("USER_ID:");

        jLabel2.setFont(new Font("Segoe UI", Font.BOLD, 13));
        jLabel2.setText("NAME:");

        jLabel3.setFont(new Font("Segoe UI", Font.BOLD, 13));
        jLabel3.setText("PASSWORD:");

        jTextField1.setPreferredSize(new Dimension(180, 28));
        jTextField2.setPreferredSize(new Dimension(280, 28));
        jPasswordField1.setPreferredSize(new Dimension(280, 28));

        // Row 1: USER_ID + FETCH Button
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        centerPanel.add(jLabel1, gbc);

        JPanel idFetchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        idFetchPanel.setOpaque(false);
        idFetchPanel.add(jTextField1);

        jButton2.setText("FETCH");
        jButton2.setPreferredSize(new Dimension(90, 28));
        idFetchPanel.add(jButton2);

        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1.0;
        centerPanel.add(idFetchPanel, gbc);

        // Row 2: NAME
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        centerPanel.add(jLabel2, gbc);
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 1.0;
        centerPanel.add(jTextField2, gbc);

        // Row 3: PASSWORD
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        centerPanel.add(jLabel3, gbc);
        gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 1.0;
        centerPanel.add(jPasswordField1, gbc);

        // Action Buttons Row (ADD, UPDATE PASS, DELETE, CLEAR)
        JPanel formBtnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        formBtnPanel.setOpaque(false);

        jButton1.setText("ADD");
        jButton3.setText("UPDATE PASS");
        jButton4.setText("DELETE");
        jButton5.setText("CLEAR");

        formBtnPanel.add(jButton1);
        formBtnPanel.add(jButton3);
        formBtnPanel.add(jButton4);
        formBtnPanel.add(jButton5);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2; gbc.insets = new Insets(20, 0, 0, 0);
        centerPanel.add(formBtnPanel, gbc);

        add(centerPanel, BorderLayout.CENTER);

        // 3. BOTTOM PANEL (Issue_List  BACK TO DASHBOARD Button)
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setOpaque(false);

        JButton btnBack = new JButton("BACK TO DASHBOARD");
        btnBack.setPreferredSize(new Dimension(180, 35));
        btnBack.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        btnBack.addActionListener(evt -> goBackToDashboard());

        bottomPanel.add(btnBack);
        add(bottomPanel, BorderLayout.SOUTH);

        // Action Listeners Re-binding
        jButton1.addActionListener(this::jButton1ActionPerformed);
        jButton2.addActionListener(this::jButton2ActionPerformed);
        jButton3.addActionListener(this::jButton3ActionPerformed);
        jButton4.addActionListener(this::jButton4ActionPerformed);
        jButton5.addActionListener(this::jButton5ActionPerformed);
    }

    // 1. ADD ADMIN
    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        String adminId = jTextField1.getText().trim();
        String name = jTextField2.getText().trim();
        String password = new String(jPasswordField1.getPassword()).trim();

        if (adminId.isEmpty() || name.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields (ID, Name, Password)!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement("INSERT INTO ADMIN (USER_ID, NAME, PASSWORD) VALUES (?, ?, ?)")) {

            pst.setString(1, adminId);
            pst.setString(2, name);
            pst.setString(3, password);

            int rowsInserted = pst.executeUpdate();
            if (rowsInserted > 0) {
                JOptionPane.showMessageDialog(this, "New Admin added successfully!");
                clearFields();
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error adding admin", e);
            JOptionPane.showMessageDialog(this, "Error or Duplicate Admin ID: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // 2. FETCH ADMIN
    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
        String USER_ID = jTextField1.getText().trim();

        if (USER_ID.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Admin USER_ID!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement("SELECT NAME FROM ADMIN WHERE USER_ID = ?")) {

            pst.setString(1, USER_ID);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    jTextField2.setText(rs.getString("NAME"));
                    JOptionPane.showMessageDialog(this, "Admin record found!");
                } else {
                    JOptionPane.showMessageDialog(this, "No Admin found with this ID!", "Error", JOptionPane.ERROR_MESSAGE);
                    jTextField2.setText("");
                }
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error fetching admin", e);
            JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // 3. UPDATE PASSWORD
    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {
        String adminId = jTextField1.getText().trim();
        String newPassword = new String(jPasswordField1.getPassword()).trim();

        if (adminId.isEmpty() || newPassword.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter USER_ID and new Password!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement("UPDATE ADMIN SET PASSWORD = ? WHERE USER_ID = ?")) {

            pst.setString(1, newPassword);
            pst.setString(2, adminId);

            int rowsUpdated = pst.executeUpdate();
            if (rowsUpdated > 0) {
                JOptionPane.showMessageDialog(this, "Password updated successfully!");
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Update failed! Admin ID not found.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error updating password", e);
            JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // 4. DELETE ADMIN
    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {
        String adminId = jTextField1.getText().trim();

        if (adminId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter USER_ID to delete!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete Admin ID: " + adminId + "?", "Confirm Delete", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try (Connection con = DBConnection.getConnection();
                 PreparedStatement pst = con.prepareStatement("DELETE FROM ADMIN WHERE USER_ID = ?")) {

                pst.setString(1, adminId);
                int rowsDeleted = pst.executeUpdate();

                if (rowsDeleted > 0) {
                    JOptionPane.showMessageDialog(this, "Admin removed successfully!");
                    clearFields();
                } else {
                    JOptionPane.showMessageDialog(this, "Delete failed! Admin ID not found.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception e) {
                logger.log(Level.SEVERE, "Error deleting admin", e);
                JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // 5. CLEAR Button
    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {
        clearFields();
    }

    // 6. BACK TO DASHBOARD Action
    private void goBackToDashboard() {
        clearFields();
        java.awt.Container parent = this.getParent();
        while (parent != null && !(parent.getLayout() instanceof CardLayout)) {
            parent = parent.getParent();
        }

        if (parent != null && parent.getLayout() instanceof CardLayout) {
            CardLayout cl = (CardLayout) parent.getLayout();
            cl.show(parent, "Dashboard");

            java.awt.Window topWindow = SwingUtilities.getWindowAncestor(this);
            if (topWindow instanceof MainDashboard) {
                ((MainDashboard) topWindow).refreshDashboardData();
            }
        }
    }

    private void clearFields() {
        jTextField1.setText("");
        jTextField2.setText("");
        jPasswordField1.setText("");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jPasswordField1 = new javax.swing.JPasswordField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jLabel1.setText("USER_ID");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jLabel2.setText("NAME");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jLabel3.setText("PASSWORD");

        jButton1.setText("ADD");
        jButton2.setText("FETCH");
        jButton3.setText("UPDATE PASS");
        jButton4.setText("DELETE");
        jButton5.setText("CANCEL");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );
    }// </editor-fold>                        

    // Variables declaration - do not modify                     
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    // End of variables declaration                     
}
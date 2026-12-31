package com.library.librarymanegmentsystem;

import java.awt.*;
import java.awt.event.MouseEvent;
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

public class Admin_Details extends javax.swing.JPanel {

    private static final Logger logger = Logger.getLogger(Admin_Details.class.getName());
    private boolean isReadOnly = false;

    public Admin_Details() {
        this(false);
    }

    public Admin_Details(boolean isReadOnly) {
        this.isReadOnly = isReadOnly;
        initComponents();
        
        // NetBeans Layout Responsive Full-Width UI Override
        this.removeAll();
        buildModernUI();
        this.revalidate();
        this.repaint();

        loadAdminData();

        if (this.isReadOnly) {
            applyReadOnlyMode();
        }
    }

    private void buildModernUI() {
        setLayout(new BorderLayout(20, 20));
        setBackground(new Color(248, 250, 252));
        setBorder(new EmptyBorder(25, 30, 25, 30));

        // 1. TOP HEADER PANEL
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);

        JLabel lblTitle = new JLabel("ADMIN MANAGEMENT & DETAILS");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitle.setForeground(new Color(30, 41, 59));
        topPanel.add(lblTitle, BorderLayout.WEST);

        add(topPanel, BorderLayout.NORTH);

        // 2. CENTER CONTENT PANEL (Left: Form Controls, Right: Responsive Table)
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Form Fields Container
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setOpaque(false);

        jLabel1.setFont(new Font("Segoe UI", Font.BOLD, 13));
        jLabel1.setText("USER ID:");
        jLabel2.setFont(new Font("Segoe UI", Font.BOLD, 13));
        jLabel2.setText("NAME:");
        jLabel3.setFont(new Font("Segoe UI", Font.BOLD, 13));
        jLabel3.setText("PASSWORD:");

        jTextField1.setPreferredSize(new Dimension(160, 32));
        jTextField2.setPreferredSize(new Dimension(240, 32));
        jPasswordField1.setPreferredSize(new Dimension(240, 32));

        // Form Row 1: USER_ID + SEARCH BUTTON
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        formPanel.add(jLabel1, gbc);

        JPanel idSearchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        idSearchPanel.setOpaque(false);
        idSearchPanel.add(jTextField1);
        
        jButton2.setText("SEARCH");
        jButton2.setPreferredSize(new Dimension(90, 32));
        idSearchPanel.add(jButton2);

        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1.0;
        formPanel.add(idSearchPanel, gbc);

        // Form Row 2: NAME
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        formPanel.add(jLabel2, gbc);
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 1.0;
        formPanel.add(jTextField2, gbc);

        // Form Row 3: PASSWORD
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        formPanel.add(jLabel3, gbc);
        gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 1.0;
        formPanel.add(jPasswordField1, gbc);

        // Form Action Buttons Row
        JPanel formBtnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        formBtnPanel.setOpaque(false);

        jButton1.setText("ADD");
        jButton3.setText("UPDATE PASS");
        jButton4.setText("DELETE");
        jButton5.setText("CLEAR");

        createStyledButton(jButton1, new Color(16, 185, 129));
        createStyledButton(jButton2, new Color(14, 165, 233));
        createStyledButton(jButton3, new Color(245, 158, 11));
        createStyledButton(jButton4, new Color(239, 68, 68));
        createStyledButton(jButton5, new Color(100, 116, 139));

        formBtnPanel.add(jButton1);
        formBtnPanel.add(jButton3);
        formBtnPanel.add(jButton4);
        formBtnPanel.add(jButton5);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2; gbc.insets = new Insets(20, 0, 0, 0);
        formPanel.add(formBtnPanel, gbc);

        // Table Setup
        jTable1.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        jTable1.setRowHeight(28);
        jTable1.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        jTable1.getTableHeader().setBackground(new Color(226, 232, 240));

        JScrollPane scrollPane = new JScrollPane(jTable1);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(226, 232, 240), 1));

        // Split Layout: Form on Left, Table on Right (Responsive)
        GridBagConstraints splitGbc = new GridBagConstraints();
        splitGbc.gridx = 0; splitGbc.gridy = 0;
        splitGbc.fill = GridBagConstraints.BOTH;
        splitGbc.weightx = 0.45; splitGbc.weighty = 1.0;
        splitGbc.insets = new Insets(0, 0, 0, 20);
        centerPanel.add(formPanel, splitGbc);

        splitGbc.gridx = 1; splitGbc.gridy = 0;
        splitGbc.weightx = 0.55; splitGbc.weighty = 1.0;
        splitGbc.insets = new Insets(0, 0, 0, 0);
        centerPanel.add(scrollPane, splitGbc);

        add(centerPanel, BorderLayout.CENTER);

        // 3. BOTTOM PANEL (BACK Button)
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setOpaque(false);

        jButton6.setText("BACK TO DASHBOARD");
        createStyledButton(jButton6, new Color(30, 41, 59));
        jButton6.setPreferredSize(new Dimension(180, 38));
        bottomPanel.add(jButton6);

        add(bottomPanel, BorderLayout.SOUTH);

        // Event Listeners Re-binding
        jButton1.addActionListener(this::jButton1ActionPerformed);
        jButton2.addActionListener(this::jButton2ActionPerformed);
        jButton3.addActionListener(this::jButton3ActionPerformed);
        jButton4.addActionListener(this::jButton4ActionPerformed);
        jButton5.addActionListener(this::jButton5ActionPerformed);
        jButton6.addActionListener(this::jButton6ActionPerformed);

        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
    }

    private void createStyledButton(JButton btn, Color bg) {
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void applyReadOnlyMode() {
        jButton1.setVisible(false); // ADD
        jButton3.setVisible(false); // UPDATE PASS
        jButton4.setVisible(false); // DELETE
        jLabel3.setVisible(false);  // Password Label        
        jPasswordField1.setVisible(false);  
        
        jButton2.setVisible(true); 
        jButton2.setText("SEARCH"); 

        jTextField1.setEditable(true);  
        jTextField2.setEditable(false); 
        jPasswordField1.setEditable(false);
    }

    private void loadAdminData() {
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0); 
        String sql = "SELECT USER_ID, NAME FROM ADMIN"; 

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                String userId = rs.getString("USER_ID");
                String name = rs.getString("NAME");
                model.addRow(new Object[]{userId, name});
            }

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error loading admin data", e);
        }
    }

    private void jTable1MouseClicked(MouseEvent evt) {
        int selectedRow = jTable1.getSelectedRow();
        if (selectedRow != -1) {
            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
            jTextField1.setText(model.getValueAt(selectedRow, 0).toString());
            jTextField2.setText(model.getValueAt(selectedRow, 1).toString());
            jPasswordField1.setText(""); 
        }
    }

    // 1. ADD ADMIN
    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        String adminId = jTextField1.getText().trim();
        String name = jTextField2.getText().trim();
        String password = new String(jPasswordField1.getPassword()).trim();

        if (adminId.isEmpty() || name.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!name.matches("[a-zA-Z\\s]+")) {
            JOptionPane.showMessageDialog(this, "Name should contain only letters and spaces!", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String sql = "INSERT INTO ADMIN (USER_ID, NAME, PASSWORD) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, adminId);
            pst.setString(2, name);
            pst.setString(3, password);

            int rowsInserted = pst.executeUpdate();

            if (rowsInserted > 0) {
                JOptionPane.showMessageDialog(this, "New Admin added successfully!");
                clearFields();
                loadAdminData();
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            JOptionPane.showMessageDialog(this, "User ID already exists!", "Duplicate Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error inserting new admin", e);
            JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // 2. SEARCH / FETCH
    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
        String userId = jTextField1.getText().trim();

        if (userId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Admin USER_ID to Search!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        boolean found = false;

        for (int i = 0; i < model.getRowCount(); i++) {
            String tableUserId = model.getValueAt(i, 0).toString();

            if (tableUserId.equalsIgnoreCase(userId)) {
                jTable1.setRowSelectionInterval(i, i);
                jTable1.scrollRectToVisible(jTable1.getCellRect(i, 0, true));
                jTextField2.setText(model.getValueAt(i, 1).toString());
                found = true;
                break;
            }
        }

        if (!found) {
            JOptionPane.showMessageDialog(this, "Admin not found for ID: " + userId, "Not Found", JOptionPane.INFORMATION_MESSAGE);
            jTable1.clearSelection();
            jTextField2.setText("");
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

        String sql = "UPDATE ADMIN SET PASSWORD = ? WHERE USER_ID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, newPassword);
            pst.setString(2, adminId);

            int rowsUpdated = pst.executeUpdate();

            if (rowsUpdated > 0) {
                JOptionPane.showMessageDialog(this, "Password updated successfully!");
                clearFields();
                loadAdminData();
            } else {
                JOptionPane.showMessageDialog(this, "Update failed! Please check the Admin ID.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (SQLException e) {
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
            String sql = "DELETE FROM ADMIN WHERE USER_ID = ?";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setString(1, adminId);
                int rowsDeleted = pst.executeUpdate();

                if (rowsDeleted > 0) {
                    JOptionPane.showMessageDialog(this, "Admin removed successfully!");
                    clearFields();
                    loadAdminData();
                } else {
                    JOptionPane.showMessageDialog(this, "Delete failed! Admin ID not found.", "Error", JOptionPane.ERROR_MESSAGE);
                }

            } catch (SQLException e) {
                logger.log(Level.SEVERE, "Error deleting admin", e);
                JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // 5. CANCEL / CLEAR Button
    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {
        clearFields();
    }

    // 6. BACK Button (CardLayout Dashboard Data Auto-Refresh)
    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {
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

    private void clearFields() {
        jTextField1.setText("");
        jTextField2.setText("");
        jPasswordField1.setText("");
        jTable1.clearSelection();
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
        jButton6 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {
                "USER ID", "NAME"
            }
        ) {
            boolean[] canEdit = new boolean [] { false, false };
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jTable1);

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
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration                     
}
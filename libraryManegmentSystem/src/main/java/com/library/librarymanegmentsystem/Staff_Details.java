package com.library.librarymanegmentsystem;

import java.awt.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class Staff_Details extends javax.swing.JPanel {

    private static final Logger logger = Logger.getLogger(Staff_Details.class.getName());

    public Staff_Details() {
        initComponents(); // NetBeans Builder Call

        // NetBeans Default Layout Clean Responsive UI Override
        this.removeAll();
        buildResponsiveUI();
        this.revalidate();
        this.repaint();

        fetchStaffDetails();
    }

    private void buildResponsiveUI() {
        setLayout(new BorderLayout(15, 15));
        setBorder(new EmptyBorder(20, 20, 20, 20));

        // 1. TOP HEADER PANEL
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setOpaque(false);

        JLabel lblTitle = new JLabel("STAFF DETAILS");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        topPanel.add(lblTitle);

        add(topPanel, BorderLayout.NORTH);

        // 2. CENTER TABLE PANEL (Full Width Responsive)
        jTable1.setRowHeight(28);
        jTable1.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        
        add(jScrollPane1, BorderLayout.CENTER);

        // 3. BOTTOM BUTTONS PANEL (FETCH & BACK TO DASHBOARD)
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setOpaque(false);

        JPanel leftBtnGroup = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        leftBtnGroup.setOpaque(false);
        jButton1.setText("FETCH DATA");
        jButton1.setPreferredSize(new Dimension(130, 35));
        jButton1.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        leftBtnGroup.add(jButton1);

        JPanel rightBtnGroup = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        rightBtnGroup.setOpaque(false);
        jButton2.setText("BACK TO DASHBOARD");
        jButton2.setPreferredSize(new Dimension(180, 35));
        jButton2.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        rightBtnGroup.add(jButton2);

        bottomPanel.add(leftBtnGroup, BorderLayout.WEST);
        bottomPanel.add(rightBtnGroup, BorderLayout.EAST);

        add(bottomPanel, BorderLayout.SOUTH);

        // Action Listeners Re-binding
        jButton1.addActionListener(this::jButton1ActionPerformed);
        jButton2.addActionListener(this::jButton2ActionPerformed);
    }

    // Database Data Fetch Method
    private void fetchStaffDetails() {
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0); // Table clear 

        String sql = "SELECT STAFF_ID, NAME, CONTACT FROM STAFF";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                String staffId = rs.getString("STAFF_ID");
                String name = rs.getString("NAME");
                String contact = rs.getString("CONTACT");

                model.addRow(new Object[]{staffId, name, contact});
            }

            if (model.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "No staff records found!", "Information", JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error fetching staff details", e);
            JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {
                "STAFF_ID", "NAME", "CONTACT"
            }
        ) {
            boolean[] canEdit = new boolean [] { false, false, false };
            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jTable1);

        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jButton1.setText("FETCH");

        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jButton2.setText("BACK");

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

    // FETCH Button Action
    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        fetchStaffDetails();
    }

    // BACK Button Action (CardLayout Dashboard Data Auto-Refresh)
    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
        if (jTable1 != null) jTable1.clearSelection();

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

    // Encapsulation: Getter for Table Component
    public JTable getStaffTable() {
        return jTable1;
    }

    // Variables declaration - do not modify                     
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration  
}
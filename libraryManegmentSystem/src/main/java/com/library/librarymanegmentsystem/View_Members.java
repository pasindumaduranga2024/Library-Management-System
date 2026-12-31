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
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class View_Members extends javax.swing.JPanel {

    private static final Logger logger = Logger.getLogger(View_Members.class.getName());
    
   public View_Members() {
        initComponents(); // NetBeans Builder Call 

        // NetBeans Default Layout  Clean Responsive UI  Override 
        this.removeAll();
        buildResponsiveUI();
        this.revalidate();
        this.repaint();

        // Dynamic Real-Time Search Listener: Type  Table  Auto-Filter 
        jTextField1.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent evt) {
                loadMemberData(jTextField1.getText().trim());
            }
        });

        loadMemberData(""); // Members Table Load
    }

    private void buildResponsiveUI() {
        setLayout(new BorderLayout(15, 15));
        setBorder(new EmptyBorder(20, 20, 20, 20));

        // 1. TOP HEADER PANEL (Title & Search Controls)
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setOpaque(false);

        jLabel1.setFont(new Font("Segoe UI", Font.BOLD, 20));
        jLabel1.setText("MEMBER DETAILS");

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        searchPanel.setOpaque(false);

        jLabel2.setFont(new Font("Segoe UI", Font.BOLD, 13));
        jLabel2.setText("Search (ID / Name / Email):");

        jTextField1.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        jTextField1.setPreferredSize(new Dimension(250, 32));

        jButton2.setText("SEARCH");
        jButton2.setPreferredSize(new Dimension(90, 32));

        jButton3.setText("CLEAR");
        jButton3.setPreferredSize(new Dimension(90, 32));

        searchPanel.add(jLabel2);
        searchPanel.add(jTextField1);
        searchPanel.add(jButton2);
        searchPanel.add(jButton3);

        topPanel.add(jLabel1, BorderLayout.NORTH);
        topPanel.add(searchPanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);

        // 2. CENTER TABLE PANEL (Full Width Responsive)
        jTable1.setRowHeight(28);
        jTable1.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));

        add(jScrollPane1, BorderLayout.CENTER);

        // 3. BOTTOM PANEL (BACK TO DASHBOARD Button)
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setOpaque(false);

        jButton1.setText("BACK TO DASHBOARD");
        jButton1.setPreferredSize(new Dimension(180, 35));
        jButton1.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        bottomPanel.add(jButton1);

        add(bottomPanel, BorderLayout.SOUTH);

        // Action Listeners Re-binding
        jButton2.addActionListener(this::jButton2ActionPerformed);
        jButton3.addActionListener(this::jButton3ActionPerformed);
        jButton1.addActionListener(this::jButton1ActionPerformed);
    }

    // Dynamic Search & Data Load Function
    private void loadMemberData(String keyword) {
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0); // Table Clear 

        String sql = "SELECT MEMBER_ID, NAME, EMAIL, CONTACT_NO, ADDRESS FROM MEMBER "
                   + "WHERE MEMBER_ID LIKE ? OR NAME LIKE ? OR EMAIL LIKE ? OR CONTACT_NO LIKE ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            String searchKey = "%" + keyword.trim() + "%";
            pst.setString(1, searchKey);
            pst.setString(2, searchKey);
            pst.setString(3, searchKey);
            pst.setString(4, searchKey);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                String id = rs.getString("MEMBER_ID");
                String name = rs.getString("NAME");
                String email = rs.getString("EMAIL");
                String contact = rs.getString("CONTACT_NO");
                String address = rs.getString("ADDRESS");

                model.addRow(new Object[]{id, name, email, contact, address});
            }

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Database error during member load", e);
            JOptionPane.showMessageDialog(this, "Data load issue: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("MEMBER DETAILS");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Member ID", "Name", "Email", "Contact No", "Address"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jLabel2.setText("Member_ID");

        jTextField1.addActionListener(this::jTextField1ActionPerformed);

        jButton2.setText("Search");

        jButton3.setText("CANCEL");

        jButton1.setText("BACK");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(152, 152, 152))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jButton3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jButton1)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(39, 39, 39)
                                .addComponent(jButton2))))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 408, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 227, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton2))
                .addGap(63, 63, 63)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton3)
                    .addComponent(jButton1))
                .addContainerGap(69, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        jTextField1.setText("");
    jTable1.clearSelection();
    
    java.awt.Container parent = this.getParent();
    
    // Parent CardLayout Panel Check 
    while (parent != null && !(parent.getLayout() instanceof java.awt.CardLayout)) {
        parent = parent.getParent();
    }
    
    if (parent != null && parent.getLayout() instanceof java.awt.CardLayout) {
        java.awt.CardLayout cl = (java.awt.CardLayout) parent.getLayout();
        cl.show(parent, "Dashboard"); // MainDashboard Card Name  "Dashboard"
    } else {
        javax.swing.JOptionPane.showMessageDialog(this, "Parent Container or CardLayout Not Found!", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
    
}
    // MainDashboard Data Refresh 
java.awt.Window topWindow = javax.swing.SwingUtilities.getWindowAncestor(this);
    if (topWindow instanceof MainDashboard mainDashboard) {
            mainDashboard.refreshDashboardData();
}
    }//GEN-LAST:event_jButton1ActionPerformed
    // Search Button Event
    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {                                         
        String searchId = jTextField1.getText().trim();

        if (searchId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Enter Member ID !", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        boolean found = false;

        for (int i = 0; i < model.getRowCount(); i++) {
            String memberId = model.getValueAt(i, 0).toString();

            if (memberId.equalsIgnoreCase(searchId)) {
                jTable1.setRowSelectionInterval(i, i);
                jTable1.scrollRectToVisible(jTable1.getCellRect(i, 0, true));
                found = true;
                break;
            }
        }

        if (!found) {
            JOptionPane.showMessageDialog(this, "Member not found this Id!", "Not Found", JOptionPane.INFORMATION_MESSAGE);
            jTable1.clearSelection();
        }
    }                                        

    // Cancel Button Event
    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {                                         
        jTextField1.setText("");
        jTable1.clearSelection();
    }                                        

    // BACK Button Event (CardLayout Dashboard)
   
    
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    // End of variables declaration//GEN-END:variables
}

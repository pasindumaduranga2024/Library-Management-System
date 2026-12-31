/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.library.librarymanegmentsystem;

import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Issue_Book extends javax.swing.JPanel {

   private static final Logger logger = Logger.getLogger(Issue_Book.class.getName());
    public Issue_Book() {
        initComponents();
        
        this.removeAll();
        buildResponsiveUI();
        this.revalidate();
        this.repaint();
        setAutoDates();
    }
    private void buildResponsiveUI() {
        setLayout(new BorderLayout(15, 15));
        setBorder(new EmptyBorder(20, 20, 20, 20));

        // 1. TOP HEADER PANEL
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setOpaque(false);

        jLabel1.setFont(new Font("Segoe UI", Font.BOLD, 20));
        jLabel1.setText("ISSUE BOOK TO MEMBER");
        topPanel.add(jLabel1);

        add(topPanel, BorderLayout.NORTH);

        // 2. CENTER FORM PANEL (GridBag Centered Form)
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        jLabel2.setFont(new Font("Segoe UI", Font.BOLD, 13));
        jLabel2.setText("MEMBER ID:");

        jLabel5.setFont(new Font("Segoe UI", Font.BOLD, 13));
        jLabel5.setText("BOOK ID:");

        jLabel3.setFont(new Font("Segoe UI", Font.BOLD, 13));
        jLabel3.setText("ISSUE DATE:");

        jLabel4.setFont(new Font("Segoe UI", Font.BOLD, 13));
        jLabel4.setText("DUE DATE:");

        jTextField1.setPreferredSize(new Dimension(280, 32));
        jTextField2.setPreferredSize(new Dimension(280, 32));
        jTextField3.setPreferredSize(new Dimension(280, 32));
        jTextField4.setPreferredSize(new Dimension(280, 32));

        // Row 1: Member ID
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        centerPanel.add(jLabel2, gbc);
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1.0;
        centerPanel.add(jTextField1, gbc);

        // Row 2: Book ID
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        centerPanel.add(jLabel5, gbc);
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 1.0;
        centerPanel.add(jTextField2, gbc);

        // Row 3: Issue Date
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        centerPanel.add(jLabel3, gbc);
        gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 1.0;
        centerPanel.add(jTextField3, gbc);

        // Row 4: Due Date
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0;
        centerPanel.add(jLabel4, gbc);
        gbc.gridx = 1; gbc.gridy = 3; gbc.weightx = 1.0;
        centerPanel.add(jTextField4, gbc);

        // Row 5: Action Buttons (ISSUE, CLEAR)
        JPanel formBtnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        formBtnPanel.setOpaque(false);

        jButton1.setText("ISSUE BOOK");
        jButton1.setPreferredSize(new Dimension(120, 35));

        jButton3.setText("CLEAR");
        jButton3.setPreferredSize(new Dimension(90, 35));

        formBtnPanel.add(jButton1);
        formBtnPanel.add(jButton3);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2; gbc.insets = new Insets(20, 0, 0, 0);
        centerPanel.add(formBtnPanel, gbc);

        // Center Wrapper Panel (Form Center Align)
        JPanel centerWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        centerWrapper.setOpaque(false);
        centerWrapper.add(centerPanel);

        add(centerWrapper, BorderLayout.CENTER);

        // 3. BOTTOM PANEL (BACK TO DASHBOARD Button)
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setOpaque(false);

        jButton2.setText("BACK TO DASHBOARD");
        jButton2.setPreferredSize(new Dimension(180, 35));
        jButton2.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        bottomPanel.add(jButton2);

        add(bottomPanel, BorderLayout.SOUTH);

        // Action Listeners Re-binding
        jButton1.addActionListener(this::jButton1ActionPerformed);
        jButton2.addActionListener(this::jButton2ActionPerformed);
        jButton3.addActionListener(this::jButton3ActionPerformed);
    }
    

    private void setAutoDates() {
        LocalDate today = LocalDate.now();
        LocalDate dueDate = today.plusDays(14);

        jTextField3.setText(today.toString());
        jTextField4.setText(dueDate.toString());

        jTextField3.setEditable(false);
        jTextField4.setEditable(false);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jTextField4 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("Issue_Book");

        jLabel2.setText("Member ID");

        jLabel5.setText("Book ID");

        jLabel3.setText("Issue Date");

        jLabel4.setText("Due Date");

        jButton1.setText("ISSUE");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jButton2.setText("CANCEL");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        jButton3.setText("CLEAR");
        jButton3.addActionListener(this::jButton3ActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(39, 39, 39)
                        .addComponent(jButton2)
                        .addGap(36, 36, 36)
                        .addComponent(jButton3))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 66, Short.MAX_VALUE))
                        .addGap(36, 36, 36)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jTextField3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 250, Short.MAX_VALUE)
                            .addComponent(jTextField1, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addGap(43, 43, 43)
                                .addComponent(jLabel1))
                            .addComponent(jTextField2, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextField4))))
                .addContainerGap(68, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5))
                        .addGap(27, 27, 27)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3))
                        .addGap(27, 27, 27)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel4)
                            .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(208, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(109, 109, 109))))
        );
    }// </editor-fold>//GEN-END:initComponents
    private String generateNextIssueId(Connection con) {
        String issueId = "I001";
        String sql = "SELECT ISSUE_ID FROM ISSUE_BOOK ORDER BY ISSUE_ID DESC LIMIT 1";
        
        try (PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {
            
            if (rs.next()) {
                String lastId = rs.getString("ISSUE_ID");
                if (lastId != null && lastId.startsWith("I")) {
                    int idNum = Integer.parseInt(lastId.substring(1));
                    idNum++;
                    issueId = String.format("I%03d", idNum);
                }
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error generating issue ID", e);
        }
        return issueId;
    }
    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
       String memberId = jTextField1.getText().trim();
        String bookId = jTextField2.getText().trim();
        String issueDate = jTextField3.getText().trim();
        String dueDate = jTextField4.getText().trim();

        if (memberId.isEmpty() || bookId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Enter MemberID and BookID!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String checkMemberSql = "SELECT MEMBER_ID FROM MEMBER WHERE MEMBER_ID = ?";
        String checkBookSql = "SELECT COPIES FROM BOOK WHERE BOOK_ID = ?";
        String insertSql = "INSERT INTO ISSUE_BOOK (ISSUE_ID, MEMBER_ID, BOOK_ID, ISSUE_DATE, DUE_DATE, STATUS) VALUES (?, ?, ?, ?, ?, 'ISSUED')";
        String updateBookSql = "UPDATE BOOK SET COPIES = COPIES - 1 WHERE BOOK_ID = ?";

        try (Connection con = DBConnection.getConnection()) {

            // Member Check
            try (PreparedStatement pstMember = con.prepareStatement(checkMemberSql)) {
                pstMember.setString(1, memberId);
                try (ResultSet rsMember = pstMember.executeQuery()) {
                    if (!rsMember.next()) {
                        JOptionPane.showMessageDialog(this, "This MemberID not in System!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                }
            }

            // Book & Copies Check
            try (PreparedStatement pstBook = con.prepareStatement(checkBookSql)) {
                pstBook.setString(1, bookId);
                try (ResultSet rsBook = pstBook.executeQuery()) {
                    if (!rsBook.next()) {
                        JOptionPane.showMessageDialog(this, "This BookID not in System!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    int availableCopies = rsBook.getInt("COPIES");
                    if (availableCopies <= 0) {
                        JOptionPane.showMessageDialog(this, "This book is currently out of stock!", "Warning", JOptionPane.WARNING_MESSAGE);
                        return;
                    }
                }
            }

            String nextIssueId = generateNextIssueId(con);
            try (PreparedStatement pstInsert = con.prepareStatement(insertSql)) {
                pstInsert.setString(1, nextIssueId);
                pstInsert.setString(2, memberId);
                pstInsert.setString(3, bookId);
                pstInsert.setString(4, issueDate);
                pstInsert.setString(5, dueDate);

                int rows = pstInsert.executeUpdate();

                if (rows > 0) {
                    // Update Book Copies
                    try (PreparedStatement pstUpdate = con.prepareStatement(updateBookSql)) {
                        pstUpdate.setString(1, bookId);
                        pstUpdate.executeUpdate();
                    }

                    JOptionPane.showMessageDialog(this, "Book Successfully Issued!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    clearFields();
                }
            }

        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error issuing book", e);
            JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }                                        

    private void clearFields() {
        jTextField1.setText("");
        jTextField2.setText("");
        setAutoDates();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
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
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        clearFields();
    }//GEN-LAST:event_jButton3ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    // End of variables declaration//GEN-END:variables
}

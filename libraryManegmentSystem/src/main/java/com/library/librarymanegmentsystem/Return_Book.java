/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.library.librarymanegmentsystem;

import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Return_Book extends javax.swing.JPanel {

    private static final Logger logger = Logger.getLogger(Return_Book.class.getName());
    public Return_Book() {
        initComponents();
        this.removeAll();
        buildResponsiveUI();
        this.revalidate();
        this.repaint();
        initCustomSetup();
    }
    private void buildResponsiveUI() {
        setLayout(new BorderLayout(15, 15));
        setBorder(new EmptyBorder(20, 20, 20, 20));

        // 1. TOP HEADER PANEL
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setOpaque(false);

        jLabel1.setFont(new Font("Segoe UI", Font.BOLD, 20));
        jLabel1.setText("RETURN BOOK SYSTEM");
        topPanel.add(jLabel1);

        add(topPanel, BorderLayout.NORTH);

        // 2. CENTER FORM PANEL (GridBag Centered Form)
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        jLabel6.setFont(new Font("Segoe UI", Font.BOLD, 13));
        jLabel6.setText("ISSUE ID:");

        jLabel2.setFont(new Font("Segoe UI", Font.BOLD, 13));
        jLabel2.setText("MEMBER ID:");

        jLabel3.setFont(new Font("Segoe UI", Font.BOLD, 13));
        jLabel3.setText("BOOK ID:");

        jLabel4.setFont(new Font("Segoe UI", Font.BOLD, 13));
        jLabel4.setText("DUE DATE:");

        jLabel5.setFont(new Font("Segoe UI", Font.BOLD, 13));
        jLabel5.setText("RETURN DATE:");

        jLabel7.setFont(new Font("Segoe UI", Font.BOLD, 13));
        jLabel7.setText("FINE (LKR):");

        jTextField2.setPreferredSize(new Dimension(170, 32));
        jTextField1.setPreferredSize(new Dimension(280, 32));
        jTextField6.setPreferredSize(new Dimension(280, 32));
        jTextField3.setPreferredSize(new Dimension(280, 32));
        jTextField4.setPreferredSize(new Dimension(280, 32));
        jTextField5.setPreferredSize(new Dimension(280, 32));

        // Row 1: Issue ID + Search Button
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        centerPanel.add(jLabel6, gbc);

        JPanel idSearchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        idSearchPanel.setOpaque(false);
        idSearchPanel.add(jTextField2);

        jButton3.setText("SEARCH");
        jButton3.setPreferredSize(new Dimension(95, 32));
        idSearchPanel.add(jButton3);

        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1.0;
        centerPanel.add(idSearchPanel, gbc);

        // Row 2: Member ID
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        centerPanel.add(jLabel2, gbc);
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 1.0;
        centerPanel.add(jTextField1, gbc);

        // Row 3: Book ID
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        centerPanel.add(jLabel3, gbc);
        gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 1.0;
        centerPanel.add(jTextField6, gbc);

        // Row 4: Due Date
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0;
        centerPanel.add(jLabel4, gbc);
        gbc.gridx = 1; gbc.gridy = 3; gbc.weightx = 1.0;
        centerPanel.add(jTextField3, gbc);

        // Row 5: Return Date
        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0;
        centerPanel.add(jLabel5, gbc);
        gbc.gridx = 1; gbc.gridy = 4; gbc.weightx = 1.0;
        centerPanel.add(jTextField4, gbc);

        // Row 6: Fine
        gbc.gridx = 0; gbc.gridy = 5; gbc.weightx = 0;
        centerPanel.add(jLabel7, gbc);
        gbc.gridx = 1; gbc.gridy = 5; gbc.weightx = 1.0;
        centerPanel.add(jTextField5, gbc);

        // Row 7: Form Action Buttons (RETURN, CLEAR)
        JPanel formBtnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        formBtnPanel.setOpaque(false);

        jButton1.setText("RETURN BOOK");
        jButton1.setPreferredSize(new Dimension(130, 35));

        jButton2.setText("CLEAR");
        jButton2.setPreferredSize(new Dimension(90, 35));

        formBtnPanel.add(jButton1);
        formBtnPanel.add(jButton2);

        gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 2; gbc.insets = new Insets(18, 0, 0, 0);
        centerPanel.add(formBtnPanel, gbc);

        // Center Wrapper Container (Form Center Align )
        JPanel centerWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        centerWrapper.setOpaque(false);
        centerWrapper.add(centerPanel);

        add(centerWrapper, BorderLayout.CENTER);

        // 3. BOTTOM PANEL (BACK TO DASHBOARD Button)
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setOpaque(false);

        jButton5.setText("BACK TO DASHBOARD");
        jButton5.setPreferredSize(new Dimension(180, 35));
        jButton5.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        bottomPanel.add(jButton5);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void initCustomSetup() {
        // Return Date
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        jTextField4.setText(sdf.format(new Date())); 
        
        // TextFields Edit  (Display)
        jTextField1.setEditable(false); // MemberId
        jTextField6.setEditable(false); // BookId
        jTextField3.setEditable(false); // DueDate
        jTextField4.setEditable(false); // ReturnDate
        jTextField5.setEditable(false); // Fine Amount
        
        jButton3.addActionListener(evt -> searchIssue());
        jTextField2.addActionListener(evt -> searchIssue()); 

        // 2. Return Button
        jButton1.addActionListener(evt -> returnBook());

        // 3. Cancel Button (Fields reset)
        jButton2.addActionListener(evt -> clearFields());

        // 4. Back Button (Dashboard)
        jButton5.addActionListener(evt -> cancelToDashboard());
    }

    // 1. Issue ID Search Logic
    private void searchIssue() {
        String issueIdText = jTextField2.getText().trim();

        if (issueIdText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Enter Issue ID!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String sql = "SELECT MEMBER_ID, BOOK_ID, DUE_DATE, STATUS FROM ISSUE_BOOK WHERE ISSUE_ID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, issueIdText);

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    String status = rs.getString("STATUS");
                    
                    if ("RETURNED".equalsIgnoreCase(status)) {
                        JOptionPane.showMessageDialog(this, "This book has already been returned!", "Info", JOptionPane.INFORMATION_MESSAGE);
                        clearFields();
                        return;
                    }

                    jTextField1.setText(rs.getString("MEMBER_ID"));
                    jTextField6.setText(rs.getString("BOOK_ID"));
                    
                    String dueDateStr = rs.getString("DUE_DATE");
                    jTextField3.setText(dueDateStr);

                    // Fine 
                    calculateFine(dueDateStr);

                } else {
                    JOptionPane.showMessageDialog(this, "No data found for the entered Issue ID!", "Not Found", JOptionPane.ERROR_MESSAGE);
                    clearFields();
                }
            }

        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error searching issue ID", e);
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // 2. Fine Logic 
    private void calculateFine(String dueDateStr) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date dueDate = sdf.parse(dueDateStr);
            Date returnDate = sdf.parse(jTextField4.getText());

            if (returnDate.after(dueDate)) {
                long diffInMillies = Math.abs(returnDate.getTime() - dueDate.getTime());
                long diffDays = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);

                double finePerDay = 10.0; 
                double totalFine = diffDays * finePerDay;

                jTextField5.setText(String.valueOf(totalFine));
                
                JOptionPane.showMessageDialog(this, 
                "Book delivery date is " + diffDays + " days overdue!\nTotal fine amount collected: Rs. " + totalFine, 
                "Late Return Warning", 
                JOptionPane.INFORMATION_MESSAGE);
            } else {
                jTextField5.setText("0.0"); 
            }

        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error calculating fine", e);
            jTextField5.setText("0.0");
        }
    }

    // 3. Return Book Process (Database Transactions)
    private void returnBook() {
        String issueId = jTextField2.getText().trim();
        String memberId = jTextField1.getText().trim();
        String bookId = jTextField6.getText().trim();
        String dueDate = jTextField3.getText().trim();
        String returnDate = jTextField4.getText().trim();
        String fineText = jTextField5.getText().trim();

        if (issueId.isEmpty() || memberId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please search for the issue record first!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String updateIssueSql = "UPDATE ISSUE_BOOK SET STATUS = 'RETURNED' WHERE ISSUE_ID = ?";
        String updateBookSql = "UPDATE BOOK SET COPIES = COPIES + 1 WHERE BOOK_ID = ?";
        String insertReturnSql = "INSERT INTO RETURN_BOOK (RETURN_ID, ISSUE_ID, MEMBER_ID, BOOK_ID, DUE_DATE, RETURN_DATE, FINE) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);

            String nextReturnId = generateNextReturnId(con);

            try (PreparedStatement pst1 = con.prepareStatement(updateIssueSql);
                 PreparedStatement pst2 = con.prepareStatement(updateBookSql);
                 PreparedStatement pst3 = con.prepareStatement(insertReturnSql)) {

                pst1.setString(1, issueId);
                pst1.executeUpdate();

                pst2.setString(1, bookId);
                pst2.executeUpdate();

                double fineAmount = 0.0;
                try {
                    fineAmount = Double.parseDouble(fineText);
                } catch (NumberFormatException e) {
                    fineAmount = 0.0;
                }

                pst3.setString(1, nextReturnId);
                pst3.setString(2, issueId);
                pst3.setString(3, memberId);
                pst3.setString(4, bookId);
                pst3.setString(5, dueDate);
                pst3.setString(6, returnDate);
                pst3.setDouble(7, fineAmount);
                pst3.executeUpdate();

                con.commit();
                
                JOptionPane.showMessageDialog(this, "The book was successfully received!\nReturn ID: " + nextReturnId + "\nFine Amount: Rs. " + fineAmount, "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields();

            } catch (Exception e) {
                con.rollback(); 
                throw e;
            }

        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error returning book", e);
            JOptionPane.showMessageDialog(this, "Return Logic Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Auto RETURN_ID Generate Method(R001, R002 format)
    private String generateNextReturnId(Connection con) {
        String returnId = "R001";
        String sql = "SELECT RETURN_ID FROM RETURN_BOOK ORDER BY RETURN_ID DESC LIMIT 1";
        
        try (PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {
            
            if (rs.next()) {
                String lastId = rs.getString("RETURN_ID");
                if (lastId != null && lastId.startsWith("R")) {
                    int idNum = Integer.parseInt(lastId.substring(1));
                    idNum++;
                    returnId = String.format("R%03d", idNum);
                }
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error generating return ID", e);
        }
        return returnId;
    }

    private void clearFields() {
        jTextField2.setText("");
        jTextField1.setText("");
        jTextField6.setText("");
        jTextField3.setText("");
        jTextField5.setText("");
    }

    private void cancelToDashboard() {
        clearFields();
        java.awt.Container parent = this.getParent();
        if (parent instanceof javax.swing.JPanel) {
            java.awt.CardLayout cl = (java.awt.CardLayout) parent.getLayout();
            cl.show(parent, "Dashboard");
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jButton3 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jTextField6 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jTextField4 = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jTextField5 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("Return Book");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel6.setText("IssueId");

        jButton3.setText("Search");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel2.setText("MemberId");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel3.setText("BookId");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel4.setText("DueDate");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel5.setText("ReturnDate");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel7.setText("Fine");

        jButton1.setText("Return");

        jButton2.setText("Cancel");

        jButton5.setText("Back");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel1)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(37, 37, 37))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel2))
                                        .addGap(32, 32, 32))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(jLabel4)
                                            .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jTextField2)
                                    .addComponent(jTextField1)
                                    .addComponent(jTextField6)
                                    .addComponent(jTextField3)
                                    .addComponent(jTextField4)
                                    .addComponent(jTextField5, javax.swing.GroupLayout.DEFAULT_SIZE, 142, Short.MAX_VALUE)))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 48, Short.MAX_VALUE)
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jButton3)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 59, Short.MAX_VALUE)
                        .addComponent(jButton5)
                        .addGap(49, 49, 49))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel1)
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton3))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jTextField6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(60, 60, 60)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(79, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField5;
    private javax.swing.JTextField jTextField6;
    // End of variables declaration//GEN-END:variables
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package finals_ho2;

import java.awt.event.KeyEvent;
import javax.swing.JOptionPane;

/**
 *
 * @author reyes
 */
public class Frame extends javax.swing.JFrame {

    
    public Frame() {
        initComponents();
        
        this.setSize(910,500);
        setLocationRelativeTo(null);
        setVisible(true);
        search.requestFocusInWindow();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        items = new javax.swing.JComboBox<>();
        search = new javax.swing.JTextField();
        add = new javax.swing.JButton();
        remove = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(java.awt.Color.white);
        jPanel1.setLayout(null);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setForeground(java.awt.Color.white);
        jLabel1.setText("ACTIVITY NO. 2");
        jPanel1.add(jLabel1);
        jLabel1.setBounds(320, 20, 270, 60);

        items.setBackground(java.awt.Color.white);
        items.setForeground(java.awt.Color.black);
        items.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select", "Ethics", "Nationalian course", "NSTP", "Discrete mathematics", "OOP" }));
        items.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemsActionPerformed(evt);
            }
        });
        jPanel1.add(items);
        items.setBounds(333, 151, 243, 42);

        search.setBackground(java.awt.Color.white);
        search.setToolTipText("");
        search.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                searchKeyPressed(evt);
            }
        });
        jPanel1.add(search);
        search.setBounds(333, 208, 242, 42);

        add.setBorderPainted(false);
        add.setContentAreaFilled(false);
        add.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addActionPerformed(evt);
            }
        });
        add.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                addKeyPressed(evt);
            }
        });
        jPanel1.add(add);
        add.setBounds(330, 260, 120, 50);

        remove.setBorderPainted(false);
        remove.setContentAreaFilled(false);
        remove.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                removeActionPerformed(evt);
            }
        });
        remove.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                removeKeyPressed(evt);
            }
        });
        jPanel1.add(remove);
        remove.setBounds(460, 260, 120, 50);

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/finals_ho2/FINALS_HO2 background.png"))); // NOI18N
        jPanel1.add(jLabel2);
        jLabel2.setBounds(0, 0, 900, 500);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 899, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 495, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    public boolean status = false;
    private void addActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addActionPerformed
       
        boolean status = false;

            if (search.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please enter a product to add.");
                return;
            }

            for (int i = 0; i < items.getItemCount(); i++) {
                if (items.getItemAt(i).toString().equalsIgnoreCase(search.getText().trim())) {
                    status = true;
                    break;
                    
                }
            }

        if (status) {
            JOptionPane.showMessageDialog(null, "Product already exists.");
            System.out.print("Product already exists: " + search.getText().trim());
            search.setText(null);
            items.setSelectedIndex(0); 
        } else {
        int confirm = JOptionPane.showConfirmDialog(
            null,"Are you sure you want to add " + search.getText().trim() + " ?","Confirm Add",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            items.addItem(search.getText().trim());
            search.setText(null);
            JOptionPane.showMessageDialog(null, "Product added successfully.");
        }
        }
    }//GEN-LAST:event_addActionPerformed
public boolean remove_status = false;
    private void removeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_removeActionPerformed
        
        if (search.getText().isEmpty()) {
    JOptionPane.showMessageDialog(null, "Please input a product to remove.");
    return; 
}

        
        boolean found = false;

        for (int i = 0; i < items.getItemCount(); i++) {
            if (items.getItemAt(i).toString().equalsIgnoreCase(search.getText().trim())) {
                found = true;

                int confirm = JOptionPane.showConfirmDialog(null,"Are you sure you want to remove " + search.getText().trim() + " ?","Confirm Remove",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE
            );

            if (confirm == JOptionPane.YES_OPTION) {
                items.removeItemAt(i);
                search.setText(null);
                JOptionPane.showMessageDialog(null, search.getText().trim() + " removed successfully.");
            }
            break; 
     }
        }   

        if (!found) {
            JOptionPane.showMessageDialog(null, "Item " + search.getText().trim() + " not found in the list.");
            System.out.println("ITEM NOT FOUND");
    }
        
        
    }//GEN-LAST:event_removeActionPerformed

    private void itemsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemsActionPerformed
       
    }//GEN-LAST:event_itemsActionPerformed

    private void addKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_addKeyPressed
       
    }//GEN-LAST:event_addKeyPressed

    private void removeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_removeKeyPressed
        
    }//GEN-LAST:event_removeKeyPressed

    private void searchKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_searchKeyPressed
       if (evt.getKeyCode() == KeyEvent.VK_ENTER){
       add.doClick();
       } else if (evt.getKeyCode() == KeyEvent.VK_DELETE) {
       remove.doClick();
        }
       
    }//GEN-LAST:event_searchKeyPressed

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Frame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Frame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Frame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Frame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Frame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton add;
    private javax.swing.JComboBox<String> items;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JButton remove;
    private javax.swing.JTextField search;
    // End of variables declaration//GEN-END:variables
}

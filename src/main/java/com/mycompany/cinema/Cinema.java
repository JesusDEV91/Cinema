/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.cinema;

import java.util.ArrayList;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

/**
 *
 * @author Jesus Barroso
 */
public class Cinema extends javax.swing.JFrame {

  Sala salaMain;
  Sala salaVO;
  Sala sala3;
  Sala sala4;
    public Cinema() {
        initComponents();
        salaMain =  new Sala(VariablesFinales.CAPACITY_MAINSCREEN,VariablesFinales.PRICE_TICKET_MAINSCREEN, jLabelTITULOPELICULASALACENTRAL,jLabelResultadoTotalSales2,jLabelResultadoCapacity2,jLabelResultadoIncome2,jLabelResultadoOcupationPercentage2,jTextFieldNOMBREPELICULASALACENTRAL);
        salaVO =  new Sala(VariablesFinales.CAPACITY_SECOND_THIRDSCREEN,VariablesFinales.PRICE_TICKETS_SECOND_THIRD, jLabelTITULOPELICULASALAVO,jLabelResultadoTotalSales1,jLabelResultadoCapacity1,jLabelResultadoIncome1,jLabelResultadoOcupationPercentage1,jTextFieldNOMBREPELICULAVO);
        sala3 =  new Sala(VariablesFinales.CAPACITY_SECOND_THIRDSCREEN,VariablesFinales.PRICE_TICKETS_SECOND_THIRD, jLabelTITULOPELICULASALA3,jLabelResultadoTotalSales3,jLabelResultadoCapacity3,jLabelResultadoIncome3,jLabelResultadoOcupationPercentage3,jTextField2NombrePeliculaSala3);
        sala4 =  new Sala(VariablesFinales.CAPACITY_LASTSCREEN,VariablesFinales.PRICE_TICKETS_LASTSCREEN, jLabelTITULOPELICULASALA4,jLabelResultadoTotalSales,jLabelResultadoCapacity,jLabelResultadoIncome,jLabelResultadoOcupationPercentage,jTextFieldNOMBREPELICULASALA4);
        
    }
     
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabelSala4 = new javax.swing.JLabel();
        jLabelPelicula = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jLabelTotalSales = new javax.swing.JLabel();
        jLabelCapacity = new javax.swing.JLabel();
        jLabelIncome = new javax.swing.JLabel();
        jLabelResultadoTotalSales = new javax.swing.JLabel();
        jLabelResultadoCapacity = new javax.swing.JLabel();
        jLabelResultadoIncome = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabelResultadoPrice = new javax.swing.JLabel();
        jLabelOcupationPercentage = new javax.swing.JLabel();
        jLabelResultadoOcupationPercentage = new javax.swing.JLabel();
        jButtonAddSales = new javax.swing.JButton();
        jButtonRemoveSales = new javax.swing.JButton();
        jButtonOcupation = new javax.swing.JButton();
        jButtonClean = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jTextFieldNOMBREPELICULASALA4 = new javax.swing.JTextField();
        jLabelTITULOPELICULASALA4 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabelSalaVersionOriginal = new javax.swing.JLabel();
        jLabelPelicula1 = new javax.swing.JLabel();
        jButton4 = new javax.swing.JButton();
        jLabelTotalSales1 = new javax.swing.JLabel();
        jLabelCapacity1 = new javax.swing.JLabel();
        jLabelIncome1 = new javax.swing.JLabel();
        jLabelResultadoTotalSales1 = new javax.swing.JLabel();
        jLabelResultadoCapacity1 = new javax.swing.JLabel();
        jLabelResultadoIncome1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabelResultadoPrice1 = new javax.swing.JLabel();
        jLabelOcupationPercentage1 = new javax.swing.JLabel();
        jLabelResultadoOcupationPercentage1 = new javax.swing.JLabel();
        jButtonAddSales1 = new javax.swing.JButton();
        jButtonRemoveSales1 = new javax.swing.JButton();
        jButtonOcupation1 = new javax.swing.JButton();
        jButtonClean1 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jTextFieldNOMBREPELICULAVO = new javax.swing.JTextField();
        jLabelTITULOPELICULASALAVO = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabelSalaCentral2 = new javax.swing.JLabel();
        jLabelPelicula2 = new javax.swing.JLabel();
        jButton7 = new javax.swing.JButton();
        jLabelTotalSales2 = new javax.swing.JLabel();
        jLabelCapacity2 = new javax.swing.JLabel();
        jLabelIncome2 = new javax.swing.JLabel();
        jLabelResultadoTotalSales2 = new javax.swing.JLabel();
        jLabelResultadoCapacity2 = new javax.swing.JLabel();
        jLabelResultadoIncome2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabelResultadoPrice2 = new javax.swing.JLabel();
        jLabelOcupationPercentage2 = new javax.swing.JLabel();
        jLabelResultadoOcupationPercentage2 = new javax.swing.JLabel();
        jButtonAddSales2 = new javax.swing.JButton();
        jButtonRemoveSales2 = new javax.swing.JButton();
        jButtonOcupation2 = new javax.swing.JButton();
        jButtonClean2 = new javax.swing.JButton();
        jButtonDeleteMainScreen = new javax.swing.JButton();
        jTextFieldNOMBREPELICULASALACENTRAL = new javax.swing.JTextField();
        jLabelTITULOPELICULASALACENTRAL = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabelSala3 = new javax.swing.JLabel();
        jLabelPelicula3 = new javax.swing.JLabel();
        jButton10 = new javax.swing.JButton();
        jLabelTotalSales3 = new javax.swing.JLabel();
        jLabelCapacity3 = new javax.swing.JLabel();
        jLabelIncome3 = new javax.swing.JLabel();
        jLabelResultadoTotalSales3 = new javax.swing.JLabel();
        jLabelResultadoCapacity3 = new javax.swing.JLabel();
        jLabelResultadoIncome3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabelResultadoPrice3 = new javax.swing.JLabel();
        jLabelOcupationPercentage3 = new javax.swing.JLabel();
        jLabelResultadoOcupationPercentage3 = new javax.swing.JLabel();
        jButtonAddSales3 = new javax.swing.JButton();
        jButtonRemoveSales3 = new javax.swing.JButton();
        jButtonOcupation3 = new javax.swing.JButton();
        jButtonClean3 = new javax.swing.JButton();
        jButton12 = new javax.swing.JButton();
        jTextField2NombrePeliculaSala3 = new javax.swing.JTextField();
        jLabelTITULOPELICULASALA3 = new javax.swing.JLabel();
        jButton13 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));

        jLabelSala4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelSala4.setText("SALA 4");

        jLabelPelicula.setText("Película:");

        jButton1.setText("Cambiar");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jLabelTotalSales.setText("Total Sales: ");

        jLabelCapacity.setText("Capacity:");

        jLabelIncome.setText("Income");

        jLabelResultadoTotalSales.setText("0");

        jLabelResultadoCapacity.setText("30");

        jLabelResultadoIncome.setText("0$");

        jLabel2.setText("Price");

        jLabelResultadoPrice.setText("12$");

        jLabelOcupationPercentage.setText("Occupation Percentage");

        jLabelResultadoOcupationPercentage.setText("0%");

        jButtonAddSales.setText("Add Sales");
        jButtonAddSales.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonAddSalesActionPerformed(evt);
            }
        });

        jButtonRemoveSales.setText("Remove Sales");
        jButtonRemoveSales.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonRemoveSalesActionPerformed(evt);
            }
        });

        jButtonOcupation.setText("% Ocupation");
        jButtonOcupation.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonOcupationActionPerformed(evt);
            }
        });

        jButtonClean.setText("Clean");
        jButtonClean.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonCleanActionPerformed(evt);
            }
        });

        jButton3.setText("Delete Cinema");

        jLabelTITULOPELICULASALA4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(208, 208, 208)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButton3)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(0, 223, Short.MAX_VALUE)
                                .addComponent(jButtonClean))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabelSala4, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabelTITULOPELICULASALA4, javax.swing.GroupLayout.PREFERRED_SIZE, 274, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(21, 21, 21)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(jLabelIncome, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabelResultadoIncome))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(jLabelCapacity, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(jLabelTotalSales, javax.swing.GroupLayout.DEFAULT_SIZE, 63, Short.MAX_VALUE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabelResultadoCapacity)
                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                                        .addComponent(jButtonAddSales)
                                                        .addGap(23, 23, 23)
                                                        .addComponent(jButtonRemoveSales))
                                                    .addComponent(jLabelResultadoTotalSales, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(6, 6, 6)
                                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                                        .addComponent(jLabel2)
                                                        .addGap(18, 18, 18)
                                                        .addComponent(jLabelResultadoPrice))
                                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                            .addComponent(jButtonOcupation)
                                                            .addComponent(jLabelOcupationPercentage))
                                                        .addGap(18, 18, 18)
                                                        .addComponent(jLabelResultadoOcupationPercentage))))))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGap(60, 60, 60)
                                        .addComponent(jLabelPelicula, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jTextFieldNOMBREPELICULASALA4, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(jButton1)))))
                        .addGap(0, 51, Short.MAX_VALUE)))
                .addGap(69, 69, 69))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelSala4, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabelTITULOPELICULASALA4, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jTextFieldNOMBREPELICULASALA4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jButton1))
                    .addComponent(jLabelPelicula, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelTotalSales)
                    .addComponent(jLabelResultadoTotalSales)
                    .addComponent(jLabel2)
                    .addComponent(jLabelResultadoPrice))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelCapacity)
                    .addComponent(jLabelResultadoCapacity)
                    .addComponent(jLabelOcupationPercentage)
                    .addComponent(jLabelResultadoOcupationPercentage))
                .addGap(26, 26, 26)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelIncome, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelResultadoIncome))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonAddSales)
                    .addComponent(jButtonRemoveSales)
                    .addComponent(jButtonOcupation)
                    .addComponent(jButtonClean))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 15, Short.MAX_VALUE)
                .addComponent(jButton3)
                .addContainerGap())
        );

        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));

        jLabelSalaVersionOriginal.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelSalaVersionOriginal.setText("SALA VERSION ORIGINAL");

        jLabelPelicula1.setText("Película:");

        jButton4.setText("Cambiar");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jLabelTotalSales1.setText("Total Sales: ");

        jLabelCapacity1.setText("Capacity:");

        jLabelIncome1.setText("Income");

        jLabelResultadoTotalSales1.setText("0");

        jLabelResultadoCapacity1.setText("70");

        jLabelResultadoIncome1.setText("0$");

        jLabel3.setText("Price");

        jLabelResultadoPrice1.setText("8$");

        jLabelOcupationPercentage1.setText("Occupation Percentage");

        jLabelResultadoOcupationPercentage1.setText("0%");

        jButtonAddSales1.setText("Add Sales");
        jButtonAddSales1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonAddSales1ActionPerformed(evt);
            }
        });

        jButtonRemoveSales1.setText("Remove Sales");
        jButtonRemoveSales1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonRemoveSales1ActionPerformed(evt);
            }
        });

        jButtonOcupation1.setText("% Ocupation");
        jButtonOcupation1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonOcupation1ActionPerformed(evt);
            }
        });

        jButtonClean1.setText("Clean");
        jButtonClean1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonClean1ActionPerformed(evt);
            }
        });

        jButton6.setText("Delete Cinema");

        jLabelTITULOPELICULASALAVO.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabelIncome1, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabelResultadoIncome1))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabelCapacity1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabelTotalSales1, javax.swing.GroupLayout.DEFAULT_SIZE, 63, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabelResultadoCapacity1)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabelResultadoTotalSales1)
                                .addGap(153, 153, 153)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addComponent(jLabelOcupationPercentage1)
                                        .addGap(18, 18, 18)
                                        .addComponent(jLabelResultadoOcupationPercentage1))
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addComponent(jLabel3)
                                        .addGap(18, 18, 18)
                                        .addComponent(jLabelResultadoPrice1))))))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(54, 54, 54)
                        .addComponent(jLabelPelicula1, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jTextFieldNOMBREPELICULAVO)
                        .addGap(18, 18, 18)
                        .addComponent(jButton4)))
                .addGap(123, 123, 123))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(208, 208, 208)
                        .addComponent(jButton6))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(0, 36, Short.MAX_VALUE)
                        .addComponent(jButtonAddSales1)
                        .addGap(18, 18, 18)
                        .addComponent(jButtonRemoveSales1)
                        .addGap(29, 29, 29)
                        .addComponent(jButtonOcupation1)
                        .addGap(41, 41, 41)
                        .addComponent(jButtonClean1)))
                .addGap(94, 94, 94))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabelSalaVersionOriginal, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(52, 52, 52)
                .addComponent(jLabelTITULOPELICULASALAVO, javax.swing.GroupLayout.PREFERRED_SIZE, 248, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelSalaVersionOriginal, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(8, 8, 8)
                        .addComponent(jLabelTITULOPELICULASALAVO, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelPelicula1, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton4)
                    .addComponent(jTextFieldNOMBREPELICULAVO, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelTotalSales1)
                    .addComponent(jLabelResultadoTotalSales1)
                    .addComponent(jLabel3)
                    .addComponent(jLabelResultadoPrice1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelCapacity1)
                    .addComponent(jLabelResultadoCapacity1)
                    .addComponent(jLabelOcupationPercentage1)
                    .addComponent(jLabelResultadoOcupationPercentage1))
                .addGap(26, 26, 26)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelIncome1, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelResultadoIncome1))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonAddSales1)
                    .addComponent(jButtonRemoveSales1)
                    .addComponent(jButtonOcupation1)
                    .addComponent(jButtonClean1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 15, Short.MAX_VALUE)
                .addComponent(jButton6)
                .addContainerGap())
        );

        jPanel4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));

        jLabelSalaCentral2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelSalaCentral2.setText("SALA CENTRAL");

        jLabelPelicula2.setText("Película:");

        jButton7.setText("Cambiar");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        jLabelTotalSales2.setText("Total Sales: ");

        jLabelCapacity2.setText("Capacity:");

        jLabelIncome2.setText("Income");

        jLabelResultadoTotalSales2.setText("0");

        jLabelResultadoCapacity2.setText("100");

        jLabelResultadoIncome2.setText("0$");

        jLabel4.setText("Price");

        jLabelResultadoPrice2.setText("6$");

        jLabelOcupationPercentage2.setText("Occupation Percentage");

        jLabelResultadoOcupationPercentage2.setText("0%");

        jButtonAddSales2.setText("Add Sales");
        jButtonAddSales2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonAddSales2ActionPerformed(evt);
            }
        });

        jButtonRemoveSales2.setText("Remove Sales");
        jButtonRemoveSales2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonRemoveSales2ActionPerformed(evt);
            }
        });

        jButtonOcupation2.setText("% Ocupation");
        jButtonOcupation2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonOcupation2ActionPerformed(evt);
            }
        });

        jButtonClean2.setText("Clean");
        jButtonClean2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonClean2ActionPerformed(evt);
            }
        });

        jButtonDeleteMainScreen.setText("Delete Cinema");

        jLabelTITULOPELICULASALACENTRAL.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabelIncome2, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabelResultadoIncome2))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabelCapacity2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabelTotalSales2, javax.swing.GroupLayout.DEFAULT_SIZE, 63, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabelResultadoCapacity2)
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addComponent(jLabelResultadoTotalSales2)
                                        .addGap(216, 216, 216)
                                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanel4Layout.createSequentialGroup()
                                                .addComponent(jLabel4)
                                                .addGap(18, 18, 18)
                                                .addComponent(jLabelResultadoPrice2))
                                            .addGroup(jPanel4Layout.createSequentialGroup()
                                                .addComponent(jLabelOcupationPercentage2)
                                                .addGap(18, 18, 18)
                                                .addComponent(jLabelResultadoOcupationPercentage2))))))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                                .addComponent(jButtonAddSales2)
                                .addGap(19, 19, 19)
                                .addComponent(jButtonRemoveSales2)
                                .addGap(18, 18, 18)
                                .addComponent(jButtonOcupation2)
                                .addGap(18, 18, 18)
                                .addComponent(jButtonClean2, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(208, 208, 208)
                        .addComponent(jButtonDeleteMainScreen))
                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(jPanel4Layout.createSequentialGroup()
                            .addContainerGap()
                            .addComponent(jLabelSalaCentral2, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabelTITULOPELICULASALACENTRAL, javax.swing.GroupLayout.PREFERRED_SIZE, 301, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel4Layout.createSequentialGroup()
                            .addGap(81, 81, 81)
                            .addComponent(jLabelPelicula2, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(18, 18, 18)
                            .addComponent(jTextFieldNOMBREPELICULASALACENTRAL, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(18, 18, 18)
                            .addComponent(jButton7))))
                .addContainerGap(106, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelSalaCentral2, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabelTITULOPELICULASALACENTRAL, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(63, 63, 63)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton7)
                    .addComponent(jLabelPelicula2, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextFieldNOMBREPELICULASALACENTRAL, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelTotalSales2)
                    .addComponent(jLabelResultadoTotalSales2)
                    .addComponent(jLabel4)
                    .addComponent(jLabelResultadoPrice2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelCapacity2)
                    .addComponent(jLabelResultadoCapacity2)
                    .addComponent(jLabelOcupationPercentage2)
                    .addComponent(jLabelResultadoOcupationPercentage2))
                .addGap(26, 26, 26)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelIncome2, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelResultadoIncome2))
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonAddSales2)
                    .addComponent(jButtonRemoveSales2)
                    .addComponent(jButtonClean2)
                    .addComponent(jButtonOcupation2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 15, Short.MAX_VALUE)
                .addComponent(jButtonDeleteMainScreen)
                .addGap(18, 18, 18))
        );

        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));

        jLabelSala3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelSala3.setText("SALA 3");

        jLabelPelicula3.setText("Película:");

        jButton10.setText("Cambiar");
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });

        jLabelTotalSales3.setText("Total Sales: ");

        jLabelCapacity3.setText("Capacity:");

        jLabelIncome3.setText("Income");

        jLabelResultadoTotalSales3.setText("0");

        jLabelResultadoCapacity3.setText("70");

        jLabelResultadoIncome3.setText("0$");

        jLabel5.setText("Price");

        jLabelResultadoPrice3.setText("8$");

        jLabelOcupationPercentage3.setText("Occupation Percentage");

        jLabelResultadoOcupationPercentage3.setText("0%");

        jButtonAddSales3.setText("Add Sales");
        jButtonAddSales3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonAddSales3ActionPerformed(evt);
            }
        });

        jButtonRemoveSales3.setText("Remove Sales");
        jButtonRemoveSales3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonRemoveSales3ActionPerformed(evt);
            }
        });

        jButtonOcupation3.setText("% Ocupation");
        jButtonOcupation3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonOcupation3ActionPerformed(evt);
            }
        });

        jButtonClean3.setText("Clean");
        jButtonClean3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonClean3ActionPerformed(evt);
            }
        });

        jButton12.setText("Delete Cinema");

        jLabelTITULOPELICULASALA3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabelSala3, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(65, 65, 65)
                        .addComponent(jLabelTITULOPELICULASALA3, javax.swing.GroupLayout.PREFERRED_SIZE, 255, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel2Layout.createSequentialGroup()
                            .addComponent(jLabelIncome3, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(jLabelResultadoIncome3))
                        .addGroup(jPanel2Layout.createSequentialGroup()
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabelCapacity3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabelTotalSales3, javax.swing.GroupLayout.DEFAULT_SIZE, 63, Short.MAX_VALUE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabelResultadoCapacity3)
                                .addGroup(jPanel2Layout.createSequentialGroup()
                                    .addComponent(jLabelResultadoTotalSales3)
                                    .addGap(153, 153, 153)
                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel2Layout.createSequentialGroup()
                                            .addComponent(jLabelOcupationPercentage3)
                                            .addGap(18, 18, 18)
                                            .addComponent(jLabelResultadoOcupationPercentage3))
                                        .addGroup(jPanel2Layout.createSequentialGroup()
                                            .addComponent(jLabel5)
                                            .addGap(18, 18, 18)
                                            .addComponent(jLabelResultadoPrice3))))))
                        .addGroup(jPanel2Layout.createSequentialGroup()
                            .addGap(60, 60, 60)
                            .addComponent(jLabelPelicula3, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(jTextField2NombrePeliculaSala3, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(jButton10))))
                .addGap(132, 132, 132))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(208, 208, 208)
                        .addComponent(jButton12))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jButtonAddSales3)
                        .addGap(30, 30, 30)
                        .addComponent(jButtonRemoveSales3)
                        .addGap(28, 28, 28)
                        .addComponent(jButtonOcupation3)
                        .addGap(28, 28, 28)
                        .addComponent(jButtonClean3)))
                .addGap(84, 84, 84))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelSala3, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabelTITULOPELICULASALA3, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(16, 16, 16)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton10)
                    .addComponent(jTextField2NombrePeliculaSala3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelPelicula3, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(31, 31, 31)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelTotalSales3)
                    .addComponent(jLabelResultadoTotalSales3)
                    .addComponent(jLabel5)
                    .addComponent(jLabelResultadoPrice3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelCapacity3)
                    .addComponent(jLabelResultadoCapacity3)
                    .addComponent(jLabelOcupationPercentage3)
                    .addComponent(jLabelResultadoOcupationPercentage3))
                .addGap(26, 26, 26)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelIncome3, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelResultadoIncome3))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonAddSales3)
                    .addComponent(jButtonRemoveSales3)
                    .addComponent(jButtonOcupation3)
                    .addComponent(jButtonClean3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 15, Short.MAX_VALUE)
                .addComponent(jButton12)
                .addContainerGap())
        );

        jButton13.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton13.setText("Ingresos Totales");
        jButton13.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton13ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(91, 91, 91)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(88, 88, 88)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
            .addGroup(layout.createSequentialGroup()
                .addGap(503, 503, 503)
                .addComponent(jButton13, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 25, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(31, 31, 31)
                .addComponent(jButton13)
                .addGap(26, 26, 26))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonAddSales2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonAddSales2ActionPerformed
      if (salaMain.addSales()) {
        salaMain.getLblSales().setText(String.valueOf(salaMain.getVentas()));
        salaMain.getLblCapacity().setText(salaMain.getVentas() + "/" + salaMain.getCapacidad());
        salaMain.getLblIncome().setText(salaMain.calcularIngresos() + "$");
    }
    }//GEN-LAST:event_jButtonAddSales2ActionPerformed

    private void jButtonAddSales1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonAddSales1ActionPerformed
         if (salaVO.addSales()) {
        salaVO.getLblSales().setText(String.valueOf(salaVO.getVentas()));
        salaVO.getLblCapacity().setText(salaVO.getVentas() + "/" + salaVO.getCapacidad());
        salaVO.getLblIncome().setText(salaVO.calcularIngresos() + "$");
    }
    }//GEN-LAST:event_jButtonAddSales1ActionPerformed

    private void jButtonAddSales3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonAddSales3ActionPerformed
        if (sala3.addSales()) {
        sala3.getLblSales().setText(String.valueOf(sala3.getVentas()));
        sala3.getLblCapacity().setText(sala3.getVentas() + "/" + sala3.getCapacidad());
        sala3.getLblIncome().setText(sala3.calcularIngresos() + "$");
        }

    }//GEN-LAST:event_jButtonAddSales3ActionPerformed

    private void jButtonAddSalesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonAddSalesActionPerformed
        if (sala4.addSales()) {
        sala4.getLblSales().setText(String.valueOf(sala4.getVentas()));
        sala4.getLblCapacity().setText(sala4.getVentas() + "/" + sala4.getCapacidad());
        sala4.getLblIncome().setText(sala4.calcularIngresos() + "$");
        }
    }//GEN-LAST:event_jButtonAddSalesActionPerformed

    private void jButtonRemoveSales2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonRemoveSales2ActionPerformed
        if(salaMain.removeSales()){
        salaMain.getLblSales().setText(String.valueOf(salaMain.getVentas()));
        salaMain.getLblCapacity().setText(salaMain.getVentas() + "/" + salaMain.getCapacidad());
        salaMain.getLblIncome().setText(salaMain.calcularIngresos() + "$");
        }
    }//GEN-LAST:event_jButtonRemoveSales2ActionPerformed

    private void jButtonRemoveSales1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonRemoveSales1ActionPerformed
        if(salaVO.removeSales()){
        salaVO.getLblSales().setText(String.valueOf(salaVO.getVentas()));
        salaVO.getLblCapacity().setText(salaVO.getVentas() + "/" + salaVO.getCapacidad());
        salaVO.getLblIncome().setText(salaVO.calcularIngresos() + "$");
        }
    }//GEN-LAST:event_jButtonRemoveSales1ActionPerformed

    private void jButtonRemoveSales3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonRemoveSales3ActionPerformed
      if(sala3.removeSales()){
        sala3.getLblSales().setText(String.valueOf(sala3.getVentas()));
        sala3.getLblCapacity().setText(sala3.getVentas() + "/" + sala3.getCapacidad());
        sala3.getLblIncome().setText(sala3.calcularIngresos() + "$");
      }
    }//GEN-LAST:event_jButtonRemoveSales3ActionPerformed

    private void jButtonRemoveSalesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonRemoveSalesActionPerformed
       if(sala4.removeSales()){
        sala4.getLblSales().setText(String.valueOf(sala4.getVentas()));
        sala4.getLblCapacity().setText(sala4.getVentas() + "/" + sala4.getCapacidad());
        sala4.getLblIncome().setText(sala4.calcularIngresos() + "$");
      }
    }//GEN-LAST:event_jButtonRemoveSalesActionPerformed

    private void jButtonClean2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonClean2ActionPerformed
       if(JOptionPane.showConfirmDialog(this, "¿Quieres borrar todo?", "",0)== 0){  
        jLabelResultadoCapacity2.setText("0/100");
        jLabelResultadoTotalSales2.setText("0$");
        jLabelResultadoIncome2.setText("0$");
        jLabelResultadoOcupationPercentage2.setText("0%");
        jLabelTITULOPELICULASALACENTRAL.setText(" ");
        jTextFieldNOMBREPELICULASALACENTRAL.setText(" ");
       }
    }//GEN-LAST:event_jButtonClean2ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        salaMain.actualizarTituloPelicula();
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButtonClean1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonClean1ActionPerformed
        if(JOptionPane.showConfirmDialog(this, "¿Quieres borrar todo?", "",0)== 0){    
            jLabelResultadoCapacity1.setText("0/100");
            jLabelResultadoTotalSales1.setText("0$");
            jLabelResultadoIncome1.setText("0$");
            jLabelResultadoOcupationPercentage1.setText("0%");
            jLabelTITULOPELICULASALAVO.setText(" ");
            jTextFieldNOMBREPELICULAVO.setText(" ");
        };
        
       
        
      
    }//GEN-LAST:event_jButtonClean1ActionPerformed

    private void jButtonClean3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonClean3ActionPerformed
          if(JOptionPane.showConfirmDialog(this, "¿Quieres borrar todo?", "",0)== 0){    
            jLabelResultadoCapacity3.setText("0/100");
            jLabelResultadoTotalSales3.setText("0$");
            jLabelResultadoIncome3.setText("0$");
            jLabelResultadoOcupationPercentage3.setText("0%");
            jLabelTITULOPELICULASALA3.setText(" ");
            jTextField2NombrePeliculaSala3.setText(" ");
        };
    }//GEN-LAST:event_jButtonClean3ActionPerformed

    private void jButtonCleanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonCleanActionPerformed
        if(JOptionPane.showConfirmDialog(this, "¿Quieres borrar todo?", "",0)== 0){    
            jLabelResultadoCapacity.setText("0/100");
            jLabelResultadoTotalSales.setText("0$");
            jLabelResultadoIncome.setText("0$");
            jLabelResultadoOcupationPercentage.setText("0%");
            jLabelTITULOPELICULASALA4.setText(" ");
            jTextFieldNOMBREPELICULASALA4.setText(" ");
        };
    }//GEN-LAST:event_jButtonCleanActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        salaVO.actualizarTituloPelicula();
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
        sala3.actualizarTituloPelicula();
    }//GEN-LAST:event_jButton10ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        sala4.actualizarTituloPelicula();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButtonOcupation2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonOcupation2ActionPerformed
      jLabelResultadoOcupationPercentage2.setText(String.valueOf(salaMain.calcularPorcentajeOcupacion()));
    }//GEN-LAST:event_jButtonOcupation2ActionPerformed

    private void jButtonOcupation1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonOcupation1ActionPerformed
         jLabelResultadoOcupationPercentage1.setText(String.valueOf(salaVO.calcularPorcentajeOcupacion()));
    }//GEN-LAST:event_jButtonOcupation1ActionPerformed

    private void jButtonOcupation3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonOcupation3ActionPerformed
        jLabelResultadoOcupationPercentage3.setText(String.valueOf(sala3.calcularPorcentajeOcupacion()));
    }//GEN-LAST:event_jButtonOcupation3ActionPerformed

    private void jButtonOcupationActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonOcupationActionPerformed
        jLabelResultadoOcupationPercentage.setText(String.valueOf(sala4.calcularPorcentajeOcupacion()));
    }//GEN-LAST:event_jButtonOcupationActionPerformed

    private void jButton13ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton13ActionPerformed
       double cantidadSalaMain= salaMain.calcularIngresos();
       double cantidadSalaVO= salaVO.calcularIngresos();
       double cantidadSala3= sala3.calcularIngresos();
       double cantidadSala4= sala4.calcularIngresos();
       double resultado = cantidadSala3+ cantidadSala4 + cantidadSalaMain + cantidadSalaVO;       
       JOptionPane.showMessageDialog(null, "La cantidad total recaudada en el cine es de: " + resultado);
    }//GEN-LAST:event_jButton13ActionPerformed

    

 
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
            java.util.logging.Logger.getLogger(Cinema.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Cinema.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Cinema.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Cinema.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Cinema().setVisible(true);
            }
        });
    }
    
 



    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton12;
    private javax.swing.JButton jButton13;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButtonAddSales;
    private javax.swing.JButton jButtonAddSales1;
    private javax.swing.JButton jButtonAddSales2;
    private javax.swing.JButton jButtonAddSales3;
    private javax.swing.JButton jButtonClean;
    private javax.swing.JButton jButtonClean1;
    private javax.swing.JButton jButtonClean2;
    private javax.swing.JButton jButtonClean3;
    private javax.swing.JButton jButtonDeleteMainScreen;
    private javax.swing.JButton jButtonOcupation;
    private javax.swing.JButton jButtonOcupation1;
    private javax.swing.JButton jButtonOcupation2;
    private javax.swing.JButton jButtonOcupation3;
    private javax.swing.JButton jButtonRemoveSales;
    private javax.swing.JButton jButtonRemoveSales1;
    private javax.swing.JButton jButtonRemoveSales2;
    private javax.swing.JButton jButtonRemoveSales3;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabelCapacity;
    private javax.swing.JLabel jLabelCapacity1;
    private javax.swing.JLabel jLabelCapacity2;
    private javax.swing.JLabel jLabelCapacity3;
    private javax.swing.JLabel jLabelIncome;
    private javax.swing.JLabel jLabelIncome1;
    private javax.swing.JLabel jLabelIncome2;
    private javax.swing.JLabel jLabelIncome3;
    private javax.swing.JLabel jLabelOcupationPercentage;
    private javax.swing.JLabel jLabelOcupationPercentage1;
    private javax.swing.JLabel jLabelOcupationPercentage2;
    private javax.swing.JLabel jLabelOcupationPercentage3;
    private javax.swing.JLabel jLabelPelicula;
    private javax.swing.JLabel jLabelPelicula1;
    private javax.swing.JLabel jLabelPelicula2;
    private javax.swing.JLabel jLabelPelicula3;
    private javax.swing.JLabel jLabelResultadoCapacity;
    private javax.swing.JLabel jLabelResultadoCapacity1;
    private javax.swing.JLabel jLabelResultadoCapacity2;
    private javax.swing.JLabel jLabelResultadoCapacity3;
    private javax.swing.JLabel jLabelResultadoIncome;
    private javax.swing.JLabel jLabelResultadoIncome1;
    private javax.swing.JLabel jLabelResultadoIncome2;
    private javax.swing.JLabel jLabelResultadoIncome3;
    private javax.swing.JLabel jLabelResultadoOcupationPercentage;
    private javax.swing.JLabel jLabelResultadoOcupationPercentage1;
    private javax.swing.JLabel jLabelResultadoOcupationPercentage2;
    private javax.swing.JLabel jLabelResultadoOcupationPercentage3;
    private javax.swing.JLabel jLabelResultadoPrice;
    private javax.swing.JLabel jLabelResultadoPrice1;
    private javax.swing.JLabel jLabelResultadoPrice2;
    private javax.swing.JLabel jLabelResultadoPrice3;
    private javax.swing.JLabel jLabelResultadoTotalSales;
    private javax.swing.JLabel jLabelResultadoTotalSales1;
    private javax.swing.JLabel jLabelResultadoTotalSales2;
    private javax.swing.JLabel jLabelResultadoTotalSales3;
    private javax.swing.JLabel jLabelSala3;
    private javax.swing.JLabel jLabelSala4;
    private javax.swing.JLabel jLabelSalaCentral2;
    private javax.swing.JLabel jLabelSalaVersionOriginal;
    private javax.swing.JLabel jLabelTITULOPELICULASALA3;
    private javax.swing.JLabel jLabelTITULOPELICULASALA4;
    private javax.swing.JLabel jLabelTITULOPELICULASALACENTRAL;
    private javax.swing.JLabel jLabelTITULOPELICULASALAVO;
    private javax.swing.JLabel jLabelTotalSales;
    private javax.swing.JLabel jLabelTotalSales1;
    private javax.swing.JLabel jLabelTotalSales2;
    private javax.swing.JLabel jLabelTotalSales3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JTextField jTextField2NombrePeliculaSala3;
    private javax.swing.JTextField jTextFieldNOMBREPELICULASALA4;
    private javax.swing.JTextField jTextFieldNOMBREPELICULASALACENTRAL;
    private javax.swing.JTextField jTextFieldNOMBREPELICULAVO;
    // End of variables declaration//GEN-END:variables
}

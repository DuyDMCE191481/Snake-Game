/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package slitherquest;

/**
 *
 * @author Le Quang Nhat - CE190875
 */
public class Ranking extends javax.swing.JFrame {

    /**
     * Creates new form Ranking
     */
    public Ranking() {
        initComponents();
        setLocationRelativeTo(null);
        styleButtons();
        loadAndDisplayTopScores();
        setIconImage(new javax.swing.ImageIcon(getClass().getResource("/images/result_podium_logo.png")).getImage());
        setTitle("Top Ranking");
        // Thêm sự kiện chuyển frame cho các nút
        btnHome.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                setVisible(false);
                new GameJFrame().setVisible(true);
            }
        });
        btnAboutUs.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                setVisible(false);
                new AboutUsFrame().setVisible(true);
            }
        });
        btnHowToPlay.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                setVisible(false);
                new HowToPlay().setVisible(true);
            }
        });
    }

    private static class PlayerScore {
        String playerName;
        int score;
        int level;
        public PlayerScore(String playerName, int score, int level) {
            this.playerName = playerName;
            this.score = score;
            this.level = level;
        }
    }

    private void loadAndDisplayTopScores() {
        java.util.List<PlayerScore> scores = new java.util.ArrayList<>();
        try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader("scores.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                // Parse line: PlayerName, Score: xxx, Level: yyy
                String[] parts = line.split(", ?");
                if (parts.length == 3) {
                    String playerName = parts[0].trim();
                    int score = 0, level = 0;
                    try {
                        score = Integer.parseInt(parts[1].replace("Score:", "").trim());
                        level = Integer.parseInt(parts[2].replace("Level:", "").trim());
                        scores.add(new PlayerScore(playerName, score, level));
                    } catch (NumberFormatException e) {
                        // skip invalid line
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        // Sort by score descending
        scores.sort((a, b) -> Integer.compare(b.score, a.score));
        // Only top 10
        int topN = Math.min(10, scores.size());
        // Remove old components and re-add headers and buttons
        jPanel1.removeAll();
        jPanel1.add(lblRank1);
        jPanel1.add(lblPlayerName1);
        jPanel1.add(lblScore1);
        jPanel1.add(lblLevel);
        jPanel1.add(btnHome);
        jPanel1.add(btnAboutUs);
        jPanel1.add(btnHowToPlay);
        // Thêm các label top1–top10
        jPanel1.add(lbltop1);
        jPanel1.add(lbltop2);
        jPanel1.add(lbltop3);
        jPanel1.add(lbltop4);
        jPanel1.add(lbltop5);
        jPanel1.add(lbltop6);
        jPanel1.add(lbltop7);
        jPanel1.add(lbltop8);
        jPanel1.add(lbltop9);
        jPanel1.add(lbltop10);

        // Add new labels for each player
        java.awt.Font font = new java.awt.Font("Tahoma", 0, 28);
        // Lấy toạ độ x và width của các label header để căn thẳng hàng
        int xRank = lblRank1.getX();
        int wRank = lblRank1.getWidth();
        int xName = lblPlayerName1.getX();
        int wName = lblPlayerName1.getWidth();
        int xScore = lblScore1.getX();
        int wScore = lblScore1.getWidth();
        int xLevel = lblLevel.getX();
        int wLevel = lblLevel.getWidth();
        int yHeader = lblRank1.getY() + lblRank1.getHeight();
        int yOffset = 20; // Khoảng cách xuống dưới header

        // Mảng các label top1–top10
        javax.swing.JLabel[] topLabels = {lbltop1, lbltop2, lbltop3, lbltop4, lbltop5, lbltop6, lbltop7, lbltop8, lbltop9, lbltop10};
        for (int i = 0; i < topN; i++) {
            PlayerScore ps = scores.get(i);
            javax.swing.JLabel topLabel = topLabels[i];
            int y = topLabel.getY(); // Lấy y của label top tương ứng

            javax.swing.JLabel lblName = new javax.swing.JLabel(ps.playerName);
            lblName.setFont(font);
            javax.swing.JLabel lblScore = new javax.swing.JLabel(String.valueOf(ps.score));
            lblScore.setFont(font);
            javax.swing.JLabel lblLevel = new javax.swing.JLabel(String.valueOf(ps.level));
            lblLevel.setFont(font);

            lblName.setBounds(xName, y, wName, 50);
            lblScore.setBounds(xScore, y, wScore, 50);
            lblLevel.setBounds(xLevel, y, wLevel, 50);

            lblName.setForeground(java.awt.Color.WHITE);
            lblScore.setForeground(java.awt.Color.WHITE);
            lblLevel.setForeground(java.awt.Color.WHITE);

            lblName.setOpaque(false);
            lblScore.setOpaque(false);
            lblLevel.setOpaque(false);

            jPanel1.add(lblName);
            jPanel1.add(lblScore);
            jPanel1.add(lblLevel);

            jPanel1.setComponentZOrder(lblName, 0);
            jPanel1.setComponentZOrder(lblScore, 0);
            jPanel1.setComponentZOrder(lblLevel, 0);
        }
        // Dịch các label top1–top10 xuống 10px
        javax.swing.JLabel[] topLabelsAll = {lbltop1, lbltop2, lbltop3, lbltop4, lbltop5, lbltop6, lbltop7, lbltop8, lbltop9, lbltop10};
        for (javax.swing.JLabel lbl : topLabelsAll) {
            lbl.setLocation(lbl.getX(), lbl.getY() + 10);
        }
        jPanel1.repaint();
        jPanel1.revalidate();
    }

    private void styleButtons() {
        javax.swing.JButton[] buttons = {btnHome, btnAboutUs, btnHowToPlay};
        for (javax.swing.JButton btn : buttons) {
            btn.setOpaque(false);
            btn.setContentAreaFilled(false);
            btn.setBorderPainted(false);
            btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        jPanel1 = new javax.swing.JPanel();
        lblLevel = new javax.swing.JLabel();
        lblRank1 = new javax.swing.JLabel();
        lblPlayerName1 = new javax.swing.JLabel();
        lblScore1 = new javax.swing.JLabel();
        btnHome = new javax.swing.JButton();
        btnAboutUs = new javax.swing.JButton();
        btnHowToPlay = new javax.swing.JButton();
        lbltop1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        lbltop2 = new javax.swing.JLabel();
        lbltop5 = new javax.swing.JLabel();
        lbltop4 = new javax.swing.JLabel();
        lbltop6 = new javax.swing.JLabel();
        lbltop8 = new javax.swing.JLabel();
        lbltop7 = new javax.swing.JLabel();
        lbltop9 = new javax.swing.JLabel();
        lbltop10 = new javax.swing.JLabel();
        lbltop3 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Ranking");
        setResizable(false);
        getContentPane().setLayout(new java.awt.GridBagLayout());

        jPanel1.setOpaque(false);

        lblLevel.setFont(new java.awt.Font("Tahoma", 0, 35)); // NOI18N
        lblLevel.setForeground(new java.awt.Color(255, 255, 0));
        lblLevel.setText("Level");

        lblRank1.setFont(new java.awt.Font("Tahoma", 0, 35)); // NOI18N
        lblRank1.setForeground(new java.awt.Color(255, 255, 0));
        lblRank1.setText("Rank");

        lblPlayerName1.setFont(new java.awt.Font("Tahoma", 0, 35)); // NOI18N
        lblPlayerName1.setForeground(new java.awt.Color(255, 255, 0));
        lblPlayerName1.setText("Player Name");

        lblScore1.setFont(new java.awt.Font("Tahoma", 0, 35)); // NOI18N
        lblScore1.setForeground(new java.awt.Color(255, 255, 0));
        lblScore1.setText("Score");

        btnHome.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/result_house.png"))); // NOI18N
        btnHome.setPreferredSize(new java.awt.Dimension(100, 100));
        btnHome.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHomeActionPerformed(evt);
            }
        });

        btnAboutUs.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/result_team.png"))); // NOI18N
        btnAboutUs.setPreferredSize(new java.awt.Dimension(100, 100));

        btnHowToPlay.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/result_question-mark.png"))); // NOI18N
        btnHowToPlay.setPreferredSize(new java.awt.Dimension(100, 100));

        lbltop1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/result_gold50.png"))); // NOI18N

        lbltop2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/result_silver50.png"))); // NOI18N

        lbltop5.setFont(new java.awt.Font("Tahoma", 0, 30)); // NOI18N
        lbltop5.setForeground(new java.awt.Color(255, 255, 255));
        lbltop5.setText("5");

        lbltop4.setFont(new java.awt.Font("Tahoma", 0, 30)); // NOI18N
        lbltop4.setForeground(new java.awt.Color(255, 255, 255));
        lbltop4.setText("4");

        lbltop6.setFont(new java.awt.Font("Tahoma", 0, 30)); // NOI18N
        lbltop6.setForeground(new java.awt.Color(255, 255, 255));
        lbltop6.setText("6");

        lbltop8.setFont(new java.awt.Font("Tahoma", 0, 30)); // NOI18N
        lbltop8.setForeground(new java.awt.Color(255, 255, 255));
        lbltop8.setText("8");

        lbltop7.setFont(new java.awt.Font("Tahoma", 0, 30)); // NOI18N
        lbltop7.setForeground(new java.awt.Color(255, 255, 255));
        lbltop7.setText("7");

        lbltop9.setFont(new java.awt.Font("Tahoma", 0, 30)); // NOI18N
        lbltop9.setForeground(new java.awt.Color(255, 255, 255));
        lbltop9.setText("9");

        lbltop10.setFont(new java.awt.Font("Tahoma", 0, 30)); // NOI18N
        lbltop10.setForeground(new java.awt.Color(255, 255, 255));
        lbltop10.setText("10");

        lbltop3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/result_bronze50.png"))); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(434, 434, 434)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(16, 1027, Short.MAX_VALUE)
                        .addComponent(btnHowToPlay, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(67, 67, 67)
                        .addComponent(btnAboutUs, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(56, 56, 56)
                        .addComponent(btnHome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(48, 48, 48))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(lblRank1, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(55, 55, 55)
                                .addComponent(lblPlayerName1, javax.swing.GroupLayout.PREFERRED_SIZE, 393, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lblScore1, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(53, 53, 53)
                                .addComponent(lblLevel, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(lbltop2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel3)))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(lbltop4)
                                    .addComponent(lbltop5))
                                .addComponent(lbltop7)
                                .addComponent(lbltop8)
                                .addComponent(lbltop6)
                                .addComponent(lbltop9)
                                .addComponent(lbltop10))
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lbltop3)
                                .addComponent(lbltop1, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(226, 226, 226)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblLevel, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblRank1, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblScore1, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblPlayerName1, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbltop1)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(25, 25, 25)
                                .addComponent(jLabel3))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(lbltop2)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbltop3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbltop4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbltop5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbltop6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbltop7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbltop8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbltop9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbltop10)
                        .addGap(0, 145, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnHome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnAboutUs, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnHowToPlay, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(30, 30, 30))
        );

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        getContentPane().add(jPanel1, gridBagConstraints);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/rankingBackground.png"))); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        getContentPane().add(jLabel1, gridBagConstraints);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnHomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHomeActionPerformed
        this.dispose();
        new GameJFrame().setVisible(true);
    }//GEN-LAST:event_btnHomeActionPerformed

    /**
     * @param args the command line arguments
     */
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
            java.util.logging.Logger.getLogger(Ranking.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Ranking.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Ranking.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Ranking.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Ranking().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAboutUs;
    private javax.swing.JButton btnHome;
    private javax.swing.JButton btnHowToPlay;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblLevel;
    private javax.swing.JLabel lblPlayerName1;
    private javax.swing.JLabel lblRank1;
    private javax.swing.JLabel lblScore1;
    private javax.swing.JLabel lbltop1;
    private javax.swing.JLabel lbltop10;
    private javax.swing.JLabel lbltop2;
    private javax.swing.JLabel lbltop3;
    private javax.swing.JLabel lbltop4;
    private javax.swing.JLabel lbltop5;
    private javax.swing.JLabel lbltop6;
    private javax.swing.JLabel lbltop7;
    private javax.swing.JLabel lbltop8;
    private javax.swing.JLabel lbltop9;
    // End of variables declaration//GEN-END:variables
}

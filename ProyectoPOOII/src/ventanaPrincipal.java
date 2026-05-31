import java.awt.BorderLayout;
import java.awt.Image;
import java.awt.MouseInfo;
import java.awt.Point;
import java.io.File;
import java.io.IOException;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;


public class ventanaPrincipal extends javax.swing.JFrame {
    
    public ventanaPrincipal() {
        initComponents();
        this.setShape(new java.awt.geom.RoundRectangle2D.Double(0,0,this.getBounds().width,this.getBounds().height,20,20));
        ponerImagenLabel(textoTitulo, "src/imagenes/titulo.png");
        ponerImagenLabel(fondoPanel2, "src/imagenes/fondoPanel.jpg");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jugarSoloBoton = new javax.swing.JButton();
        unirseBoton = new javax.swing.JButton();
        textoTitulo = new javax.swing.JLabel();
        salirBoton = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        fondoPanel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Adivina quien");
        setBounds(new java.awt.Rectangle(0, 0, 976, 486));
        setLocation(new java.awt.Point(5, 0));
        setUndecorated(true);
        setResizable(false);
        setSize(new java.awt.Dimension(978, 406));

        jPanel1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));
        jPanel1.setLayout(null);

        jugarSoloBoton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/JugarSolo_1.png"))); // NOI18N
        jugarSoloBoton.setBorderPainted(false);
        jugarSoloBoton.setContentAreaFilled(false);
        jugarSoloBoton.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jugarSoloBoton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jugarSoloBotonMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jugarSoloBotonMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jugarSoloBotonMouseExited(evt);
            }
        });
        jugarSoloBoton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jugarSoloBotonActionPerformed(evt);
            }
        });
        jPanel1.add(jugarSoloBoton);
        jugarSoloBoton.setBounds(90, 210, 170, 50);

        unirseBoton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/UnirseSala_1.png"))); // NOI18N
        unirseBoton.setBorderPainted(false);
        unirseBoton.setContentAreaFilled(false);
        unirseBoton.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        unirseBoton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                unirseBotonMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                unirseBotonMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                unirseBotonMouseExited(evt);
            }
        });
        jPanel1.add(unirseBoton);
        unirseBoton.setBounds(90, 300, 170, 50);
        jPanel1.add(textoTitulo);
        textoTitulo.setBounds(0, 40, 360, 150);

        salirBoton.setBackground(new java.awt.Color(255, 0, 51));
        salirBoton.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        salirBoton.setForeground(new java.awt.Color(255, 255, 255));
        salirBoton.setText("X");
        salirBoton.setToolTipText("");
        salirBoton.setBorder(null);
        salirBoton.setBorderPainted(false);
        salirBoton.setFocusable(false);
        salirBoton.setIconTextGap(0);
        salirBoton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                salirBotonMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                salirBotonMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                salirBotonMouseExited(evt);
            }
        });
        salirBoton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                salirBotonActionPerformed(evt);
            }
        });
        jPanel1.add(salirBoton);
        salirBoton.setBounds(0, 0, 50, 50);

        jPanel2.setMinimumSize(new java.awt.Dimension(640, 420));
        jPanel2.setLayout(null);
        jPanel2.add(fondoPanel2);
        fondoPanel2.setBounds(0, 0, 760, 410);

        jPanel1.add(jPanel2);
        jPanel2.setBounds(360, 0, 760, 410);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/fondo.jpg"))); // NOI18N
        jLabel1.setLabelFor(jPanel1);
        jLabel1.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                jLabel1MouseDragged(evt);
            }
        });
        jLabel1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jLabel1MousePressed(evt);
            }
        });
        jPanel1.add(jLabel1);
        jLabel1.setBounds(0, 0, 360, 410);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 1120, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 410, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jugarSoloBotonMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jugarSoloBotonMouseEntered
        jugarSoloBoton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/JugarSolo_2.png")));
    }//GEN-LAST:event_jugarSoloBotonMouseEntered

    private void jugarSoloBotonMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jugarSoloBotonMouseExited
        jugarSoloBoton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/JugarSolo_1.png")));
    }//GEN-LAST:event_jugarSoloBotonMouseExited

    private void unirseBotonMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_unirseBotonMouseEntered
        unirseBoton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/UnirseSala_2.png")));
    }//GEN-LAST:event_unirseBotonMouseEntered

    private void unirseBotonMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_unirseBotonMouseExited
        unirseBoton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/UnirseSala_1.png")));
    }//GEN-LAST:event_unirseBotonMouseExited

    private void salirBotonMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_salirBotonMouseEntered
        salirBoton.setBackground(new java.awt.Color(204, 0, 51));
    }//GEN-LAST:event_salirBotonMouseEntered

    private void salirBotonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_salirBotonActionPerformed
        dispose();
    }//GEN-LAST:event_salirBotonActionPerformed

    private void salirBotonMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_salirBotonMouseExited
        salirBoton.setBackground(new java.awt.Color(255, 0, 51));
    }//GEN-LAST:event_salirBotonMouseExited

    private void jugarSoloBotonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jugarSoloBotonActionPerformed
        ventanaJuego vj = new ventanaJuego();
        vj.setSize(760,410);
        vj.setLocation(0,0);
        
        jPanel2.removeAll();
        jPanel2.add(vj, BorderLayout.CENTER);
        jPanel2.revalidate();
        jPanel2.repaint();
    }//GEN-LAST:event_jugarSoloBotonActionPerformed

    private void jLabel1MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel1MousePressed
        x = evt.getX();
        y = evt.getY();
    }//GEN-LAST:event_jLabel1MousePressed

    private void jLabel1MouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel1MouseDragged
        Point p = MouseInfo.getPointerInfo().getLocation();
        this.setLocation(p.x-x,p.y-y);
    }//GEN-LAST:event_jLabel1MouseDragged

    private void unirseBotonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_unirseBotonMouseClicked
        reproducirSonido("src/sonidos/sonidoBoton.wav");
    }//GEN-LAST:event_unirseBotonMouseClicked

    private void jugarSoloBotonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jugarSoloBotonMouseClicked
        reproducirSonido("src/sonidos/sonidoBoton.wav");
    }//GEN-LAST:event_jugarSoloBotonMouseClicked

    private void salirBotonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_salirBotonMouseClicked
        reproducirSonido("src/sonidos/sonidoBoton.wav");
    }//GEN-LAST:event_salirBotonMouseClicked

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
            java.util.logging.Logger.getLogger(ventanaPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ventanaPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ventanaPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ventanaPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new ventanaPrincipal().setVisible(true);
        });
    }
    
    private void ponerImagenLabel(JLabel label, String root) {
        ImageIcon imagen = new ImageIcon(root);
        Icon icon = new ImageIcon(
            imagen.getImage().getScaledInstance(label.getWidth(), label.getHeight(), Image.SCALE_SMOOTH)
        );
        label.setIcon(icon);
    }
    
    private void reproducirSonido(String direccion) {
        try {
            AudioInputStream sonido = AudioSystem.getAudioInputStream(new File(direccion));
            Clip clip = AudioSystem.getClip();
            clip.open(sonido);
            if (clip != null) {
                clip.setFramePosition(0);
                clip.start();
            }
        } catch (IOException | LineUnavailableException | UnsupportedAudioFileException e) {
        }
    }
    
    int x;
    int y;
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel fondoPanel2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JButton jugarSoloBoton;
    private javax.swing.JButton salirBoton;
    private javax.swing.JLabel textoTitulo;
    private javax.swing.JButton unirseBoton;
    // End of variables declaration//GEN-END:variables
}

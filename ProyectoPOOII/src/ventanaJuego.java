
import java.awt.Image;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

public class ventanaJuego extends javax.swing.JPanel {

    public ventanaJuego() {
        initComponents();
        
        ponerImagenLabel(imagenDeco, "/imagenes/CreeperFace.png");
        //Por ahora
        ponerImagenLabel(imagenTres, "src/imagenes/zombie.png");
        ponerImagenLabel(imagenDos, "src/imagenes/villager.png");
        ponerImagenLabel(imagenUno, "src/imagenes/skeleton.png");
        ponerImagenLabel(imagenCuatro, "src/imagenes/phantom.png");
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jToggleButton10 = new javax.swing.JToggleButton();
        jSplitPane1 = new javax.swing.JSplitPane();
        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        imagenUno = new javax.swing.JLabel();
        imagenTres = new javax.swing.JLabel();
        imagenCuatro = new javax.swing.JLabel();
        imagenCinco = new javax.swing.JLabel();
        imagenSeis = new javax.swing.JLabel();
        imagenSiete = new javax.swing.JLabel();
        imagenOcho = new javax.swing.JLabel();
        imagenVeinte = new javax.swing.JLabel();
        imagenDos = new javax.swing.JLabel();
        imagenNueve1 = new javax.swing.JLabel();
        imagenDiez = new javax.swing.JLabel();
        imagenOnce1 = new javax.swing.JLabel();
        imagenDoce1 = new javax.swing.JLabel();
        imagenTrece1 = new javax.swing.JLabel();
        imagenCatorce1 = new javax.swing.JLabel();
        imagenQuince = new javax.swing.JLabel();
        imagenDiezseis1 = new javax.swing.JLabel();
        imagenDiezsiete1 = new javax.swing.JLabel();
        imagenDiezocho1 = new javax.swing.JLabel();
        imagenDieznueve1 = new javax.swing.JLabel();
        fondo = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        respuestaCampo = new javax.swing.JTextField();
        imagenDeco = new javax.swing.JLabel();

        jToggleButton10.setText("jToggleButton10");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setPreferredSize(new java.awt.Dimension(760, 410));

        jPanel2.setLayout(null);

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setLayout(null);

        jLabel1.setBackground(new java.awt.Color(0, 0, 0));
        jLabel1.setFont(new java.awt.Font("OCR A Std", 0, 12)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setLabelFor(imagenUno);
        jPanel4.add(jLabel1);
        jLabel1.setBounds(0, 80, 100, 20);

        jLabel2.setBackground(new java.awt.Color(0, 0, 0));
        jLabel2.setFont(new java.awt.Font("OCR A Std", 0, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setLabelFor(imagenUno);
        jPanel4.add(jLabel2);
        jLabel2.setBounds(100, 80, 100, 20);

        jLabel3.setBackground(new java.awt.Color(0, 0, 0));
        jLabel3.setFont(new java.awt.Font("OCR A Std", 0, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setLabelFor(imagenUno);
        jPanel4.add(jLabel3);
        jLabel3.setBounds(200, 80, 100, 20);

        jLabel4.setBackground(new java.awt.Color(0, 0, 0));
        jLabel4.setFont(new java.awt.Font("OCR A Std", 0, 12)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setLabelFor(imagenUno);
        jPanel4.add(jLabel4);
        jLabel4.setBounds(300, 80, 100, 20);

        jLabel5.setBackground(new java.awt.Color(0, 0, 0));
        jLabel5.setFont(new java.awt.Font("OCR A Std", 0, 12)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setLabelFor(imagenUno);
        jPanel4.add(jLabel5);
        jLabel5.setBounds(400, 80, 100, 20);

        jLabel6.setBackground(new java.awt.Color(0, 0, 0));
        jLabel6.setFont(new java.awt.Font("OCR A Std", 0, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setLabelFor(imagenUno);
        jPanel4.add(jLabel6);
        jLabel6.setBounds(0, 180, 100, 20);

        jLabel7.setBackground(new java.awt.Color(0, 0, 0));
        jLabel7.setFont(new java.awt.Font("OCR A Std", 0, 12)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setLabelFor(imagenUno);
        jPanel4.add(jLabel7);
        jLabel7.setBounds(100, 180, 100, 20);

        jLabel8.setBackground(new java.awt.Color(0, 0, 0));
        jLabel8.setFont(new java.awt.Font("OCR A Std", 0, 12)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setLabelFor(imagenUno);
        jPanel4.add(jLabel8);
        jLabel8.setBounds(200, 180, 100, 20);

        jLabel9.setBackground(new java.awt.Color(0, 0, 0));
        jLabel9.setFont(new java.awt.Font("OCR A Std", 0, 12)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel9.setLabelFor(imagenUno);
        jPanel4.add(jLabel9);
        jLabel9.setBounds(300, 180, 100, 20);

        jLabel10.setBackground(new java.awt.Color(0, 0, 0));
        jLabel10.setFont(new java.awt.Font("OCR A Std", 0, 12)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel10.setLabelFor(imagenUno);
        jPanel4.add(jLabel10);
        jLabel10.setBounds(400, 180, 100, 20);

        jLabel11.setBackground(new java.awt.Color(0, 0, 0));
        jLabel11.setFont(new java.awt.Font("OCR A Std", 0, 12)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel11.setLabelFor(imagenUno);
        jPanel4.add(jLabel11);
        jLabel11.setBounds(0, 280, 100, 20);

        jLabel12.setBackground(new java.awt.Color(0, 0, 0));
        jLabel12.setFont(new java.awt.Font("OCR A Std", 0, 12)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel12.setLabelFor(imagenUno);
        jPanel4.add(jLabel12);
        jLabel12.setBounds(100, 280, 100, 20);

        jLabel13.setBackground(new java.awt.Color(0, 0, 0));
        jLabel13.setFont(new java.awt.Font("OCR A Std", 0, 12)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel13.setLabelFor(imagenUno);
        jPanel4.add(jLabel13);
        jLabel13.setBounds(200, 280, 100, 20);

        jLabel14.setBackground(new java.awt.Color(0, 0, 0));
        jLabel14.setFont(new java.awt.Font("OCR A Std", 0, 12)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel14.setLabelFor(imagenUno);
        jPanel4.add(jLabel14);
        jLabel14.setBounds(300, 280, 100, 20);

        jLabel15.setBackground(new java.awt.Color(0, 0, 0));
        jLabel15.setFont(new java.awt.Font("OCR A Std", 0, 12)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel15.setLabelFor(imagenUno);
        jPanel4.add(jLabel15);
        jLabel15.setBounds(400, 280, 100, 20);

        jLabel16.setBackground(new java.awt.Color(0, 0, 0));
        jLabel16.setFont(new java.awt.Font("OCR A Std", 0, 12)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(255, 255, 255));
        jLabel16.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel16.setLabelFor(imagenUno);
        jPanel4.add(jLabel16);
        jLabel16.setBounds(0, 390, 100, 20);

        jLabel17.setBackground(new java.awt.Color(0, 0, 0));
        jLabel17.setFont(new java.awt.Font("OCR A Std", 0, 12)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(255, 255, 255));
        jLabel17.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel17.setLabelFor(imagenUno);
        jPanel4.add(jLabel17);
        jLabel17.setBounds(100, 390, 100, 20);

        jLabel18.setBackground(new java.awt.Color(0, 0, 0));
        jLabel18.setFont(new java.awt.Font("OCR A Std", 0, 12)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(255, 255, 255));
        jLabel18.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel18.setLabelFor(imagenUno);
        jPanel4.add(jLabel18);
        jLabel18.setBounds(200, 390, 100, 20);

        jLabel19.setBackground(new java.awt.Color(0, 0, 0));
        jLabel19.setFont(new java.awt.Font("OCR A Std", 0, 12)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(255, 255, 255));
        jLabel19.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel19.setLabelFor(imagenUno);
        jPanel4.add(jLabel19);
        jLabel19.setBounds(300, 390, 100, 20);

        jLabel20.setBackground(new java.awt.Color(0, 0, 0));
        jLabel20.setFont(new java.awt.Font("OCR A Std", 0, 12)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(255, 255, 255));
        jLabel20.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel20.setLabelFor(imagenUno);
        jPanel4.add(jLabel20);
        jLabel20.setBounds(400, 390, 100, 20);

        imagenUno.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        imagenUno.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jPanel4.add(imagenUno);
        imagenUno.setBounds(0, 0, 100, 100);

        imagenTres.setForeground(new java.awt.Color(255, 255, 255));
        imagenTres.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        imagenTres.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        imagenTres.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                imagenTresMouseClicked(evt);
            }
        });
        jPanel4.add(imagenTres);
        imagenTres.setBounds(200, 0, 100, 100);

        imagenCuatro.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        imagenCuatro.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jPanel4.add(imagenCuatro);
        imagenCuatro.setBounds(300, 0, 100, 100);

        imagenCinco.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        imagenCinco.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jPanel4.add(imagenCinco);
        imagenCinco.setBounds(400, 0, 100, 100);

        imagenSeis.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        imagenSeis.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jPanel4.add(imagenSeis);
        imagenSeis.setBounds(0, 103, 100, 100);

        imagenSiete.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        imagenSiete.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jPanel4.add(imagenSiete);
        imagenSiete.setBounds(100, 103, 100, 100);

        imagenOcho.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        imagenOcho.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jPanel4.add(imagenOcho);
        imagenOcho.setBounds(200, 103, 100, 100);

        imagenVeinte.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        imagenVeinte.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jPanel4.add(imagenVeinte);
        imagenVeinte.setBounds(400, 310, 100, 100);

        imagenDos.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        imagenDos.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jPanel4.add(imagenDos);
        imagenDos.setBounds(100, 0, 100, 100);

        imagenNueve1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        imagenNueve1.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jPanel4.add(imagenNueve1);
        imagenNueve1.setBounds(300, 103, 100, 100);

        imagenDiez.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        imagenDiez.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jPanel4.add(imagenDiez);
        imagenDiez.setBounds(400, 103, 100, 100);

        imagenOnce1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        imagenOnce1.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jPanel4.add(imagenOnce1);
        imagenOnce1.setBounds(0, 206, 100, 100);

        imagenDoce1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        imagenDoce1.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jPanel4.add(imagenDoce1);
        imagenDoce1.setBounds(100, 206, 100, 100);

        imagenTrece1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        imagenTrece1.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jPanel4.add(imagenTrece1);
        imagenTrece1.setBounds(200, 206, 100, 100);

        imagenCatorce1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        imagenCatorce1.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jPanel4.add(imagenCatorce1);
        imagenCatorce1.setBounds(300, 206, 100, 100);

        imagenQuince.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        imagenQuince.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jPanel4.add(imagenQuince);
        imagenQuince.setBounds(400, 206, 100, 100);

        imagenDiezseis1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        imagenDiezseis1.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jPanel4.add(imagenDiezseis1);
        imagenDiezseis1.setBounds(0, 310, 100, 100);

        imagenDiezsiete1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        imagenDiezsiete1.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jPanel4.add(imagenDiezsiete1);
        imagenDiezsiete1.setBounds(100, 310, 100, 100);

        imagenDiezocho1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        imagenDiezocho1.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jPanel4.add(imagenDiezocho1);
        imagenDiezocho1.setBounds(200, 310, 100, 100);

        imagenDieznueve1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        imagenDieznueve1.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jPanel4.add(imagenDieznueve1);
        imagenDieznueve1.setBounds(300, 310, 100, 100);

        fondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/fondoJuego.png"))); // NOI18N
        fondo.setLabelFor(jPanel4);
        jPanel4.add(fondo);
        fondo.setBounds(0, 0, 500, 410);

        jPanel2.add(jPanel4);
        jPanel4.setBounds(0, 0, 500, 410);

        jPanel6.setBackground(new java.awt.Color(62, 174, 48));
        jPanel6.setLayout(null);

        jScrollPane1.setPreferredSize(new java.awt.Dimension(235, 86));

        jTextArea1.setEditable(false);
        jTextArea1.setBackground(new java.awt.Color(161, 111, 73));
        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jTextArea1.setAlignmentX(1.0F);
        jTextArea1.setBorder(null);
        jScrollPane1.setViewportView(jTextArea1);

        jPanel6.add(jScrollPane1);
        jScrollPane1.setBounds(0, 200, 260, 210);

        respuestaCampo.setBackground(new java.awt.Color(102, 204, 0));
        respuestaCampo.setFont(new java.awt.Font("Times New Roman", 1, 12)); // NOI18N
        respuestaCampo.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        respuestaCampo.setText("Ingrese Pregunta");
        respuestaCampo.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                respuestaCampoMouseClicked(evt);
            }
        });
        respuestaCampo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                respuestaCampoActionPerformed(evt);
            }
        });
        jPanel6.add(respuestaCampo);
        respuestaCampo.setBounds(20, 160, 220, 30);

        imagenDeco.setLabelFor(jPanel6);
        imagenDeco.setPreferredSize(new java.awt.Dimension(150, 150));
        imagenDeco.setRequestFocusEnabled(false);
        jPanel6.add(imagenDeco);
        imagenDeco.setBounds(60, 0, 150, 150);

        jPanel2.add(jPanel6);
        jPanel6.setBounds(500, 0, 260, 410);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 760, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 410, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void respuestaCampoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_respuestaCampoMouseClicked
        if(respuestaCampo.getText().equalsIgnoreCase("Ingrese Pregunta")){
            respuestaCampo.setText("");
        }
    }//GEN-LAST:event_respuestaCampoMouseClicked

    private void imagenTresMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_imagenTresMouseClicked
      cambiarImagen();
    }//GEN-LAST:event_imagenTresMouseClicked

    private void respuestaCampoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_respuestaCampoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_respuestaCampoActionPerformed

    private void ponerImagenLabel(JLabel label, String root) {
        ImageIcon imagenI = new ImageIcon(root);
        Icon icon = new ImageIcon(
            imagenI.getImage().getScaledInstance(label.getWidth(), label.getHeight(), Image.SCALE_SMOOTH)
        );
        label.setIcon(icon);
    }
    public void cambiarImagen(){
        if(imagen != "src/imagenes/fondo.jpg"){
            ponerImagenLabel(imagenTres,"src/imagenes/fondo.jpg");
            imagen="src/imagenes/fondo.jpg";
        }else{
            ponerImagenLabel(imagenTres,"src/imagenes/zombie.png");
            imagen= "src/imagenes/zombie.png";
        }
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel fondo;
    private javax.swing.JLabel imagenCatorce1;
    private javax.swing.JLabel imagenCinco;
    private javax.swing.JLabel imagenCuatro;
    private javax.swing.JLabel imagenDeco;
    private javax.swing.JLabel imagenDiez;
    private javax.swing.JLabel imagenDieznueve1;
    private javax.swing.JLabel imagenDiezocho1;
    private javax.swing.JLabel imagenDiezseis1;
    private javax.swing.JLabel imagenDiezsiete1;
    private javax.swing.JLabel imagenDoce1;
    private javax.swing.JLabel imagenDos;
    private javax.swing.JLabel imagenNueve1;
    private javax.swing.JLabel imagenOcho;
    private javax.swing.JLabel imagenOnce1;
    private javax.swing.JLabel imagenQuince;
    private javax.swing.JLabel imagenSeis;
    private javax.swing.JLabel imagenSiete;
    private javax.swing.JLabel imagenTrece1;
    private javax.swing.JLabel imagenTres;
    private javax.swing.JLabel imagenUno;
    private javax.swing.JLabel imagenVeinte;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSplitPane jSplitPane1;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JToggleButton jToggleButton10;
    private javax.swing.JTextField respuestaCampo;
    // End of variables declaration//GEN-END:variables
private String imagen;
}

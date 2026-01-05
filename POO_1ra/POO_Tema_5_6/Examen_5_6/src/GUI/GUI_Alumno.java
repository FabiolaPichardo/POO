package GUI;
import Control.Ctrl_Alumno;
import javax.swing.JOptionPane;

public class GUI_Alumno extends javax.swing.JFrame {

    public GUI_Alumno() {
        initComponents();
        
        //PARA ARCHIVOS
        Ctrl_Alumno objCtrl = new Ctrl_Alumno();
        String[][] datos = objCtrl.getInfoFile();
        
        if (datos != null) {
            this.verInfo(datos);
        } else {
            JOptionPane.showMessageDialog(null, "NO EXISTE EL ARCHIVO",
                    "ERROR", JOptionPane.ERROR_MESSAGE);
        }
        
    }

    @SuppressWarnings("unchecked")//
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        pnlInfo = new javax.swing.JPanel();
        lblidAlumno = new javax.swing.JLabel();
        txtidAlumno = new javax.swing.JTextField();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblAppat = new javax.swing.JLabel();
        txtAppat = new javax.swing.JTextField();
        lblApmat = new javax.swing.JLabel();
        txtApmat = new javax.swing.JTextField();
        lblfechaNac = new javax.swing.JLabel();
        txtfechaNac = new javax.swing.JTextField();
        btnGuardar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        lblidjefeGpo = new javax.swing.JLabel();
        txtidjefeGpo = new javax.swing.JTextField();
        pnlDatos = new javax.swing.JPanel();
        spDatos = new javax.swing.JScrollPane();
        tblDatos = new javax.swing.JTable();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnlInfo.setBorder(javax.swing.BorderFactory.createTitledBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 153, 153), 3, true), "ALUMNOS", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Bookman Old Style", 3, 14), new java.awt.Color(0, 153, 153))); // NOI18N

        lblidAlumno.setText("ID Alumno:");

        lblNombre.setText("Nombre: ");

        lblAppat.setText("Apellido Paterno:");

        lblApmat.setText("Apellido Materno:");

        lblfechaNac.setText("Fecha de Nacimiento:");

        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });

        btnCancelar.setText("Cancelar");

        lblidjefeGpo.setText("ID Jefe de Grupo:");

        javax.swing.GroupLayout pnlInfoLayout = new javax.swing.GroupLayout(pnlInfo);
        pnlInfo.setLayout(pnlInfoLayout);
        pnlInfoLayout.setHorizontalGroup(
            pnlInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInfoLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(pnlInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(pnlInfoLayout.createSequentialGroup()
                        .addGroup(pnlInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblNombre)
                            .addComponent(lblAppat)
                            .addComponent(lblApmat)
                            .addComponent(lblidAlumno))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(pnlInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtApmat, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtAppat, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNombre, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtidAlumno, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(pnlInfoLayout.createSequentialGroup()
                        .addComponent(lblfechaNac)
                        .addGap(18, 18, 18)
                        .addComponent(txtfechaNac, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlInfoLayout.createSequentialGroup()
                        .addGroup(pnlInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlInfoLayout.createSequentialGroup()
                                .addComponent(lblidjefeGpo)
                                .addGap(44, 44, 44))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlInfoLayout.createSequentialGroup()
                                .addComponent(btnGuardar)
                                .addGap(18, 18, 18)))
                        .addGroup(pnlInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnCancelar)
                            .addComponent(txtidjefeGpo, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(15, Short.MAX_VALUE))
        );
        pnlInfoLayout.setVerticalGroup(
            pnlInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInfoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblidAlumno)
                    .addComponent(txtidAlumno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNombre)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblAppat)
                    .addComponent(txtAppat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblApmat)
                    .addComponent(txtApmat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblfechaNac)
                    .addComponent(txtfechaNac, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblidjefeGpo)
                    .addComponent(txtidjefeGpo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, Short.MAX_VALUE)
                .addGroup(pnlInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGuardar)
                    .addComponent(btnCancelar))
                .addGap(16, 16, 16))
        );

        pnlDatos.setBorder(javax.swing.BorderFactory.createTitledBorder(new javax.swing.border.LineBorder(new java.awt.Color(102, 102, 255), 3, true), "DATOS", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Bookman Old Style", 3, 14), new java.awt.Color(102, 102, 255))); // NOI18N

        tblDatos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        spDatos.setViewportView(tblDatos);

        javax.swing.GroupLayout pnlDatosLayout = new javax.swing.GroupLayout(pnlDatos);
        pnlDatos.setLayout(pnlDatosLayout);
        pnlDatosLayout.setHorizontalGroup(
            pnlDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlDatosLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(spDatos, javax.swing.GroupLayout.PREFERRED_SIZE, 502, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(46, 46, 46))
        );
        pnlDatosLayout.setVerticalGroup(
            pnlDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addComponent(spDatos, javax.swing.GroupLayout.PREFERRED_SIZE, 228, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlInfo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(pnlDatos, javax.swing.GroupLayout.PREFERRED_SIZE, 528, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(pnlDatos, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(pnlInfo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(24, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        
        this.idAlumno = this.txtidAlumno.getText();
        this.nombre = this.txtNombre.getText();
        this.appat = this.txtAppat.getText();
        this.apmat = this.txtApmat.getText();
        this.fechaNac = this.txtfechaNac.getText();
        this.idjefeGpo = this.txtidjefeGpo.getText();
        
        //VALIDAR LOS DATOS
        int[] error;
        String msg;
        String datos[][];
        
        //VINCULAR DE GUI A CONTROL
        Ctrl_Alumno objCtrl = new Ctrl_Alumno();
        error = objCtrl.getValidarInfo(this.idAlumno, this.nombre, this.appat,
                this.apmat, this.fechaNac, this.idjefeGpo);
        System.out.println(error[1]);
        
        switch (error[1]) {
            case 1: //ID ALUMNO
            switch (error[0]) {
                    case 1:
                        msg = this.addMsg(error[1], "DEBE LLENAR EL CAMPO");
                        JOptionPane.showMessageDialog(null, msg,
                                "ERROR", JOptionPane.ERROR_MESSAGE);
                        break;
                    case 2:
                        msg = this.addMsg(error[1], "VERIFICA QUE SEAN 8 NUMEROS");
                        JOptionPane.showMessageDialog(null, msg,
                                "ERROR", JOptionPane.ERROR_MESSAGE);
                        break;
                    case 3:
                        msg = this.addMsg(error[1], "VERIFICA QUE SEAN NUMEROS");
                        JOptionPane.showMessageDialog(null, msg,
                                "ERROR", JOptionPane.ERROR_MESSAGE);
                        break;
                }
                break;
            
            case 2: //NOMBRE
            case 3: //APELLIDO PATERNO                
            case 4: //APELLIDO MATERNO
                switch (error[0]) {
                    case 1:
                        msg = this.addMsg(error[1], "DEBES DE LLENAR EL CAMPO");
                        JOptionPane.showMessageDialog(null, msg,
                                "ERROR", JOptionPane.ERROR_MESSAGE);
                        break;
                    case 2:
                        msg = this.addMsg(error[1], "DEBES DE TECLEAR SOLO LETRAS");
                        JOptionPane.showMessageDialog(null, msg,
                                "ERROR", JOptionPane.ERROR_MESSAGE);
                        break;
                }
                break;
            
            case 5://FECHA DE NACIMIENTO
                switch (error[0]) {
                    case 1:
                        msg = this.addMsg(error[1], "DEBE LLENAR EL CAMPO");
                        JOptionPane.showMessageDialog(null, msg,
                                "ERROR", JOptionPane.ERROR_MESSAGE);
                        break;

                    case 2:
                        msg = "FORMATO INCORRECTO, EJEMPLOS DE FORMATO CORRECTOS\n";
                        msg += "Dia/Mes/Año \t 16/12/2005 \n";
                        msg = this.addMsg(error[1], msg);
                        JOptionPane.showMessageDialog(null, msg,
                                "ERROR", JOptionPane.ERROR_MESSAGE);
                        break;
                }
                break;
                   
            case 6: //ID JEFE DE GRUPO   
                switch (error[0]) {
                    case 1:
                        msg = this.addMsg(error[1], "DEBE LLENAR EL CAMPO");
                        JOptionPane.showMessageDialog(null, msg,
                                "ERROR", JOptionPane.ERROR_MESSAGE);
                        break;
                    case 2:
                        msg = this.addMsg(error[1], "VERIFICA QUE SEAN 8 NUMEROS");
                        JOptionPane.showMessageDialog(null, msg,
                                "ERROR", JOptionPane.ERROR_MESSAGE);
                        break;
                    case 3:
                        msg = this.addMsg(error[1], "VERIFICA QUE SEAN NUMEROS");
                        JOptionPane.showMessageDialog(null, msg,
                                "ERROR", JOptionPane.ERROR_MESSAGE);
                        break;
                }
                break;
            
            case 7://BASE DE DATOS
                 switch (error[0]) {
                    case 1:
                        msg = "SE HA GUARDADO CORRECTAMENTE!!!";
                        JOptionPane.showMessageDialog(null, msg,
                                "ERROR", JOptionPane.INFORMATION_MESSAGE);
                        datos = objCtrl.getInfo();
                        if (datos != null) {
                            this.verInfo(datos);
                            this.borrarGUI();
                        }
                        break;
                }

            case 8://ARCHIVO
                switch (error[0]) {
                    case 1:
                        msg = "SE HA GUARDADO CORRECTAMENTE!!!";
                        JOptionPane.showMessageDialog(null, msg,
                                "ERROR", JOptionPane.INFORMATION_MESSAGE);
                        datos = objCtrl.getInfoFile();
                        if (datos != null) {
                            this.verInfo(datos);
                            this.borrarGUI();
                        }
                        break;
                    case 2:
                    case 3:
                        msg = "NO EXISTE EL ARCHIVO!!!";
                        JOptionPane.showMessageDialog(null, msg,
                                "ERROR", JOptionPane.ERROR_MESSAGE);
                        break;
                }
        }
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void verInfo(String[][] d) {
        String[] cabeceras = {"ID Alumno", "Nombre", "Ap. Paterno", "Ap. Materno",
            "Fecha Nac.", "ID Jefe Gpo."};
        this.tblDatos = new javax.swing.JTable(d, cabeceras);
        this.tblDatos.setEnabled(true);
        this.tblDatos.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        this.spDatos.setViewportView(this.tblDatos);
    }

    private void borrarGUI() {
        this.txtidAlumno.setText("");
        this.txtNombre.setText("");
        this.txtAppat.setText("");
        this.txtApmat.setText("");
        this.txtfechaNac.setText("");
        this.txtidjefeGpo.setText("");

    }

    private String addMsg(int opc, String msg) {
        switch (opc) {
            case 1: //ID ALUMNO
                msg += "\n ID ALUMNO";
                break;
            case 2: //NOMNBRE
                msg += "\n NOMBRE";
                break;
            case 3: //APELLIDO PATERNO
                msg += "\n APELLIDO PATERNO";
                break;
            case 4: //APELLIDO MATERNO
                msg += "\n APELLIDO MATERNO";
                break;
            case 5: //FECHA DE NACIMIENTO
                msg += "\n FECHA DE NACIMIENTO";
                break;
            case 6: //ID JEFE DE GRUPO
                msg += "\n ID JEFE DE GRUPO";
                break;
        }
        return msg;
    }

    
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
            java.util.logging.Logger.getLogger(GUI_Alumno.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(GUI_Alumno.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(GUI_Alumno.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(GUI_Alumno.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new GUI_Alumno().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel lblApmat;
    private javax.swing.JLabel lblAppat;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblfechaNac;
    private javax.swing.JLabel lblidAlumno;
    private javax.swing.JLabel lblidjefeGpo;
    private javax.swing.JPanel pnlDatos;
    private javax.swing.JPanel pnlInfo;
    private javax.swing.JScrollPane spDatos;
    private javax.swing.JTable tblDatos;
    private javax.swing.JTextField txtApmat;
    private javax.swing.JTextField txtAppat;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtfechaNac;
    private javax.swing.JTextField txtidAlumno;
    private javax.swing.JTextField txtidjefeGpo;
    // End of variables declaration//GEN-END:variables
    private String idAlumno;
    private String nombre;
    private String appat;
    private String apmat;
    private String fechaNac;
    private String idjefeGpo;

}

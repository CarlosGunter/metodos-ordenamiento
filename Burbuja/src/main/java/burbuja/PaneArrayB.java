/*
 
 */
package burbuja;

public class PaneArrayB extends javax.swing.JPanel {
    
    String c, in, m;
    
    OrdBurbuja obtnrData = new OrdBurbuja();
    
    public PaneArrayB() {
        
        initComponents();
        
    }
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        norte = new javax.swing.JLabel();
        scrollTArea = new javax.swing.JScrollPane();
        ArrayOrd = new javax.swing.JTextArea();
        valores = new javax.swing.JPanel();
        jLcomparaciones = new javax.swing.JLabel();
        jLintercambios = new javax.swing.JLabel();
        jLmediana = new javax.swing.JLabel();
        jLcomp = new javax.swing.JLabel();
        jLinter = new javax.swing.JLabel();
        jLmed = new javax.swing.JLabel();

        setBackground(new java.awt.Color(51, 51, 51));
        setLayout(new java.awt.BorderLayout());

        norte.setBackground(new java.awt.Color(51, 51, 51));
        norte.setFont(new java.awt.Font("Helvetica Neue", 0, 14)); // NOI18N
        norte.setForeground(new java.awt.Color(204, 204, 204));
        norte.setText("Arreglo Odenado");
        add(norte, java.awt.BorderLayout.PAGE_START);

        ArrayOrd.setEditable(false);
        ArrayOrd.setBackground(new java.awt.Color(51, 51, 51));
        ArrayOrd.setColumns(20);
        ArrayOrd.setFont(new java.awt.Font("Helvetica Neue", 0, 12)); // NOI18N
        ArrayOrd.setForeground(new java.awt.Color(255, 255, 255));
        ArrayOrd.setRows(5);
        ArrayOrd.setText(obtnrData.getAo());
        ArrayOrd.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        scrollTArea.setViewportView(ArrayOrd);

        add(scrollTArea, java.awt.BorderLayout.CENTER);

        valores.setBackground(new java.awt.Color(0, 0, 0));

        jLcomparaciones.setFont(new java.awt.Font("Helvetica Neue", 0, 12)); // NOI18N
        jLcomparaciones.setForeground(new java.awt.Color(255, 255, 255));
        jLcomparaciones.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLcomparaciones.setText("No. de comparaciones");

        jLintercambios.setFont(new java.awt.Font("Helvetica Neue", 0, 12)); // NOI18N
        jLintercambios.setForeground(new java.awt.Color(255, 255, 255));
        jLintercambios.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLintercambios.setText("No. de intercambios:");

        jLmediana.setFont(new java.awt.Font("Helvetica Neue", 0, 12)); // NOI18N
        jLmediana.setForeground(new java.awt.Color(255, 255, 255));
        jLmediana.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLmediana.setText("Mediana: ");

        jLcomp.setFont(new java.awt.Font("Helvetica Neue", 0, 12)); // NOI18N
        jLcomp.setForeground(new java.awt.Color(255, 255, 255));
        jLcomp.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLcomp.setText(obtnrData.getComp());

        jLinter.setFont(new java.awt.Font("Helvetica Neue", 0, 12)); // NOI18N
        jLinter.setForeground(new java.awt.Color(255, 255, 255));
        jLinter.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLinter.setText(obtnrData.getInter());

        jLmed.setFont(new java.awt.Font("Helvetica Neue", 0, 12)); // NOI18N
        jLmed.setForeground(new java.awt.Color(255, 255, 255));
        jLmed.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLmed.setText(obtnrData.getMediana());

        javax.swing.GroupLayout valoresLayout = new javax.swing.GroupLayout(valores);
        valores.setLayout(valoresLayout);
        valoresLayout.setHorizontalGroup(
            valoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(valoresLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(valoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(valoresLayout.createSequentialGroup()
                        .addComponent(jLintercambios)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLinter))
                    .addGroup(valoresLayout.createSequentialGroup()
                        .addComponent(jLmediana)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLmed))
                    .addGroup(valoresLayout.createSequentialGroup()
                        .addComponent(jLcomparaciones)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLcomp)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        valoresLayout.setVerticalGroup(
            valoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(valoresLayout.createSequentialGroup()
                .addGap(79, 79, 79)
                .addGroup(valoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLcomparaciones)
                    .addComponent(jLcomp))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(valoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLintercambios)
                    .addComponent(jLinter))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(valoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLmediana)
                    .addComponent(jLmed))
                .addContainerGap())
        );

        add(valores, java.awt.BorderLayout.LINE_START);
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea ArrayOrd;
    private javax.swing.JLabel jLcomp;
    private javax.swing.JLabel jLcomparaciones;
    private javax.swing.JLabel jLinter;
    private javax.swing.JLabel jLintercambios;
    private javax.swing.JLabel jLmed;
    private javax.swing.JLabel jLmediana;
    private javax.swing.JLabel norte;
    private javax.swing.JScrollPane scrollTArea;
    private javax.swing.JPanel valores;
    // End of variables declaration//GEN-END:variables
}

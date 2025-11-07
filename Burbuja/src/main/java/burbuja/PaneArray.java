/*

 */
package burbuja;

public class PaneArray extends javax.swing.JPanel {
    
    public PaneArray() {
        initComponents();
    }
    
    OrdBurbuja obtnrDat = new OrdBurbuja();
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        norte = new javax.swing.JLabel();
        arrayscroll = new javax.swing.JScrollPane();
        originalarray = new javax.swing.JTextArea();

        setBackground(new java.awt.Color(51, 51, 51));
        setLayout(new java.awt.BorderLayout());

        norte.setBackground(new java.awt.Color(51, 51, 51));
        norte.setFont(new java.awt.Font("Helvetica Neue", 0, 14)); // NOI18N
        norte.setForeground(new java.awt.Color(204, 204, 204));
        norte.setText("Arreglo creado");
        add(norte, java.awt.BorderLayout.PAGE_START);

        arrayscroll.setBackground(new java.awt.Color(51, 51, 51));
        arrayscroll.setBorder(null);
        arrayscroll.setForeground(new java.awt.Color(255, 255, 255));

        originalarray.setEditable(false);
        originalarray.setBackground(new java.awt.Color(51, 51, 51));
        originalarray.setColumns(20);
        originalarray.setFont(new java.awt.Font("Helvetica Neue", 0, 12)); // NOI18N
        originalarray.setForeground(new java.awt.Color(255, 255, 255));
        originalarray.setRows(5);
        originalarray.setText(obtnrDat.getAr());
        arrayscroll.setViewportView(originalarray);

        add(arrayscroll, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents
    
    
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane arrayscroll;
    private javax.swing.JLabel norte;
    private javax.swing.JTextArea originalarray;
    // End of variables declaration//GEN-END:variables
}

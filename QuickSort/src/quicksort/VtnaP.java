
/*
 
 */
package quicksort;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import javax.swing.*;

public class VtnaP extends JFrame implements Runnable {
    
    String dia, mes, anio, hora, min, seg;
    
    Thread hilo;
    
    PaneArray c2 = new PaneArray();
    PaneArrayB c3 = new PaneArrayB();
    
    public VtnaP() {
    }
    
    public void initComponents(){
        
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900,450);
        setTitle("Ordenamiento por Insercion");
        setLocationRelativeTo(null);
        setIconImage(getIconImage());
//        setResizable(false);
        
        dPane();
        
        setVisible(true);
        
    }
    
    @Override
    public Image getIconImage(){
        
        Image retValue = Toolkit.getDefaultToolkit().getImage(ClassLoader.getSystemResource("icono.png"));
        return retValue;
        
    }
    
    public void dPane(){
        
        pp.setLayout(new BorderLayout());
        
        norte.setLayout(new BorderLayout(50,60));
        
        sur.setLayout(new BorderLayout());
        
        este.setLayout(new BorderLayout());
        
        oeste.setLayout(new BorderLayout());
        
        centro.setLayout(new BorderLayout());
        
        
        getContentPane().add(scl);
        scl.add(pp);
        scl.setViewportView(pp);
        
        pp.add(norte, BorderLayout.NORTH);
        pp.add(sur, BorderLayout.SOUTH);
        pp.add(este, BorderLayout.EAST);
        pp.add(oeste, BorderLayout.WEST);
        pp.add(centro, BorderLayout.CENTER);
        
        norte.add(ne, BorderLayout.EAST);
        norte.add(no, BorderLayout.WEST);
        norte.add(nc, BorderLayout.CENTER);
        
        dUserPane();
        
    }
    
    public void dUserPane(){
        
        hilo = new Thread(this);
        hilo.start();
        
        c1.setLayout(null);
        
        norte.setBackground(new java.awt.Color(45, 45, 45));
        
        c1.setBackground(new java.awt.Color(45, 45, 45));
        nc.setBackground(new java.awt.Color(45, 45, 45));
        no.setBackground(new java.awt.Color(45, 45, 45));
        ne.setBackground(new java.awt.Color(45, 45, 45));

        dNorte();
        dCentro();
        dSur();
        
    }
    
    public static String fechaNow(){
        
        Date fecha = new Date();
        SimpleDateFormat formfecha = new SimpleDateFormat("dd/MM/YYYY");
        return formfecha.format(fecha);
        
    }
    
    public void horaNow(){
        
        Calendar clnd = new GregorianCalendar();
        Date ora = new Date();
        clnd.setTime(ora);
        hora = clnd.get(Calendar.HOUR_OF_DAY)>9?"" + 
                clnd.get(Calendar.HOUR_OF_DAY):"0" + clnd.get(Calendar.HOUR_OF_DAY);
        min = clnd.get(Calendar.MINUTE)>9?"" + 
                clnd.get(Calendar.MINUTE):"0" + clnd.get(Calendar.MINUTE);
        seg = clnd.get(Calendar.SECOND)>9?"" + 
                clnd.get(Calendar.SECOND):"0" + clnd.get(Calendar.SECOND);
        
    }
    
    @Override
    public void run(){
        
        Thread current = Thread.currentThread();
        
        while(current == hilo){
            
            horaNow();
            hr.setText(hora + ":" + min + ":" + seg);
        }
    }
    
    public void dNorte(){
        
        fcha.setBackground(new java.awt.Color(51, 51, 51));
        fcha.setFont(new java.awt.Font("Helvetica Neue", 1, 18)); // NOI18N
        fcha.setForeground(Color.WHITE);
        fcha.setText(fechaNow());
        
        hr.setBackground(new java.awt.Color(51, 51, 51));
        hr.setFont(new java.awt.Font("Helvetica Neue", 1, 18)); // NOI18N
        hr.setForeground(Color.WHITE);
        
        title1 = new JLabel("Ordenamiento por QuickSort");
        title1.setBackground(new java.awt.Color(0, 0, 0));
        title1.setFont(new java.awt.Font("Helvetica Neue", 1, 18)); // NOI18N
        title1.setForeground(Color.WHITE);
        
        nc.add(title1);
        no.add(fcha);
        ne.add(hr);
        
    }
    
    public void dCentro(){
        
        c1.setVisible(true);
        c2.setVisible(false);
        c3.setVisible(false);
        
        iniciar = new JButton("Comenzar");
        iniciar.setBackground(new java.awt.Color(0, 0, 0));
        iniciar.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        iniciar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        iniciar.setForeground(Color.WHITE);
        iniciar.setFocusPainted(false);
        iniciar.setBounds(360, 140, 170, 40);
        PresGo Aego = new PresGo();
        iniciar.addActionListener(Aego);
        
        c1.add(iniciar);
        
        centro.add(c1, BorderLayout.CENTER);
        
    }
    
    @SuppressWarnings({"Convert2Lambda"})
    public void dSur(){
        
        s1.setVisible(false);
        s1.setBackground(new java.awt.Color(51, 51, 51));
        
        s2.setVisible(false);
        s2.setBackground(new java.awt.Color(51, 51, 51));
        
        
        btnanterior.setBackground(new java.awt.Color(0, 0, 0));
        btnanterior.setForeground(new java.awt.Color(204, 204, 204));
        btnanterior.setText("Anterior");
        btnanterior.setFocusPainted(false);
        btnanterior.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnanteriorActionPerformed(evt);
            }
        });
        
        btnordenar.setBackground(new java.awt.Color(0, 0, 0));
        btnordenar.setForeground(new java.awt.Color(204, 204, 204));
        btnordenar.setText("Ordenar");
        btnordenar.setFocusPainted(false);
        btnordenar.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnordenarActionPerformed(evt);
            }
        });
        
        btnsalir.setBackground(new java.awt.Color(0, 0, 0));
        btnsalir.setForeground(new java.awt.Color(204, 204, 204));
        btnsalir.setText("Salir");
        btnsalir.setFocusPainted(false);
        btnsalir.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnsalirActionPerformed(evt);
            }
        });
        
        
        s1.add(btnordenar);
        
        s2.add(btnanterior);
        s2.add(btnsalir);
        
        sur.add(s1, BorderLayout.CENTER);
        
    }
    
    private void btnordenarActionPerformed(java.awt.event.ActionEvent evt) {
        
        c3.setVisible(true);
        c1.setVisible(false);
        c2.setVisible(false);
        s1.setVisible(false);
        s2.setVisible(true);
        
        sur.add(s2, BorderLayout.CENTER);
        centro.add(c3, BorderLayout.CENTER);
        
    }
    
    private void btnanteriorActionPerformed(java.awt.event.ActionEvent evt) {
        
        c2.setVisible(true);
        c1.setVisible(false);
        c3.setVisible(false);
        s1.setVisible(true);
        s2.setVisible(false);
        
        sur.add(s1, BorderLayout.CENTER);
        centro.add(c2, BorderLayout.CENTER);
        
    }
    
    private void btnsalirActionPerformed(java.awt.event.ActionEvent evt) {
        
        dispose();
        System.exit(0);
        
    }
    
    private class PresGo implements ActionListener{
        
        
        @Override
        public void actionPerformed(ActionEvent e) {
            //throw new UnsupportedOperationException("Not supported yet.");
            
            c1.setVisible(false);
            c2.setVisible(true);
            s1.setVisible(true);
            
            centro.add(c2, BorderLayout.CENTER);
            
        }
        
    }
    
    JLabel title1;
    JButton iniciar;
    
    JLabel fcha = new JLabel();
    JLabel hr = new JLabel();
    
    JButton btnanterior = new JButton();
    JButton btnordenar = new JButton();
    JButton btnsalir = new JButton();
    
    JPanel c1 = new JPanel();
    JPanel s1 = new JPanel();
    JPanel s2 = new JPanel();
    
    
    JPanel pp = new JPanel();
    
    JPanel norte = new JPanel();
    
    JPanel nn = new JPanel();
    JPanel ns = new JPanel();
    JPanel nc = new JPanel();
    JPanel ne = new JPanel();
    JPanel no = new JPanel();
    
    
    JPanel sur = new JPanel();
    
    JPanel este = new JPanel();
    
    JPanel oeste = new JPanel();
    
    JPanel centro = new JPanel();
    
    JScrollPane scl = new JScrollPane();
    
}

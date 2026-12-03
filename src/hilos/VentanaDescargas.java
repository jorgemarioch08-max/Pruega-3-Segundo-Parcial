package hilos;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaDescargas extends JFrame implements ActionListener, ObservadorDescargas {
    private DescargasManager manager;
    private JProgressBar[] barras;
    private JButton btnIniciar, btnCancelar;
    private JTextArea txtBitacora;

    public VentanaDescargas() {
        manager = new DescargasManager(this);

        setTitle("Descarga Múltiple");
        setSize(1100, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(1, 2, 20, 0));

        Font fuente = new Font("SansSerif", Font.PLAIN, 18);
        Font fuenteNegrita = new Font("SansSerif", Font.BOLD, 18);

        JPanel panelBarras = new JPanel(new GridLayout(DescargasManager.total, 1, 0, 25));
        barras = new JProgressBar[DescargasManager.total];
        for (int i = 0; i < barras.length; i++) {
            barras[i] = new JProgressBar(0, 100);
            barras[i].setStringPainted(true);
            barras[i].setFont(fuenteNegrita);
            barras[i].setPreferredSize(new Dimension(350, 40));
            JLabel lbl = new JLabel("Archivo " + (i+1));
            lbl.setFont(fuenteNegrita);
            lbl.setPreferredSize(new Dimension(100, 40));
            JPanel fila = new JPanel(new BorderLayout(15, 0));
            fila.add(lbl, BorderLayout.WEST);
            fila.add(barras[i], BorderLayout.CENTER);
            panelBarras.add(fila);
        }

        btnIniciar = new JButton("Iniciar descargas");
        btnCancelar = new JButton("Cancelar");
        btnIniciar.setFont(fuenteNegrita);
        btnCancelar.setFont(fuenteNegrita);
        btnIniciar.setPreferredSize(new Dimension(220, 50));
        btnCancelar.setPreferredSize(new Dimension(160, 50));
        btnCancelar.setEnabled(false);
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 30));
        panelBotones.add(btnIniciar);
        panelBotones.add(btnCancelar);

        JPanel panelIzquierdo = new JPanel(new BorderLayout());
        panelIzquierdo.setBorder(BorderFactory.createEmptyBorder(40, 25, 25, 0));
        panelIzquierdo.add(panelBarras, BorderLayout.NORTH);
        panelIzquierdo.add(panelBotones, BorderLayout.CENTER);
        add(panelIzquierdo);

        txtBitacora = new JTextArea();
        txtBitacora.setEditable(false);
        txtBitacora.setFont(fuente);
        JScrollPane scroll = new JScrollPane(txtBitacora);
        TitledBorder borde = BorderFactory.createTitledBorder("Bitácora");
        borde.setTitleFont(fuenteNegrita);
        scroll.setBorder(borde);
        JPanel panelDerecho = new JPanel(new BorderLayout());
        panelDerecho.setBorder(BorderFactory.createEmptyBorder(25, 0, 25, 25));
        panelDerecho.add(scroll, BorderLayout.CENTER);
        add(panelDerecho);

        btnIniciar.addActionListener(this);
        btnCancelar.addActionListener(this);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnIniciar) {
            txtBitacora.setText("");
            for (int i = 0; i < barras.length; i++) {
                barras[i].setValue(0);
            }
            btnIniciar.setEnabled(false);
            btnCancelar.setEnabled(true);
            manager.iniciar();
        }
        else if (e.getSource() == btnCancelar) {
            btnCancelar.setEnabled(false);
            manager.cancelar();
        }
    }

    @Override
    public void actualizarProgreso(final int archivo, final int porcentaje) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                barras[archivo-1].setValue(porcentaje);
            }
        });
    }

    @Override
    public void registrar(final String msgg) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                txtBitacora.append(msgg + "\n");
                txtBitacora.setCaretPosition(txtBitacora.getDocument().getLength());
            }
        });
    }

    @Override
    public void descargasTerminadas() {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                btnIniciar.setEnabled(true);
                btnCancelar.setEnabled(false);
            }
        });
    }

}

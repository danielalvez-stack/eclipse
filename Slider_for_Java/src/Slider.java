import javax.swing.*;
import java.awt.*;

public class Slider extends JFrame {
    private static final long serialVersionUID=1l;
    public Slider() {
        setTitle("Slider Simple");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 150);
        setLocationRelativeTo(null);
        
        // Crear componentes
        JSlider slider = new JSlider(0, 100, 50);
        JButton reiniciar = new JButton("Reiniciar");
        
        // Agregar al layout simple
        setLayout(new FlowLayout());
        add(slider);
        add(reiniciar);
        
        // Acción del botón
        reiniciar.addActionListener(e -> {
            slider.setValue(50);
        });
    }
    
    public static void main(String[] args) {
        new Slider().setVisible(true);
    }
}
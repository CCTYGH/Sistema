import java.awt.Dimension;
import java.awt.Frame;
import java.awt.Toolkit;
import java.util.Random;
import javax.swing.ImageIcon;
import  javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class ima {

   static JFrame f;
 static JLabel l;



    public static void main(String[] args) {
    for (int io = 0; io < 1; io++) {
        
    
        f = new JFrame("label");
Random rand = new Random();
Dimension tela = Toolkit.getDefaultToolkit().getScreenSize();
        ImageIcon i = new ImageIcon ("f:/imagem.png");
  f.setIconImage(image).getIconImage();
        l= new JLabel(i);

        JPanel p = new JPanel();

        p.add(l);
        f.setSize(500, 500);

       

        int x = rand.nextInt(tela.width - f.getWidth());
            int y = rand.nextInt(tela.height - f.getHeight());
            f.setLocation(x, y);

            f.setVisible(true);

            
    }
}
}

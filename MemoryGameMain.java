
import javax.swing.JFrame;

public class MemoryGameMain {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Memory Game");

        MemoryGameArray m = new MemoryGameArray();
        frame.add(m);
        frame.setSize(600, 500);

        


        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
        
        // System.out.println(m.cards);
}
    

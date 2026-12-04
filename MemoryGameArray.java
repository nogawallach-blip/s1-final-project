import java.util.ArrayList;
import java.awt.*;
import javax.swing.*;
import java.util.Random;

public class MemoryGameArray extends JPanel{

    
    ArrayList<Memory> cards = new ArrayList<>();
    

    public void paintComponent(Graphics g){
        super.paintComponent(g);

        g.setColor(Color.white);
        g.fillRect(0, 0, 600, 600);
        drawCards(g);
    }

    public void initializeCards() {
        //Random r = new Random();
        int cardCount = 10;
        int k = 0;
        int s = 0;
        while(k < cardCount){

            Memory cardObject = new Memory(randomColor(), intX.get(s), intY.get(s)) ;
            
            // int s = r.nextInt(10);
            // intX.remove(s);
            // intY.remove(s);
            // someColors.remove(s);
            cards.add(cardObject);
            k++;
            s++;
        }
    //Finish Later
    }
    ArrayList<Color> someColors = new ArrayList<Color>() { 
        {
            add(Color.blue);
            add(Color.blue);
            add(Color.red);
            add(Color.red);
            add(Color.magenta);
            add(Color.magenta);
            add(Color.yellow);
            add(Color.yellow);
            add(Color.green);
            add(Color.green);
        }
    };

    ArrayList<Integer> intX = new ArrayList<>() {
        {
            add(25);
            add(135);
            add(245);
            add(355);
            add(465);
            add(25);
            add(135);
            add(245);
            add(355);
            add(465);
        }
    };
    ArrayList<Integer> intY = new ArrayList<>() {
        {
            add(50);
            add(50);
            add(50);
            add(50);
            add(50);
            add(300);
            add(300);
            add(300);
            add(300);
            add(300);
            
        }
    };

    public Color randomColor() { 
        Random r = new Random();
        //ArrayList<Color> taken = new ArrayList<>();
        int x = r.nextInt(someColors.size());
        //taken.add(someColors.get(x));
        
        return someColors.remove(x);
    }

    public void drawCard(int c, Graphics g){
        Memory card = cards.get(c);
        g.setColor(Color.black);
        g.fillRect(card.getX(), card.getY(), card.getWidth(), card.getHeight());
        // int topX = intX.get(c);
        // int topY = intY.get(c);
        // g.setColor(Color.black);
        // g.drawRect(topX, topY, 20, 30);
        // g.setColor(Color.black);
        // g.fillRect(topX, topY, 20, 30);
        
        
        

    }
    public void drawCards(Graphics g){
        for(int c = 0; c < cards.size();c++){
            this.drawCard(c, g);
        }
    }

    public MemoryGameArray(){
        initializeCards();
    }

     
    
public static void main(String[] args) {
    
}



    
}

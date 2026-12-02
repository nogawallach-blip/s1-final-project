import java.util.ArrayList;
import java.awt.*;
import javax.swing.*;
import java.util.Random;

public class MemoryGameArray {

    
    ArrayList<Memory> cards = new ArrayList<Memory>();
    
    
    public void showBlock(int faceNum, String text){

    }

    public void initializeCards() {
        Random r = new Random();
        int cardCount = 10;
        int k = 0;
        int s = r.nextInt(10);
        while(k < cardCount){
        Memory cardObject = new Memory(randomColor(), intX.get(s), intY.get(s)) ;
        intX.remove(s);
        intY.remove(s);
        someColors.remove(s);
        cards.add(cardObject);
        k++;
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
            add(0);
            add(100);
            add(200);
            add(300);
            add(400);
            add(0);
            add(100);
            add(200);
            add(300);
            add(400);
        }
    };
    ArrayList<Integer> intY = new ArrayList<>() {
        {
            add(0);
            add(0);
            add(0);
            add(0);
            add(0);
            add(100);
            add(100);
            add(100);
            add(100);
            add(100);
            
        }
    };

    public Color randomColor() { 
        Random r = new Random();
        ArrayList<Color> taken = new ArrayList<>();
        int x = r.nextInt(someColors.size());
        taken.add(someColors.get(x));
        someColors.remove(x);
        return taken.get(taken.size()-1);
    }

    public void drawCard(Memory card, Graphics g){
        int width = 20;
        int height = 30;
        

    }
            
    
public static void main(String[] args) {
    
}



    
}

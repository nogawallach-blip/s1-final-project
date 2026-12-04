import java.awt.*;


public class Memory {

    private int x;
    private int y;
    private Color face;
    private int width = 60;
    private int height = 100;
    private Boolean flipped;

    

    public Memory(Color face, int x, int y) {
        this.face = face;
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Color getFace() {
        return face;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public boolean getFlipped(){

        return flipped;
        
    }
}
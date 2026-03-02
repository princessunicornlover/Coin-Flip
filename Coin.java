
/**
 * Write a description of class Coin here.
 *
 * @author barnesal
 * @version 24/02/2026
 */

public class Coin{
    // List the attributes of a coin, delcare fields
    private final int SIDES = 2;
    private final int HEADS = 1;
    private int randomFlip;
    
    public Coin() {
        //initialise fields
        this.flip();
    }  
       
    public void flip() {
        int faceValue = (int)(Math.random() * SIDES);
    }
       
    public int getFlip() {
        return this.randomFlip;
    }
}
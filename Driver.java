/**
 * Write a description of class Driver here.
 *
 * @author barnesal
 * @version (a version number or a date)
 */
public class Driver
{
    // Declare class variables
    private Coin coin1;
    private Coin coin2;
    // Tracker for each coin
    private int coin1Tracker;
    private int coin2Tracker;
    private final int HEADS = 1;
    private final int TAILS = 0;
    private final int WIN = 3; // Constant value to win the game
   
    // Constructor for objects
    public Driver(){
        coin1 = new Coin();
        coin2 = new Coin();
        coin1Tracker = 0;
        coin2Tracker =0;
       
        // Flip each coin, and print out the results.
        coin1.flip();
        coin2.flip();
       
        if (coin1.getFlip() == HEADS){
             System.out.println("The coin1 is on head");
        }
       
        if (coin1.getFlip() == TAILS){
            System.out.println("The coin1 is on tails");
        }
       
        if (coin2.getFlip() == HEADS){
             System.out.println("The coin2 is on head");
        }
       
        if (coin2.getFlip() == TAILS){
            System.out.println("The coin2 is on tails");
        }
        }
    // Method for the race.  
    public void startRace(){
        while(coin1Tracker < WIN && coin2Tracker < WIN){
            coin1.flip(); //flip both coins
            coin2.flip();
           
            // If coin one lands on heads, add a point to the tracker, If the coin one lands on tails, reset the tracker to 0.
            if (coin1.getFlip() == 1){
                coin1Tracker++;
            } else{
                coin1Tracker = 0;
            }
           
            // If coin two lands on heads, add a point to the tracker, If the coin two lands on tails, reset the tracker to 0.
            if (coin2.getFlip() == 1){
              coin2Tracker++; // If coin two lands on heads, add a point to the tracker.
            } else {
              coin2Tracker = 0; // If coin two lands on tails, add a point to the tracker.
            }
        }        
       
        // Once the while loop is broken.
        if (coin1Tracker == WIN && coin2Tracker == WIN){
            System.out.println("It's a tie!!"); // If both coins gets 3 points on the same flip, declare it as a tie.
        } else if (coin1Tracker == WIN){
            System.out.println("Coin 1 wins the race!!"); // If coin 1 gets 3 points first, declare it as the winner.
        } else if (coin2Tracker == WIN){
            System.out.println("Coin 2 wins the race!!"); // If coin 2 get 3 points first, declare it as the winner.
        }
    }
}
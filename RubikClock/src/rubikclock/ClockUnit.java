
package rubikclock;

import java.util.Random;

/**
 * The ClockUnit class represents an individual clock 
 * It encapsulates the behavior and state of a single clock.
 * @author macbook
 */
public class ClockUnit {
    private int currenthour;
    
    
    public ClockUnit() {
        currenthour = new Random().nextInt(12) + 1;
    }
    
    public void advanceHour() {
        currenthour = (currenthour % 12) + 1;
    }
    
    public int getHour() {
    return currenthour;
}

    
}


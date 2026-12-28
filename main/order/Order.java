package main.order;
import java.util.HashSet;



public class Order {

    public enum ORDER_STATUS {
        WAITING,
        PREPPARING,
        COOKING,
        DONE,
        SERVED
    }

    public enum ORDER_DURATION {
        NONE,
        SHORT,
        MEDIUM,
        LONG
    }

    private static int id = 1;

    private int order_id;

    private ORDER_STATUS status;

    private ORDER_DURATION duration;

    private HashSet<Meal> meals;

    public Order () {
        this.order_id = id++;
        this.status = ORDER_STATUS.WAITING;
        this.duration = ORDER_DURATION.NONE;
        this.meals = new HashSet<Meal>();
    }

    public void addMeal(Meal meal) throws IllegalStateException {
        if (this.status == ORDER_STATUS.WAITING) { meals.add(meal); }
        else { throw new IllegalStateException("Meal added to order at improper state"); }
    }

    public int getID() { return this.order_id; }
    public ORDER_STATUS getStatus() { return this.status; }
    public ORDER_DURATION getDuration() { return this.duration; }
    public HashSet<Meal> getMeals() { return this.meals; }


    public void nextState() {
        switch(this.status) {
            case WAITING:
                if (this.meals.isEmpty()){ 
                    this.status = ORDER_STATUS.SERVED; 
                    break; 
                } else {
                    this.status = ORDER_STATUS.PREPPARING;
                }
                break;
            case PREPPARING:
                this.status = ORDER_STATUS.COOKING;
                break;
            case COOKING:
                this.status = ORDER_STATUS.DONE;
                break;
            case DONE:
                this.status = ORDER_STATUS.SERVED;
                break;
            case SERVED:
                break;
        }
    }


}
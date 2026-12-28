package main.order;

public class Meal {

    public enum MEAL_STATUS {
        WAITING,
        JUST_SERVED,
        EATING,
        DONE
    }

    private static int id = 1;

    private int meal_id;

    private MEAL_STATUS status;

    public Meal () {
        this.meal_id = id++;
        this.status = MEAL_STATUS.WAITING;
    }

    public int getID() { return this.meal_id; }
    public MEAL_STATUS getStatus() { return this.status; }

    public void nextState() {
        switch(this.status) {
            case MEAL_STATUS.WAITING:
                this.status = MEAL_STATUS.JUST_SERVED;
                break;
            case MEAL_STATUS.JUST_SERVED:
                this.status = MEAL_STATUS.EATING;
                break;
            case MEAL_STATUS.EATING:
                this.status = MEAL_STATUS.DONE;
                break;
            case MEAL_STATUS.DONE:
                break;
        }
    }
}
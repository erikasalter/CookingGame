package test.order;
import main.order.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.abort;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

class MealTest {

    @BeforeEach
    void setup() {
        try {
            Field field = Meal.class.getDeclaredField("id");
            field.setAccessible(true);
            field.set(null, 1);
        } catch (NoSuchFieldException e) {
            abort();
        } catch (IllegalAccessException e) {
            abort();
        }
        
    }

    @Test
    void ConstructorTest() {
        Meal meal = new Meal();
        assertEquals(1, meal.getID());
        assertEquals(Meal.MEAL_STATUS.WAITING, meal.getStatus());
    }

    @Test
    void IdIncrementsTest() {
        Meal meal = new Meal();
        Meal meal2 = new Meal();
        assertEquals(2, meal2.getID());
    }

    @Test
    void StateMachineTest() {
        Meal meal = new Meal();
        meal.nextState();
        assertEquals(Meal.MEAL_STATUS.JUST_SERVED, meal.getStatus());
        meal.nextState();
        assertEquals(Meal.MEAL_STATUS.EATING, meal.getStatus());
        meal.nextState();
        assertEquals(Meal.MEAL_STATUS.DONE, meal.getStatus());
    }
}
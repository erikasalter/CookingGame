package test.order;
import main.order.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.abort;

import java.lang.reflect.Field;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


class OrderTest {

    @BeforeEach
    void setup() {
        try {
            Field field = Order.class.getDeclaredField("id");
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
        Order order = new Order();
        assertEquals(1, order.getID());
        assertEquals(Order.ORDER_STATUS.WAITING, order.getStatus());
        assertEquals(Order.ORDER_DURATION.NONE, order.getDuration());
        assertTrue(order.getMeals().isEmpty());
    }

    @Test
    void IdIncrementsTest() {
        Order order1 = new Order();
        Order order2 = new Order();
        assertEquals(2, order2.getID());
    }

    @Test
    void AddMealTest() {
        Order order = new Order();
        assertTrue(order.getMeals().isEmpty());
        order.addMeal(new Meal());
        assertFalse(order.getMeals().isEmpty());
        assertEquals(1, order.getMeals().size());
    }

    @Test
    void StateMachine_EmptyMealsTest() {
        Order order = new Order();
        order.nextState();
        assertEquals(Order.ORDER_STATUS.SERVED, order.getStatus());
    }

    @Test
    void StateMachine_HasMealsTest() {
        Order order = new Order();
        order.addMeal(new Meal());
        order.nextState();
        assertEquals(Order.ORDER_STATUS.PREPPARING, order.getStatus());
        order.nextState();
        assertEquals(Order.ORDER_STATUS.COOKING, order.getStatus());
        order.nextState();
        assertEquals(Order.ORDER_STATUS.DONE, order.getStatus());
        order.nextState();
        assertEquals(Order.ORDER_STATUS.SERVED, order.getStatus());
    }

    @Test
    void AddMeal_ImproperStateTest() {
        Order order = new Order();
        order.addMeal(new Meal());
        order.nextState();
        assertThrows(IllegalStateException.class, () -> { 
            order.addMeal(new Meal()); 
        });
    }
}


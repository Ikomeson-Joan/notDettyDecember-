import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class PizzaTest {



@Test
public void testThatOdogwuPizzaIsFor45Guests() {

int guests = 45;
int slicesPerBox = 12;

int boxesToBuy = Pizza.calculateBoxes(guests, slicesPerBox);

assertEquals(4, boxesToBuy);

}


}
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class BonusServiceTest {

    @Test
    public void testRegisteredUnderLimit() {
        BonusService service = new BonusService();

        long expected = 150;
        long actual = service.calculate(5000, true);
        //System.out.println(expected + " == ? == " + actual);

        Assertions.assertEquals(expected, actual);

    }

    @Test
    public void testUnregisteredUnderLimit() {
        BonusService service = new BonusService();
        long expected = 50;
        long actual = service.calculate(5000, false);
        //System.out.println(expected + " == ? == " + actual);
    Assertions.assertEquals(expected, actual);
    }
}

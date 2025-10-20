import org.example.Robot;
import org.example.SmartRobot;
import org.junit.jupiter.api.*;

import static org.hamcrest.CoreMatchers.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.greaterThan;

public class TestSmartRobot {

    private static SmartRobot smartRobot;

    @BeforeEach
    void setup() {
        smartRobot = new SmartRobot();
    }

    @Test
    @DisplayName("Движение вправо")
    void testSmartRobot_moveRight_validCoordinate() {
        smartRobot.moveRight();
        smartRobot.moveRight();
        smartRobot.moveRight();
        int result = smartRobot.getX();
        Assertions.assertEquals(3, result);

    }


    @Test
    @DisplayName("Движение влево")
    void testSmartRobot_moveLeft_validCoordinate() {
        smartRobot.moveLeft();
        smartRobot.moveLeft();
        int result = smartRobot.getX();
        Assertions.assertEquals(-2, result);
    }

    @Test
    @DisplayName("Движение вверх")
    void testSmartRobot_moveUp_validCoordinate() {
        smartRobot.moveUp();
        smartRobot.moveUp();
        smartRobot.moveUp();
        smartRobot.moveUp();
        int result = smartRobot.getY();
        Assertions.assertEquals(4, result);
    }

    @Test
    @DisplayName("Хамкрест движение вправо")
    void testSmartRobot_moveRight_validCoordinate_hamcrest() {
        smartRobot.moveRight();
        smartRobot.moveRight();
        smartRobot.moveRight();
        int result = smartRobot.getX();
        assertThat(result, equalTo(3));
    }

    @Test
    @DisplayName("Хамкрест движение влево")
    void testSmartRobot_moveLeft_validCoordinate_hamcrest() {
        smartRobot.moveLeft();
        smartRobot.moveLeft();
        int result = smartRobot.getX();
        assertThat(result, equalTo(-2));
    }

    @Test
    @DisplayName("Хамкрест движение вверх")
    void testSmartRobot_moveUp_validCoordinate_hamcrest() {
        smartRobot.moveUp();
        smartRobot.moveUp();
        smartRobot.moveUp();
        smartRobot.moveUp();
        int result = smartRobot.getY();
        assertThat(result, equalTo(4));
    }

    @Test
    @DisplayName("Подсчет шагов")
    void testSmartRobot_getStepsCount() {
        smartRobot.moveUp();
        smartRobot.moveUp();
        smartRobot.moveUp();
        smartRobot.moveUp();
        smartRobot.moveUp();
        int result = smartRobot.getStepsCount();
        assertThat(result, equalTo(5));
        assertThat(result, greaterThan(0));
    }
}

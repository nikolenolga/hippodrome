import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
class HorseTest {

    public static double getRandomDouble() {
        double min = 0.1;
        double max = Double.MAX_VALUE;
        return (Math.random() * (max - min)) + min;
    }

    @Test
    public void givenNullValue_whenNewHorse_thenThrowIllegalArgumentException() {
        //given
        String nullName = null;
        double speed = getRandomDouble();
        double distance = getRandomDouble();
        //when then
        assertThrows(IllegalArgumentException.class, () -> {
            new Horse(nullName, speed, distance);
        });
    }

    @Test
    public void givenNullValue_whenNewHorse_thenThrowExceptionWithMessage() {
        //given
        String expected = "Name cannot be null.";
        String nullName = null;
        double speed = getRandomDouble();
        double distance = getRandomDouble();
        //when
        String actual = null;
        try {
            //noinspection ConstantValue
            new Horse(nullName, speed, distance);
        } catch (Exception e) {
            actual = e.getMessage();
        }
        //then
        assertEquals(expected, actual);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "\t", "\n", "\r", "\f", "\t\n\r\f \t\n\r\f"})
    public void givenBlankNameValues_whenNewHorse_thenThrowIllegalArgumentException(String arguments) {
        //given
        double speed = getRandomDouble();
        double distance = getRandomDouble();
        //when then
        assertThrows(IllegalArgumentException.class, () -> {
            new Horse(arguments, speed, distance);
        });
    }

    @Test
    public void givenBlankNameValue_whenNewHorse_thenThrowExceptionWithMessage() {
        //given
        String expected = "Name cannot be blank.";
        String blankName = "\t\n\r\f \t\n\r\f";
        double speed = getRandomDouble();
        double distance = getRandomDouble();
        //when
        String actual = null;
        try {
            new Horse(blankName, speed, distance);
        } catch (Exception e) {
            actual = e.getMessage();
        }
        //then
        assertEquals(expected, actual);
    }

    @ParameterizedTest
    @ValueSource(doubles = {-5.7, -4.1, -5.2, -7.3, -0.4, -0.5, -234.9})
    public void givenNegativeSpeedValue_whenNewHorse_thenThrowIllegalArgumentException(Double arguments) {
        //given
        String name = "name";
        double distance = getRandomDouble();
        //when then
        assertThrows(IllegalArgumentException.class, () -> {
            new Horse(name, arguments, distance);
        });
    }

    @Test
    public void givenNegativeSpeedValue_whenNewHorse_thenThrowExceptionWithMessage() {
        //given
        String expected = "Speed cannot be negative.";
        String name = "name";
        double negativeSpeed = -7.3;
        double distance = getRandomDouble();
        //when
        String actual = null;
        try {
            new Horse(name, negativeSpeed, distance);
        } catch (Exception e) {
            actual = e.getMessage();
        }
        //then
        assertEquals(expected, actual);
    }

    @ParameterizedTest
    @ValueSource(doubles = {-5.7, -4.1, -5.2, -7.3, -0.4, -0.5, -234.9})
    public void givenNegativeDistanceValue_whenNewHorse_thenThrowIllegalArgumentException(Double arguments) {
        //given
        String name = "name";
        double speed = getRandomDouble();
        //when then
        assertThrows(IllegalArgumentException.class, () -> {
            new Horse(name, speed, arguments);
        });
    }

    @Test
    public void givenNegativeDistanceValue_whenNewHorse_thenThrowExceptionWithMessage() {
        //given
        String expected = "Distance cannot be negative.";
        String name = "name";
        double speed = getRandomDouble();
        double negativeDistance = -7.3;
        //when
        String actual = null;
        try {
            new Horse(name, speed, negativeDistance);
        } catch (Exception e) {
            actual = e.getMessage();
        }
        //then
        assertEquals(expected, actual);
    }

    @Test
    void givenHorseCreatedWithName_whenCallGetName_thenReturnSameName() {
        //given
        String expected = "name";
        double speed = getRandomDouble();
        double distance = getRandomDouble();
        Horse horse = new Horse(expected, speed, distance);
        //when
        String actual = horse.getName();
        //then
        assertEquals(expected, actual);
    }

    @Test
    void givenHorseCreatedWithSpeed_whenCallGetName_thenReturnSameSpeed() {
        //given
        String name = "name";
        double expected = getRandomDouble();
        double distance = getRandomDouble();
        Horse horse = new Horse(name, expected, distance);
        //when
        double actual = horse.getSpeed();
        //then
        assertEquals(expected, actual);
    }

    @Test
    void givenHorseCreatedWithDistance_whenCallGetName_thenReturnSameDistance() {
        //given
        String name = "name";
        double speed = getRandomDouble();
        double expected = getRandomDouble();
        Horse horse = new Horse(name, speed, expected);
        //when
        double actual = horse.getDistance();
        //then
        assertEquals(expected, actual);
    }

    @Test
    public void givenHorse_whenCallMove_thenGetRandomDoubleMethodWithParametersIsCalled() {
        //given
        String name = "name";
        double speed = getRandomDouble();
        double distance = getRandomDouble();
        Horse horse = new Horse(name, speed, distance);
        double min = 0.2;
        double max = 0.9;
        try (MockedStatic<Horse> mockedHorse = Mockito.mockStatic(Horse.class)) {
            double randomDouble = 0.7;
            mockedHorse.when(() -> Horse.getRandomDouble(min, max)).thenReturn(randomDouble);
            //when
            horse.move();
            //then
            mockedHorse.verify(() -> Horse.getRandomDouble(min, max));
        }
    }

    @Test
    public void givenHorse_whenCallMove_thenDistanceIsCalculatedCorrectly() {
        //given
        String name = "name";
        double speed = getRandomDouble();
        double distance = getRandomDouble();
        Horse horse = new Horse(name, speed, distance);
        double min = 0.2;
        double max = 0.9;
        try (MockedStatic<Horse> mockedHorse = Mockito.mockStatic(Horse.class)) {
            double randomDouble = 0.7;
            double expected = distance + speed * randomDouble;
            mockedHorse.when(() -> Horse.getRandomDouble(min, max)).thenReturn(randomDouble);
            //when
            horse.move();
            //then
            double actual = horse.getDistance();
            assertEquals(expected, actual, 1e-2);
        }
    }
}
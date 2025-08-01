import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class HippodromeTest {

    @Test
    public void givenNullValue_whenNewHippodrome_thenThrowIllegalArgumentException() {
        //given
        List<Horse> nullHorsesList = null;
        //when then
        assertThrows(IllegalArgumentException.class, () -> new Hippodrome(nullHorsesList));
    }

    @Test
    public void givenNullValue_whenNewHippodrome_thenThrowExceptionWithMessage() {
        //given
        List<Horse> nullHorsesList = null;
        String expexted = "Horses cannot be null.";
        //when
        String actual = null;
        try {
            new Hippodrome(nullHorsesList);
        } catch (Exception e) {
            actual = e.getMessage();
        }
        //then
        assertEquals(expexted, actual);
    }

    @Test
    public void givenEmptyHorsesList_whenNewHippodrome_thenThrowIllegalArgumentException() {
        //given
        List<Horse> nullHorsesList = new ArrayList<>();
        //when then
        assertThrows(IllegalArgumentException.class, () -> new Hippodrome(nullHorsesList));
    }

    @Test
    public void givenEmptyHorsesList_whenNewHippodrome_thenThrowExceptionWithMessage() {
        //given
        List<Horse> nullHorsesList = new ArrayList<>();
        String expexted = "Horses cannot be empty.";
        //when
        String actual = null;
        try {
            new Hippodrome(nullHorsesList);
        } catch (Exception e) {
            actual = e.getMessage();
        }
        //then
        assertEquals(expexted, actual);
    }

    @Test
    void givenHippodromeWithFiftyHorses_whenCallMove_thenAllHorsesMove() {
        //given
        List<Horse> horses = Stream.generate(() -> Mockito.mock(Horse.class))
                .limit(50)
                .collect(Collectors.toList());
        Hippodrome hippodrome = new Hippodrome(horses);
        //when
        hippodrome.move();
        //then
        horses.forEach(horse -> Mockito.verify(horse).move());
    }

    @Test
    void givenHippodromeWithThirtyHorses_whenCallGetHorses_thenReturnTheEqualHorsesList() {
        //given
        List<Horse> expected = IntStream.range(1, 30)
                .mapToObj(i -> new Horse("name" + i,
                        getRandomDouble(),
                        getRandomDouble()))
                .collect(Collectors.toList());
        Hippodrome hippodrome = new Hippodrome(expected);
        //when
        List<Horse> actual = hippodrome.getHorses();
        //then
        assertEquals(expected, actual);
    }

    @Test
    void givenHippodromeWithHorses_whenGetWinner_thenReturnHorseWithBiggestDistance() {
        //given
        List<Horse> horses = IntStream.range(1, 30)
                .mapToObj(i -> new Horse("name" + i,
                        getRandomDouble(),
                        getRandomDouble()))
                .collect(Collectors.toList());
        Hippodrome hippodrome = new Hippodrome(horses);
        //when
        Horse winner = hippodrome.getWinner();
        //then
        horses.forEach(horse ->  assertTrue(winner.getDistance() >= horse.getDistance()));
    }

    @Test
    void givenHippodromeWithWinerHorse_whenGetWinner_thenReturnHorseWinner() {
        //given
        List<Horse> horses = IntStream.range(1, 10)
                .mapToObj(i -> new Horse("name" + i,
                        getRandomDouble(),
                        getRandomDouble()))
                .collect(Collectors.toList());
        Horse expected = new Horse("winner", 0.7, Double.MAX_VALUE);
        horses.add(expected);
        Hippodrome hippodrome = new Hippodrome(horses);
        //when
        Horse actual = hippodrome.getWinner();
        //then
        assertEquals(expected, actual);
    }

    public static double getRandomDouble() {
        double min = 0.1;
        double max = Double.MAX_VALUE;
        return (Math.random() * (max - min)) + min;
    }
}
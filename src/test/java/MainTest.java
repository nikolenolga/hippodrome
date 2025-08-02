import org.junit.jupiter.api.Disabled;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTimeout;

class MainTest {

    @Disabled
    void givenMainClass_whenCallMain_thenRunNotLongerThen22Seconds() {
        assertTimeout(Duration.ofSeconds(22), () -> Main.main(new String[0]));
    }
}
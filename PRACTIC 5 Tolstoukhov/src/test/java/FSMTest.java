import org.salnyk.fsm.FiniteStateMachine;
import org.salnyk.fsm.FSMState;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FSMTest {
    private final FiniteStateMachine task = new FiniteStateMachine();

    public static Stream<Arguments> provideTests() {
        return Stream.of(
                Arguments.of("", FSMState.START),
                Arguments.of("A", FSMState.START),

                Arguments.of("TESTa", FSMState.FINAL),
                Arguments.of("aTEST", FSMState.FINAL),
                Arguments.of("TE.ST", FSMState.FIRST),

                Arguments.of("T", FSMState.FIRST),
                Arguments.of("TE", FSMState.SECOND),
                Arguments.of("TES", FSMState.THIRD),
                Arguments.of("TEST", FSMState.FINAL),

                // 9 + 2 bugged
                Arguments.of("TTEST", FSMState.FINAL),
                Arguments.of("TETEST", FSMState.FINAL)
        );
    }

    @ParameterizedTest
    @MethodSource("provideTests")
    void testTaskResults(String input, FSMState expected) {
        assertEquals(expected, task.process(input));
    }
}
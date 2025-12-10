package org.salnyk.fsm;

public class FiniteStateMachine {
    public FSMState process(String input) {
        if (input == null || input.isEmpty()) return FSMState.START;

        var currentState = FSMState.START;
        for (char ch : input.toCharArray()) {
            if (currentState == FSMState.FINAL) break;
            currentState = getState(currentState, ch);
        }
        return currentState;
    }

    private FSMState getState(FSMState currentState, char ch) {
        return switch (currentState) {
            case START -> (ch == 'T') ? FSMState.FIRST : FSMState.START;
            case FIRST -> (ch == 'E') ? FSMState.SECOND : (ch == 'T' ? FSMState.FIRST : FSMState.START);
            case SECOND -> (ch == 'S') ? FSMState.THIRD : (ch == 'T' ? FSMState.FIRST : FSMState.START);
            case THIRD -> (ch == 'T') ? FSMState.FINAL : FSMState.START;
            default    -> currentState;
        };
    }
}
package integerStates

import InvalidState
import NON_ZERO_DIGITS
import State

class IntegerStartState : State {
    override fun consumeLetter(letter: String): State = when (letter) {
        in NON_ZERO_DIGITS -> IntegerValidState()
        else -> InvalidState
    } as State
}

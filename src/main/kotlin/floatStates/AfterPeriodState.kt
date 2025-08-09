package floatStates

import DIGITS
import InvalidState
import State

class AfterPeriodState: State {
    override fun consumeLetter(letter: String): State = when (letter) {
        in DIGITS -> FloatValidState()
        else -> InvalidState
    }

}
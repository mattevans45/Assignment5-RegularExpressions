package floatStates

import InvalidState
import State

class ZeroFirstDigitState : State {
    override fun consumeLetter(letter: String) = when (letter) {
        "." -> AfterPeriodState()
        else -> InvalidState
    }
}
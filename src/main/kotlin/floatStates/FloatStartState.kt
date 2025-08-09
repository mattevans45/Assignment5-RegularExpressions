package floatStates

import InvalidState
import NON_ZERO_DIGITS
import State

class FloatStartState : State {
    override fun consumeLetter(letter: String) = when (letter) {
        "0" -> ZeroFirstDigitState()
        in NON_ZERO_DIGITS -> HasDigitState()
        "." -> AfterPeriodState()
        else -> InvalidState
    }
}
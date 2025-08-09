package floatStates

import DIGITS
import InvalidState
import State

class FloatValidState : State {
    override fun consumeLetter(letter: String): State = when (letter) {
        in DIGITS -> this
        else -> InvalidState
    }

    override fun isValid(): Boolean = true

}

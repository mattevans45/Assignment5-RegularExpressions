package integerStates

import DIGITS
import InvalidState
import State

class IntegerValidState: State {
    override fun consumeLetter(letter: String): State = when (letter) {
        in DIGITS -> this
        else -> InvalidState
    }
    override fun isValid() = true
}

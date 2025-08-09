package emailStates

import State
import InvalidState

class EmailPart2State : State {
    override fun consumeLetter(letter: String) = when (letter) {
        "." -> EmailPeriodSeenState()
        " ", "@" -> InvalidState
        else -> this
    }
}
package emailStates

import State
import InvalidState

class EmailAtSeenState: State {
    override fun consumeLetter(letter: String) = when (letter) {
        " ", "@", "." -> InvalidState
        else -> EmailPart2State()
    }
}

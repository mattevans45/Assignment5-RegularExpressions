package emailStates
import State
import InvalidState

class EmailPeriodSeenState : State {
    override fun consumeLetter(letter: String) = when (letter) {
        " ", "@", "." -> InvalidState
        else -> EmailPart3State()
    }
}
package emailStates
import State
import InvalidState

class EmailPart1State : State {
    override fun consumeLetter(letter: String) = when (letter) {
        "@" -> EmailAtSeenState()
        " " -> InvalidState
        else -> this
    }

}

package emailStates
import State
import InvalidState

class EmailPart3State : State {
    override fun consumeLetter(letter: String) = when (letter) {
        " ", "@", "." -> InvalidState
        else -> this
    }
    override fun isValid() = true
}
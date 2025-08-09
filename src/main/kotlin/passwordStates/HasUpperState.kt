package passwordStates
import SPECIAL_CHARS
import State

class HasUpperState : State {
    override fun consumeLetter(letter: String) = when {
        letter in SPECIAL_CHARS -> HasSpecialEndingState()
        else -> this
    }
}


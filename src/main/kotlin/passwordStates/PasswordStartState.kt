package passwordStates
import State
import SPECIAL_CHARS

class PasswordStartState : State {
    override fun consumeLetter(letter: String) = when {
        letter in SPECIAL_CHARS -> HasSpecialState()
        letter.any { it.isUpperCase() } -> HasUpperState()
        else -> this
    }
}
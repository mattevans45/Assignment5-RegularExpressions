package passwordStates
import State
import SPECIAL_CHARS


class ValidPasswordState : State {
    override fun consumeLetter(letter: String) = when {
        letter in SPECIAL_CHARS -> HasSpecialEndingState()
        else -> this
    }
    override fun isValid() = true
}


package passwordStates
import State
import SPECIAL_CHARS

class HasSpecialState : State {
    override fun consumeLetter(letter: String) = when {
        letter.any { it.isUpperCase() } -> ValidPasswordState()
        letter in SPECIAL_CHARS -> this
        else -> this
    }
}
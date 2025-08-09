package passwordStates

import State
import SPECIAL_CHARS

class HasSpecialEndingState : State {
    override fun consumeLetter(letter: String) = when {
        letter in SPECIAL_CHARS -> this
        else -> ValidPasswordState()
    }
}
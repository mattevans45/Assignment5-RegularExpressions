package binaryStates
import State
import InvalidState

class BinaryEndsWithOneState : State {
    override fun consumeLetter(letter: String) = when (letter) {
        "1" -> this
        "0" -> BinaryEndsWithZeroState()
        else -> InvalidState
    }
    override fun isValid() = true
}
package binaryStates
import State
import InvalidState

class BinaryEndsWithZeroState : State {
    override fun consumeLetter(letter: String) = when (letter) {
        "1" -> BinaryEndsWithOneState()
        "0" -> this
        else -> InvalidState
    }
}

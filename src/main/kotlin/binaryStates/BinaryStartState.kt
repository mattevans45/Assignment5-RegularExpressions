package binaryStates
import State
import InvalidState

class BinaryStartState : State {
    override fun consumeLetter(letter: String) = when (letter) {
        "1" -> BinaryEndsWithOneState()
        else -> InvalidState
    }
}
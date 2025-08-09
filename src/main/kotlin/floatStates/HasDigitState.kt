
package floatStates
import DIGITS
import InvalidState
import State

class HasDigitState: State {
    override fun consumeLetter(letter: String) = when (letter) {
        in DIGITS -> this
        "." -> AfterPeriodState()
        else -> InvalidState
    }

}

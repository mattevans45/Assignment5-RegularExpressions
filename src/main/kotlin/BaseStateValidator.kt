abstract class BaseStateValidator(private val minLength: Int) {
    protected abstract fun getInitialState(): State
    fun validate(input: String): Boolean {
        if (input.length < minLength) {
            return false
        }
        var state = getInitialState()
        for (letter in input) {
            state = state.consumeLetter(letter.toString())
        }
        return state.isValid()
    }
}
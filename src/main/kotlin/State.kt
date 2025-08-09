interface State {
    fun consumeLetter(letter: String): State
    fun isValid(): Boolean = false
}
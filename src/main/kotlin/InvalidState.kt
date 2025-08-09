object InvalidState : State {
    override fun consumeLetter(letter: String): State = this
    override fun isValid(): Boolean = false
}
import passwordStates.PasswordStartState

class PasswordValidatorFactory : ValidatorFactory() {
    override fun createStartState(): State = PasswordStartState()
    override fun getMinLength(): Int = 8
}
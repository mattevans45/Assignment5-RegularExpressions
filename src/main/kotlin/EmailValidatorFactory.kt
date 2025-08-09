import emailStates.EmailPart1State

class EmailValidatorFactory : ValidatorFactory() {
    override fun createStartState(): State = EmailPart1State()
    override fun getMinLength(): Int = 5
}

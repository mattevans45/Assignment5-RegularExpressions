import integerStates.IntegerStartState

class IntegerValidatorFactory: ValidatorFactory() {
    override fun createStartState(): State = IntegerStartState()

    override fun getMinLength(): Int = 1

}
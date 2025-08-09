import floatStates.FloatStartState

class FloatValidatorFactory : ValidatorFactory() {
    override fun createStartState(): State = FloatStartState()
    override fun getMinLength(): Int = 1
}
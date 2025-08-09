abstract class ValidatorFactory {
    abstract fun createStartState(): State
    abstract fun getMinLength(): Int
    fun createValidator(): BaseStateValidator =
        StateMachineValidator(createStartState(), getMinLength())
}
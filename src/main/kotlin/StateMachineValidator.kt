class StateMachineValidator(
    private val initialState: State,
    val minLength: Int
) : BaseStateValidator(minLength) {
    override fun getInitialState(): State = initialState
}
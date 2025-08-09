import binaryStates.BinaryStartState

class BinaryValidatorFactory : ValidatorFactory() {
    override fun createStartState(): State = BinaryStartState()

    override fun getMinLength(): Int = 1

}

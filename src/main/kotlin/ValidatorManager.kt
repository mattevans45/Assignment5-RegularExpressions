

class ValidatorManager {
    private val factories = mapOf(
        "Integer" to IntegerValidatorFactory(),
        "Float" to FloatValidatorFactory(),
        "Binary" to BinaryValidatorFactory(),
        "Email" to EmailValidatorFactory(),
        "Password" to PasswordValidatorFactory()
    )

    fun createValidator(type: String) : BaseStateValidator? =
        factories[type]?.createValidator()

    fun getValidators(): Map<String, BaseStateValidator> =
        factories.mapValues { (_, factory) -> factory.createValidator() }

}
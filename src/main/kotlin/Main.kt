
class SimpleValidationTests {
    private val manager = ValidatorManager()

    private val validators = manager.getValidators()

    fun validate(input: String): Map<String, Boolean> {
        return validators.mapValues { (_, validator) -> validator.validate(input) }
    }

    fun findMatches(input: String): List<String> {
        return validators.filter { (_, validator) -> validator.validate(input) }.keys.toList()
    }

    fun validateWithValidator(input: String, type: String): Boolean {
        return manager.createValidator(type)?.validate(input) ?: false
    }

}

class ValidationTests {
    private val suite = SimpleValidationTests()

    fun testIntegers() {
        // Valid integers
        assert(suite.validateWithValidator("1", "Integer"))
        assert(suite.validateWithValidator("123", "Integer"))
        assert(suite.validateWithValidator("3452342352434534524346", "Integer"))

        // Invalid integers
        assert(!suite.validateWithValidator("", "Integer"))
        assert(!suite.validateWithValidator("0123", "Integer"))
        assert(!suite.validateWithValidator("132a", "Integer"))
        assert(!suite.validateWithValidator("0", "Integer"))

        println("Integer tests passed!")
    }

    fun testFloats() {
        // Valid floats
        assert(suite.validateWithValidator("1.0", "Float"))
        assert(suite.validateWithValidator("123.34", "Float"))
        assert(suite.validateWithValidator("0.20000", "Float"))
        assert(suite.validateWithValidator("12349871234.12340981234098", "Float"))
        assert(suite.validateWithValidator(".123", "Float"))

        // Invalid floats
        assert(!suite.validateWithValidator("123", "Float"))
        assert(!suite.validateWithValidator("123.123.", "Float"))
        assert(!suite.validateWithValidator("123.02a", "Float"))
        assert(!suite.validateWithValidator("123.", "Float"))
        assert(!suite.validateWithValidator("012.4", "Float"))

        println("Float tests passed!")
    }

    fun testBinary() {
        // Valid binary
        assert(suite.validateWithValidator("1", "Binary"))
        assert(suite.validateWithValidator("11", "Binary"))
        assert(suite.validateWithValidator("101", "Binary"))
        assert(suite.validateWithValidator("111111", "Binary"))
        assert(suite.validateWithValidator("10011010001", "Binary"))

        // Invalid binary
        assert(!suite.validateWithValidator("01", "Binary"))
        assert(!suite.validateWithValidator("10", "Binary"))
        assert(!suite.validateWithValidator("1000010", "Binary"))
        assert(!suite.validateWithValidator("100a01", "Binary"))

        println("Binary tests passed!")
    }

    fun testEmail() {
        // Valid emails
        assert(suite.validateWithValidator("a@b.c", "Email"))
        assert(suite.validateWithValidator("joseph.ditton@usu.edu", "Email"))
        assert(suite.validateWithValidator("test@domain.com", "Email"))

        // Invalid emails
        assert(!suite.validateWithValidator("@b.c", "Email"))
        assert(!suite.validateWithValidator("a@b@c.com", "Email"))
        assert(!suite.validateWithValidator("a.b@b.b.c", "Email"))
        assert(!suite.validateWithValidator("joseph ditton@usu.edu", "Email"))

        println("Email tests passed!")
    }

    fun testPasswords() {
        // Valid passwords
        assert(suite.validateWithValidator("aaaaH!aa", "Password"))
        assert(suite.validateWithValidator("1234567*9J", "Password"))
        assert(suite.validateWithValidator("asdpoihj;loikjasdf;ijp;lij2309jasd;lfkm20ij@aH", "Password"))

        // Invalid passwords
        assert(!suite.validateWithValidator("a", "Password"))
        assert(!suite.validateWithValidator("aaaaaaa!", "Password"))
        assert(!suite.validateWithValidator("aaaHaaaaa", "Password"))
        assert(!suite.validateWithValidator("Abbbbbbb!", "Password"))

        println("Password tests passed!")
    }

    fun testSuiteFeatures() {
        val testInput = "123.45"

        val results = suite.validate(testInput)
        assert(results["Float"] == true)
        assert(results["Integer"] == false)

        val matches = suite.findMatches(testInput)
        assert(matches.contains("Float"))
        assert(!matches.contains("Integer"))

        println("Suite feature tests passed!")
    }

    fun runAllTests() {
        testIntegers()
        testFloats()
        testBinary()
        testEmail()
        testPasswords()
        testSuiteFeatures()
        println("All tests passed!")
    }
}
fun main() {

    val tests = ValidationTests()
    tests.runAllTests()

}
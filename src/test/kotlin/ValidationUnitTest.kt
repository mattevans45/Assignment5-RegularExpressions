import kotlin.test.Test


// Unit Tests
class ValidationTests {
    private val suite = SimpleValidationTests()

    @Test
    fun testIntegers() {
        // Valid integers
        assert(suite.validateWithValidator("1", "Integer") == true)
        assert(suite.validateWithValidator("123", "Integer") == true)
        assert(suite.validateWithValidator("3452342352434534524346", "Integer") == true)

        // Invalid integers
        assert(suite.validateWithValidator("", "Integer") == false)
        assert(suite.validateWithValidator("0123", "Integer") == false)
        assert(suite.validateWithValidator("132a", "Integer") == false)
        assert(suite.validateWithValidator("0", "Integer") == false)

        println("Integer tests passed!")
    }
    @Test
    fun testFloats() {

        val result = suite.validateWithValidator("1.0", "Float")
        println("Result for '1.0': $result")  // This will show you if it's null
        assert(result == true)
        // Valid floats
        assert(suite.validateWithValidator("1.0", "Float") == true)
        assert(suite.validateWithValidator("123.34", "Float") == true)
        assert(suite.validateWithValidator("0.20000", "Float") == true)
        assert(suite.validateWithValidator("12349871234.12340981234098", "Float") == true)
        assert(suite.validateWithValidator(".123", "Float") == true)

        // Invalid floats
        assert(suite.validateWithValidator("123", "Float") == false)
        assert(suite.validateWithValidator("123.123.", "Float") == false)
        assert(suite.validateWithValidator("123.02a", "Float") == false)
        assert(suite.validateWithValidator("123.", "Float") == false)
        assert(suite.validateWithValidator("012.4", "Float") == false)

        println("Float tests passed!")
    }
    @Test
    fun testBinary() {
        // Valid binary
        assert(suite.validateWithValidator("1", "Binary") == true)
        assert(suite.validateWithValidator("11", "Binary") == true)
        assert(suite.validateWithValidator("101", "Binary") == true)
        assert(suite.validateWithValidator("111111", "Binary") == true)
        assert(suite.validateWithValidator("10011010001", "Binary") == true)

        // Invalid binary
        assert(suite.validateWithValidator("01", "Binary") == false)
        assert(suite.validateWithValidator("10", "Binary") == false)
        assert(suite.validateWithValidator("1000010", "Binary") == false)
        assert(suite.validateWithValidator("100a01", "Binary") == false)

        println("Binary tests passed!")
    }
    @Test
    fun testEmail() {
        // Valid emails
        assert(suite.validateWithValidator("a@b.c", "Email") == true)
        assert(suite.validateWithValidator("joseph.ditton@usu.edu", "Email") == true)
        assert(suite.validateWithValidator("test@domain.com", "Email") == true)

        // Invalid emails
        assert(suite.validateWithValidator("@b.c", "Email") == false)
        assert(suite.validateWithValidator("a@b@c.com", "Email") == false)
        assert(suite.validateWithValidator("a.b@b.b.c", "Email") == false)
        assert(suite.validateWithValidator("joseph ditton@usu.edu", "Email") == false)

        println("Email tests passed!")
    }
    @Test
    fun testPasswords() {
        // Valid passwords
        assert(suite.validateWithValidator("aaaaH!aa", "Password") == true)
        assert(suite.validateWithValidator("1234567*9J", "Password") == true)
        assert(suite.validateWithValidator("asdpoihj;loikjasdf;ijp;lij2309jasd;lfkm20ij@aH", "Password") == true)

        // Invalid passwords
        assert(suite.validateWithValidator("a", "Password") == false)
        assert(suite.validateWithValidator("aaaaaaa!", "Password") == false)
        assert(suite.validateWithValidator("aaaHaaaaa", "Password") == false)
        assert(suite.validateWithValidator("Abbbbbbb!", "Password") == false)

        println("Password tests passed!")
    }
}
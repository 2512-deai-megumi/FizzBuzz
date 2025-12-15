import static org.junit.Assert.*;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

/**
 *
 */

/**
 * @author trainee1435
 *
 */
public class FizzBuzzTest {

	/**
	 * @throws java.lang.Exception
	 */
	@BeforeClass
	public static void setUpBeforeClass() throws Exception {
	}

	/**
	 * @throws java.lang.Exception
	 */
	@AfterClass
	public static void tearDownAfterClass() throws Exception {
	}

	/**
	 * @throws java.lang.Exception
	 */
	@Before
	public void setUp() throws Exception {
	}

	/**
	 * @throws java.lang.Exception
	 */
	@After
	public void tearDown() throws Exception {
	}

	/**
	 * 引数に「9」を渡す
	 */
	@Test
	public void testFizz() {
		assertEquals("Fizz", FizzBuzz. checkFizzBuzz(9));
	}

	/**
	 * 引数に「20」を渡す
	 */
	@Test
	public void testBuzz() {
		assertEquals("Buzz", FizzBuzz. checkFizzBuzz(20));
	}

	/**
	 * 引数に「45」を渡す
	 */
	@Test
	public void testFizzBuzz() {
		assertEquals("FizzBuzz", FizzBuzz. checkFizzBuzz(45));
	}

	/**
	 * 引数に「44」を渡す
	 */
	@Test
	public void testFortyFour() {
		assertEquals("44", FizzBuzz. checkFizzBuzz(44));
	}

	/**
	 * 引数に「46」を渡す
	 */
	@Test
	public void testFortySix() {
		assertEquals("46", FizzBuzz. checkFizzBuzz(46));
	}
}

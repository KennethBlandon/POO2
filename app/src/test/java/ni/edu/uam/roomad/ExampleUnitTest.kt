package ni.edu.uam.roomad

import org.junit.Assert.*
import org.junit.Test
import ni.edu.uam.roomad.domain.LoanRules

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {
    @Test
    fun due_date_enforces_minimum_one_day() {
        val start = 1_000L

        assertEquals(start + 86_400_000L, LoanRules.calculateDueDate(start, 0))
        assertEquals(start + 86_400_000L, LoanRules.calculateDueDate(start, -10))
    }

    @Test
    fun available_count_never_goes_negative() {
        assertEquals(5, LoanRules.availableEquipments(total = 10, activeLoans = 5))
        assertEquals(0, LoanRules.availableEquipments(total = 2, activeLoans = 7))
    }
}
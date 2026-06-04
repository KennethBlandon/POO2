package ni.edu.uam.roomad.domain

object LoanRules {
    private const val MILLIS_PER_DAY = 24L * 60L * 60L * 1000L

    fun calculateDueDate(startMillis: Long, days: Int): Long {
        return startMillis + days.coerceAtLeast(1) * MILLIS_PER_DAY
    }

    fun availableEquipments(total: Int, activeLoans: Int): Int {
        return (total - activeLoans).coerceAtLeast(0)
    }
}


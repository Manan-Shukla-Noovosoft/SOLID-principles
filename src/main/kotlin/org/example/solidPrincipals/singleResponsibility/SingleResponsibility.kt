package org.example.solidPrincipals.singleResponsibility

/**
 * This file shows Single Responsibility Principal ( LSP ) one of the SOLID principal
 * - SRP says that a class should have only one reason to change. This means it should have only
 *      one specific responsibility or task it's responsible for.
 *
 * It will help developers to low coupling.
 * */

// without SRP
/**
 * Here, we can say that method will follow only one responsibility principle but class do not.
 * Class have multiple responsibility.
 *
 * we can make more generalize to saveReportToFile and sendReportByEmail, so class ReportManager is not responsible
 *    for other tasks
 * */
class ReportManager {
    fun generateReport(): String {
        return "Report data"
    }

    fun saveReportToFile(report: String) {
        println("Report saved to file: $report")
    }

    fun sendReportByEmail(report: String) {
        println("Report emailed: $report")
    }
}

// with SRP
class ReportGenerator {
    fun generate(): String {
        return "Report data"
    }
}

class FileSaver {
    fun save(report: String) {
        println("Report saved to file: $report")
    }
}

class EmailSender {
    fun send(report: String) {
        println("Report emailed: $report")
    }
}

fun main() {

}
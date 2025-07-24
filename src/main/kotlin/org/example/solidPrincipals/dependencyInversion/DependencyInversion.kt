package org.example.solidPrincipals.dependencyInversion

/**
 * This file shows Dependency Inversion principal ( DSP ) one of the SOLID principal
 * - DSP says that High level modules should not depend on low-level modules. Both should be depend on Abstraction.
 * - Also, Abstraction should not depend on details, Details should depend on Abstraction.
 *
 * DSP encourage to use loose coupling and extensible on your code.
 * */

// without DSP
class MySqlDatabase {
    fun saveData(data: String) {
        println("saving data: $data")
    }
}

class DataManager {
    private val database = MySqlDatabase() // High coupling + number of database object is require if you've postgres DB, or ...

    fun save(data: String) {
        database.saveData(data)
    }
}

// with DSP
// Database must be either Interface or Abstract class. It should not be concrete class because depends on Abstraction.
// Also, Below implementation is loosely coupled.
interface Database {
    fun saveData(data: String)
}

class PostgreSqlDatabase: Database {
    override fun saveData(data: String) {
        println("saving data: $data in Postgresql")
    }
}

class MongodbDatabase: Database {
    override fun saveData(data: String) {
        println("saving data: $data in Mongodb")
    }
}

fun saveData(database: Database) {
    database.saveData("John Doe")
}

fun main() {
    val postgreSqlDatabase: Database = PostgreSqlDatabase()
    val mongodbDatabase: Database = MongodbDatabase()

    saveData(postgreSqlDatabase)
    saveData(mongodbDatabase)
}
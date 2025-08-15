package dev.drivemode.techtest

import database.AppDatabase
import database.BookDatabase
import database.DatabaseDriverFactory


class DetailViewModel(private var driverFactory:DatabaseDriverFactory, private var connection: Connectivity) {


    private val database = AppDatabase(driverFactory.createDriver())
    private val bookDatabase = BookDatabase(database.bookQueries)

//    private val connection = Connectivity()

    suspend fun getDetails(key: String, online: Boolean = true): DetailModel {

        // Check if data exists in local DB


        val localDetail = bookDatabase.getDetailBook(key)
        if (localDetail.description.isNotBlank() || !online) {
            return localDetail
        }

        // If not, fetch from network
        println(connection.isOnline())
        if(connection.isOffline()) throw Exception("Connection Error; No Internet!")


        // Add/Update local DB

        return DetailModel(
            book = localDetail.book, // Assuming book and publishDate are already in local DB or fetched elsewhere
            publishDate = localDetail.publishDate,
        )

    }
}

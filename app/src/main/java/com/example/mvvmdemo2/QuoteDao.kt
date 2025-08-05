package com.example.mvvmdemo2

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.mvvmdemo2.Quote


//This is the DAO (Data Access Object) interface. It defines the methods for interacting with the database.

// @Dao annotation marks this interface as a Data Access Object.
// Room will automatically generate the implementation for this interface.
@Dao
interface QuoteDao {

    // @Query defines a custom SQL query to execute.
    // This query selects all data from the 'quote' table.
    // The suspend keyword indicates this is a coroutine function, which means
    // it can be run on a background thread.
    // It returns a LiveData, which is a key feature of Room. LiveData is an
    // observable data holder. When the data in the database changes, all
    // observers of this LiveData will be notified.
    // Room automatically handles running LiveData queries on a background thread.
    @Query("SELECT * from quote")
    fun getQuotes(): LiveData<List<Quote>>

    // @Insert is a pre-defined Room annotation to insert a new entity.
    // The suspend keyword ensures this operation runs on a background thread.
    // Room automatically knows how to insert the 'Quote' object into the table.
    @Insert
    suspend fun insertQuote(quote: Quote)
}
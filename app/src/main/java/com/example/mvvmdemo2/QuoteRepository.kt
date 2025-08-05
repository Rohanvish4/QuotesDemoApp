package com.example.mvvmdemo2

import androidx.lifecycle.LiveData


//This is the Repository class. It's the central point for managing data from various sources.

// A repository class is not a Room-specific component; it's part of the
// MVVM architectural pattern. It acts as a mediator between the ViewModel
// and the data sources.
class QuoteRepository(private val quoteDao: QuoteDao) {

    // The repository takes the DAO as a dependency, which is an example of
    // Dependency Injection. This allows the repository to interact with the database.

    // This function exposes the LiveData from the DAO to the ViewModel.
    // The ViewModel will call this function to get an observable list of quotes.
    // The suspend keyword is used here because the DAO's getQuotes() function is suspendable.
    fun getQuotes(): LiveData<List<Quote>> {
        return quoteDao.getQuotes()
    }

    // This function provides a clean API for the ViewModel to insert data.
    // The ViewModel doesn't need to know it's a Room DAO behind the scenes.
    // The suspend keyword ensures this long-running operation is performed on a
    // background thread, as required by Room's @Insert method.
    suspend fun insertQuote(quote: Quote){
        quoteDao.insertQuote(quote)
    }
}


/* Explanation: This file implements the Repository Pattern. The ViewModel will never interact directly with the QuoteDao.
Instead, it will get data by calling quoteRepository.getQuotes(). This decouples the ViewModel from the database.
If you later decide to get quotes from a network API, you would only have to change the code inside this
 QuoteRepository class, and the ViewModel would remain completely untouched. This is the primary
 benefit of the Repository Pattern.  */
package com.example.mvvmdemo2

import androidx.room.Entity
import androidx.room.PrimaryKey


//This is the Entity class for the Room database. It represents a single row in a database table.

// @Entity annotation marks this class as a table in the Room database.
// The tableName property specifies the name of the table in the database.
@Entity(tableName = "quote")
data class Quote(
    // @PrimaryKey defines 'id' as the primary key for this table.
    // autoGenerate = true makes Room automatically generate a unique ID for each new entry.
    // The type is 'Int', which is suitable for a simple integer primary key.
    @PrimaryKey(autoGenerate = true)
    val id: Int,

    // These properties represent the columns in the 'quote' table.
    // Room will create columns named 'text' and 'author' with data types corresponding
    // to String.
    val text: String,
    val author: String
)
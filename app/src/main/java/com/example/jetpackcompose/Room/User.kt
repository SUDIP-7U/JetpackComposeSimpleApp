package com.example.jetpackcompose.Room

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_table")
data class User(
    @PrimaryKey(autoGenerate = true) val id : Int = 0,
    @ColumnInfo(name = "first_name") val name : String,
    val age : Int,
    val Price : Int,
    val bio : String
)


// User(name = "sudip", age = 25, Price = 23, bio = "hello")
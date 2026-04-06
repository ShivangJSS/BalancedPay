package com.example.balancedpay.data.local

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.balancedpay.data.model.Transaction

@Dao
interface TransactionDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(transaction: Transaction)

    @Update
    suspend fun update(transaction: Transaction)

    @Delete
    suspend fun delete(transaction: Transaction)

    @Query("SELECT * FROM transactions ORDER BY date DESC")
    fun getAllTransactions(): LiveData<List<Transaction>>


    @Query("SELECT SUM(amount) FROM transactions WHERE type = 'income'")
    fun getTotalIncome(): LiveData<Double?>


    @Query("SELECT SUM(amount) FROM transactions WHERE type = 'expense'")
    fun getTotalExpense(): LiveData<Double?>

    @Query("""
        SELECT * FROM transactions 
        WHERE strftime('%m', date/1000, 'unixepoch') = :month
        AND strftime('%Y', date/1000, 'unixepoch') = :year
    """)
    fun getTransactionsByMonth(month: String, year: String): LiveData<List<Transaction>>
}
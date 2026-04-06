package com.example.balancedpay.data.repository

import androidx.lifecycle.LiveData
import com.example.balancedpay.data.local.TransactionDao
import com.example.balancedpay.data.local.GoalDao
import com.example.balancedpay.data.model.Transaction
import com.example.balancedpay.data.model.Goal

class TransactionRepository(
    private val transactionDao: TransactionDao,
    private val goalDao: GoalDao
) {

    val allTransactions = transactionDao.getAllTransactions()
    val totalIncome = transactionDao.getTotalIncome()
    val totalExpense = transactionDao.getTotalExpense()

    val allGoals = goalDao.getGoals()

    fun getMonthlyTransactions(month: String, year: String) =
        transactionDao.getTransactionsByMonth(month, year)

    suspend fun insert(transaction: Transaction) =
        transactionDao.insert(transaction)

    suspend fun update(transaction: Transaction) =
        transactionDao.update(transaction)

    suspend fun delete(transaction: Transaction) =
        transactionDao.delete(transaction)


    suspend fun insertGoal(goal: Goal) =
        goalDao.insert(goal)

    suspend fun updateGoal(goal: Goal) =
        goalDao.update(goal)

    suspend fun deleteGoal(goal: Goal) =
        goalDao.delete(goal)
}
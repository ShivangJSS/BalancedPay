package com.example.balancedpay.viewmodels

import android.app.Application
import androidx.lifecycle.*
import com.example.balancedpay.data.local.AppDatabase
import com.example.balancedpay.data.model.Transaction
import com.example.balancedpay.data.model.Goal
import com.example.balancedpay.data.repository.TransactionRepository
import kotlinx.coroutines.launch
import java.util.*

class TransactionViewModel(application: Application) :
    AndroidViewModel(application) {

    private val repository: TransactionRepository

    val allTransactions: LiveData<List<Transaction>>
    val totalIncome: LiveData<Double?>
    val totalExpense: LiveData<Double?>
    val allGoals: LiveData<List<Goal>>

    init {
        val db = AppDatabase.getDatabase(application)


        repository = TransactionRepository(
            db.transactionDao(),
            db.goalDao()
        )

        allTransactions = repository.allTransactions
        totalIncome = repository.totalIncome
        totalExpense = repository.totalExpense
        allGoals = repository.allGoals
    }


    fun insert(transaction: Transaction) = viewModelScope.launch {
        repository.insert(transaction)
    }

    fun update(transaction: Transaction) = viewModelScope.launch {
        repository.update(transaction)
    }

    fun delete(transaction: Transaction) = viewModelScope.launch {
        repository.delete(transaction)
    }


    fun insertGoal(goal: Goal) = viewModelScope.launch {
        repository.insertGoal(goal)
    }

    fun updateGoal(goal: Goal) = viewModelScope.launch {
        repository.updateGoal(goal)
    }

    fun deleteGoal(goal: Goal) = viewModelScope.launch {
        repository.deleteGoal(goal)
    }


    fun getCurrentMonthTransactions(): LiveData<List<Transaction>> {
        val cal = Calendar.getInstance()

        val month = String.format("%02d", cal.get(Calendar.MONTH) + 1)
        val year = cal.get(Calendar.YEAR).toString()

        return repository.getMonthlyTransactions(month, year)
    }
}
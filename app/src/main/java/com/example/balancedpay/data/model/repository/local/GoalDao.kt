package com.example.balancedpay.data.local

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.balancedpay.data.model.Goal

@Dao
interface GoalDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(goal: Goal)

    @Update
    suspend fun update(goal: Goal)

    @Delete
    suspend fun delete(goal: Goal)

    @Query("SELECT * FROM goals")
    fun getGoals(): LiveData<List<Goal>>
}
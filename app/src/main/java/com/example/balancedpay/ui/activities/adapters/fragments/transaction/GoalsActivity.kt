package com.example.balancedpay.ui.activities

import android.app.Dialog
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.balancedpay.R
import com.example.balancedpay.data.model.Goal
import com.example.balancedpay.databinding.ActivityGoalsBinding
import com.example.balancedpay.databinding.DialogAddGoalBinding
import com.example.balancedpay.ui.goals.GoalAdapter
import com.example.balancedpay.viewmodels.TransactionViewModel
import java.util.*

class GoalsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityGoalsBinding
    private val viewModel: TransactionViewModel by viewModels()

    private lateinit var adapter: GoalAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityGoalsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecycler()
        observeData()
        setupActions()
        setupBottomNav()
    }

    private fun setupRecycler() {
        adapter = GoalAdapter(emptyList())

        binding.recyclerGoals.layoutManager = LinearLayoutManager(this)
        binding.recyclerGoals.adapter = adapter
    }

    private fun observeData() {

        viewModel.allTransactions.observe(this) {
            adapter.updateTransactions(it)
        }

        viewModel.allGoals.observe(this) {
            adapter.submitList(it)
        }
    }

    private fun setupActions() {

        binding.fabAddGoal.setOnClickListener {
            showAddGoalDialog()
        }

        binding.btnBack.setOnClickListener {
            finish()
        }
    }


    private fun setupBottomNav() {
        binding.bottomNav.setOnItemSelectedListener {

            when (it.itemId) {

                R.id.home -> {
                    startActivity(Intent(this, DashboardActivity::class.java))
                    finish()
                    true
                }

                R.id.transactions -> {
                    startActivity(Intent(this, MainActivity::class.java))
                    finish()
                    true
                }

                R.id.goals -> true

                R.id.insights -> {
                    startActivity(Intent(this, InsightsActivity::class.java))
                    finish()
                    true
                }

                else -> false
            }
        }
    }

    private fun showAddGoalDialog() {
        val dialog = Dialog(this)
        val dBinding = DialogAddGoalBinding.inflate(layoutInflater)

        dialog.setContentView(dBinding.root)

        dBinding.btnSave.setOnClickListener {

            val title = dBinding.etTitle.text.toString().trim()
            val amountText = dBinding.etAmount.text.toString().trim()

            if (title.isEmpty() || amountText.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val amount = amountText.toDoubleOrNull()

            if (amount == null || amount <= 0) {
                Toast.makeText(this, "Enter valid amount", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val cal = Calendar.getInstance()
            val month = String.format("%02d", cal.get(Calendar.MONTH) + 1)

            val goal = Goal(
                title = title,
                targetAmount = amount,
                type = "saving",
                month = month
            )

            viewModel.insertGoal(goal)

            Toast.makeText(this, "Goal Added", Toast.LENGTH_SHORT).show()
            dialog.dismiss()
        }

        dialog.show()
    }
}
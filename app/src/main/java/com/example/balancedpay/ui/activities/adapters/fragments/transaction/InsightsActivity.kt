package com.example.balancedpay.ui.activities

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.balancedpay.R
import com.example.balancedpay.databinding.ActivityInsightsBinding
import com.example.balancedpay.viewmodels.TransactionViewModel

class InsightsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityInsightsBinding
    private val viewModel: TransactionViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityInsightsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupBack()
        setupBottomNav()
        observeData()
    }

    private fun setupBack() {
        binding.btnBack.setOnClickListener {
            finish()
        }
    }

    // 🔻 Bottom Navigation (ADDED)
    private fun setupBottomNav() {
        binding.bottomNav.setOnItemSelectedListener { item ->

            when (item.itemId) {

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

                R.id.goals -> {
                    startActivity(Intent(this, GoalsActivity::class.java))
                    finish()
                    true
                }

                R.id.insights -> true

                else -> false
            }
        }
    }

    private fun observeData() {

        viewModel.allTransactions.observe(this) { list ->

            if (list.isEmpty()) {
                binding.tvInsight.text = "No data available yet."
                binding.progressBar.progress = 0
                binding.tvPercent.text = "0%"
                return@observe
            }

            var income = 0.0
            var expense = 0.0

            val categoryMap = mutableMapOf<String, Double>()

            list.forEach { transaction ->
                if (transaction.type == "income") {
                    income += transaction.amount
                } else {
                    expense += transaction.amount
                    categoryMap[transaction.category] =
                        categoryMap.getOrDefault(transaction.category, 0.0) + transaction.amount
                }
            }

            val maxCategory = categoryMap.maxByOrNull { it.value }

            val message = when {
                expense > income -> {
                    " Overspending Alert\nYou spent more than you earned this month."
                }

                maxCategory != null -> {
                    " Top Expense: ${maxCategory.key}\nTry reducing spending in this category."
                }

                else -> {
                    " Great job!\nYou're managing your finances well."
                }
            }

            binding.tvInsight.text = message

            val monthlyBudget = 30000.0

            val percent = ((expense / monthlyBudget) * 100)
                .toInt()
                .coerceIn(0, 100)

            binding.progressBar.max = 100
            binding.progressBar.progress = percent
            binding.tvPercent.text = "$percent%"

            when {
                percent >= 100 -> binding.tvPercent.setTextColor(Color.parseColor("#D63031"))
                percent >= 80 -> binding.tvPercent.setTextColor(Color.parseColor("#FDCB6E"))
                else -> binding.tvPercent.setTextColor(Color.parseColor("#00B894"))
            }
        }
    }
}
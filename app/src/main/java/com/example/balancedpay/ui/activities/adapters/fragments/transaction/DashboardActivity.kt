package com.example.balancedpay.ui.activities

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.balancedpay.R
import com.example.balancedpay.data.model.Transaction
import com.example.balancedpay.databinding.ActivityDashboardBinding
import com.example.balancedpay.ui.transaction.TransactionAdapter
import com.example.balancedpay.viewmodels.TransactionViewModel
import com.github.mikephil.charting.data.*
import com.github.mikephil.charting.components.XAxis

class DashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDashboardBinding
    private val viewModel: TransactionViewModel by viewModels()

    private lateinit var adapter: TransactionAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecycler()
        setupBottomNav()
        observeData()
    }


    private fun setupRecycler() {
        adapter = TransactionAdapter(
            onClick = {},
            onLongClick = {}
        )

        binding.rvRecent.layoutManager = LinearLayoutManager(this)
        binding.rvRecent.adapter = adapter
    }


    private fun setupBottomNav() {
        binding.bottomNav.setOnItemSelectedListener {

            when (it.itemId) {

                R.id.home -> true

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

                R.id.insights -> {
                    startActivity(Intent(this, InsightsActivity::class.java))
                    finish()
                    true
                }

                else -> false
            }
        }
    }


    private fun observeData() {
        viewModel.allTransactions.observe(this) { list ->

            var income = 0.0
            var expense = 0.0

            list.forEach {
                if (it.type == "income") income += it.amount
                else expense += it.amount
            }

            val balance = income - expense

            binding.tvBalance.text = "₹%.2f".format(balance)
            binding.tvIncome.text = "₹%.2f".format(income)
            binding.tvExpense.text = "₹%.2f".format(expense)

            if (list.isNotEmpty()) {
                setupBarChart(list)
            }

            adapter.submitList(list.take(5))
        }
    }

    // 📊 Bar Chart Setup
    private fun setupBarChart(list: List<Transaction>) {

        val entries = ArrayList<BarEntry>()
        val recentList = list.take(7).reversed()

        recentList.forEachIndexed { index, transaction ->
            entries.add(
                BarEntry(index.toFloat(), transaction.amount.toFloat())
            )
        }

        val dataSet = BarDataSet(entries, "Weekly Spending")
        dataSet.color = Color.parseColor("#5A4FCF")
        dataSet.valueTextColor = Color.BLACK
        dataSet.valueTextSize = 12f

        val data = BarData(dataSet)

        binding.barChart.apply {
            this.data = data
            description.isEnabled = false
            legend.isEnabled = false

            xAxis.position = XAxis.XAxisPosition.BOTTOM
            xAxis.setDrawGridLines(false)

            axisRight.isEnabled = false

            setFitBars(true)
            animateY(1000)
            invalidate()
        }
    }
}
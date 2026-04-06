package com.example.balancedpay.ui.activities

import android.app.Dialog
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.balancedpay.R
import com.example.balancedpay.data.model.Transaction
import com.example.balancedpay.databinding.ActivityMainBinding
import com.example.balancedpay.databinding.DialogAddTransactionBinding
import com.example.balancedpay.ui.transaction.TransactionAdapter
import com.example.balancedpay.viewmodels.TransactionViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: TransactionViewModel by viewModels()

    private lateinit var adapter: TransactionAdapter
    private var allList: List<Transaction> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecycler()
        observeData()
        setupChips()
        setupBottomNav()

        binding.fabAdd.setOnClickListener {
            showAddDialog()
        }
    }


    private fun setupRecycler() {
        adapter = TransactionAdapter(
            onClick = {},
            onLongClick = { viewModel.delete(it) }
        )

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }


    private fun observeData() {
        viewModel.allTransactions.observe(this) {
            allList = it
            adapter.submitList(it)
        }
    }


    private fun setupChips() {

        binding.chipGroup.setOnCheckedChangeListener { _, checkedId ->

            val filtered = when (checkedId) {
                R.id.chipIncome -> allList.filter { it.type == "income" }
                R.id.chipExpense -> allList.filter { it.type == "expense" }
                else -> allList
            }

            adapter.submitList(filtered)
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

                R.id.transactions -> true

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


    private fun showAddDialog() {
        val dialog = Dialog(this)
        val dialogBinding = DialogAddTransactionBinding.inflate(layoutInflater)

        dialog.setContentView(dialogBinding.root)
        dialog.setCancelable(true)

        val types = arrayOf("income", "expense")
        val spinnerAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            types
        )
        dialogBinding.spType.adapter = spinnerAdapter

        dialogBinding.btnSave.setOnClickListener {

            val amount = dialogBinding.etAmount.text.toString().toDoubleOrNull()
            val category = dialogBinding.etCategory.text.toString()

            if (amount == null || category.isEmpty()) return@setOnClickListener

            val transaction = Transaction(
                amount = amount,
                category = category,
                note = dialogBinding.etNote.text.toString(),
                type = dialogBinding.spType.selectedItem.toString(),
                date = System.currentTimeMillis()
            )

            viewModel.insert(transaction)
            dialog.dismiss()
        }

        dialog.show()
    }
}
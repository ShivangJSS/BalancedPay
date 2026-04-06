package com.example.balancedpay.ui.goals

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.balancedpay.data.model.Goal
import com.example.balancedpay.data.model.Transaction
import com.example.balancedpay.databinding.ItemGoalBinding
import kotlin.math.min

class GoalAdapter(
    private var transactions: List<Transaction>
) : RecyclerView.Adapter<GoalAdapter.ViewHolder>() {

    private var list: List<Goal> = emptyList()

    fun submitList(data: List<Goal>) {
        list = data
        notifyDataSetChanged()
    }

    // 🔥 Update transactions dynamically
    fun updateTransactions(newTransactions: List<Transaction>) {
        transactions = newTransactions
        notifyDataSetChanged()
    }

    inner class ViewHolder(val binding: ItemGoalBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemGoalBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun getItemCount() = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val goal = list[position]

        holder.binding.tvTitle.text = goal.title
        holder.binding.tvSubtitle.text =
            "Target ₹%,.0f".format(goal.targetAmount)

        // 🔥 Calculate progress based on goal type
        val current = when (goal.type) {

            "saving" -> {
                transactions
                    .filter { it.type == "income" }
                    .sumOf { it.amount }
            }

            "no_spend" -> {
                val expense = transactions
                    .filter { it.type == "expense" }
                    .sumOf { it.amount }


                goal.targetAmount - expense
            }

            else -> 0.0
        }

        val percent = if (goal.targetAmount > 0) {
            min(((current / goal.targetAmount) * 100), 100.0)
        } else {
            0.0
        }


        holder.binding.progressBar.max = 100
        holder.binding.progressBar.progress = percent.toInt()
        holder.binding.tvPercent.text = "${percent.toInt()}%"


        when {
            percent >= 100 -> {
                holder.binding.tvPercent.setTextColor(Color.parseColor("#00B894")) // green
            }
            percent >= 70 -> {
                holder.binding.tvPercent.setTextColor(Color.parseColor("#FDCB6E")) // yellow
            }
            else -> {
                holder.binding.tvPercent.setTextColor(Color.parseColor("#D63031")) // red
            }
        }
    }
}
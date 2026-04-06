package com.example.balancedpay.ui.transaction

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.balancedpay.data.model.Transaction
import com.example.balancedpay.databinding.ItemTransactionBinding
import java.text.SimpleDateFormat
import java.util.*

class TransactionAdapter(
    private val onClick: (Transaction) -> Unit,
    private val onLongClick: (Transaction) -> Unit
) : RecyclerView.Adapter<TransactionAdapter.ViewHolder>() {

    private var list: List<Transaction> = emptyList()

    fun submitList(data: List<Transaction>) {
        list = data
        notifyDataSetChanged()
    }

    inner class ViewHolder(val binding: ItemTransactionBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemTransactionBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun getItemCount() = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]

        holder.binding.tvCategory.text = item.category


        val sdf = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
        holder.binding.tvDate.text = sdf.format(Date(item.date))

        if (item.type == "income") {
            holder.binding.tvAmount.setTextColor(Color.parseColor("#00B894"))
            holder.binding.tvAmount.text = "+₹${item.amount}"
        } else {
            holder.binding.tvAmount.setTextColor(Color.parseColor("#D63031"))
            holder.binding.tvAmount.text = "-₹${item.amount}"
        }

        holder.itemView.setOnClickListener { onClick(item) }
        holder.itemView.setOnLongClickListener {
            onLongClick(item)
            true
        }
    }
}
package com.example.customerdirectoryass

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CustomerAdapter(
    private val customerList: List<Customer>
) : RecyclerView.Adapter<CustomerAdapter.CustomerViewHolder>() {

    private var filteredList: MutableList<Customer> = customerList.toMutableList()

    inner class CustomerViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nameText: TextView = itemView.findViewById(R.id.tvCustomerName)
        val cityText: TextView = itemView.findViewById(R.id.tvCustomerCity)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CustomerViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_customer, parent, false)
        return CustomerViewHolder(view)
    }

    override fun onBindViewHolder(holder: CustomerViewHolder, position: Int) {
        val customer = filteredList[position]

        holder.nameText.text = customer.name
        holder.cityText.text = customer.city

        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, DetailsActivity::class.java)
            intent.putExtra("customer", customer)
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = filteredList.size

    // Spinner filtering logic
    fun filterByCity(city: String) {
        filteredList.clear()

        if (city == "All") {
            filteredList.addAll(customerList)
        } else {
            for (customer in customerList) {
                if (customer.city == city) {
                    filteredList.add(customer)
                }
            }
        }

        notifyDataSetChanged()
    }
}
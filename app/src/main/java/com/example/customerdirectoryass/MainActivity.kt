package com.example.customerdirectoryass

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var spinner: Spinner
    private lateinit var adapter: CustomerAdapter
    private lateinit var tvShowingCity: TextView
    private lateinit var tvEmptyState: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Views
        recyclerView = findViewById(R.id.recyclerCustomers)
        spinner = findViewById(R.id.spinnerCities)
        tvShowingCity = findViewById(R.id.tvShowingCity)
        tvEmptyState = findViewById(R.id.tvEmptyState)

        // Load customers from strings.xml
        val customers = loadCustomers()

        // RecyclerView setup
        adapter = CustomerAdapter(customers)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        // Spinner setup
        val cities = arrayOf("All", "Beirut", "Tripoli", "Byblos", "Halba")
        val spinnerAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            cities
        )
        spinnerAdapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )
        spinner.adapter = spinnerAdapter

        // Spinner listener
        spinner.setOnItemSelectedListener(object :
            android.widget.AdapterView.OnItemSelectedListener {

            override fun onItemSelected(
                parent: android.widget.AdapterView<*>?,
                view: android.view.View?,
                position: Int,
                id: Long
            ) {
                val selectedCity = cities[position]
                adapter.filterByCity(selectedCity)

                val count = adapter.itemCount
                
                // Toggle empty state visibility
                if (count == 0) {
                    tvEmptyState.visibility = View.VISIBLE
                    recyclerView.visibility = View.GONE
                } else {
                    tvEmptyState.visibility = View.GONE
                    recyclerView.visibility = View.VISIBLE
                }

                // Update Activity title and TextView
                if (selectedCity == "All") {
                    title = "Customer Directory"
                    tvShowingCity.text = "Showing: $count Customers"
                } else {
                    title = "Customers in $selectedCity"
                    tvShowingCity.text = "Showing: $count in $selectedCity"
                }
            }

            override fun onNothingSelected(parent: android.widget.AdapterView<*>?) {
                // Do nothing
            }
        })
    }

    // Build Customer list from string arrays
    private fun loadCustomers(): List<Customer> {
        val names = resources.getStringArray(R.array.customer_names)
        val cities = resources.getStringArray(R.array.customer_cities)
        val phones = resources.getStringArray(R.array.customer_phones)
        val emails = resources.getStringArray(R.array.customer_emails)
        val websites = resources.getStringArray(R.array.customer_websites)

        val list = mutableListOf<Customer>()

        for (i in names.indices) {
            list.add(
                Customer(
                    name = names[i],
                    city = cities[i],
                    phone = phones[i],
                    email = emails[i],
                    website = websites[i]
                )
            )
        }
        return list
    }
}
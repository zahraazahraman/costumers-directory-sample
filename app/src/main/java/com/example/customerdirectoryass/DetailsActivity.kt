package com.example.customerdirectoryass

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_details)

        // Views
        val tvName: TextView = findViewById(R.id.tvName)
        val tvCity: TextView = findViewById(R.id.tvCity)
        val tvPhone: TextView = findViewById(R.id.tvPhone)
        val tvEmail: TextView = findViewById(R.id.tvEmail)
        val tvWebsite: TextView = findViewById(R.id.tvWebsite)

        val btnCall: Button = findViewById(R.id.btnCall)
        val btnWhatsApp: Button = findViewById(R.id.btnWhatsApp)
        val btnEmail: Button = findViewById(R.id.btnEmail)
        val btnWebsite: Button = findViewById(R.id.btnWebsite)

        // Get customer from intent
        val customer = intent.getSerializableExtra("customer") as Customer

        // Set data
        tvName.text = customer.name
        tvCity.text = customer.city
        tvPhone.text = customer.phone
        tvEmail.text = customer.email
        tvWebsite.text = customer.website

        // Call
        btnCall.setOnClickListener {
            val intent = Intent(
                Intent.ACTION_DIAL,
                Uri.parse("tel:${customer.phone}")
            )
            startActivity(intent)
        }

        // WhatsApp
        btnWhatsApp.setOnClickListener {
            val url = "https://wa.me/${customer.phone.replace("+", "")}"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        }

        // Email
        btnEmail.setOnClickListener {
            val intent = Intent(
                Intent.ACTION_SENDTO,
                Uri.parse("mailto:${customer.email}")
            )
            startActivity(intent)
        }

        // Website
        btnWebsite.setOnClickListener {
            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://${customer.website}")
            )
            startActivity(intent)
        }
    }
}
package com.example.goldzakatcalculator

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import android.view.Menu
import android.view.MenuItem

class MainActivity : AppCompatActivity() {

    private val appUrl = "https://github.com/MehmedDanishIrfanSazli/GoldZakatCalculators"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        supportActionBar?.title = "Gold Zakat Calculator"

        val etWeight = findViewById<EditText>(R.id.etWeight)
        val etPrice = findViewById<EditText>(R.id.etPrice)

        val rbKeep = findViewById<RadioButton>(R.id.rbKeep)
        val rbWear = findViewById<RadioButton>(R.id.rbWear)

        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val btnReset = findViewById<Button>(R.id.btnReset)
        val btnAbout = findViewById<Button>(R.id.btnAbout)
        val btnShare = findViewById<Button>(R.id.btnShare)

        val tvTotalValue = findViewById<TextView>(R.id.tvTotalValue)
        val tvPayableValue = findViewById<TextView>(R.id.tvPayableValue)
        val tvZakat = findViewById<TextView>(R.id.tvZakat)

        btnCalculate.setOnClickListener {

            if (etWeight.text.toString().isEmpty() || etPrice.text.toString().isEmpty()) {
                Toast.makeText(this, "Please enter all required fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!rbKeep.isChecked && !rbWear.isChecked) {
                Toast.makeText(this, "Please select gold type", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val weight = etWeight.text.toString().toDouble()
            val price = etPrice.text.toString().toDouble()

            val uruf = if (rbKeep.isChecked) 85.0 else 200.0

            val totalGoldValue = weight * price
            var payableWeight = weight - uruf

            if (payableWeight < 0) {
                payableWeight = 0.0
            }

            val payableValue = payableWeight * price
            val zakat = payableValue * 0.025

            tvTotalValue.text = "Total Gold Value: RM %.2f".format(totalGoldValue)
            tvPayableValue.text = "Zakat Payable Value: RM %.2f".format(payableValue)
            tvZakat.text = "Total Zakat: RM %.2f".format(zakat)
            Toast.makeText(
                this,
                "Zakat calculated successfully",
                Toast.LENGTH_SHORT
            ).show()
        }

        btnReset.setOnClickListener {
            etWeight.text.clear()
            etPrice.text.clear()

            rbKeep.isChecked = false
            rbWear.isChecked = false

            tvTotalValue.text = "Total Gold Value: RM 0.00"
            tvPayableValue.text = "Zakat Payable Value: RM 0.00"
            tvZakat.text = "Total Zakat: RM 0.00"
        }

        btnAbout.setOnClickListener {
            startActivity(Intent(this, AboutActivity::class.java))
        }

        btnShare.setOnClickListener {
            val shareIntent = Intent(Intent.ACTION_SEND)
            shareIntent.type = "text/plain"
            shareIntent.putExtra(
                Intent.EXTRA_TEXT,
                "Check out my Gold Zakat Calculator app:\n$appUrl"
            )
            startActivity(Intent.createChooser(shareIntent, "Share App"))
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_about -> {
                startActivity(Intent(this, AboutActivity::class.java))
                true
            }

            R.id.menu_share -> {
                val shareIntent = Intent(Intent.ACTION_SEND)
                shareIntent.type = "text/plain"
                shareIntent.putExtra(
                    Intent.EXTRA_TEXT,
                    "Check out my Gold Zakat Calculator app:\n$appUrl"
                )
                startActivity(Intent.createChooser(shareIntent, "Share App"))
                true
            }

            else -> super.onOptionsItemSelected(item)
        }
    }
}
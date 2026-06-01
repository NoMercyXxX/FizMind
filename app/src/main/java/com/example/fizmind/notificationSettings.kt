package com.example.fizmind

import android.app.TimePickerDialog
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.cardview.widget.CardView
import java.util.Calendar

class NotificationSettingsActivity : AppCompatActivity() {

    private lateinit var tvSelectedTime: TextView
    private lateinit var cvTimePicker: CardView
    private lateinit var btnThisTime: Button
    private lateinit var btnNoThanks: CardView
    private var selectedHour = 9
    private var selectedMinute = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_notification_settings)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Эллементы интерфейса
        tvSelectedTime = findViewById(R.id.tvSelectedTime)
        cvTimePicker = findViewById(R.id.cvTimePicker)
        btnThisTime = findViewById(R.id.btnThisTime)
        btnNoThanks = findViewById(R.id.btnNoThanks)

        // Обработчик нажатия на выбор времени
        cvTimePicker.setOnClickListener {
            showTimePickerDialog()
        }

        // Обработчик кнопки "В это время"
        btnThisTime.setOnClickListener {
            val formattedTime = String.format("%02d:%02d", selectedHour, selectedMinute)
            Toast.makeText(this, "Уведомления настроены на $formattedTime", Toast.LENGTH_LONG).show()
        }

        // Обработчик кнопки "Не надо"
        btnNoThanks.setOnClickListener {
            Toast.makeText(this, "Уведомления отключены. Вы сможете включить их в настройках.", Toast.LENGTH_LONG).show()
        }
    }

    private fun showTimePickerDialog() {
        val calendar = Calendar.getInstance()
        val currentHour = calendar.get(Calendar.HOUR_OF_DAY)
        val currentMinute = calendar.get(Calendar.MINUTE)

        val timePickerDialog = TimePickerDialog(
            this,
            { _, hourOfDay, minute ->
                selectedHour = hourOfDay
                selectedMinute = minute
                val formattedTime = String.format("%02d:%02d", hourOfDay, minute)
                tvSelectedTime.text = formattedTime
            },
            currentHour,
            currentMinute,
            true // 24-часовой формат
        )

        timePickerDialog.show()
    }
}
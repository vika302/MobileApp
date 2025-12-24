package com.example.nutritionap

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var totalProgress = 0.0
    private var tasksCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etTaskName = findViewById<EditText>(R.id.etTaskName)
        val btnAdd = findViewById<Button>(R.id.btnAddToList)
        val container = findViewById<LinearLayout>(R.id.tasksContainer)
        val progressBar = findViewById<ProgressBar>(R.id.progressBar)
        val tvPercent = findViewById<TextView>(R.id.tvPercent)

        btnAdd.setOnClickListener {
            val name = etTaskName.text.toString()
            if (name.isNotEmpty()) {
                addTaskCard(name, container, progressBar, tvPercent)
                etTaskName.text.clear()
            }
        }
    }

    private fun addTaskCard(name: String, container: LinearLayout, pb: ProgressBar, tv: TextView) {
        tasksCount++

        // Создаем визуальный блок для задачи
        val taskView = LinearLayout(this)
        taskView.orientation = LinearLayout.HORIZONTAL
        taskView.setPadding(0, 10, 0, 10)

        val taskText = TextView(this)
        taskText.text = "• $name"
        taskText.layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
        taskText.textSize = 16f

        // Кнопка "50%"
        val btnHalf = Button(this, null, android.R.attr.buttonStyleSmall)
        btnHalf.text = "½"

        // Кнопка "ОК"
        val btnDone = Button(this, null, android.R.attr.buttonStyleSmall)
        btnDone.text = "✔️"

        btnHalf.setOnClickListener {
            updateProgress(0.5, pb, tv)
            btnHalf.isEnabled = false
            taskText.append(" (в процессе)")
        }

        btnDone.setOnClickListener {
            // Если была нажата половинка, добавляем только оставшиеся 0.5
            val bonus = if (btnHalf.isEnabled) 1.0 else 0.5
            updateProgress(bonus, pb, tv)

            btnHalf.visibility = View.GONE
            btnDone.visibility = View.GONE
            taskText.paintFlags = taskText.paintFlags or android.graphics.Paint.STRIKE_THRU_TEXT_FLAG
        }

        taskView.addView(taskText)
        taskView.addView(btnHalf)
        taskView.addView(btnDone)
        container.addView(taskView)
    }

    private fun updateProgress(amount: Double, pb: ProgressBar, tv: TextView) {
        totalProgress += amount
        // Допустим, 10 полных задач = 100%
        val percent = (totalProgress / 10 * 100).toInt()
        pb.progress = if (percent <= 100) percent else 100
        tv.text = "${pb.progress}%"
    }
}

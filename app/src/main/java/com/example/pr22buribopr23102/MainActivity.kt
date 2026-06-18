package com.example.pr22buribopr23102

import android.os.Bundle
import android.widget.GridView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var grid: GridView
    private lateinit var adapter: GridAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)   // ваш layout с GridView

        grid = findViewById(R.id.field)
        grid.numColumns = 6
        grid.isEnabled = true

        adapter = GridAdapter(this, 6, 6)
        grid.adapter = adapter

        // Обработка нажатий на ячейки
        grid.setOnItemClickListener { _, _, position, _ ->
            adapter.checkOpenCells()
            adapter.openCell(position)

            if (adapter.checkGameOver()) {
                Toast.makeText(
                    applicationContext,
                    "Игра закончена",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}
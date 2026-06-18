package com.example.pr22buribopr23102

import android.content.Context
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import java.util.*

class GridAdapter(
    private val context: Context,
    private val cols: Int,
    private val rows: Int
) : BaseAdapter() {

    // Состояния ячейки
    enum class Status {
        CELL_OPEN, CELL_CLOSE, CELL_DELETE
    }

    private val arrPict = ArrayList<String>()          // названия картинок (перемешанные)
    private val arrStatus = ArrayList<Status>()        // состояния ячеек
    private var pictureCollection = "img"           // префикс набора картинок
    private val resources = context.resources          // доступ к ресурсам

    init {
        makePictArray()
        closeAllCells()
    }

    // Заполнение массива картинок (каждая по 2 раза) и перемешивание
    private fun makePictArray() {
        arrPict.clear()
        val totalPairs = (cols * rows) / 2
        for (i in 0 until totalPairs) {
            val name = pictureCollection + i.toString()
            arrPict.add(name)
            arrPict.add(name)
        }
        Collections.shuffle(arrPict)
    }

    // Закрыть все ячейки
    private fun closeAllCells() {
        arrStatus.clear()
        repeat(cols * rows) {
            arrStatus.add(Status.CELL_CLOSE)
        }
    }

    // Проверка открытых пар – если две открыты, сравниваем
    fun checkOpenCells() {
        val first = arrStatus.indexOf(Status.CELL_OPEN)
        val second = arrStatus.lastIndexOf(Status.CELL_OPEN)
        if (first == second) return   // меньше двух открытых

        if (arrPict[first] == arrPict[second]) {
            arrStatus[first] = Status.CELL_DELETE
            arrStatus[second] = Status.CELL_DELETE
        } else {
            arrStatus[first] = Status.CELL_CLOSE
            arrStatus[second] = Status.CELL_CLOSE
        }
    }

    // Открыть ячейку по позиции (если не удалена)
    fun openCell(position: Int) {
        if (arrStatus[position] != Status.CELL_DELETE) {
            arrStatus[position] = Status.CELL_OPEN
        }
        notifyDataSetChanged()
    }

    // Проверка окончания игры (нет закрытых ячеек)
    fun checkGameOver(): Boolean {
        return arrStatus.indexOf(Status.CELL_CLOSE) < 0
    }

    override fun getCount(): Int = cols * rows

    override fun getItem(position: Int): Any? = null

    override fun getItemId(position: Int): Long = 0L

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view: ImageView = if (convertView == null) {
            ImageView(context)
        } else {
            convertView as ImageView
        }

        when (arrStatus[position]) {
            Status.CELL_OPEN -> {
                val drawableId = resources.getIdentifier(
                    arrPict[position],
                    "drawable",
                    context.packageName
                )
                view.setImageResource(drawableId)
            }
            Status.CELL_CLOSE -> {
                view.setImageResource(R.drawable.close)
            }
            Status.CELL_DELETE -> {
                view.setImageResource(R.drawable.none)
            }
        }
        return view
    }
}
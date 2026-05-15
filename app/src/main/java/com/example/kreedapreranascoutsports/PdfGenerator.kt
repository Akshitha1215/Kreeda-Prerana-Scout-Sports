package com.example.kreedapreranascoutsports

import android.content.Context
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import android.os.Environment
import java.io.File
import java.io.FileOutputStream

object PdfGenerator {

    fun createStudentReport(context: Context, students: List<Student>) {

        val pdfDocument = PdfDocument()
        val paint = Paint()

        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()
        val page = pdfDocument.startPage(pageInfo)

        val canvas = page.canvas

        paint.textSize = 20f
        canvas.drawText("Student Performance Report", 180f, 50f, paint)

        paint.textSize = 14f

        var y = 100f

        students.forEachIndexed { index, student ->

            val text = "${index + 1}. ${student.name} - ${student.score}"
            canvas.drawText(text, 50f, y, paint)
            y += 30f
        }

        pdfDocument.finishPage(page)

        val file = File(
            context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS),
            "Student_Report.pdf"
        )

        pdfDocument.writeTo(FileOutputStream(file))
        pdfDocument.close()
    }
}
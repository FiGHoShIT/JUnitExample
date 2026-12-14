package id.ac.polbeng.depandienda.junitexample

import android.annotation.SuppressLint
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object Utils {
    @SuppressLint("SimpleDateFormat")
    fun toSimpleString(date: Date?): String {
        return SimpleDateFormat("EEE, dd MMM yyyy", Locale.ENGLISH).format(date ?: Date())
    }
}

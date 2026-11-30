package com.sevgi.rutin

import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import androidx.work.Worker
import androidx.work.WorkerParameters
import kotlin.random.Random

class LoveWorker(context: Context, params: WorkerParameters) : Worker(context, params) {

    private val messages = listOf(
        "Seni çok seviyorum ❤️",
        "Seni özledim...",
        "İyi ki varsın Sevgi",
        "Aklımdan çıkmıyorsun",
        "Bugün de seni düşünüyorum",
        "Sana sarılmak istiyorum",
        "Sen benim en güzel şeyimsin",
        "100 adım at, ben de seninle yürüyorum gibi hissedeyim",
        "Biraz su iç, kendini iyi hisset",
        "Ders çalışırken ben de yanındayım",
        "Sen yorulsan bile ben seni seviyor olacağım",
        "Gülüşün aklıma geldi",
        "Seni düşününce içim ısınıyor",
        "Bugün kendine iyi bak",
        "Benim için değerlisin",
        "Seni çok özledim gerçekten",
        "Bir ara mola ver, esne biraz",
        "Seninle olmak çok güzel",
        "Aklımda hep sen varsın",
        "Seni seviyorum, unutma",
        "Küçük bir yürüyüş yap, iyi gelecek",
        "Yine seni düşündüm",
        "İyi ki hayatımdasın",
        "Senin için buradayım",
        "Kalbim sende"
    )

    override fun doWork(): Result {
        val msg = messages.random()
        showNotification(msg)
        return Result.success()
    }

    private fun showNotification(text: String) {
        val intent = Intent(applicationContext, MainActivity::class.java)
        val pending = PendingIntent.getActivity(
            applicationContext, 0, intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(applicationContext, "sevgi_channel")
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("Sevgi")
            .setContentText(text)
            .setStyle(NotificationCompat.BigTextStyle().bigText(text))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setContentIntent(pending)
            .setAutoCancel(true)
            .build()

        val manager = applicationContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.notify(Random.nextInt(10000), notification)
    }
}

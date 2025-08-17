package com.example.d308vacation.UI;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

import androidx.core.app.NotificationCompat;

import com.example.d308vacation.R;

public class MyReceiver extends BroadcastReceiver {

    private static final String CHANNEL_ID = "vacation_alerts_channel";

    @Override
    public void onReceive(Context context, Intent intent) {
        String title = intent.getStringExtra("title");
        String type = intent.getStringExtra("type");


        NotificationChannel channel = new NotificationChannel(
                CHANNEL_ID,
                "Vacation Notifications",
                NotificationManager.IMPORTANCE_HIGH
        );
        channel.setDescription("Notifications for vacation start and end dates");

        NotificationManager notificationManager =
                context.getSystemService(NotificationManager.class);
        notificationManager.createNotificationChannel(channel);

        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_launcher_foreground)
                .setContentTitle("Vacation " + type)
                .setContentText(title)
                .setAutoCancel(true);

        notificationManager.notify((title + type).hashCode(), builder.build());
    }
}
package com.demo.eidinfo;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.media.AudioAttributes;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;

import org.json.JSONException;
import org.json.JSONObject;

public class MyFirebaseMessagingService extends FirebaseMessagingService {
    private static final String TAG = "FCM Service";

    static String token;

    @Override
    public void onNewToken(@NonNull String token) {
        super.onNewToken(token);
        this.token = token;
        Log.d(TAG, "Refreshed token: " + token);
        getSharedPreferences("_", MODE_PRIVATE).edit().putString("fcm_token", token).apply();
    }
    public static String getToken(Context context) {
        return context.getSharedPreferences("_", MODE_PRIVATE).getString("fcm_token", "empty");
    }

    @Override
    public void onMessageReceived(RemoteMessage remoteMessage) {
        // TODO: Handle FCM messages here.
        Log.v(TAG, "data title : " + remoteMessage.getData());
        Log.v(TAG, "data title : " + remoteMessage.getData().get("title"));
        Log.v(TAG, "Notification title : " + remoteMessage.getNotification().getTitle());
        Log.v(TAG, "Notification body : " + remoteMessage.getNotification().getBody());

        System.out.println("data title : " +remoteMessage.getData());

        System.out.println("data title1 : " +remoteMessage.getNotification().getBody());

////        Log.d(TAG, "Notification Data3 : " + remoteMessage.getData().get("title"));
////        Log.d(TAG, "Notification Message Body: " + remoteMessage.getData().get("b"));

        /*Intent resultIntent = new Intent(this, AnnouncementDetailActivity.class);
        resultIntent.setAction(Intent.ACTION_MAIN);
        resultIntent.addCategory(Intent.CATEGORY_LAUNCHER);
        resultIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        resultIntent.putExtra("message", remoteMessage.getNotification().getBody());
        resultIntent.putExtra("title", remoteMessage.getNotification().getTitle());

        PendingIntent pendingIntent = PendingIntent.getActivity(this, 0,
                resultIntent, PendingIntent.FLAG_UPDATE_CURRENT);

        Notification.Builder mBuilder =
                new Notification.Builder(this)
                        .setSmallIcon(R.drawable.ic_account_circle_black_24dp)
                        .setContentTitle(remoteMessage.getNotification().getTitle())
                        .setAutoCancel(true);
        mBuilder.setContentIntent(pendingIntent);

        NotificationManager mNotificationManager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        mNotificationManager.notify(1, mBuilder.build());*/

        try {
            JSONObject jsonObject = new JSONObject(remoteMessage.getData());
            sendNotification(jsonObject.get("title").toString(), jsonObject.get("body").toString());
//            sendNotification( remoteMessage.getNotification().getTitle(),  remoteMessage.getNotification().getBody());
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void sendNotification(String title, String messageBody) {
        System.out.println("HERE");
        Intent intent = new Intent(this, MainViewPagerActivity.class);
        intent.setAction(Intent.ACTION_MAIN);
        intent.addCategory(Intent.CATEGORY_LAUNCHER);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);

        intent.putExtra("notificationBodyString", messageBody);
        PendingIntent pendingIntent = PendingIntent.getActivity(this, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT);
        // Uri defaultSoundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM);
        NotificationManager mNotifyManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
        //For Android Version Orio and greater than orio.
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {

            AudioAttributes att = new AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_NOTIFICATION)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                    .build();

            int importance = NotificationManager.IMPORTANCE_HIGH;
            NotificationChannel mChannel = new NotificationChannel("Ziman", "Ziman", importance);
            mChannel.setDescription(messageBody);
            mChannel.enableLights(true);
            mChannel.setLockscreenVisibility(NotificationCompat.VISIBILITY_PRIVATE);
//            mChannel.setSound(defaultSoundUri,att);
            mChannel.setLightColor(Color.RED);
            mChannel.enableVibration(true);
            mChannel.setImportance(NotificationManager.IMPORTANCE_DEFAULT);
            mChannel.setVibrationPattern(new long[]{100, 200, 300, 400});

            mNotifyManager.createNotificationChannel(mChannel);
        }
//For Android Version lower than oreo.
        NotificationCompat.Builder mBuilder = new NotificationCompat.Builder(this, "Ziman");
        mBuilder.setContentTitle(title)
                .setContentText(messageBody)
                .setSmallIcon(R.mipmap.ic_launcher)
                .setLargeIcon(BitmapFactory.decodeResource(getResources(), R.mipmap.ic_launcher))
                .setAutoCancel(true)
//                .setDefaults(NotificationCompat.DEFAULT_ALL)
//                .setOngoing(true)
//                .setSound(defaultSoundUri)
                .setVisibility(NotificationCompat.VISIBILITY_PRIVATE)
                .setColor(Color.parseColor("#FFD600"))
                .setContentIntent(pendingIntent)
                .setChannelId("Ziman")
                .setLights(Color.BLUE, 500, 500)
                .setVibrate(new long[]{100, 200, 300, 400})
                .setPriority(NotificationCompat.PRIORITY_DEFAULT);

        mNotifyManager.notify(1111, mBuilder.build());
//        count++;
    }
}
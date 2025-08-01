/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Notification
 *  android.app.NotificationChannel
 *  android.app.NotificationManager
 *  android.content.Context
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.annotation.Annotation
 */
package com.mbridge.msdk.playercommon.exoplayer2.util;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.lang.annotation.Annotation;

public final class NotificationUtil {
    public static final int IMPORTANCE_DEFAULT = 3;
    public static final int IMPORTANCE_HIGH = 4;
    public static final int IMPORTANCE_LOW = 2;
    public static final int IMPORTANCE_MIN = 1;
    public static final int IMPORTANCE_NONE = 0;
    public static final int IMPORTANCE_UNSPECIFIED = -1000;

    private NotificationUtil() {
    }

    public static void createNotificationChannel(Context context, String string2, int n, int n2) {
        if (Util.SDK_INT >= 26) {
            ((NotificationManager)context.getSystemService("notification")).createNotificationChannel(new NotificationChannel(string2, (CharSequence)context.getString(n), n2));
        }
    }

    public static void setNotification(Context context, int n, Notification notification) {
        NotificationManager notificationManager = (NotificationManager)context.getSystemService("notification");
        if (notification != null) {
            notificationManager.notify(n, notification);
            return;
        }
        notificationManager.cancel(n);
    }

    public static @interface Importance {
    }

}


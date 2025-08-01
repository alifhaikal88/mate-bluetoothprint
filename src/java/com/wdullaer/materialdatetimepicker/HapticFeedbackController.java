/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentResolver
 *  android.content.Context
 *  android.content.pm.PackageManager
 *  android.database.ContentObserver
 *  android.net.Uri
 *  android.os.Handler
 *  android.os.SystemClock
 *  android.os.Vibrator
 *  android.provider.Settings
 *  android.provider.Settings$System
 *  java.lang.Object
 *  java.lang.String
 */
package com.wdullaer.materialdatetimepicker;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Vibrator;
import android.provider.Settings;

public class HapticFeedbackController {
    private static final int VIBRATE_DELAY_MS = 125;
    private static final int VIBRATE_LENGTH_MS = 50;
    private final ContentObserver mContentObserver;
    private final Context mContext;
    private boolean mIsGloballyEnabled;
    private long mLastVibrate;
    private Vibrator mVibrator;

    public HapticFeedbackController(Context context) {
        this.mContext = context;
        this.mContentObserver = new ContentObserver(null){

            public void onChange(boolean bl) {
                HapticFeedbackController hapticFeedbackController = HapticFeedbackController.this;
                hapticFeedbackController.mIsGloballyEnabled = HapticFeedbackController.checkGlobalSetting(hapticFeedbackController.mContext);
            }
        };
    }

    private static boolean checkGlobalSetting(Context context) {
        int n = Settings.System.getInt((ContentResolver)context.getContentResolver(), (String)"haptic_feedback_enabled", (int)0);
        boolean bl = false;
        if (n == 1) {
            bl = true;
        }
        return bl;
    }

    private boolean hasVibratePermission(Context context) {
        return context.getPackageManager().checkPermission("android.permission.VIBRATE", context.getPackageName()) == 0;
    }

    public void start() {
        if (this.hasVibratePermission(this.mContext)) {
            this.mVibrator = (Vibrator)this.mContext.getSystemService("vibrator");
        }
        this.mIsGloballyEnabled = HapticFeedbackController.checkGlobalSetting(this.mContext);
        Uri uri = Settings.System.getUriFor((String)"haptic_feedback_enabled");
        this.mContext.getContentResolver().registerContentObserver(uri, false, this.mContentObserver);
    }

    public void stop() {
        this.mVibrator = null;
        this.mContext.getContentResolver().unregisterContentObserver(this.mContentObserver);
    }

    public void tryVibrate() {
        long l;
        if (this.mVibrator != null && this.mIsGloballyEnabled && (l = SystemClock.uptimeMillis()) - this.mLastVibrate >= 125L) {
            this.mVibrator.vibrate(50L);
            this.mLastVibrate = l;
        }
    }

}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Application
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  android.preference.PreferenceManager
 *  android.text.TextUtils
 *  com.splunk.mint.ActionEvent
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.Calendar
 *  java.util.TimeZone
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Future
 */
package com.splunk.mint;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.splunk.mint.ActionEvent;
import com.splunk.mint.BaseDTO;
import com.splunk.mint.LastPing;
import com.splunk.mint.Mint;
import com.splunk.mint.Properties;
import com.splunk.mint.SequentialExecutor;
import com.splunk.mint.Utils;
import java.util.Calendar;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

class ForegroundHandler {
    private static final String LASTMINTTIMESESSIONID = "LASTMINTTIMESESSIONID";
    private static final String LASTMINTTIMESTAMP = "LASTMINTTIMESTAMP";
    private static Application application;
    private static SharedPreferences.Editor editor;
    private static final SequentialExecutor executor;
    private static SharedPreferences preferences;

    static {
        executor = new SequentialExecutor();
    }

    ForegroundHandler() {
    }

    static void activityResumed(final Activity activity) {
        if (activity == null) {
            return;
        }
        executor.getExecutor().submit(new Runnable(){

            public void run() {
                Properties.BATTERY_LEVEL = Utils.getBatteryLevel((Context)activity);
                Mint.logView(activity.getClass().getName(), null);
                ForegroundHandler.finalizeAndStartNewSession();
            }
        });
    }

    static void applicationMovedToBackground() {
        executor.getExecutor().submit(new Runnable(){

            public void run() {
                ForegroundHandler.setDataSwitchedToBackground();
            }
        });
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void finalizeAndStartNewSession() {
        Class<ForegroundHandler> class_ = ForegroundHandler.class;
        synchronized (ForegroundHandler.class) {
            DataSwitchedToBackground dataSwitchedToBackground = ForegroundHandler.getAndClearDataSwitchedToBackground();
            long l = dataSwitchedToBackground.timeSwitchedToBackground;
            String string2 = dataSwitchedToBackground.sessionIdSwitchedToBackground;
            if (l != 0L && !TextUtils.isEmpty((CharSequence)string2)) {
                long l2 = Calendar.getInstance((TimeZone)TimeZone.getTimeZone((String)"UTC")).getTimeInMillis() / 1000L;
                if (LastPing.getLastPingSentTime(application.getApplicationContext()) / 1000L > l) {
                    ActionEvent.createGnip((Context)application.getApplicationContext(), (Long)l, (String)string2).save();
                } else if (l2 - l > 300L) {
                    ActionEvent.createGnip((Context)application.getApplicationContext(), (Long)l, (String)string2).save();
                    LastPing.setLastPingSentTime(application.getApplicationContext());
                    ActionEvent.createPing().send(true);
                }
                // ** MonitorExit[var7] (shouldn't be in output)
                return;
            }
            // ** MonitorExit[var7] (shouldn't be in output)
            return;
        }
    }

    private static DataSwitchedToBackground getAndClearDataSwitchedToBackground() {
        Class<ForegroundHandler> class_ = ForegroundHandler.class;
        synchronized (ForegroundHandler.class) {
            ForegroundHandler.initPreferences(application.getApplicationContext());
            Long l = preferences.getLong(LASTMINTTIMESTAMP, 0L);
            String string2 = preferences.getString(LASTMINTTIMESESSIONID, "");
            editor.putLong(LASTMINTTIMESTAMP, 0L).putString(LASTMINTTIMESESSIONID, "").apply();
            DataSwitchedToBackground dataSwitchedToBackground = new DataSwitchedToBackground(l, string2);
            // ** MonitorExit[var4] (shouldn't be in output)
            return dataSwitchedToBackground;
        }
    }

    private static void initPreferences(Context context) {
        Class<ForegroundHandler> class_ = ForegroundHandler.class;
        synchronized (ForegroundHandler.class) {
            if (preferences == null) {
                preferences = PreferenceManager.getDefaultSharedPreferences((Context)context);
            }
            if (editor == null) {
                editor = preferences.edit();
            }
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return;
        }
    }

    static void initialize(Application application) {
        if (ForegroundHandler.application == null) {
            ForegroundHandler.application = application;
        }
    }

    private static void setDataSwitchedToBackground() {
        Class<ForegroundHandler> class_ = ForegroundHandler.class;
        synchronized (ForegroundHandler.class) {
            ForegroundHandler.initPreferences(application.getApplicationContext());
            long l = Calendar.getInstance((TimeZone)TimeZone.getTimeZone((String)"UTC")).getTimeInMillis() / 1000L;
            editor.putLong(LASTMINTTIMESTAMP, l).putString(LASTMINTTIMESESSIONID, BaseDTO.getGlobalSessionID()).apply();
            // ** MonitorExit[var3] (shouldn't be in output)
            return;
        }
    }

    private static class DataSwitchedToBackground {
        String sessionIdSwitchedToBackground = "";
        long timeSwitchedToBackground = 0L;

        public DataSwitchedToBackground(long l, String string2) {
            this.timeSwitchedToBackground = l;
            this.sessionIdSwitchedToBackground = string2;
        }
    }

}


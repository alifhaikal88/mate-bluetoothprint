/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.BroadcastReceiver
 *  android.content.Context
 *  android.content.Intent
 *  android.content.IntentFilter
 *  com.iab.omid.library.ironsrc.adsession.DeviceCategory
 *  com.iab.omid.library.ironsrc.adsession.OutputDeviceStatus
 *  com.safedk.android.utils.Logger
 *  java.lang.Object
 *  java.lang.String
 */
package com.iab.omid.library.ironsrc.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.iab.omid.library.ironsrc.adsession.DeviceCategory;
import com.iab.omid.library.ironsrc.adsession.OutputDeviceStatus;
import com.safedk.android.utils.Logger;

public class e {
    private static OutputDeviceStatus a = OutputDeviceStatus.UNKNOWN;

    public static OutputDeviceStatus a() {
        if (com.iab.omid.library.ironsrc.utils.a.a() != DeviceCategory.CTV) {
            return OutputDeviceStatus.UNKNOWN;
        }
        return a;
    }

    public static void a(Context context) {
        IntentFilter intentFilter = new IntentFilter("android.media.action.HDMI_AUDIO_PLUG");
        context.registerReceiver(new BroadcastReceiver(){

            public void onReceive(Context context, Intent intent) {
                Logger.d((String)"OpenMeasurement|SafeDK: Execution> Lcom/iab/omid/library/ironsrc/utils/e$a;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                this.safedk_e$a_onReceive_79e1e6f283038f5f6f2369fce5f8b1cc(context, intent);
            }

            public void safedk_e$a_onReceive_79e1e6f283038f5f6f2369fce5f8b1cc(Context context, Intent intent) {
                if (intent.getAction() == "android.media.action.HDMI_AUDIO_PLUG") {
                    int n2 = intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", -1);
                    if (n2 == 0) {
                        a = OutputDeviceStatus.NOT_DETECTED;
                        return;
                    }
                    if (n2 == 1) {
                        a = OutputDeviceStatus.UNKNOWN;
                    }
                }
            }
        }, intentFilter);
    }

}


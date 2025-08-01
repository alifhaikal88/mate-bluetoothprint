/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.BroadcastReceiver
 *  android.content.Context
 *  android.content.Intent
 *  android.content.IntentFilter
 *  com.iab.omid.library.vungle.adsession.DeviceCategory
 *  com.iab.omid.library.vungle.adsession.OutputDeviceStatus
 *  com.iab.omid.library.vungle.utils.a
 *  com.safedk.android.utils.Logger
 *  java.lang.Object
 *  java.lang.String
 */
package com.iab.omid.library.vungle.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.iab.omid.library.vungle.adsession.DeviceCategory;
import com.iab.omid.library.vungle.adsession.OutputDeviceStatus;
import com.safedk.android.utils.Logger;

public class e {
    private static OutputDeviceStatus a = OutputDeviceStatus.UNKNOWN;

    public static OutputDeviceStatus a() {
        if (com.iab.omid.library.vungle.utils.a.a() != DeviceCategory.CTV) {
            return OutputDeviceStatus.UNKNOWN;
        }
        return a;
    }

    public static void a(Context context) {
        IntentFilter intentFilter = new IntentFilter("android.media.action.HDMI_AUDIO_PLUG");
        context.registerReceiver(new BroadcastReceiver(){

            public void onReceive(Context context, Intent intent) {
                Logger.d((String)"OpenMeasurement|SafeDK: Execution> Lcom/iab/omid/library/vungle/utils/e$a;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                this.safedk_e$a_onReceive_8037a2e02f1e6ac511aad4882e25e8bb(context, intent);
            }

            /*
             * Enabled aggressive block sorting
             */
            public void safedk_e$a_onReceive_8037a2e02f1e6ac511aad4882e25e8bb(Context context, Intent intent) {
                block2 : {
                    OutputDeviceStatus outputDeviceStatus;
                    block4 : {
                        int n2;
                        block3 : {
                            if (intent.getAction() != "android.media.action.HDMI_AUDIO_PLUG") break block2;
                            n2 = intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", -1);
                            if (n2 != 0) break block3;
                            outputDeviceStatus = OutputDeviceStatus.NOT_DETECTED;
                            break block4;
                        }
                        if (n2 != 1) break block2;
                        outputDeviceStatus = OutputDeviceStatus.UNKNOWN;
                    }
                    a = outputDeviceStatus;
                    return;
                }
            }
        }, intentFilter);
    }

}


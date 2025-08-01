/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentResolver
 *  android.content.Context
 *  android.database.ContentObserver
 *  android.media.AudioManager
 *  android.net.Uri
 *  android.os.Handler
 *  android.provider.Settings
 *  android.provider.Settings$System
 *  com.adcolony.sdk.AdColonyInterstitial
 *  com.adcolony.sdk.c0
 *  com.adcolony.sdk.f1
 *  com.adcolony.sdk.h0
 *  java.lang.Object
 *  java.lang.String
 */
package com.adcolony.sdk;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import com.adcolony.sdk.AdColonyInterstitial;
import com.adcolony.sdk.a;
import com.adcolony.sdk.c;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.h0;

class i
extends ContentObserver {
    private AudioManager a;
    private AdColonyInterstitial b;

    i(Handler handler, AdColonyInterstitial adColonyInterstitial) {
        super(handler);
        Context context = a.a();
        if (context != null) {
            this.a = (AudioManager)context.getSystemService("audio");
            this.b = adColonyInterstitial;
            context.getApplicationContext().getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, (ContentObserver)this);
        }
    }

    void a() {
        Context context = a.a();
        if (context != null) {
            context.getApplicationContext().getContentResolver().unregisterContentObserver((ContentObserver)this);
        }
        this.b = null;
        this.a = null;
    }

    public boolean deliverSelfNotifications() {
        return false;
    }

    public void onChange(boolean bl) {
        AdColonyInterstitial adColonyInterstitial;
        if (this.a != null && (adColonyInterstitial = this.b) != null) {
            if (adColonyInterstitial.d() == null) {
                return;
            }
            double d2 = 100.0f * ((float)this.a.getStreamVolume(3) / 15.0f);
            f1 f12 = c0.b();
            c0.a((f1)f12, (String)"audio_percentage", (double)d2);
            c0.a((f1)f12, (String)"ad_session_id", (String)this.b.d().a());
            c0.b((f1)f12, (String)"id", (int)this.b.d().c());
            new h0("AdContainer.on_audio_change", this.b.d().k(), f12).c();
        }
    }
}


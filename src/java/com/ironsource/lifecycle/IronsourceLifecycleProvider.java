/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Application
 *  android.app.Application$ActivityLifecycleCallbacks
 *  android.content.ContentProvider
 *  android.content.ContentValues
 *  android.content.Context
 *  android.database.Cursor
 *  android.net.Uri
 *  com.ironsource.lifecycle.d
 *  com.safedk.android.internal.DexBridge
 *  com.safedk.android.utils.Logger
 *  java.lang.String
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.ironsource.lifecycle;

import android.app.Application;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.ironsource.lifecycle.d;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.concurrent.atomic.AtomicBoolean;

public class IronsourceLifecycleProvider
extends ContentProvider {
    private static boolean a;

    static boolean a() {
        return a;
    }

    public int delete(Uri uri, String string, String[] arrstring) {
        return 0;
    }

    public String getType(Uri uri) {
        return null;
    }

    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    public boolean onCreate() {
        Logger.d((String)"IronSource|SafeDK: Execution> Lcom/ironsource/lifecycle/IronsourceLifecycleProvider;->onCreate()Z");
        DexBridge.providerOnCreateBefore((ContentProvider)this);
        return this.safedk_IronsourceLifecycleProvider_onCreate_4ab46c2c850bad65ce444e05ad4d946a();
    }

    public Cursor query(Uri uri, String[] arrstring, String string, String[] arrstring2, String string2) {
        return null;
    }

    public boolean safedk_IronsourceLifecycleProvider_onCreate_4ab46c2c850bad65ce444e05ad4d946a() {
        Application application;
        a = true;
        d d2 = d.a();
        Context context = this.getContext();
        if (d.a.compareAndSet(false, true) && (application = (Application)context.getApplicationContext()) != null) {
            application.registerActivityLifecycleCallbacks((Application.ActivityLifecycleCallbacks)d2);
        }
        return true;
    }

    public int update(Uri uri, ContentValues contentValues, String string, String[] arrstring) {
        return 0;
    }
}


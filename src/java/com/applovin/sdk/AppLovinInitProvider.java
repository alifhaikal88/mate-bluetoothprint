/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentProvider
 *  android.content.ContentValues
 *  android.content.Context
 *  android.database.Cursor
 *  android.net.Uri
 *  com.applovin.impl.sdk.o
 *  com.safedk.android.internal.DexBridge
 *  com.safedk.android.utils.Logger
 *  java.lang.String
 */
package com.applovin.sdk;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.j;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

public class AppLovinInitProvider
extends ContentProvider {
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
        Logger.d((String)"AppLovin|SafeDK: Execution> Lcom/applovin/sdk/AppLovinInitProvider;->onCreate()Z");
        DexBridge.providerOnCreateBefore((ContentProvider)this);
        return this.safedk_AppLovinInitProvider_onCreate_2d489e5f0a53f332476aae8409a0dc6c();
    }

    public Cursor query(Uri uri, String[] arrstring, String string, String[] arrstring2, String string2) {
        return null;
    }

    public boolean safedk_AppLovinInitProvider_onCreate_2d489e5f0a53f332476aae8409a0dc6c() {
        j.a(this.getContext());
        o.a((Context)this.getContext());
        return true;
    }

    public int update(Uri uri, ContentValues contentValues, String string, String[] arrstring) {
        return 0;
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentProvider
 *  android.content.ContentValues
 *  android.content.Context
 *  android.content.pm.ProviderInfo
 *  android.database.Cursor
 *  android.net.Uri
 *  android.util.Log
 *  com.google.android.gms.common.internal.Preconditions
 *  com.google.mlkit.common.sdkinternal.MlKitContext
 *  java.lang.Object
 *  java.lang.String
 */
package com.google.mlkit.common.internal;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.mlkit.common.sdkinternal.MlKitContext;

public class MlKitInitProvider
extends ContentProvider {
    public final void attachInfo(Context context, ProviderInfo providerInfo) {
        Preconditions.checkState((boolean)(true ^ providerInfo.authority.equals((Object)"com.google.mlkit.common.mlkitinitprovider")), (Object)"Incorrect provider authority in manifest. Most likely due to a missing applicationId variable in application's build.gradle.");
        super.attachInfo(context, providerInfo);
    }

    public final int delete(Uri uri, String string, String[] arrstring) {
        return 0;
    }

    public final String getType(Uri uri) {
        return null;
    }

    public final Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    public final boolean onCreate() {
        Context context = this.getContext();
        if (context == null) {
            Log.i((String)"MlKitInitProvider", (String)"No context available. Manually call MlKit.initialize(), otherwise ML Kit will not be functional.");
            return false;
        }
        MlKitContext.zza((Context)context);
        return false;
    }

    public final Cursor query(Uri uri, String[] arrstring, String string, String[] arrstring2, String string2) {
        return null;
    }

    public final int update(Uri uri, ContentValues contentValues, String string, String[] arrstring) {
        return 0;
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentValues
 *  android.database.Cursor
 *  android.net.Uri
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.multipro;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;

public interface a {
    public int a(Uri var1, ContentValues var2, String var3, String[] var4);

    public int a(Uri var1, String var2, String[] var3);

    public Cursor a(Uri var1, String[] var2, String var3, String[] var4, String var5);

    public Uri a(Uri var1, ContentValues var2);

    public String a();

    public String a(Uri var1);

    public void b();
}


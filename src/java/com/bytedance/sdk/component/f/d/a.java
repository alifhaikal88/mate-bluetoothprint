/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  com.bytedance.sdk.component.utils.l
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.f.d;

import android.util.Log;
import com.bytedance.sdk.component.f.d.b;
import com.bytedance.sdk.component.utils.l;

public class a
implements b.b {
    @Override
    public void a(String string, String string2) {
        Log.e((String)l.e((String)string), (String)string2);
    }

    @Override
    public void b(String string, String string2) {
        Log.d((String)l.e((String)string), (String)string2);
    }
}


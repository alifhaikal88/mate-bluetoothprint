/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.lang.Object
 *  java.lang.String
 */
package com.com.bytedance.overseas.sdk.a;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.com.bytedance.overseas.sdk.a.a;
import com.com.bytedance.overseas.sdk.a.b;
import com.com.bytedance.overseas.sdk.a.c;

public class d {
    public static c a(Context context, q q2, String string) {
        if (ac.i(context)) {
            return new b(context, q2, string);
        }
        return new a(context, q2, string);
    }
}


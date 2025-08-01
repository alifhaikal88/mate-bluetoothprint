/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  com.ironsource.sdk.f
 *  java.lang.Deprecated
 *  java.lang.Object
 */
package com.ironsource.sdk;

import android.app.Activity;
import android.content.Context;
import com.ironsource.sdk.d.b;
import com.ironsource.sdk.f;

@Deprecated
public class SSAFactory {
    public static f getPublisherInstance(Activity activity) {
        return b.a((Context)activity);
    }

    public static f getPublisherTestInstance(Activity activity, int n2) {
        return b.a((Context)activity, n2);
    }
}


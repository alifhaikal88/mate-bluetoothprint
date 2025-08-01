/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.animation.AccelerateDecelerateInterpolator
 *  android.view.animation.Interpolator
 *  com.bytedance.sdk.component.adexpress.a.a.a
 *  com.bytedance.sdk.component.adexpress.a.a.c
 *  java.io.File
 *  java.lang.Object
 */
package com.bytedance.sdk.component.adexpress.a.b;

import android.content.Context;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import com.bytedance.sdk.component.adexpress.a.a.a;
import com.bytedance.sdk.component.adexpress.a.a.c;
import java.io.File;

public class b {
    public static Interpolator a(float f2, float f3, float f4, float f5) {
        return new AccelerateDecelerateInterpolator();
    }

    public static File a() {
        return a.a().c().b().getCacheDir();
    }
}


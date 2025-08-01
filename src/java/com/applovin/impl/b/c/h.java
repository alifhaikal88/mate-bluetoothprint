/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.net.Uri
 *  android.text.style.URLSpan
 *  android.view.View
 *  com.applovin.impl.sdk.o
 *  java.lang.String
 */
package com.applovin.impl.b.c;

import android.app.Activity;
import android.net.Uri;
import android.text.style.URLSpan;
import android.view.View;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.w;

public class h
extends URLSpan {
    private final Activity a;
    private final o b;

    h(String string2, Activity activity, o o2) {
        super(string2);
        this.a = activity;
        this.b = o2;
    }

    public void onClick(View view) {
        w.a(Uri.parse((String)this.getURL()), this.a, this.b);
    }
}


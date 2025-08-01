/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.MutableContextWrapper
 *  java.lang.Object
 */
package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;

public final class c {
    private MutableContextWrapper a;

    public final Activity a() {
        return (Activity)this.a.getBaseContext();
    }

    public final void a(Activity activity) {
        c c2 = this;
        synchronized (c2) {
            if (this.a == null) {
                this.a = new MutableContextWrapper((Context)activity);
            }
            this.a.setBaseContext((Context)activity);
            return;
        }
    }

    public final void b() {
        c c2 = this;
        synchronized (c2) {
            this.a = null;
            return;
        }
    }
}


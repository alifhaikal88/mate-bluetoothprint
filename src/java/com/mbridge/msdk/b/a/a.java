/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.out.PreloadListener
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.ref.WeakReference
 */
package com.mbridge.msdk.b.a;

import com.mbridge.msdk.out.PreloadListener;
import java.lang.ref.WeakReference;

public final class a
implements PreloadListener {
    WeakReference<PreloadListener> a;
    private boolean b = false;
    private int c = 0;

    public a(PreloadListener preloadListener) {
        if (preloadListener != null) {
            this.a = new WeakReference((Object)preloadListener);
        }
    }

    public final void a(boolean bl) {
        this.b = bl;
    }

    public final boolean a() {
        return this.b;
    }

    public final void onPreloadFaild(String string2) {
        WeakReference<PreloadListener> weakReference = this.a;
        if (weakReference != null && weakReference.get() != null) {
            ((PreloadListener)this.a.get()).onPreloadFaild(string2);
        }
    }

    public final void onPreloadSucceed() {
        WeakReference<PreloadListener> weakReference = this.a;
        if (weakReference != null && weakReference.get() != null) {
            ((PreloadListener)this.a.get()).onPreloadSucceed();
        }
    }
}


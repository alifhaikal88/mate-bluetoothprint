/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.SurfaceHolder
 *  android.view.SurfaceHolder$Callback
 *  java.lang.Object
 *  java.lang.ref.WeakReference
 */
package com.bykv.vk.openvk.component.video.api.renderview;

import android.view.SurfaceHolder;
import java.lang.ref.WeakReference;

public class c
implements SurfaceHolder.Callback {
    private final WeakReference<SurfaceHolder.Callback> a;

    public c(SurfaceHolder.Callback callback) {
        this.a = new WeakReference((Object)callback);
    }

    public SurfaceHolder.Callback a() {
        return (SurfaceHolder.Callback)this.a.get();
    }

    public void surfaceChanged(SurfaceHolder surfaceHolder, int n2, int n3, int n4) {
        SurfaceHolder.Callback callback = (SurfaceHolder.Callback)this.a.get();
        if (callback != null) {
            callback.surfaceChanged(surfaceHolder, n2, n3, n4);
        }
    }

    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        SurfaceHolder.Callback callback = (SurfaceHolder.Callback)this.a.get();
        if (callback != null) {
            callback.surfaceCreated(surfaceHolder);
        }
    }

    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        SurfaceHolder.Callback callback = (SurfaceHolder.Callback)this.a.get();
        if (callback != null) {
            callback.surfaceDestroyed(surfaceHolder);
        }
    }
}


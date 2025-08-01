/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.SurfaceHolder
 *  android.view.SurfaceHolder$Callback
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  com.bykv.vk.openvk.component.video.api.renderview.SSSurfaceView
 *  java.lang.Object
 *  java.lang.ref.WeakReference
 *  java.util.ArrayList
 *  java.util.Iterator
 */
package com.bykv.vk.openvk.component.video.api.renderview;

import android.content.Context;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import com.bykv.vk.openvk.component.video.api.renderview.SSSurfaceView;
import com.bykv.vk.openvk.component.video.api.renderview.a;
import com.bykv.vk.openvk.component.video.api.renderview.b;
import com.bykv.vk.openvk.component.video.api.renderview.c;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

public class SSRenderSurfaceView
extends SSSurfaceView
implements SurfaceHolder.Callback,
b {
    private static final ArrayList<c> c = new ArrayList();
    private WeakReference<a> a;
    private c b;
    private b.a d;

    public SSRenderSurfaceView(Context context) {
        super(context);
        com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_VIDEO_SurfaceView", "SSRenderSurfaceView: ");
        this.a();
    }

    private void a() {
        c c2;
        this.b = c2 = new c(this);
        c.add((Object)c2);
    }

    @Override
    public void a(int n2, int n3) {
        ViewGroup.LayoutParams layoutParams = this.getLayoutParams();
        layoutParams.height = n3;
        layoutParams.width = n2;
        this.setLayoutParams(layoutParams);
    }

    @Override
    public void a(a a2) {
        this.a = new WeakReference((Object)a2);
        SurfaceHolder surfaceHolder = this.getHolder();
        surfaceHolder.setFormat(-3);
        Iterator iterator = c.iterator();
        while (iterator.hasNext()) {
            c c2 = (c)iterator.next();
            if (c2 == null || c2.a() != null) continue;
            surfaceHolder.removeCallback((SurfaceHolder.Callback)c2);
            iterator.remove();
        }
        surfaceHolder.addCallback((SurfaceHolder.Callback)this.b);
    }

    @Override
    public View getView() {
        return this;
    }

    protected void onWindowVisibilityChanged(int n2) {
        super.onWindowVisibilityChanged(n2);
        b.a a2 = this.d;
        if (a2 != null) {
            a2.a(n2);
        }
    }

    public void setWindowVisibilityChangedListener(b.a a2) {
        this.d = a2;
    }

    public void surfaceChanged(SurfaceHolder surfaceHolder, int n2, int n3, int n4) {
        com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_VIDEO_SurfaceView", "surfaceChanged: ");
        WeakReference<a> weakReference = this.a;
        if (weakReference != null && weakReference.get() != null) {
            ((a)this.a.get()).a(surfaceHolder, n2, n3, n4);
        }
    }

    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        WeakReference<a> weakReference = this.a;
        if (weakReference != null && weakReference.get() != null) {
            ((a)this.a.get()).a(surfaceHolder);
        }
        com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_VIDEO_SurfaceView", "surfaceCreated: ");
    }

    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_VIDEO_SurfaceView", "surfaceDestroyed: ");
        WeakReference<a> weakReference = this.a;
        if (weakReference != null && weakReference.get() != null) {
            ((a)this.a.get()).b(surfaceHolder);
        }
    }
}


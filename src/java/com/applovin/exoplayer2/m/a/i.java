/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.SurfaceTexture
 *  android.hardware.Sensor
 *  android.hardware.SensorEventListener
 *  android.hardware.SensorManager
 *  android.opengl.GLSurfaceView
 *  android.os.Handler
 *  android.view.Surface
 *  com.applovin.exoplayer2.m.a.a
 *  com.applovin.exoplayer2.m.a.i$a
 *  com.applovin.exoplayer2.m.l
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.util.Iterator
 *  java.util.concurrent.CopyOnWriteArrayList
 */
package com.applovin.exoplayer2.m.a;

import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.view.Surface;
import com.applovin.exoplayer2.m.a.d;
import com.applovin.exoplayer2.m.a.h;
import com.applovin.exoplayer2.m.a.i;
import com.applovin.exoplayer2.m.a.i$$ExternalSyntheticLambda0;
import com.applovin.exoplayer2.m.l;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public final class i
extends GLSurfaceView {
    private final CopyOnWriteArrayList<a> a;
    private final SensorManager b;
    private final Sensor c;
    private final d d;
    private final Handler e;
    private final h f;
    private SurfaceTexture g;
    private Surface h;
    private boolean i;
    private boolean j;
    private boolean k;

    public static /* synthetic */ void $r8$lambda$kfKP_Ebov40kVd1GgiFaQtayVqQ(i i2) {
        i2.b();
    }

    private void a() {
        boolean bl = this.i && this.j;
        Sensor sensor = this.c;
        if (sensor != null) {
            if (bl == this.k) {
                return;
            }
            if (bl) {
                this.b.registerListener((SensorEventListener)this.d, sensor, 0);
            } else {
                this.b.unregisterListener((SensorEventListener)this.d);
            }
            this.k = bl;
        }
    }

    private static void a(SurfaceTexture surfaceTexture, Surface surface) {
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        if (surface != null) {
            surface.release();
        }
    }

    private /* synthetic */ void b() {
        Surface surface = this.h;
        if (surface != null) {
            Iterator iterator = this.a.iterator();
            while (iterator.hasNext()) {
                (iterator.next()).a(surface);
            }
        }
        i.a(this.g, surface);
        this.g = null;
        this.h = null;
    }

    public void a(a a2) {
        this.a.add((Object)a2);
    }

    public void b(a a2) {
        this.a.remove((Object)a2);
    }

    public com.applovin.exoplayer2.m.a.a getCameraMotionListener() {
        return this.f;
    }

    public l getVideoFrameMetadataListener() {
        return this.f;
    }

    public Surface getVideoSurface() {
        return this.h;
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e.post((Runnable)new i$$ExternalSyntheticLambda0(this));
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void onPause() {
        this.j = false;
        this.a();
        super.onPause();
    }

    public void onResume() {
        super.onResume();
        this.j = true;
        this.a();
    }

    public void setDefaultStereoMode(int n2) {
        this.f.a(n2);
    }

    public void setUseSensorRotation(boolean bl) {
        this.i = bl;
        this.a();
    }
}


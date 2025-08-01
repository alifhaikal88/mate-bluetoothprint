/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.hardware.display.DisplayManager
 *  android.hardware.display.DisplayManager$DisplayListener
 *  android.os.Handler
 *  android.os.Handler$Callback
 *  android.os.HandlerThread
 *  android.os.Looper
 *  android.os.Message
 *  android.view.Choreographer
 *  android.view.Choreographer$FrameCallback
 *  android.view.Display
 *  android.view.Surface
 *  android.view.WindowManager
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.q
 *  com.applovin.exoplayer2.m.e
 *  com.applovin.exoplayer2.m.m$
 *  com.applovin.exoplayer2.m.m$$ExternalSyntheticLambda0
 *  java.lang.Double
 *  java.lang.IllegalStateException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.applovin.exoplayer2.m;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.Surface;
import android.view.WindowManager;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.m.m$;

public final class m {
    private final com.applovin.exoplayer2.m.e a = new com.applovin.exoplayer2.m.e();
    private final b b;
    private final e c;
    private boolean d;
    private Surface e;
    private float f;
    private float g;
    private float h;
    private float i;
    private int j;
    private long k;
    private long l;
    private long m;
    private long n;
    private long o;
    private long p;
    private long q;

    public static /* synthetic */ void $r8$lambda$QhC57bGLT9vxIcLkifJaXFdmK4I(m m2, Display display) {
        m2.a(display);
    }

    public m(Context context) {
        b b2;
        this.b = b2 = m.a(context);
        e e2 = b2 != null ? e.a() : null;
        this.c = e2;
        this.k = -9223372036854775807L;
        this.l = -9223372036854775807L;
        this.f = -1.0f;
        this.i = 1.0f;
        this.j = 0;
    }

    private static long a(long l2, long l3, long l4) {
        long l5;
        long l6 = l3 + l4 * ((l2 - l3) / l4);
        if (l2 <= l6) {
            l5 = l6 - l4;
        } else {
            long l7 = l4 + l6;
            long l8 = l6;
            l6 = l7;
            l5 = l8;
        }
        if (l6 - l2 < l2 - l5) {
            return l6;
        }
        return l5;
    }

    private static b a(Context context) {
        b b2 = null;
        if (context != null) {
            Context context2 = context.getApplicationContext();
            int n2 = ai.a;
            b2 = null;
            if (n2 >= 17) {
                b2 = d.a(context2);
            }
            if (b2 == null) {
                b2 = c.a(context2);
            }
        }
        return b2;
    }

    private void a(Display display) {
        if (display != null) {
            long l2;
            double d2 = display.getRefreshRate();
            Double.isNaN((double)d2);
            this.k = l2 = (long)(1.0E9 / d2);
            this.l = l2 * 80L / 100L;
            return;
        }
        q.c((String)"VideoFrameReleaseHelper", (String)"Unable to query display refresh rate");
        this.k = -9223372036854775807L;
        this.l = -9223372036854775807L;
    }

    private void a(boolean bl) {
        Surface surface;
        if (ai.a >= 30 && (surface = this.e) != null) {
            if (this.j == Integer.MIN_VALUE) {
                return;
            }
            boolean bl2 = this.d;
            float f2 = 0.0f;
            if (bl2) {
                float f3 = this.g;
                float f4 = f3 FCMPL -1.0f;
                f2 = 0.0f;
                if (f4 != false) {
                    f2 = f3 * this.i;
                }
            }
            if (!bl && this.h == f2) {
                return;
            }
            this.h = f2;
            a.a(surface, f2);
        }
    }

    private static boolean a(long l2, long l3) {
        return Math.abs((long)(l2 - l3)) <= 20000000L;
    }

    private void f() {
        this.m = 0L;
        this.p = -1L;
        this.n = -1L;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void g() {
        float f2;
        if (ai.a < 30) return;
        if (this.e == null) {
            return;
        }
        float f3 = this.a.b() ? this.a.f() : this.f;
        if (f3 == (f2 = this.g)) {
            return;
        }
        boolean bl = true;
        if (f3 != -1.0f && f2 != -1.0f) {
            boolean bl2 = this.a.b() && this.a.d() >= 5000000000L;
            float f4 = bl2 ? 0.02f : 1.0f;
            if (!(Math.abs((float)(f3 - this.g)) >= f4)) return;
        } else if (f3 == -1.0f) {
            if (this.a.c() < 30) return;
        }
        if (!bl) return;
        this.g = f3;
        this.a(false);
    }

    private void h() {
        Surface surface;
        if (ai.a >= 30 && (surface = this.e) != null && this.j != Integer.MIN_VALUE) {
            if (this.h == 0.0f) {
                return;
            }
            this.h = 0.0f;
            a.a(surface, 0.0f);
        }
    }

    public void a() {
        if (this.b != null) {
            com.applovin.exoplayer2.l.a.b(this.c).b();
            this.b.a((b.a)new $ExternalSyntheticLambda0(this));
        }
    }

    public void a(float f2) {
        this.i = f2;
        this.f();
        this.a(false);
    }

    public void a(int n2) {
        if (this.j == n2) {
            return;
        }
        this.j = n2;
        this.a(true);
    }

    public void a(long l2) {
        long l3 = this.n;
        if (l3 != -1L) {
            this.p = l3;
            this.q = this.o;
        }
        this.m = 1L + this.m;
        this.a.a(l2 * 1000L);
        this.g();
    }

    public void a(Surface surface) {
        if (surface instanceof com.applovin.exoplayer2.m.d) {
            surface = null;
        }
        if (this.e == surface) {
            return;
        }
        this.h();
        this.e = surface;
        this.a(true);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public long b(long var1_1) {
        if (this.p == -1L || !this.a.b()) ** GOTO lbl8
        var8_2 = this.a.e();
        var10_3 = this.q + (long)((float)(var8_2 * (this.m - this.p)) / this.i);
        if (m.a(var1_1, var10_3)) {
            var3_4 = var10_3;
        } else {
            this.f();
lbl8: // 2 sources:
            var3_4 = var1_1;
        }
        this.n = this.m;
        this.o = var3_4;
        var5_5 = this.c;
        if (var5_5 == null) return var3_4;
        if (this.k == -9223372036854775807L) {
            return var3_4;
        }
        var6_6 = var5_5.a;
        if (var6_6 != -9223372036854775807L) return m.a(var3_4, var6_6, this.k) - this.l;
        return var3_4;
    }

    public void b() {
        this.d = true;
        this.f();
        this.a(false);
    }

    public void b(float f2) {
        this.f = f2;
        this.a.a();
        this.g();
    }

    public void c() {
        this.f();
    }

    public void d() {
        this.d = false;
        this.h();
    }

    public void e() {
        b b2 = this.b;
        if (b2 != null) {
            b2.a();
            com.applovin.exoplayer2.l.a.b(this.c).c();
        }
    }

    private static final class a {
        public static void a(Surface surface, float f2) {
            int n2 = f2 == 0.0f ? 0 : 1;
            try {
                surface.setFrameRate(f2, n2);
                return;
            }
            catch (IllegalStateException illegalStateException) {
                q.c((String)"VideoFrameReleaseHelper", (String)"Failed to call Surface.setFrameRate", (Throwable)illegalStateException);
                return;
            }
        }
    }

    private static interface b {
        public void a();

        public void a(a var1);

        public static interface a {
            public void onDefaultDisplayChanged(Display var1);
        }

    }

    private static final class c
    implements b {
        private final WindowManager a;

        private c(WindowManager windowManager) {
            this.a = windowManager;
        }

        public static b a(Context context) {
            WindowManager windowManager = (WindowManager)context.getSystemService("window");
            if (windowManager != null) {
                return new c(windowManager);
            }
            return null;
        }

        @Override
        public void a() {
        }

        @Override
        public void a(b.a a2) {
            a2.onDefaultDisplayChanged(this.a.getDefaultDisplay());
        }
    }

    private static final class d
    implements DisplayManager.DisplayListener,
    b {
        private final DisplayManager a;
        private b.a b;

        private d(DisplayManager displayManager) {
            this.a = displayManager;
        }

        public static b a(Context context) {
            DisplayManager displayManager = (DisplayManager)context.getSystemService("display");
            if (displayManager != null) {
                return new d(displayManager);
            }
            return null;
        }

        private Display b() {
            return this.a.getDisplay(0);
        }

        @Override
        public void a() {
            this.a.unregisterDisplayListener((DisplayManager.DisplayListener)this);
            this.b = null;
        }

        @Override
        public void a(b.a a2) {
            this.b = a2;
            this.a.registerDisplayListener((DisplayManager.DisplayListener)this, ai.a());
            a2.onDefaultDisplayChanged(this.b());
        }

        public void onDisplayAdded(int n2) {
        }

        public void onDisplayChanged(int n2) {
            b.a a2 = this.b;
            if (a2 != null && n2 == 0) {
                a2.onDefaultDisplayChanged(this.b());
            }
        }

        public void onDisplayRemoved(int n2) {
        }
    }

    private static final class e
    implements Handler.Callback,
    Choreographer.FrameCallback {
        private static final e b = new e();
        public volatile long a = -9223372036854775807L;
        private final Handler c;
        private final HandlerThread d;
        private Choreographer e;
        private int f;

        private e() {
            HandlerThread handlerThread;
            Handler handler;
            this.d = handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            handlerThread.start();
            this.c = handler = ai.a((Looper)handlerThread.getLooper(), (Handler.Callback)this);
            handler.sendEmptyMessage(0);
        }

        public static e a() {
            return b;
        }

        private void d() {
            this.e = Choreographer.getInstance();
        }

        private void e() {
            int n2;
            this.f = n2 = 1 + this.f;
            if (n2 == 1) {
                com.applovin.exoplayer2.l.a.b(this.e).postFrameCallback((Choreographer.FrameCallback)this);
            }
        }

        private void f() {
            int n2;
            this.f = n2 = -1 + this.f;
            if (n2 == 0) {
                com.applovin.exoplayer2.l.a.b(this.e).removeFrameCallback((Choreographer.FrameCallback)this);
                this.a = -9223372036854775807L;
            }
        }

        public void b() {
            this.c.sendEmptyMessage(1);
        }

        public void c() {
            this.c.sendEmptyMessage(2);
        }

        public void doFrame(long l2) {
            this.a = l2;
            com.applovin.exoplayer2.l.a.b(this.e).postFrameCallbackDelayed((Choreographer.FrameCallback)this, 500L);
        }

        public boolean handleMessage(Message message) {
            int n2 = message.what;
            if (n2 != 0) {
                if (n2 != 1) {
                    if (n2 != 2) {
                        return false;
                    }
                    this.f();
                    return true;
                }
                this.e();
                return true;
            }
            this.d();
            return true;
        }
    }

}


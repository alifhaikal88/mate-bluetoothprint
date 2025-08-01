/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.SurfaceTexture
 *  android.net.Uri
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Looper
 *  android.os.Message
 *  android.os.SystemClock
 *  android.text.TextUtils
 *  android.util.SparseIntArray
 *  android.view.Surface
 *  android.view.SurfaceHolder
 *  java.io.File
 *  java.io.FileDescriptor
 *  java.io.FileInputStream
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Iterator
 *  java.util.List
 *  java.util.concurrent.CopyOnWriteArrayList
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.bykv.vk.openvk.component.video.a.d;

import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bykv.vk.openvk.component.video.a.d.b;
import com.bykv.vk.openvk.component.video.a.d.c;
import com.bykv.vk.openvk.component.video.api.a;
import com.bytedance.sdk.component.utils.x;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

public class d
implements c.a,
c.b,
c.c,
c.d,
c.e,
c.f,
c.g,
com.bykv.vk.openvk.component.video.api.a,
x.a {
    private static final SparseIntArray x = new SparseIntArray();
    private com.bykv.vk.openvk.component.video.api.c.c A = null;
    private boolean B = false;
    private volatile int C = 200;
    private AtomicBoolean D = new AtomicBoolean(false);
    private Surface E = null;
    private final Runnable F = new Runnable(){

        public void run() {
            if (d.this.f == null) {
                return;
            }
            long l2 = d.this.q();
            if (l2 > 0L && Build.VERSION.SDK_INT >= 23 && d.this.f() && d.this.p != Long.MIN_VALUE) {
                try {
                    if (d.this.p == l2) {
                        if (!d.this.n && d.this.q >= 400L) {
                            d.this.b(701, 800);
                            d.this.n = true;
                        }
                        d d2 = d.this;
                        d2.q = d2.q + (long)d.this.C;
                    } else {
                        if (d.this.n) {
                            d d3 = d.this;
                            d3.o = d3.o + d.this.q;
                            d.this.b(702, 800);
                            Object[] arrobject = new Object[]{"handleMsg:  bufferingDuration =", d.this.o, "  bufferCount =", d.this.c};
                            com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_VIDEO_MEDIA", arrobject);
                        }
                        d.this.q = 0L;
                        d.this.n = false;
                    }
                }
                catch (Throwable throwable) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("error:");
                    stringBuilder.append(throwable.getMessage());
                    com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_VIDEO_MEDIA", stringBuilder.toString());
                }
            }
            if (d.this.p() > 0L) {
                if (d.this.p != l2) {
                    if (com.bykv.vk.openvk.component.video.api.c.e()) {
                        Object[] arrobject = new Object[]{"run: lastCur = ", d.this.p, "  curPosition = ", l2};
                        com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_VIDEO_MEDIA", arrobject);
                    }
                    d d4 = d.this;
                    d4.a(l2, d4.p());
                }
                d.this.p = l2;
            }
            if (!d.this.b()) {
                if (d.this.m != null) {
                    d.this.m.postDelayed((Runnable)this, (long)d.this.C);
                    return;
                }
            } else {
                d d5 = d.this;
                d5.a(d5.p(), d.this.p());
            }
        }
    };
    private final a G = new a();
    private volatile boolean H;
    private long I = 0L;
    private long J = 0L;
    private boolean K = false;
    private SurfaceTexture a;
    private SurfaceHolder b;
    private int c = 0;
    private int d;
    private boolean e = false;
    private volatile c f = null;
    private final boolean g = false;
    private boolean h = false;
    private boolean i;
    private boolean j;
    private volatile int k = 201;
    private long l = -1L;
    private x m = com.bytedance.sdk.component.g.a.a.a().a(this, "csj_SSMediaPlayerWrapper");
    private boolean n = false;
    private long o = 0L;
    private long p = Long.MIN_VALUE;
    private long q = 0L;
    private long r = 0L;
    private long s = 0L;
    private boolean t;
    private ArrayList<Runnable> u;
    private int v = 0;
    private String w = "0";
    private boolean y;
    private final List<WeakReference<a.a>> z = new CopyOnWriteArrayList();

    public d() {
        int n2 = Build.VERSION.SDK_INT;
        boolean bl = false;
        if (n2 >= 17) {
            bl = true;
        }
        this.K = bl;
        this.u();
    }

    private void A() {
        x x2 = this.m;
        if (x2 != null) {
            x2.post(new Runnable(){

                public void run() {
                    try {
                        d.this.f.g();
                        d.this.k = 207;
                        d.this.H = false;
                        return;
                    }
                    catch (Throwable throwable) {
                        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "pauseBeforePlayIfNeed error: ", throwable);
                        return;
                    }
                }
            });
        }
    }

    private void B() {
        if (this.i) {
            return;
        }
        this.i = true;
        Iterator iterator = new ArrayList(this.u).iterator();
        while (iterator.hasNext()) {
            ((Runnable)iterator.next()).run();
        }
        this.u.clear();
        this.i = false;
    }

    private void C() {
        ArrayList<Runnable> arrayList = this.u;
        boolean bl = arrayList == null || arrayList.isEmpty();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("isPendingAction:");
        stringBuilder.append(bl);
        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", stringBuilder.toString());
        if (bl) {
            return;
        }
        this.B();
    }

    private void D() {
        ArrayList<Runnable> arrayList = this.u;
        if (arrayList != null) {
            if (arrayList.isEmpty()) {
                return;
            }
            this.u.clear();
        }
    }

    private void a(long l2, long l3) {
        for (WeakReference weakReference : this.z) {
            if (weakReference == null || weakReference.get() == null) continue;
            ((a.a)weakReference.get()).a((com.bykv.vk.openvk.component.video.api.a)this, l2, l3);
        }
    }

    private void a(Runnable runnable) {
        try {
            com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "enqueueAction()");
            if (this.u == null) {
                this.u = new ArrayList();
            }
            this.u.add((Object)runnable);
            return;
        }
        catch (Throwable throwable) {
            com.bykv.vk.openvk.component.video.api.f.c.c("CSJ_VIDEO_MEDIA", throwable.getMessage());
            return;
        }
    }

    private void a(String string2) throws Throwable {
        FileInputStream fileInputStream = new FileInputStream(string2);
        this.f.a(fileInputStream.getFD());
        fileInputStream.close();
    }

    private boolean a(int n2, int n3) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("OnError - Error code: ");
        stringBuilder.append(n2);
        stringBuilder.append(" Extra code: ");
        stringBuilder.append(n3);
        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", stringBuilder.toString());
        int n4 = 1;
        int n5 = n2 == -1010 || n2 == -1007 || n2 == -1004 || n2 == -110 || n2 == 100 || n2 == 200;
        if (n3 != n4 && n3 != 700 && n3 != 800) {
            n4 = n5;
        }
        return n4;
    }

    private void b(int n2, int n3) {
        if (n2 == 701) {
            this.I = SystemClock.elapsedRealtime();
            this.c = 1 + this.c;
            for (WeakReference weakReference : this.z) {
                if (weakReference == null || weakReference.get() == null) continue;
                ((a.a)weakReference.get()).a(this, Integer.MAX_VALUE, 0, 0);
            }
            Object[] arrobject = new Object[]{"bufferCount = ", this.c};
            com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_VIDEO_MEDIA", arrobject);
            return;
        }
        if (n2 == 702) {
            if (this.I > 0L) {
                this.J += SystemClock.elapsedRealtime() - this.I;
                this.I = 0L;
            }
            for (WeakReference weakReference : this.z) {
                if (weakReference == null || weakReference.get() == null) continue;
                ((a.a)weakReference.get()).a((com.bykv.vk.openvk.component.video.api.a)this, Integer.MAX_VALUE);
            }
            Object[] arrobject = new Object[]{"bufferCount = ", this.c, " mBufferTotalTime = ", this.J};
            com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_VIDEO_MEDIA", arrobject);
            return;
        }
        if (this.K && n2 == 3) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("hasPendingPauseCommand:");
            stringBuilder.append(this.H);
            com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_VIDEO_MEDIA", stringBuilder.toString());
            this.C();
            this.z();
            this.b(this.B);
            com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_VIDEO_MEDIA", "onRenderStart");
        }
    }

    private void b(long l2) {
        this.G.a(l2);
        if (this.y) {
            this.b(this.G);
            return;
        }
        if (this.b(this.A)) {
            this.b(this.G);
            return;
        }
        this.a(this.G);
    }

    private void b(Runnable runnable) {
        if (runnable != null) {
            if (this.h()) {
                return;
            }
            if (!this.j) {
                runnable.run();
                return;
            }
            this.a(runnable);
        }
    }

    private boolean b(com.bykv.vk.openvk.component.video.api.c.c c2) {
        return c2 != null && c2.d();
    }

    private void t() {
        this.o = 0L;
        this.c = 0;
        this.q = 0L;
        this.n = false;
        this.p = Long.MIN_VALUE;
    }

    private void u() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("initMediaPlayer: ");
        boolean bl = this.m != null;
        stringBuilder.append(bl);
        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", stringBuilder.toString());
        x x2 = this.m;
        if (x2 != null) {
            x2.post(new Runnable(){

                public void run() {
                    if (d.this.f == null) {
                        try {
                            d.this.f = new b();
                        }
                        catch (Throwable throwable) {
                            com.bykv.vk.openvk.component.video.api.f.c.c("CSJ_VIDEO_MEDIA", throwable.getMessage());
                        }
                        if (d.this.f == null) {
                            return;
                        }
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("initMediaPlayer mMediaPlayer is null :");
                        boolean bl = d.this.f == null;
                        stringBuilder.append(bl);
                        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", stringBuilder.toString());
                        d.this.w = "0";
                        d.this.f.a(d.this);
                        d.this.f.a(d.this);
                        d.this.f.a(d.this);
                        d.this.f.a(d.this);
                        d.this.f.a(d.this);
                        d.this.f.a(d.this);
                        d.this.f.a(d.this);
                        try {
                            d.this.f.c(false);
                        }
                        catch (Throwable throwable) {
                            com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "setLooping error: ", throwable);
                        }
                        d.this.h = false;
                    }
                }
            });
        }
    }

    private void v() {
        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "[video] MediaPlayerProxy#start first play prepare invoke !");
        this.b(new Runnable(){

            public void run() {
                if (d.this.m != null) {
                    d.this.m.sendEmptyMessage(104);
                    com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "[video] MediaPlayerProxy#start first play prepare invoke ! sendMsg --> OP_PREPARE_ASYNC");
                }
            }
        });
    }

    private void w() {
        com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_VIDEO_MEDIA", "releaseMediaPlayer: ");
        if (this.f == null) {
            return;
        }
        try {
            this.f.l();
        }
        catch (Throwable throwable) {
            com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "releaseMediaplayer error1: ", throwable);
        }
        this.f.a((c.b)null);
        this.f.a((c.g)null);
        this.f.a((c.a)null);
        this.f.a((c.d)null);
        this.f.a((c.c)null);
        this.f.a((c.e)null);
        this.f.a((c.f)null);
        try {
            this.f.k();
            return;
        }
        catch (Throwable throwable) {
            com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "releaseMediaplayer error2: ", throwable);
            return;
        }
    }

    private void x() {
        x x2 = this.m;
        if (x2 != null) {
            if (x2.getLooper() == null) {
                return;
            }
            this.m.post(new Runnable(){

                public void run() {
                    if (d.this.m != null && d.this.m.getLooper() != null) {
                        try {
                            com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "onDestory............");
                            com.bytedance.sdk.component.g.a.a.a().a(d.this.m);
                            d.this.m = null;
                            return;
                        }
                        catch (Throwable throwable) {
                            com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "onDestroy error: ", throwable);
                        }
                    }
                }
            });
        }
    }

    private void y() {
        SparseIntArray sparseIntArray = x;
        Integer n2 = sparseIntArray.get(this.v);
        if (n2 == null) {
            sparseIntArray.put(this.v, 1);
            return;
        }
        sparseIntArray.put(this.v, Integer.valueOf((int)(1 + n2)).intValue());
    }

    private void z() {
        long l2 = SystemClock.elapsedRealtime() - this.s;
        for (WeakReference weakReference : this.z) {
            if (weakReference == null || weakReference.get() == null) continue;
            ((a.a)weakReference.get()).a((com.bykv.vk.openvk.component.video.api.a)this, l2);
        }
        this.e = true;
    }

    public void a(int n2) {
        if (this.h()) {
            return;
        }
        this.C = n2;
    }

    public void a(final long l2) {
        if (this.h()) {
            return;
        }
        if (this.k == 207 || this.k == 206 || this.k == 209) {
            this.b(new Runnable(){

                public void run() {
                    if (d.this.m != null) {
                        d.this.m.obtainMessage(106, (Object)l2).sendToTarget();
                    }
                }
            });
        }
    }

    public void a(final SurfaceTexture surfaceTexture) {
        if (this.h()) {
            return;
        }
        this.a = surfaceTexture;
        this.a(true);
        this.b(new Runnable(){

            public void run() {
                com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "setSurface() runnable exec");
                d.this.u();
                if (d.this.m != null) {
                    d.this.m.obtainMessage(111, (Object)surfaceTexture).sendToTarget();
                }
            }
        });
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    @Override
    public void a(Message var1_1) {
        block52 : {
            var2_2 = this.k;
            var3_3 = var1_1.what;
            var4_4 = new StringBuilder();
            var4_4.append("[video]  execute , mCurrentState = ");
            var4_4.append(this.k);
            var4_4.append(" handlerMsg=");
            var4_4.append(var3_3);
            com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", var4_4.toString());
            var9_5 = this.f;
            var10_6 = false;
            if (var9_5 == null) break block52;
            switch (var1_1.what) {
                default: {
                    var10_6 = false;
                    break block52;
                }
                case 111: {
                    com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_SET_SURFACE");
                    try {
                        if (Build.VERSION.SDK_INT >= 14) {
                            this.E = new Surface((SurfaceTexture)var1_1.obj);
                            this.f.a(this.E);
                        }
                        this.f.b(true);
                        this.C();
                        var10_6 = false;
                    }
                    catch (Throwable var52_7) {
                        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_SET_SURFACE error: ", var52_7);
                        var10_6 = false;
                    }
                    break block52;
                }
                case 110: {
                    com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_SET_DISPLAY");
                    try {
                        var51_8 = (SurfaceHolder)var1_1.obj;
                        this.f.a(var51_8);
                        this.f.b(true);
                        this.C();
                        var10_6 = false;
                    }
                    catch (Throwable var50_9) {
                        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_SET_DISPLAY error: ", var50_9);
                        var10_6 = false;
                    }
                    break block52;
                }
                case 107: {
                    com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_SET_DATASOURCE");
                    this.t();
                    if (this.k != 201 && this.k != 203) break;
                    try {
                        var35_10 = (com.bykv.vk.openvk.component.video.api.c.c)var1_1.obj;
                        if (TextUtils.isEmpty((CharSequence)var35_10.b())) {
                            var35_10.a(com.bykv.vk.openvk.component.video.api.c.b());
                        }
                        if ((var36_11 = new File(var35_10.b(), var35_10.n())).exists()) {
                            var37_12 = new StringBuilder();
                            var37_12.append("setDataSource\uff1a try paly local:");
                            var37_12.append(var36_11.getAbsolutePath());
                            com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", var37_12.toString());
                            if (com.bykv.vk.openvk.component.video.api.c.c()) {
                                this.a(var36_11.getAbsolutePath());
                            } else {
                                this.f.a(var36_11.getAbsolutePath());
                            }
                        } else {
                            var40_13 = new StringBuilder();
                            var40_13.append("setDataSource\uff1a paly net:");
                            var40_13.append(var35_10.m());
                            com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", var40_13.toString());
                            if (var35_10.b == 1 && Build.VERSION.SDK_INT < 23) {
                                this.f.a(var35_10.m());
                                var47_14 = new StringBuilder();
                                var47_14.append("setDataSource\uff1a  url");
                                var47_14.append(var35_10.m());
                                com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", var47_14.toString());
                            } else if (Build.VERSION.SDK_INT >= 23) {
                                this.f.a(var35_10);
                                var44_15 = new StringBuilder();
                                var44_15.append("setDataSource\uff1a MediaDataSource url");
                                var44_15.append(var35_10.m());
                                com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", var44_15.toString());
                            } else {
                                var43_16 = com.bykv.vk.openvk.component.video.a.b.f.a.a().b(var35_10);
                                com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", new Object[]{"setDataSource\uff1a  local url = ", var43_16});
                                if (var43_16 != null && com.bykv.vk.openvk.component.video.api.c.c() && var43_16.startsWith("file")) {
                                    this.a(Uri.parse((String)var43_16).getPath());
                                } else {
                                    this.f.a(var43_16);
                                }
                            }
                        }
                        this.k = 202;
                        var10_6 = false;
                    }
                    catch (Throwable var34_17) {
                        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_SET_DATASOURCE error: ", var34_17);
                        var10_6 = false;
                    }
                    break block52;
                }
                case 106: {
                    com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_SEEKTO");
                    if (this.k != 206 && this.k != 207 && this.k != 209) break;
                    try {
                        this.f.a((Long)var1_1.obj, this.d);
                        var10_6 = false;
                    }
                    catch (Throwable var33_18) {
                        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_SEEKTO error: ", var33_18);
                        var10_6 = false;
                    }
                    break block52;
                }
                case 105: {
                    com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_STOP");
                    if (this.k != 205 && this.k != 206 && this.k != 208 && this.k != 207 && this.k != 209) break;
                    try {
                        this.f.f();
                        this.k = 208;
                        var10_6 = false;
                    }
                    catch (Throwable var32_19) {
                        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_STOP error: ", var32_19);
                        var10_6 = false;
                    }
                    break block52;
                }
                case 104: {
                    com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_PREPARE_ASYNC");
                    if (this.k != 202 && this.k != 208) break;
                    try {
                        this.f.h();
                        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "[video] OP_PREPARE_ASYNC execute , mMediaPlayer real prepareAsync !");
                        var10_6 = false;
                    }
                    catch (Throwable var31_20) {
                        com.bykv.vk.openvk.component.video.api.f.c.c("CSJ_VIDEO_MEDIA", "OP_PREPARE_ASYNC error: ", var31_20);
                        var10_6 = false;
                    }
                    break block52;
                }
                case 103: {
                    com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_RELEASE");
                    try {
                        this.w();
                        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "[video] OP_RELEASE execute , releaseMediaplayer !");
                    }
                    catch (Throwable var28_21) {
                        com.bykv.vk.openvk.component.video.api.f.c.c("CSJ_VIDEO_MEDIA", "OP_RELEASE error: ", var28_21);
                    }
                    for (WeakReference var30_23 : this.z) {
                        if (var30_23 == null || var30_23.get() == null) continue;
                        ((a.a)var30_23.get()).c(this);
                    }
                    this.k = 203;
                    var10_6 = false;
                    break block52;
                }
                case 102: {
                    com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_RESET");
                    try {
                        this.f.l();
                        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "[video] OP_RESET execute!");
                        this.k = 201;
                        var10_6 = false;
                    }
                    catch (Throwable var27_24) {
                        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_RESET error: ", var27_24);
                        var10_6 = false;
                    }
                    break block52;
                }
                case 101: {
                    com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_PAUSE");
                    if (this.n) {
                        this.o += this.q;
                    }
                    this.n = false;
                    this.q = 0L;
                    this.p = Long.MIN_VALUE;
                    if (this.k != 206 && this.k != 207 && this.k != 209) break;
                    try {
                        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "[video] OP_PAUSE execute , mMediaPlayer  OP_PAUSE !");
                        this.f.g();
                        this.k = 207;
                        this.H = false;
                        var24_25 = this.z.iterator();
                        do {
                            var25_26 = var24_25.hasNext();
                            var10_6 = false;
                            if (var25_26) {
                                var26_27 = (WeakReference)var24_25.next();
                                if (var26_27 == null || var26_27.get() == null) continue;
                                ((a.a)var26_27.get()).d(this);
                                continue;
                            }
                            break block52;
                            break;
                        } while (true);
                    }
                    catch (Throwable var23_28) {
                        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_PAUSE error: ", var23_28);
                        var10_6 = false;
                        break block52;
                    }
                }
                case 100: {
                    com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_START");
                    if (this.k != 205 && this.k != 207 && this.k != 209) break;
                    ** try [egrp 9[TRYBLOCK] [21 : 1402->1526)] { 
lbl185: // 1 sources:
                    ** GOTO lbl-1000
                }
            }
            var10_6 = true;
            break block52;
lbl-1000: // 1 sources:
            {
                this.f.e();
                this.s = SystemClock.elapsedRealtime();
                com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "[video] OP_START execute , mMediaPlayer real start !");
                this.k = 206;
                if (this.l > 0L) {
                    var19_29 = new StringBuilder();
                    var19_29.append("[video] OP_START, seekTo:");
                    var19_29.append(this.l);
                    com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", var19_29.toString());
                    this.f.a(this.l, this.d);
                    this.l = -1L;
                }
                var22_30 = this.A;
                var10_6 = false;
                if (var22_30 != null) {
                    this.b(this.B);
                    var10_6 = false;
                }
            }
lbl205: // 1 sources:
            catch (Throwable var18_31) {
                com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "OP_START error: ", var18_31);
            }
        }
        if (var10_6 == false) return;
        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "wrongState");
        this.k = 200;
        if (this.h != false) return;
        var11_32 = new com.bykv.vk.openvk.component.video.api.c.a(308, var3_3);
        var12_33 = new StringBuilder();
        var12_33.append(var2_2);
        var12_33.append(",");
        var12_33.append(var3_3);
        var11_32.a(var12_33.toString());
        var16_34 = this.z.iterator();
        do {
            if (!var16_34.hasNext()) {
                this.h = true;
                return;
            }
            var17_35 = (WeakReference)var16_34.next();
            if (var17_35 == null || var17_35.get() == null) continue;
            ((a.a)var17_35.get()).a((com.bykv.vk.openvk.component.video.api.a)this, var11_32);
        } while (true);
    }

    public void a(final SurfaceHolder surfaceHolder) {
        if (this.h()) {
            return;
        }
        this.b = surfaceHolder;
        this.a(true);
        this.b(new Runnable(){

            public void run() {
                com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "setDisplay() runnable exec");
                d.this.u();
                if (d.this.m != null) {
                    d.this.m.obtainMessage(110, (Object)surfaceHolder).sendToTarget();
                }
            }
        });
    }

    @Override
    public void a(c c2) {
        this.k = 209;
        x.delete(this.v);
        x x2 = this.m;
        if (x2 != null) {
            x2.removeCallbacks(this.F);
        }
        for (WeakReference weakReference : this.z) {
            if (weakReference == null || weakReference.get() == null) continue;
            ((a.a)weakReference.get()).a(this);
        }
    }

    @Override
    public void a(c c2, int n2) {
        if (this.f != c2) {
            return;
        }
        for (WeakReference weakReference : this.z) {
            if (weakReference == null || weakReference.get() == null) continue;
            ((a.a)weakReference.get()).b(this, n2);
        }
    }

    @Override
    public void a(c c2, int n2, int n3, int n4, int n5) {
        for (WeakReference weakReference : this.z) {
            if (weakReference == null || weakReference.get() == null) continue;
            ((a.a)weakReference.get()).a((com.bykv.vk.openvk.component.video.api.a)this, n2, n3);
        }
    }

    public void a(a.a a2) {
        if (a2 == null) {
            return;
        }
        for (WeakReference weakReference : this.z) {
            if (weakReference == null || weakReference.get() != a2) continue;
            return;
        }
        this.z.add((Object)new WeakReference((Object)a2));
    }

    public void a(final com.bykv.vk.openvk.component.video.api.c.c c2) {
        if (this.h()) {
            return;
        }
        this.A = c2;
        if (c2 != null) {
            boolean bl = this.K && !c2.d();
            this.K = bl;
        }
        this.b(new Runnable(){

            public void run() {
                com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "setDataSource() runnable exec ");
                d.this.u();
                if (d.this.m != null) {
                    d.this.m.obtainMessage(107, (Object)c2).sendToTarget();
                }
            }
        });
    }

    public void a(final boolean bl) {
        if (this.h()) {
            return;
        }
        this.y = bl;
        if (this.f != null) {
            this.f.a(bl);
            return;
        }
        x x2 = this.m;
        if (x2 != null) {
            x2.post(new Runnable(){

                public void run() {
                    if (d.this.f != null) {
                        d.this.f.a(bl);
                    }
                }
            });
        }
    }

    public void a(boolean bl, long l2, boolean bl2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[video] MediaPlayerProxy#start firstSeekToPosition=");
        stringBuilder.append(l2);
        stringBuilder.append(",isFirst :");
        stringBuilder.append(bl);
        stringBuilder.append(",isPauseOtherMusicVolume=");
        stringBuilder.append(bl2);
        stringBuilder.append(" ");
        stringBuilder.append(this.k);
        stringBuilder.append(" ");
        boolean bl3 = this.f == null;
        stringBuilder.append(bl3);
        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", stringBuilder.toString());
        if (this.h()) {
            return;
        }
        this.u();
        this.B = bl2;
        this.D.set(true);
        this.H = false;
        this.b(bl2);
        if (bl) {
            com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "[video] first start , SSMediaPlayer  start method !");
            this.l = l2;
            this.v();
        } else {
            this.b(l2);
        }
        x x2 = this.m;
        if (x2 != null) {
            x2.removeCallbacks(this.F);
            this.m.postDelayed(this.F, (long)this.C);
        }
    }

    @Override
    public boolean a() {
        return this.e;
    }

    @Override
    public boolean a(c c2, int n2, int n3) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("what=");
        stringBuilder.append(n2);
        stringBuilder.append("extra=");
        stringBuilder.append(n3);
        com.bykv.vk.openvk.component.video.api.f.c.c("CSJ_VIDEO_MEDIA", stringBuilder.toString());
        this.y();
        this.k = 200;
        x x2 = this.m;
        if (x2 != null) {
            x2.removeCallbacks(this.F);
        }
        if (this.a(n2, n3)) {
            this.x();
        }
        if (!this.D.get()) {
            return true;
        }
        this.D.set(false);
        com.bykv.vk.openvk.component.video.api.c.a a2 = new com.bykv.vk.openvk.component.video.api.c.a(n2, n3);
        for (WeakReference weakReference : this.z) {
            if (weakReference == null || weakReference.get() == null) continue;
            ((a.a)weakReference.get()).a((com.bykv.vk.openvk.component.video.api.a)this, a2);
        }
        return true;
    }

    public void b(int n2) {
        this.d = n2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(c c2) {
        float f2;
        com.bykv.vk.openvk.component.video.api.c.c c3;
        if (this.h()) {
            return;
        }
        this.k = 205;
        try {
            c3 = this.A;
        }
        catch (Throwable throwable) {
            com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "speed error: ", throwable);
        }
        if (c3 != null && (f2 = c3.l()) > 0.0f) {
            com.bykv.vk.openvk.component.video.api.b b2 = new com.bykv.vk.openvk.component.video.api.b();
            b2.a(f2);
            this.f.a(b2);
        }
        if (this.m != null) {
            if (this.H) {
                this.A();
            } else {
                com.bykv.vk.openvk.component.video.api.f.c.c("CSJ_VIDEO_MEDIA", "onPrepared op_Start");
                x x2 = this.m;
                x2.sendMessage(x2.obtainMessage(100, -1, -1));
            }
        }
        x.delete(this.v);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onPrepared:");
        stringBuilder.append(this.K);
        stringBuilder.append(" ");
        stringBuilder.append(this.t);
        com.bykv.vk.openvk.component.video.api.f.c.c("CSJ_VIDEO_MEDIA", stringBuilder.toString());
        if (!this.K && !this.t) {
            this.z();
            this.t = true;
        }
        Iterator iterator = this.z.iterator();
        while (iterator.hasNext()) {
            WeakReference weakReference = (WeakReference)iterator.next();
            if (weakReference == null || weakReference.get() == null) continue;
            ((a.a)weakReference.get()).b(this);
        }
        return;
    }

    public void b(final boolean bl) {
        if (this.h()) {
            return;
        }
        x x2 = this.m;
        if (x2 == null) {
            com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_VIDEO_MEDIA", "quietPlay set opHandler is null");
            return;
        }
        x2.post(new Runnable(){

            public void run() {
                if (!d.this.h()) {
                    if (d.this.f == null) {
                        return;
                    }
                    try {
                        d.this.B = bl;
                        d.this.f.d(bl);
                        return;
                    }
                    catch (Throwable throwable) {
                        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "setQuietPlay error: ", throwable);
                    }
                }
            }
        });
    }

    @Override
    public boolean b() {
        return this.k == 209;
    }

    @Override
    public boolean b(c c2, int n2, int n3) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("what,extra:");
        stringBuilder.append(n2);
        stringBuilder.append(",");
        stringBuilder.append(n3);
        com.bykv.vk.openvk.component.video.api.f.c.c("CSJ_VIDEO_MEDIA", stringBuilder.toString());
        if (this.f != c2) {
            return false;
        }
        if (n3 == -1004) {
            com.bykv.vk.openvk.component.video.api.c.a a2 = new com.bykv.vk.openvk.component.video.api.c.a(n2, n3);
            for (WeakReference weakReference : this.z) {
                if (weakReference == null || weakReference.get() == null) continue;
                ((a.a)weakReference.get()).a((com.bykv.vk.openvk.component.video.api.a)this, a2);
            }
        }
        this.b(n2, n3);
        return false;
    }

    @Override
    public void c(c c2) {
        for (WeakReference weakReference : this.z) {
            if (weakReference == null || weakReference.get() == null) continue;
            ((a.a)weakReference.get()).a((com.bykv.vk.openvk.component.video.api.a)this, true);
        }
    }

    @Override
    public boolean c() {
        return this.m() || this.f() || this.g();
        {
        }
    }

    @Override
    public int d() {
        if (this.f != null && !this.h()) {
            return this.f.m();
        }
        return 0;
    }

    @Override
    public int e() {
        if (this.f != null && !this.h()) {
            return this.f.n();
        }
        return 0;
    }

    @Override
    public boolean f() {
        x x2;
        return (this.k == 206 || (x2 = this.m) != null && x2.hasMessages(100)) && !this.H;
    }

    @Override
    public boolean g() {
        x x2;
        return (this.k == 207 || this.H) && (x2 = this.m) != null && !x2.hasMessages(100);
    }

    @Override
    public boolean h() {
        return this.j;
    }

    public void i() {
        if (this.h()) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[video] MediaPlayerProxy#restart:");
        stringBuilder.append(this.k);
        com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", stringBuilder.toString());
        if (this.f == null) {
            return;
        }
        this.D.set(true);
        if (this.k == 206) {
            return;
        }
        this.t();
        this.H = false;
        this.G.a(true);
        this.b(0L);
        x x2 = this.m;
        if (x2 != null) {
            x2.removeCallbacks(this.F);
            this.m.postDelayed(this.F, (long)this.C);
        }
    }

    public void j() {
        if (this.h()) {
            return;
        }
        if (this.m != null) {
            this.D.set(true);
            this.m.post(new Runnable(){

                /*
                 * Enabled aggressive block sorting
                 * Enabled unnecessary exception pruning
                 * Enabled aggressive exception aggregation
                 */
                public void run() {
                    if (d.this.g() && d.this.f != null) {
                        try {
                            d.this.f.e();
                            com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_VIDEO_MEDIA", "resume play exec start ");
                            Iterator iterator = d.this.z.iterator();
                            do {
                                if (!iterator.hasNext()) {
                                    d.this.k = 206;
                                    return;
                                }
                                WeakReference weakReference = (WeakReference)iterator.next();
                                if (weakReference == null || weakReference.get() == null) continue;
                                ((a.a)weakReference.get()).e(d.this);
                            } while (true);
                        }
                        catch (Throwable throwable) {
                            Object[] arrobject = new Object[]{"play: catch exception ", throwable.getMessage()};
                            com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_VIDEO_MEDIA", arrobject);
                        }
                    }
                }
            });
        }
    }

    public void k() {
        com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_VIDEO_MEDIA", "pause: from outer");
        if (this.h()) {
            return;
        }
        x x2 = this.m;
        if (x2 != null) {
            x2.removeMessages(100);
            this.H = true;
            if (!this.K) {
                if (!this.t && !this.b(this.A)) {
                    this.a(new Runnable(){

                        public void run() {
                            if (d.this.m != null) {
                                d.this.m.sendEmptyMessage(101);
                            }
                        }
                    });
                    return;
                }
                x x3 = this.m;
                if (x3 != null) {
                    x3.sendEmptyMessage(101);
                    return;
                }
            } else {
                if (!this.e && !this.b(this.A)) {
                    this.a(new Runnable(){

                        public void run() {
                            if (d.this.m != null) {
                                d.this.m.sendEmptyMessage(101);
                            }
                        }
                    });
                    return;
                }
                x x4 = this.m;
                if (x4 != null) {
                    x4.sendEmptyMessage(101);
                }
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void l() {
        if (this.h()) {
            return;
        }
        this.j = true;
        this.D();
        x x2 = this.m;
        if (x2 == null) return;
        try {
            x2.removeCallbacksAndMessages(null);
            if (this.f != null) {
                this.m.sendEmptyMessage(103);
            }
            do {
                return;
                break;
            } while (true);
        }
        catch (Throwable throwable) {
            try {
                com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "release error: ", throwable);
                return;
            }
            finally {
                this.x();
            }
        }
    }

    public boolean m() {
        return this.k == 205;
    }

    public long n() {
        if (Build.VERSION.SDK_INT >= 23) {
            long l2;
            if (this.n && (l2 = this.q) > 0L) {
                return l2 + this.o;
            }
            return this.o;
        }
        return this.J;
    }

    public int o() {
        return this.c;
    }

    /*
     * Exception decompiling
     */
    public long p() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Exception decompiling
     */
    public long q() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl20.1 : LCONST_0 : trying to set 0 previously set to 1
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    public SurfaceHolder r() {
        return this.b;
    }

    public SurfaceTexture s() {
        return this.a;
    }

    class a
    implements Runnable {
        private long b;
        private boolean c;

        a() {
        }

        public void a(long l2) {
            this.b = l2;
        }

        public void a(boolean bl) {
            this.c = bl;
        }

        public void run() {
            if (d.this.f != null) {
                try {
                    if (!this.c) {
                        long l2 = d.this.f.i();
                        d.this.l = Math.max((long)this.b, (long)l2);
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("[video] MediaPlayerProxy#start, OpStartTask:");
                    stringBuilder.append(d.this.l);
                    com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", stringBuilder.toString());
                }
                catch (Throwable throwable) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("[video] MediaPlayerProxy#start  error: getCurrentPosition :");
                    stringBuilder.append((Object)throwable);
                    com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", stringBuilder.toString());
                }
            }
            if (d.this.m != null) {
                d.this.m.sendEmptyMessageDelayed(100, 0L);
            }
            com.bykv.vk.openvk.component.video.api.f.c.a("CSJ_VIDEO_MEDIA", "[video] MediaPlayerProxy#start not first play ! sendMsg --> OP_START , video start to play !");
        }
    }

}


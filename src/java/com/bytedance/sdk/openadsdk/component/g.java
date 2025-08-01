/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Looper
 *  android.os.Message
 *  android.text.TextUtils
 *  android.util.Log
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.List
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.bytedance.sdk.openadsdk.component;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.x;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.component.d;
import com.bytedance.sdk.openadsdk.component.e.a;
import com.bytedance.sdk.openadsdk.component.e.b;
import com.bytedance.sdk.openadsdk.component.f;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.s;
import com.bytedance.sdk.openadsdk.core.model.v;
import com.bytedance.sdk.openadsdk.core.p;
import com.bytedance.sdk.openadsdk.core.settings.o;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ab;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

public class g
implements x.a {
    private final Context a;
    private final p<com.bytedance.sdk.openadsdk.b.a> b;
    private final f c;
    private final AtomicBoolean d = new AtomicBoolean(false);
    private int e = 0;
    private AdSlot f;
    private PAGAppOpenAdLoadListener g;
    private int h;
    private volatile int i = 0;
    private final v j = new v();
    private boolean k;

    public g(Context context) {
        this.a = context != null ? context.getApplicationContext() : com.bytedance.sdk.openadsdk.core.o.a();
        this.b = com.bytedance.sdk.openadsdk.core.o.c();
        this.c = f.a(this.a);
    }

    public static g a(Context context) {
        return new g(context);
    }

    private void a() {
        aa.b(new h("tryGetAppOpenAdFromCache"){

            /*
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public void run() {
                q q2 = g.this.c.e(g.this.e);
                if (q2 != null) {
                    boolean bl;
                    boolean bl2 = q.c(q2);
                    if (q2.br()) {
                        g.this.a(new b(1, 101, q2));
                        return;
                    }
                    if (!bl2 && com.bytedance.sdk.openadsdk.core.o.d().k() == 1) {
                        g.this.a(new b(1, 101, q2));
                        bl = true;
                    } else {
                        bl = false;
                    }
                    if (!g.this.c.b(g.this.e) && !g.this.c.d(g.this.e)) {
                        g.this.a(true);
                        return;
                    }
                    if (o.ai().x(g.this.f.getCodeId()) == 0) {
                        g.this.c.g(g.this.e);
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Cached material resolution success, video = ");
                    stringBuilder.append(bl2);
                    l.b("TTAppOpenAdLoadManager", stringBuilder.toString());
                    if (bl2) {
                        if (TextUtils.isEmpty((CharSequence)g.this.c.a(q2)) && Build.VERSION.SDK_INT >= 23) {
                            l.b("TTAppOpenAdLoadManager", "Video cache path not found");
                            g.this.a(false);
                            com.bytedance.sdk.openadsdk.component.d.a.b(q2);
                            return;
                        }
                        g.this.a(new b(1, 101, q2));
                        return;
                    }
                    if (g.this.c.b(q2)) {
                        if (bl) return;
                        g.this.a(new b(1, 101, q2));
                        return;
                    }
                    l.b("TTAppOpenAdLoadManager", "Image cache path not found");
                    g.this.a(false);
                    com.bytedance.sdk.openadsdk.component.d.a.b(q2);
                    return;
                }
                g.this.a(false);
            }
        });
    }

    private void a(b b2) {
        int n2 = b2.b();
        int n3 = b2.c();
        if (this.d.get()) {
            if (n2 == 1 && n3 == 100 && b2.a()) {
                a a2 = new a(this.e, b2.d());
                f.a(com.bytedance.sdk.openadsdk.core.o.a()).a(a2);
                if (!this.k) {
                    com.bytedance.sdk.openadsdk.component.d.a.a(b2.d(), 1, this.j);
                }
            }
            return;
        }
        if (n2 == 1) {
            if (this.g != null) {
                Context context = this.a;
                q q2 = b2.d();
                boolean bl = n3 == 101;
                d d2 = new d(context, q2, bl, this.f);
                this.g.onAdLoaded((Object)d2);
            }
            this.d.set(true);
            if (n3 == 101) {
                com.bytedance.sdk.openadsdk.component.d.a.a(b2.d(), this.j.a().c());
                return;
            }
            if (n3 == 100) {
                com.bytedance.sdk.openadsdk.component.d.a.a(b2.d(), 0, this.j);
                this.k = true;
                if (!this.j.a) {
                    if (o.ai().x(this.f.getCodeId()) == 0) {
                        this.c.a(this.f);
                        return;
                    }
                    a a3 = new a(this.e, b2.d());
                    this.c.a(a3);
                    return;
                }
            }
        } else if (n2 == 2 || n2 == 3) {
            PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener = this.g;
            if (pAGAppOpenAdLoadListener != null) {
                pAGAppOpenAdLoadListener.onError(b2.e(), b2.f());
            }
            this.d.set(true);
            if (n2 == 3) {
                com.bytedance.sdk.openadsdk.component.d.a.a(this.i, this.h);
            }
        }
    }

    private void a(final q q2) {
        this.c.a(q2, this.j, new f.b(){

            @Override
            public void a() {
                Log.d((String)"TTAppOpenAdLoadManager", (String)"preLoadFail: image load fail");
                g.this.i = 5;
                g.this.a(new b(2, 100, 10003, com.bytedance.sdk.openadsdk.core.g.a(10003)));
            }

            @Override
            public void a(com.bytedance.sdk.openadsdk.k.a.b b2) {
                Log.d((String)"TTAppOpenAdLoadManager", (String)"preLoadSuccess: image load success");
                g.this.i = 4;
                b b3 = new b(1, 100, q2);
                b3.a(true);
                g.this.a(b3);
            }
        });
    }

    private void a(final q q2, AdSlot adSlot) {
        this.c.a(q2, adSlot, this.j, new f.c(){

            @Override
            public void a() {
                Log.d((String)"TTAppOpenAdLoadManager", (String)"preLoadSuccess: video load success");
                g.this.i = 4;
                b b2 = new b(1, 100, q2);
                b2.a(true);
                g.this.a(b2);
            }

            @Override
            public void a(int n2, String string2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("preLoadFail() called with: code = [");
                stringBuilder.append(n2);
                stringBuilder.append("], message = [");
                stringBuilder.append(string2);
                stringBuilder.append("]");
                l.b("TTAppOpenAdLoadManager", stringBuilder.toString());
                g.this.i = 5;
                g.this.a(new b(2, 100, 10003, com.bytedance.sdk.openadsdk.core.g.a(10003)));
            }
        });
    }

    private void a(boolean bl) {
        if (bl) {
            this.c.g(this.e);
        }
        if (o.ai().x(this.f.getCodeId()) == 1) {
            this.b(this.f);
        }
    }

    private void b(final AdSlot adSlot) {
        final ab ab2 = ab.a();
        this.i = 1;
        s s2 = new s();
        s2.h = this.j;
        s2.d = 1;
        s2.f = 2;
        this.b.a(adSlot, s2, 3, new p.a(){

            @Override
            public void a(int n2, String string2) {
                g.this.i = 3;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("try load app open ad from network fail, ");
                stringBuilder.append(n2);
                stringBuilder.append(", ");
                stringBuilder.append(string2);
                l.b("TTAppOpenAdLoadManager", stringBuilder.toString());
                g.this.a(new b(2, 100, n2, string2));
            }

            @Override
            public void a(com.bytedance.sdk.openadsdk.core.model.a a2, com.bytedance.sdk.openadsdk.core.model.b b2) {
                g.this.i = 2;
                l.b("TTAppOpenAdLoadManager", "try load app open ad from network success");
                if (a2 != null && a2.c() != null && a2.c().size() != 0) {
                    long l2;
                    final q q2 = (q)a2.c().get(0);
                    g.a((g)g.this).b = l2 = q2.m();
                    if (q2.br()) {
                        g.this.a(new b(1, 100, q2));
                    } else if (q.c(q2)) {
                        g.this.a(q2, adSlot);
                    } else {
                        if (com.bytedance.sdk.openadsdk.core.o.d().k() == 1) {
                            g.a((g)g.this).b = -1L;
                            g.this.j.a(3);
                            g.this.a(new b(1, 100, q2));
                        }
                        g.this.a(q2);
                    }
                    if (g.a((g)g.this).a) {
                        c.c(q2, "open_ad", ab2.c());
                        Object[] arrobject = new Object[]{"onAdLoad: invoke callback after ", l2, "ms for bidding"};
                        l.a("TTAppOpenAdLoadManager", arrobject);
                        if (l2 == 0L) {
                            g.this.j.a(2);
                            g.this.a(new b(1, 100, q2));
                            return;
                        }
                        com.bytedance.sdk.openadsdk.core.l.b().postDelayed(new Runnable(){

                            public void run() {
                                g.this.j.a(2);
                                g.this.a(new b(1, 100, q2));
                            }
                        }, l2);
                    }
                    return;
                }
                g.this.i = 3;
                g.this.a(new b(2, 100, 20001, com.bytedance.sdk.openadsdk.core.g.a(20001)));
                b2.a(-3);
                com.bytedance.sdk.openadsdk.core.model.b.a(b2);
            }

        });
    }

    public int a(AdSlot adSlot) {
        try {
            int n2 = Integer.parseInt((String)adSlot.getCodeId());
            return n2;
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    @Override
    public void a(Message message) {
        if (message.what == 1) {
            if (this.d.get()) {
                return;
            }
            this.a(new b(3, 102, 10002, com.bytedance.sdk.openadsdk.core.g.a(10002)));
        }
    }

    public void a(AdSlot adSlot, com.bytedance.sdk.openadsdk.common.b b2, int n2) {
        if (b2 == null) {
            return;
        }
        if (n2 <= 0) {
            l.b("TTAppOpenAdLoadManager", "Since the timeout value passed by loadAppOpenAd is <=0, now it is set to the default value of 3500ms");
            n2 = 3500;
        }
        this.f = adSlot;
        this.j.a = true ^ TextUtils.isEmpty((CharSequence)adSlot.getBidAdm());
        if (b2 instanceof PAGAppOpenAdLoadListener) {
            this.g = (PAGAppOpenAdLoadListener)b2;
        }
        this.e = this.a(this.f);
        this.h = n2;
        this.j.a(ab.a());
        if (this.j.a || o.ai().x(this.f.getCodeId()) == 0) {
            this.b(this.f);
        }
        if (!this.j.a) {
            new x(com.bytedance.sdk.openadsdk.core.l.b().getLooper(), this).sendEmptyMessageDelayed(1, (long)n2);
            this.a();
        }
    }

}


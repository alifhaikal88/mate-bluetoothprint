/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Message
 *  android.view.View
 *  android.widget.LinearLayout
 *  com.bytedance.sdk.openadsdk.component.reward.a.g
 *  com.bytedance.sdk.openadsdk.component.reward.b.b
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.component.reward.a;

import android.os.Build;
import android.os.Message;
import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.utils.x;
import com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.component.reward.a.a;
import com.bytedance.sdk.openadsdk.component.reward.a.c;
import com.bytedance.sdk.openadsdk.component.reward.a.g;
import com.bytedance.sdk.openadsdk.component.reward.a.h;
import com.bytedance.sdk.openadsdk.component.reward.a.j;
import com.bytedance.sdk.openadsdk.component.reward.a.l;
import com.bytedance.sdk.openadsdk.component.reward.a.m;
import com.bytedance.sdk.openadsdk.component.reward.b.b;
import com.bytedance.sdk.openadsdk.core.model.o;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.utils.ad;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public class e {
    private final a a;
    private final com.bytedance.sdk.openadsdk.component.reward.view.b b;

    public e(a a2) {
        this.a = a2;
        this.b = new com.bytedance.sdk.openadsdk.component.reward.view.b(a2);
    }

    private int f() {
        int n2 = this.a.a.as();
        if (n2 <= 5000) {
            int n3;
            if (n2 < 0) {
                return -1;
            }
            if (n2 < 1000) {
                n2 += 1000;
            }
            if ((n3 = com.bytedance.sdk.openadsdk.core.o.d().a(this.a.a.aZ())) <= 5000) {
                if (n3 < 0) {
                    return -1;
                }
                if (n3 < 1000) {
                    n3 += 1000;
                }
                return Math.min((int)n2, (int)n3);
            }
        }
        return -1;
    }

    private void g() {
        if (t.l(this.a.a) && this.a.d) {
            this.a.R.b(true);
            this.a.O.a(true);
        }
    }

    public void a() {
        this.b.a();
    }

    public void a(com.bytedance.sdk.openadsdk.core.b.e e2) {
        this.b.a(e2);
    }

    public void a(boolean bl, boolean bl2, boolean bl3, b b2, int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("showEndCard() called with: isSkip = [");
        stringBuilder.append(bl);
        stringBuilder.append("], force = [");
        stringBuilder.append(bl2);
        stringBuilder.append("], isFromLandingPage = [");
        stringBuilder.append(bl3);
        stringBuilder.append("], mAdType = [");
        stringBuilder.append((Object)b2);
        stringBuilder.append("]");
        com.bytedance.sdk.component.utils.l.b("TTAD.RFEndM", stringBuilder.toString());
        if (!this.a.V.isFinishing()) {
            if (b2 == null) {
                return;
            }
            this.a.T.l();
            if (bl2) {
                this.a.z.set(true);
            }
            if (!(this.a.A.get() || o.g(this.a.a) || o.b(this.a.a) && this.a.z.get() && this.a.B.get())) {
                if (o.b(this.a.a) && bl3) {
                    return;
                }
                if ((o.b(this.a.a) || o.c(this.a.a)) && this.a.R != null) {
                    this.a.R.c(false);
                    b2.p();
                    return;
                }
            }
            if (Build.VERSION.SDK_INT >= 17 && this.a.V.isDestroyed()) {
                return;
            }
            if (this.a.V.isFinishing()) {
                return;
            }
            if (this.a.a.bd()) {
                this.a.V.finish();
                return;
            }
            this.a.G.m();
            this.a.Q.z();
            this.a.v.set(false);
            this.a.w.set(false);
            this.a.N.a();
            j j2 = this.a.R;
            boolean bl4 = !this.a.s && this.a.a.an();
            j2.a(bl4);
            if (this.a.u.getAndSet(true)) {
                return;
            }
            if (t.b(this.a.a)) {
                com.bytedance.sdk.openadsdk.b.c.a(this.a.a, this.a.g, bl, bl2, bl3, this.a.V.isFinishing(), n2);
            }
            if (this.a.V.p() && t.b(this.a.a) && bl) {
                this.a.R.d(true);
            }
            if (t.b(this.a.a)) {
                this.a.R.c(true);
            }
            this.g();
            if (t.k(this.a.a)) {
                return;
            }
            this.a.C.set(bl);
            b2.o();
            if (this.a.a.at()) {
                this.a.R.d(false);
            } else {
                this.a.R.d(t.k(this.a.a));
            }
            this.a.R.c(t.b(this.a.a));
            if (this.a.V.p() && t.b(this.a.a) && bl) {
                this.a.R.d(true);
            }
            this.a.Q.A();
            if (this.a.T.o != null) {
                this.a.T.o.d();
            }
            this.a.T.c();
            if (this.a.J != null) {
                this.a.J.f();
            }
            if (!q.a(this.a.a) && !this.a.Q.H() && (q.a(this.a.a, this.a.Q.p(), this.a.I.d(), this.a.Q.B()) || t.b(this.a.a))) {
                if (!q.b(this.a.a) && !t.b(this.a.a)) {
                    com.bytedance.sdk.component.utils.l.b("TTAD.RFEndM", "TimeTrackLog report Success from Android");
                    this.a.Q.a(true, 0, null);
                }
                this.a.Q.a(0.0f);
                this.a.T.a(0.0f);
                this.a.Q.b(0);
                this.a.Q.I();
                if (this.a.s) {
                    ad.a((View)b2.n, 0);
                    this.a.T.f(8);
                }
                if (t.b(this.a.a)) {
                    int n3 = this.a.a.ar();
                    if (t.k(this.a.a)) {
                        n3 = 1000 * (1 + this.a.a.aq());
                    }
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("showEndCard1: cT=");
                    stringBuilder2.append(n3);
                    com.bytedance.sdk.component.utils.l.b("TTAD.RFEndM", stringBuilder2.toString());
                    if (n3 == -1) {
                        if (t.c(this.a.a)) {
                            b2.x();
                        } else {
                            b2.p();
                        }
                    } else if (n3 >= 0) {
                        if (t.c(this.a.a)) {
                            this.a.X.sendEmptyMessageDelayed(1, (long)n3);
                        } else {
                            this.a.X.sendEmptyMessageDelayed(600, (long)n3);
                        }
                    }
                } else {
                    this.a(b2);
                }
                this.a.X.sendEmptyMessageDelayed(500, 100L);
                this.a.Q.a(this.a.d, true);
                this.a.Q.c(true);
                this.a.T.d(8);
                this.a.T.g();
                this.a.Q.b(true);
                this.a.Q.j().a("prerender_page_show", null);
                return;
            }
            this.d();
        }
    }

    public boolean a(b b2) {
        this.a.t = this.f();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("showEndCard: cT2=");
        stringBuilder.append(this.a.t);
        com.bytedance.sdk.component.utils.l.b("TTAD.RFEndM", stringBuilder.toString());
        if (!this.a.a.d()) {
            if (this.a.t == -1) {
                if (t.c(this.a.a) && this.a.Q.p()) {
                    b2.x();
                } else {
                    b2.p();
                }
            } else if (this.a.t >= 0) {
                Message message = Message.obtain();
                message.what = 700;
                message.arg1 = this.a.t;
                this.a.X.sendMessage(message);
            }
            return true;
        }
        return false;
    }

    public void b() {
        this.b.c();
    }

    public void c() {
        this.b.d();
    }

    public void d() {
        if (!q.b(this.a.a)) {
            com.bytedance.sdk.component.utils.l.b("TTAD.RFEndM", "TimeTrackLog report 408 from backup page");
            this.a.Q.a(false, 408, "end_card_timeout");
        }
        this.a.Q.C();
        this.a.Q.b(8);
        if (this.a.s) {
            ad.a((View)this.a.Y.n, 8);
            this.a.T.f(0);
        }
        this.a.T.d(8);
        if (this.a.a.at()) {
            if (!this.b.a(this.a.G)) {
                this.a.V.finish();
            }
        } else {
            this.b.b();
        }
        this.a.T.g();
        this.a(this.a.Y);
        this.a.R.c(false);
        this.a.L.a(this.a.V.o());
    }

    public boolean e() {
        com.bytedance.sdk.openadsdk.component.reward.view.b b2 = this.b;
        if (b2 != null) {
            return b2.e();
        }
        return false;
    }
}


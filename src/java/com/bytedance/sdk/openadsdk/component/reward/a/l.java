/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.os.Message
 *  android.util.Log
 *  android.view.View
 *  android.view.ViewGroup
 *  android.widget.FrameLayout
 *  com.bykv.vk.openvk.component.video.api.d.c
 *  com.bykv.vk.openvk.component.video.api.d.c$a
 *  com.bytedance.sdk.openadsdk.CacheDirFactory
 *  com.bytedance.sdk.openadsdk.component.reward.b.b
 *  java.io.File
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.component.reward.a;

import android.app.Activity;
import android.content.Context;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bykv.vk.openvk.component.video.api.d.c;
import com.bytedance.sdk.component.utils.x;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.b.d.b.o;
import com.bytedance.sdk.openadsdk.b.g;
import com.bytedance.sdk.openadsdk.component.reward.a.a;
import com.bytedance.sdk.openadsdk.component.reward.a.h;
import com.bytedance.sdk.openadsdk.component.reward.c;
import com.bytedance.sdk.openadsdk.component.reward.e;
import com.bytedance.sdk.openadsdk.core.model.o;
import com.bytedance.sdk.openadsdk.core.model.p;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.core.video.c.b;
import com.bytedance.sdk.openadsdk.utils.ac;
import java.io.File;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public class l {
    protected boolean a = false;
    boolean b = false;
    boolean c;
    final boolean d;
    protected boolean e = false;
    com.bykv.vk.openvk.component.video.api.d.c f;
    private final Activity g;
    private final q h;
    private FrameLayout i;
    private final String j;
    private long k;
    private long l;
    private boolean m;
    private final a n;
    private boolean o;
    private g p;

    public l(a a2) {
        this.n = a2;
        this.g = a2.V;
        this.h = a2.a;
        this.d = a2.f;
        this.j = a2.g;
    }

    private void E() {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.f;
        if (c2 != null) {
            if (c2.l() == null) {
                return;
            }
            this.k = this.f.e();
            if (this.f.l().c() || !this.f.l().b()) {
                this.f.a();
                this.f.c();
                this.a = true;
            }
        }
    }

    private boolean a(long l2, boolean bl) {
        com.bytedance.sdk.component.utils.l.b("TTAD.RFVideoPlayerMag", "playVideo start");
        if (this.f != null && this.h.K() != null) {
            String string = CacheDirFactory.getICacheDir((int)this.h.aK()).a();
            File file = new File(string, this.h.K().n());
            if (file.exists() && file.length() > 0L) {
                this.b = true;
            }
            com.bytedance.sdk.openadsdk.core.video.a.b b2 = q.a(string, this.h);
            b2.b(this.h.Y());
            b2.a(this.i.getWidth());
            b2.b(this.i.getHeight());
            b2.c(this.h.ac());
            b2.a(l2);
            b2.a(bl);
            if (this.n.V.p() && !this.n.J.h() && q.c(this.h)) {
                b2.d = 1;
            }
            return this.f.a((com.bykv.vk.openvk.component.video.api.c.c)b2);
        }
        com.bytedance.sdk.component.utils.l.b("TTAD.RFVideoPlayerMag", "playVideo controller is Empty");
        return false;
    }

    public double A() {
        if (o.c(this.h) && this.h.i() != null) {
            return this.h.i().b();
        }
        com.bykv.vk.openvk.component.video.api.c.b b2 = this.h.K();
        if (b2 != null) {
            double d2 = b2.f();
            double d3 = b2.w();
            Double.isNaN((double)d3);
            return d2 * d3;
        }
        return 0.0;
    }

    public void B() {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.f;
        if (c2 instanceof com.bytedance.sdk.openadsdk.core.video.c.a) {
            ((com.bytedance.sdk.openadsdk.core.video.c.a)c2).F();
        }
    }

    public View C() {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.f;
        if (c2 instanceof com.bytedance.sdk.openadsdk.core.video.c.a) {
            return (View)((com.bytedance.sdk.openadsdk.core.video.c.a)c2).H();
        }
        return null;
    }

    public void D() {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.f;
        if (c2 instanceof com.bytedance.sdk.openadsdk.core.video.c.a) {
            ((com.bytedance.sdk.openadsdk.core.video.c.a)c2).I();
        }
    }

    public g a() {
        return this.p;
    }

    public void a(int n2, int n3) {
        if (this.f != null) {
            o.a a2 = new o.a();
            a2.b(this.k());
            a2.c(this.s());
            a2.a(this.g());
            a2.a(n2);
            a2.b(n3);
            com.bytedance.sdk.openadsdk.b.d.a.a.d(this.f.m(), a2);
        }
    }

    public void a(long l2) {
        this.l = l2;
    }

    public void a(FrameLayout frameLayout, g g2) {
        if (this.m) {
            return;
        }
        this.m = true;
        this.i = frameLayout;
        this.p = g2;
        if (q.c(this.h)) {
            this.f = new com.bytedance.sdk.openadsdk.core.video.c.a((Context)this.g, (ViewGroup)this.i, this.h, g2);
            this.e(this.o);
            return;
        }
        this.f = new c(this.h, g2);
    }

    public void a(c.a a2) {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.f;
        if (c2 != null) {
            c2.a(a2);
        }
    }

    public void a(com.bytedance.sdk.openadsdk.component.reward.b.b b2) {
        if (!(this.n.u.get() || !this.n.e || t.k(this.n.a) || !q.c(this.n.a) && com.bytedance.sdk.openadsdk.core.o.d().l(String.valueOf((int)this.n.o)) == 1 && this.n.J.d())) {
            if (o.c(this.n.a)) {
                return;
            }
            if (!b2.f()) {
                return;
            }
            this.n.X.removeMessages(300);
            Message message = Message.obtain();
            message.what = 300;
            this.n.X.sendMessageDelayed(message, 5000L);
        }
    }

    public void a(b b2) {
        try {
            this.e = false;
            if (this.f()) {
                this.E();
                this.b(b2);
                return;
            }
            if (this.d()) {
                this.n();
                return;
            }
        }
        catch (Throwable throwable) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("onContinue throw Exception :");
            stringBuilder.append(throwable.getMessage());
            com.bytedance.sdk.component.utils.l.e("TTAD.RFVideoPlayerMag", stringBuilder.toString());
        }
    }

    public void a(String string) {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.f;
        if (c2 != null) {
            JSONObject jSONObject = ac.a(this.h, c2.f(), this.f.l());
            com.bytedance.sdk.openadsdk.b.c.a(this.h, this.j, string, this.g(), this.q(), jSONObject, this.p);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("event tag:");
            stringBuilder.append(this.j);
            stringBuilder.append(", TotalPlayDuration=");
            stringBuilder.append(this.s());
            stringBuilder.append(",mBasevideoController.getPct()=");
            stringBuilder.append(this.q());
            com.bytedance.sdk.component.utils.l.b("TTAD.RFVideoPlayerMag", stringBuilder.toString());
        }
        this.D();
    }

    public void a(Map<String, Object> map) {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.f;
        if (c2 != null) {
            c2.a(map);
        }
    }

    public void a(boolean bl) {
        this.a = bl;
    }

    public void a(boolean bl, b b2, boolean bl2) {
        if (bl2 && !bl) {
            if (this.e) {
                return;
            }
            if (this.d()) {
                this.n();
                Log.i((String)"TTAD.RFVideoPlayerMag", (String)"resumeOrRestartVideo: continue play");
                return;
            }
            this.E();
            this.b(b2);
            Log.i((String)"TTAD.RFVideoPlayerMag", (String)"resumeOrRestartVideo: recreate video player & exec play");
        }
    }

    public boolean a(long l2, boolean bl, Map<String, Object> map, com.bytedance.sdk.openadsdk.component.reward.b.b b2) {
        boolean bl2 = this.v();
        boolean bl3 = false;
        if (!bl2) {
            return false;
        }
        if (o.c(this.n.a)) {
            return true;
        }
        if (!bl || !this.w()) {
            this.a(b2);
        }
        try {
            bl3 = this.a(l2, this.n.d);
        }
        catch (Exception exception) {
            Log.e((String)"TTAD.RFVideoPlayerMag", (String)"playVideo: ", (Throwable)exception);
        }
        if (bl3 && !bl) {
            this.n.L.a(map);
        }
        return bl3;
    }

    public void b(long l2) {
        this.k = l2;
    }

    protected void b(b b2) {
        if (this.u() && b2 != null) {
            b2.a(this.i(), true);
        }
    }

    public void b(boolean bl) {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.f;
        if (c2 != null) {
            c2.b(bl);
        }
    }

    public boolean b() {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.f;
        return c2 != null && c2.l() != null && this.f.l().f();
    }

    public com.bykv.vk.openvk.component.video.api.b.a c() {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.f;
        if (c2 != null) {
            if (c2 instanceof c) {
                return ((c)c2).r();
            }
            return c2.m();
        }
        return null;
    }

    public void c(boolean bl) {
        this.c = bl;
    }

    public void d(final boolean bl) {
        this.l();
        com.bytedance.sdk.openadsdk.core.l.b().post(new Runnable(){

            public void run() {
                if (!l.this.c) {
                    if (bl) {
                        com.bytedance.sdk.openadsdk.component.reward.l.a(com.bytedance.sdk.openadsdk.core.o.a()).a(l.this.h.D());
                        return;
                    }
                    e.a(com.bytedance.sdk.openadsdk.core.o.a()).a(l.this.h.D());
                }
            }
        });
    }

    public boolean d() {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.f;
        return c2 != null && c2.l() != null && this.f.l().g();
    }

    public void e(boolean bl) {
        this.o = bl;
        if (!(this.f instanceof com.bytedance.sdk.openadsdk.core.video.c.a)) {
            return;
        }
        if (bl) {
            int n2 = this.h.K().w();
            ((com.bytedance.sdk.openadsdk.core.video.c.a)this.f).b(n2);
            return;
        }
        this.h.K().j(1);
        ((com.bytedance.sdk.openadsdk.core.video.c.a)this.f).b(1);
    }

    public boolean e() {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.f;
        return c2 != null && c2.p();
    }

    public boolean f() {
        return this.a;
    }

    public long g() {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.f;
        if (c2 != null) {
            return c2.e();
        }
        return this.k;
    }

    public long h() {
        return this.l;
    }

    public long i() {
        return this.k;
    }

    public void j() {
        try {
            if (this.b()) {
                this.f.a();
                return;
            }
        }
        catch (Throwable throwable) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("RewardFullVideoPlayerManager onPause throw Exception :");
            stringBuilder.append(throwable.getMessage());
            com.bytedance.sdk.component.utils.l.d(stringBuilder.toString());
        }
    }

    public long k() {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.f;
        if (c2 != null) {
            return c2.f();
        }
        return 0L;
    }

    public void l() {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.f;
        if (c2 == null) {
            return;
        }
        c2.c();
        this.f = null;
    }

    public void m() {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.f;
        if (c2 != null) {
            c2.d();
        }
    }

    public void n() {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.f;
        if (c2 != null) {
            c2.b();
        }
    }

    public void o() {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.f;
        if (c2 != null) {
            c2.a();
        }
    }

    public long p() {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.f;
        if (c2 != null) {
            return c2.h();
        }
        return 0L;
    }

    public int q() {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.f;
        if (c2 != null) {
            return c2.j();
        }
        return 0;
    }

    public int r() {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.f;
        if (c2 != null) {
            return c2.g();
        }
        return 0;
    }

    public long s() {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.f;
        if (c2 != null) {
            return c2.h() + this.f.f();
        }
        return 0L;
    }

    public long t() {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.f;
        if (c2 != null) {
            return c2.h();
        }
        return 0L;
    }

    public boolean u() {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.f;
        if (c2 != null) {
            if (c2.l() != null) {
                com.bykv.vk.openvk.component.video.api.a a2 = this.f.l();
                if (a2.g() || a2.h()) {
                    com.bykv.vk.openvk.component.video.api.d.c c3 = this.f;
                    if (c3 instanceof com.bytedance.sdk.openadsdk.core.video.c.a) {
                        ((com.bytedance.sdk.openadsdk.core.video.c.a)c3).G();
                    }
                    return true;
                }
            } else if (this.f()) {
                this.a(false);
                com.bykv.vk.openvk.component.video.api.d.c c4 = this.f;
                if (c4 instanceof com.bytedance.sdk.openadsdk.core.video.c.a) {
                    ((com.bytedance.sdk.openadsdk.core.video.c.a)c4).G();
                }
                return true;
            }
        }
        return false;
    }

    public boolean v() {
        return this.f != null;
    }

    public boolean w() {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.f;
        return c2 != null && c2.l() == null;
    }

    public boolean x() {
        return this.c;
    }

    public void y() {
        try {
            if (this.b()) {
                this.e = true;
                this.o();
                return;
            }
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("onPause throw Exception :");
            stringBuilder.append(exception.getMessage());
            com.bytedance.sdk.component.utils.l.e("TTAD.RFVideoPlayerMag", stringBuilder.toString());
        }
    }

    public boolean z() {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.f;
        if (c2 != null && c2.l() != null) {
            return this.f.l().a();
        }
        return false;
    }

}


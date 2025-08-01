/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Handler
 *  android.os.Message
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.db.f
 *  com.mbridge.msdk.foundation.db.g
 *  com.mbridge.msdk.foundation.db.h
 *  com.mbridge.msdk.foundation.db.o
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.entity.i
 *  com.mbridge.msdk.reward.adapter.a
 *  com.mbridge.msdk.reward.adapter.c
 *  com.mbridge.msdk.videocommon.d.a
 *  com.mbridge.msdk.videocommon.d.b
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.Collection
 *  java.util.LinkedList
 *  java.util.List
 */
package com.mbridge.msdk.d;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.db.o;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.i;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.reward.adapter.c;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;

public final class a {
    private long a;
    private boolean b = false;
    private LinkedList<i> c = new LinkedList();
    private LinkedList<i> d = new LinkedList();
    private int e = 0;
    private int f = 0;
    private f g;
    private com.mbridge.msdk.videocommon.d.a h;
    private o i;
    private h j;
    private Handler k = new Handler(){

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public final void handleMessage(Message message) {
            a a2;
            a a3 = a2 = a.this;
            synchronized (a3) {
                int n2 = message.what;
                if (n2 != 1) {
                    if (n2 == 2) {
                        a.c(a.this);
                    }
                } else {
                    if (a.this.b) {
                        return;
                    }
                    a a4 = a.this;
                    a.a(a4, a4.a);
                    this.sendMessageDelayed(this.obtainMessage(1), a.this.a);
                }
                return;
            }
        }
    };

    private a() {
    }

    static /* synthetic */ void a(a a2, long l2) {
        LinkedList<i> linkedList = a2.c;
        if (linkedList != null && linkedList.size() > 0 && a2.e != 0 && a2.c.size() > a2.e) {
            return;
        }
        LinkedList<i> linkedList2 = a2.d;
        if (linkedList2 != null && linkedList2.size() > 0 && a2.f != 0 && a2.d.size() != a2.f) {
            return;
        }
        a2.f = 0;
        a2.e = 0;
        Handler handler = a2.k;
        handler.sendMessage(handler.obtainMessage(2));
    }

    private void a(String string, String string2, boolean bl) {
        Context context;
        block3 : {
            try {
                context = b.d().g();
                if (context != null) break block3;
                return;
            }
            catch (Exception exception) {
                aa.b("LoopTimer", exception.getMessage(), exception);
                return;
            }
        }
        final c c2 = new c(context, string, string2);
        c2.b(bl);
        c2.a(new com.mbridge.msdk.reward.adapter.a(){

            public final void a(String string) {
                a.this.k.sendMessage(a.this.k.obtainMessage(2));
                c2.a(null);
            }

            public final void a(List<CampaignEx> list) {
            }

            public final void a(List<CampaignEx> list, String string) {
                a.this.k.sendMessage(a.this.k.obtainMessage(2));
                c2.a(null);
            }
        });
        c2.a(1, 8000, false);
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private boolean a(i i2) {
        void var4_13;
        boolean bl;
        block11 : {
            block10 : {
                int n2;
                bl = false;
                if (i2 == null) return bl;
                if (TextUtils.isEmpty((CharSequence)i2.a())) {
                    return false;
                }
                String string = i2.a();
                if (this.g == null) return true;
                long l2 = 0L;
                com.mbridge.msdk.videocommon.d.a a2 = this.h;
                if (a2 != null) {
                    l2 = a2.f();
                }
                if ((n2 = this.g.a(string, l2)) != -1) {
                    if (n2 == 1) return true;
                    break block10;
                }
                if (TextUtils.isEmpty((CharSequence)string)) break block10;
                LinkedList<i> linkedList = this.c;
                if (linkedList != null && linkedList.contains((Object)string)) {
                    this.c.remove((Object)string);
                } else {
                    LinkedList<i> linkedList2 = this.d;
                    if (linkedList2 != null && linkedList2.contains((Object)string)) {
                        this.d.remove((Object)string);
                    }
                }
                o o2 = this.i;
                if (o2 == null) break block10;
                o2.a(string);
            }
            try {
                Handler handler = this.k;
                handler.sendMessage(handler.obtainMessage(2));
                return false;
            }
            catch (Throwable throwable) {
                bl = false;
            }
            break block11;
            catch (Throwable throwable) {
                bl = true;
            }
        }
        aa.b("LoopTimer", var4_13.getMessage(), (Throwable)var4_13);
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static /* synthetic */ void c(a a2) {
        try {
            LinkedList<i> linkedList = a2.c;
            if (linkedList != null && linkedList.size() > 0 && a2.e < a2.c.size()) {
                i i2 = (i)a2.c.get(a2.e);
                a2.e = 1 + a2.e;
                if (!a2.a(i2)) return;
                a2.a(i2.b(), i2.a(), false);
                return;
            }
            LinkedList<i> linkedList2 = a2.d;
            if (linkedList2 == null) return;
            if (linkedList2.size() <= 0) return;
            if (a2.f >= a2.d.size()) return;
            i i3 = (i)a2.d.get(a2.f);
            a2.f = 1 + a2.f;
            if (!a2.a(i3)) return;
            a2.a(i3.b(), i3.a(), true);
            return;
        }
        catch (Throwable throwable) {
            aa.b("LoopTimer", throwable.getMessage(), throwable);
        }
    }

    public final void a(long l2) {
        List list;
        List list2;
        if (this.j == null) {
            this.j = h.a((Context)b.d().g());
        }
        if (this.i == null) {
            this.i = o.a((g)this.j);
        }
        if ((list = this.i.a(287)) != null) {
            this.d.addAll((Collection)list);
            for (i i2 : list) {
                this.b(i2.b(), i2.a());
            }
        }
        if ((list2 = this.i.a(94)) != null) {
            this.c.addAll((Collection)list2);
            for (i i3 : list2) {
                this.a(i3.b(), i3.a());
            }
        }
        if (this.g == null) {
            this.g = f.a((g)this.j);
        }
        if (this.h == null) {
            this.h = com.mbridge.msdk.videocommon.d.b.a().b();
        }
        this.a = l2;
        this.b = false;
        Handler handler = this.k;
        handler.sendMessageDelayed(handler.obtainMessage(1), this.a);
    }

    public final void a(String string, String string2) {
        if (!this.c.contains((Object)string2)) {
            this.c.add((Object)new i(string, string2, 94));
            o o2 = this.i;
            if (o2 != null) {
                o2.a(string, string2, 94);
            }
        }
    }

    public final void b(String string, String string2) {
        if (!this.d.contains((Object)string2)) {
            this.d.add((Object)new i(string, string2, 287));
            o o2 = this.i;
            if (o2 != null) {
                o2.a(string, string2, 287);
            }
        }
    }

    static final class a {
        static a a = new a();
    }

}


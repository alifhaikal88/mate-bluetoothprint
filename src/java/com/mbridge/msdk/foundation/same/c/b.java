/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.os.Bundle
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.Message
 *  com.mbridge.msdk.MBridgeConstans
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.foundation.controller.b
 *  com.mbridge.msdk.foundation.same.a.a
 *  com.mbridge.msdk.foundation.same.a.c
 *  com.mbridge.msdk.foundation.same.e.a
 *  com.mbridge.msdk.foundation.same.e.b
 *  com.mbridge.msdk.foundation.same.f.b
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.mbridge.msdk.foundation.tools.ae
 *  java.io.File
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.Runtime
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.Collection
 *  java.util.LinkedHashMap
 *  java.util.LinkedList
 *  java.util.List
 */
package com.mbridge.msdk.foundation.same.c;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.c.a;
import com.mbridge.msdk.foundation.same.c.c;
import com.mbridge.msdk.foundation.same.c.d;
import com.mbridge.msdk.foundation.same.c.e;
import com.mbridge.msdk.foundation.same.c.g;
import com.mbridge.msdk.foundation.same.c.h;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ae;
import com.mbridge.msdk.foundation.tools.af;
import java.io.File;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;

public final class b {
    private static b a;
    private com.mbridge.msdk.foundation.same.e.b b;
    private com.mbridge.msdk.foundation.same.a.c<String, Bitmap> c;
    private LinkedHashMap<String, List<c>> d = new LinkedHashMap();
    private Handler e = new Handler(Looper.getMainLooper()){

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public final void handleMessage(Message message) {
            try {
                int n2 = message.what;
                if (n2 == 1) {
                    String string2 = message.getData().getString("message_key");
                    Bitmap bitmap = a.a(message.getData().getString("message_bitmap"));
                    b.this.a(string2, bitmap);
                    LinkedList linkedList = (LinkedList)b.this.d.get((Object)string2);
                    if (linkedList != null) {
                        for (c c2 : linkedList) {
                            if (c2 == null) continue;
                            c2.onSuccessLoad(bitmap, string2);
                        }
                    }
                    b.this.d.remove((Object)string2);
                    return;
                }
                if (message.what != 2) return;
                String string3 = message.getData().getString("message_key");
                String string4 = message.getData().getString("message_message");
                LinkedList linkedList = (LinkedList)b.this.d.get((Object)string3);
                if (linkedList != null) {
                    for (c c3 : linkedList) {
                        if (c3 == null) continue;
                        c3.onFailedLoad(string4, string3);
                    }
                }
                b.this.d.remove((Object)string3);
                return;
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
    };

    private b(Context context) {
        this.b = new com.mbridge.msdk.foundation.same.e.b(context);
        com.mbridge.msdk.c.c c2 = com.mbridge.msdk.c.d.a().g(com.mbridge.msdk.foundation.controller.b.d().h());
        int n2 = 10;
        int n3 = c2 != null ? c2.z() : 10;
        if (n3 > 0) {
            n2 = n3;
        }
        this.c = new com.mbridge.msdk.foundation.same.a.a((int)Runtime.getRuntime().maxMemory() / n2);
    }

    public static b a(Context context) {
        if (a == null) {
            a = new b(context);
        }
        return a;
    }

    private e a(String string2, String string3, String string4, boolean bl, boolean bl2) {
        e.a a2 = new e.a(){

            @Override
            public final void a(String string2, String string3) {
                Message message = b.this.e.obtainMessage();
                message.what = 1;
                Bundle bundle = new Bundle();
                bundle.putString("message_key", string2);
                bundle.putString("message_bitmap", string3);
                message.setData(bundle);
                b.this.e.sendMessage(message);
            }

            @Override
            public final void b(String string2, String string3) {
                Message message = b.this.e.obtainMessage();
                message.what = 2;
                Bundle bundle = new Bundle();
                bundle.putString("message_key", string2);
                bundle.putString("message_message", string3);
                message.setData(bundle);
                b.this.e.sendMessage(message);
            }
        };
        e e2 = new e(string2, string3, string4);
        e2.a(bl);
        e2.a(a2);
        return e2;
    }

    static /* synthetic */ void a(b b2, final String string2, final Bitmap bitmap, final c c2) {
        if (MBridgeConstans.DEBUG) {
            aa.a((String)"ImageLoader", (String)"handler image load success event");
        }
        if (c2 == null) {
            return;
        }
        b2.e.post(new Runnable(){

            public final void run() {
                c c22 = c2;
                if (c22 != null) {
                    c22.onSuccessLoad(bitmap, string2);
                }
            }
        });
    }

    static /* synthetic */ void a(b b2, final String string2, final String string3, final c c2) {
        if (MBridgeConstans.DEBUG) {
            aa.a((String)"ImageLoader", (String)"handler image load failed event");
        }
        if (c2 == null) {
            return;
        }
        b2.e.post(new Runnable(){

            public final void run() {
                c c22 = c2;
                if (c22 != null) {
                    c22.onFailedLoad(string3, string2);
                }
            }
        });
    }

    static /* synthetic */ void a(b b2, final String string2, String string3, String string4, boolean bl, boolean bl2, final c c2, final h h2) {
        if (!b2.d.containsKey((Object)string3)) {
            LinkedList linkedList = new LinkedList();
            linkedList.add((Object)c2);
            b2.d.put((Object)string3, (Object)linkedList);
            e.a a2 = new e.a(){

                /*
                 * Enabled aggressive block sorting
                 * Enabled unnecessary exception pruning
                 * Enabled aggressive exception aggregation
                 */
                @Override
                public final void a(String string22, String string3) {
                    Bitmap bitmap = a.a(string3);
                    if (bitmap != null && !bitmap.isRecycled()) {
                        h h22 = h2;
                        if (h22 == null) {
                            b.a(b.this, string2, bitmap, c2);
                            return;
                        }
                        try {
                            Bitmap bitmap2 = h22.a(bitmap);
                            if (bitmap2 != null) {
                                b.a(b.this, string2, bitmap2, c2);
                                return;
                            }
                            b.a(b.this, string2, "bitmap transform failed", c2);
                            return;
                        }
                        catch (Exception exception) {
                            b.a(b.this, string2, "bitmap transform failed", c2);
                            return;
                        }
                    }
                    b.a(b.this, string2, "bitmap file not found", c2);
                }

                @Override
                public final void b(String string22, String string3) {
                    b.a(b.this, string2, string3, c2);
                }
            };
            e e2 = new e(string2, string3, string4, h2);
            e2.a(bl);
            e2.a(a2);
            com.mbridge.msdk.foundation.same.f.b.e().execute((Runnable)e2);
            return;
        }
        LinkedList linkedList = (LinkedList)b2.d.get((Object)string3);
        if (linkedList != null && !linkedList.contains((Object)c2)) {
            linkedList.add((Object)c2);
        }
    }

    private void a(String string2, String string3, String string4, boolean bl, boolean bl2, c c2) {
        if (!this.d.containsKey((Object)string3)) {
            LinkedList linkedList = new LinkedList();
            linkedList.add((Object)c2);
            this.d.put((Object)string3, (Object)linkedList);
            e e2 = this.a(string2, string3, string4, bl, bl2);
            this.b.a((com.mbridge.msdk.foundation.same.e.a)e2);
            return;
        }
        LinkedList linkedList = (LinkedList)this.d.get((Object)string3);
        if (linkedList != null && !linkedList.contains((Object)c2)) {
            linkedList.add((Object)c2);
        }
    }

    public static void b() {
        if (g.b()) {
            return;
        }
        a.c();
    }

    private Bitmap d(String string2) {
        return (Bitmap)this.c.b((Object)string2);
    }

    public final Bitmap a(String string2) {
        Bitmap bitmap;
        if (af.a(string2)) {
            return null;
        }
        if (g.b()) {
            return d.a.a().a(string2);
        }
        String string3 = ae.a((String)string2);
        File file = new File(string3);
        if (this.d(string2) != null) {
            return this.d(string2);
        }
        if (file.exists() && (bitmap = a.a(string3)) != null) {
            this.a(string2, bitmap);
            return bitmap;
        }
        return null;
    }

    public final void a() {
        if (g.b()) {
            return;
        }
        this.c.b();
        LinkedHashMap<String, List<c>> linkedHashMap = this.d;
        if (linkedHashMap != null) {
            linkedHashMap.clear();
        }
    }

    public final void a(String string2, Bitmap bitmap) {
        if (this.d(string2) == null && bitmap != null) {
            this.c.a((Object)string2, (Object)bitmap);
        }
    }

    public final void a(String string2, c c2) {
        if (g.b()) {
            d.a.a().a(string2, null, c2);
            return;
        }
        final String string3 = ae.a((String)string2);
        if (g.a()) {
            if (!af.a(string2) && !af.a(string2)) {
                if (af.a(string3)) {
                    return;
                }
                if (g.b()) {
                    d.a.a().a(string2, null, c2);
                    return;
                }
                Runnable runnable = new Runnable(null, string2, c2, string2, false){
                    final /* synthetic */ h b;
                    final /* synthetic */ String c;
                    final /* synthetic */ c d;
                    final /* synthetic */ String e;
                    final /* synthetic */ boolean f;
                    {
                        this.b = h2;
                        this.c = string32;
                        this.d = c2;
                        this.e = string4;
                        this.f = bl;
                    }

                    /*
                     * Enabled aggressive block sorting
                     * Enabled unnecessary exception pruning
                     * Enabled aggressive exception aggregation
                     */
                    public final void run() {
                        if (!new File(string3).exists()) {
                            b.a(b.this, this.c, this.e, string3, false, this.f, this.d, this.b);
                            return;
                        }
                        Bitmap bitmap = a.a(string3);
                        if (bitmap != null && !bitmap.isRecycled()) {
                            h h2 = this.b;
                            if (h2 == null) {
                                b.a(b.this, this.c, bitmap, this.d);
                                return;
                            }
                            try {
                                Bitmap bitmap2 = h2.a(bitmap);
                                if (bitmap2 != null) {
                                    b.a(b.this, this.c, bitmap2, this.d);
                                    return;
                                }
                                b.a(b.this, this.c, "image transform failed", this.d);
                                return;
                            }
                            catch (Exception exception) {
                                b.a(b.this, this.c, "image transform failed", this.d);
                                return;
                            }
                        }
                        b.a(b.this, this.c, this.e, string3, true, this.f, this.d, this.b);
                    }
                };
                g.c().execute(runnable);
                return;
            }
        } else if (!af.a(string2) && !af.a(string2)) {
            if (af.a(string3)) {
                return;
            }
            if (g.b()) {
                d.a.a().a(string2, null, c2);
                return;
            }
            File file = new File(string3);
            Bitmap bitmap = this.d(string2);
            if (bitmap != null && !bitmap.isRecycled()) {
                c2.onSuccessLoad(bitmap, string2);
                return;
            }
            if (file.exists()) {
                Bitmap bitmap2 = a.a(string3);
                if (bitmap2 != null && !bitmap2.isRecycled()) {
                    this.a(string2, bitmap2);
                    c2.onSuccessLoad(bitmap2, string2);
                    return;
                }
                this.a(string2, string2, string3, true, false, c2);
                return;
            }
            this.a(string2, string2, string3, false, false, c2);
        }
    }

    public final boolean b(String string2) {
        if (af.a(string2)) {
            return false;
        }
        if (g.b()) {
            return d.a.a().b(string2);
        }
        File file = new File(ae.a((String)string2));
        if (this.d(string2) != null) {
            return true;
        }
        return file.exists();
    }

    public final void c() {
        if (g.b()) {
            return;
        }
        com.mbridge.msdk.foundation.same.a.c<String, Bitmap> c2 = this.c;
        if (c2 != null) {
            c2.b();
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void c(String string2) {
        if (g.b()) {
            return;
        }
        com.mbridge.msdk.foundation.same.a.c<String, Bitmap> c2 = this.c;
        if (c2 == null) return;
        try {
            if (!c2.a().contains((Object)string2)) return;
            this.c.a((Object)string2);
            return;
        }
        catch (Throwable throwable) {
            aa.d((String)"ImageLoader", (String)throwable.getMessage());
        }
    }

}


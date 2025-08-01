/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentValues
 *  android.content.Context
 *  android.database.Cursor
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.MessageQueue
 *  android.os.MessageQueue$IdleHandler
 *  com.bytedance.sdk.component.adexpress.a.a.a
 *  com.bytedance.sdk.component.adexpress.a.a.b
 *  com.bytedance.sdk.component.adexpress.a.a.c
 *  com.bytedance.sdk.component.adexpress.a.a.d
 *  com.bytedance.sdk.component.adexpress.a.c.a
 *  com.bytedance.sdk.component.adexpress.d.e
 *  com.bytedance.sdk.component.f.a
 *  com.bytedance.sdk.component.widget.a.a
 *  com.bytedance.sdk.component.widget.a.b
 *  com.bytedance.sdk.openadsdk.core.g
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.core.widget.a.b
 *  com.bytedance.sdk.openadsdk.j.b
 *  com.bytedance.sdk.openadsdk.multipro.a.a
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.List
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import com.bytedance.sdk.component.adexpress.a.a.d;
import com.bytedance.sdk.component.adexpress.d.e;
import com.bytedance.sdk.component.f.b.a;
import com.bytedance.sdk.openadsdk.core.g;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.l;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.j.b;
import com.bytedance.sdk.openadsdk.k.c;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public class j {
    public static void a() {
        com.bytedance.sdk.component.adexpress.a.a.a.a().a(new com.bytedance.sdk.component.adexpress.a.a.b(){

            public int a(String string, ContentValues contentValues, String string2, String[] arrstring) {
                return com.bytedance.sdk.openadsdk.multipro.a.a.a((Context)o.a(), (String)string, (ContentValues)contentValues, (String)string2, (String[])arrstring);
            }

            public int a(String string, String string2, String[] arrstring) {
                return com.bytedance.sdk.openadsdk.multipro.a.a.a((Context)o.a(), (String)string, (String)string2, (String[])arrstring);
            }

            public Cursor a(String string, String[] arrstring, String string2, String[] arrstring2, String string3, String string4, String string5) {
                return new com.bytedance.sdk.openadsdk.multipro.aidl.c((Map<String, List<String>>)com.bytedance.sdk.openadsdk.multipro.a.a.a((Context)o.a(), (String)string, (String[])arrstring, (String)string2, (String[])arrstring2, (String)string3, (String)string4, (String)string5));
            }

            public void a(String string, ContentValues contentValues) {
                com.bytedance.sdk.openadsdk.multipro.a.a.a((Context)o.a(), (String)string, (ContentValues)contentValues);
            }
        });
        com.bytedance.sdk.component.adexpress.a.a.a.a().a(new com.bytedance.sdk.component.adexpress.a.a.c(){

            private void a(MessageQueue messageQueue) {
                if (messageQueue != null) {
                    messageQueue.addIdleHandler(new MessageQueue.IdleHandler(){

                        public boolean queueIdle() {
                            com.bytedance.sdk.openadsdk.core.widget.a.b.b().c();
                            return false;
                        }
                    });
                }
            }

            public int a() {
                if (o.d() == null) {
                    return 0;
                }
                return o.d().d();
            }

            public Context b() {
                return o.a();
            }

            public Handler c() {
                return l.c();
            }

            public void d() {
                if (o.d().Y() != 0) {
                    if (o.d().Z() == 0) {
                        return;
                    }
                    e.a().a(o.d().Y());
                    final MessageQueue[] arrmessageQueue = new MessageQueue[1];
                    if (Build.VERSION.SDK_INT >= 23) {
                        arrmessageQueue[0] = l.c().getLooper().getQueue();
                        this.a(arrmessageQueue[0]);
                        return;
                    }
                    if (Looper.getMainLooper() == Looper.myLooper()) {
                        arrmessageQueue[0] = Looper.myQueue();
                        this.a(arrmessageQueue[0]);
                        return;
                    }
                    new Handler(Looper.getMainLooper()).post(new Runnable(){

                        public void run() {
                            arrmessageQueue[0] = Looper.myQueue();
                            2.this.a(arrmessageQueue[0]);
                        }
                    });
                }
            }

            public com.bytedance.sdk.component.adexpress.a.c.a e() {
                return o.c().a();
            }

            public a f() {
                return c.a().b().d();
            }

            public com.bytedance.sdk.component.f.b.b g() {
                return c.a().b().c();
            }

            public String h() {
                return h.b().d();
            }

            public int i() {
                return 1;
            }

            public int j() {
                return o.d().Y();
            }

            public int k() {
                return 0;
            }

        });
        com.bytedance.sdk.component.adexpress.a.a.a.a().a(new d(){

            public void a(int n2) {
                Object t2 = com.bytedance.sdk.openadsdk.j.a.b.b().b(n2).f(g.a((int)n2));
                b.a().a(t2);
            }

            public void a(int n2, String string) {
                Object t2 = com.bytedance.sdk.openadsdk.j.a.b.b().b(n2).f(string);
                b.a().b(t2);
            }
        });
        com.bytedance.sdk.component.widget.a.a.a().a(new com.bytedance.sdk.component.widget.a.b(){

            public void a(com.bytedance.sdk.component.widget.b.a a2, String string, String string2, JSONObject jSONObject, long l2) {
                q q2 = q.b();
                q2.q(a2.a());
                q2.s(a2.b());
                q2.q(a2.c());
                com.bytedance.sdk.openadsdk.b.c.b(q2, string, string2, jSONObject, l2);
            }
        });
    }

}


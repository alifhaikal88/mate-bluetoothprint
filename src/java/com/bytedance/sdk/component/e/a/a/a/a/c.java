/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.e.a.a.a.c
 *  com.bytedance.sdk.component.e.a.d.a
 *  com.bytedance.sdk.component.e.a.g.a
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Iterator
 *  java.util.List
 *  org.json.JSONObject
 */
package com.bytedance.sdk.component.e.a.a.a.a;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.e.a.d.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

public abstract class c {
    private final Context a;
    protected final List<a> b = new ArrayList();
    private boolean c = false;
    private Runnable d = new Runnable(){

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public void run() {
            ArrayList arrayList;
            c c2;
            c c3 = c2 = c.this;
            synchronized (c3) {
                arrayList = new ArrayList(c.this.b);
                c.this.b.clear();
                c.this.c = false;
            }
            c.this.d((List<a>)arrayList);
        }
    };

    public c(Context context) {
        this.a = context;
    }

    private void a() {
        if (!this.c) {
            com.bytedance.sdk.component.e.a.g.a.a().postDelayed(this.d, (long)com.bytedance.sdk.component.e.a.g.a.b());
            this.c = true;
        }
    }

    public void a(a a2) {
        c c2 = this;
        synchronized (c2) {
            if (a2.g() != null && !TextUtils.isEmpty((CharSequence)a2.c())) {
                this.b.add((Object)a2);
                this.a();
            }
            return;
        }
    }

    public abstract String b();

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected void c(List<String> list) {
        if (list == null) return;
        {
            if (list.isEmpty()) {
                return;
            }
            try {
                Iterator iterator = this.b.iterator();
                while (iterator.hasNext()) {
                    String string;
                    a a2 = (a)iterator.next();
                    if (a2 == null || TextUtils.isEmpty((CharSequence)(string = a2.c())) || !list.contains((Object)string)) continue;
                    iterator.remove();
                }
                return;
            }
            catch (Throwable throwable) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.b());
                stringBuilder.append("deleteMemList: ");
                stringBuilder.append(throwable.getMessage());
                com.bytedance.sdk.component.e.a.c.c.b("DBInsertMemRepo", stringBuilder.toString());
            }
        }
    }

    public void d(List<a> list) {
        com.bytedance.sdk.component.e.a.a.a.c.a((Context)this.f(), (String)this.b(), list);
    }

    public Context f() {
        return this.a;
    }

}


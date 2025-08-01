/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.util.SparseArray
 *  android.view.GestureDetector
 *  android.view.GestureDetector$OnGestureListener
 *  android.view.GestureDetector$SimpleOnGestureListener
 *  android.view.MotionEvent
 *  android.view.View
 *  com.bytedance.sdk.openadsdk.core.b.c
 *  com.bytedance.sdk.openadsdk.core.b.c$a
 *  com.bytedance.sdk.openadsdk.core.b.f
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.b.c;
import com.bytedance.sdk.openadsdk.core.b.f;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.model.i;
import com.bytedance.sdk.openadsdk.utils.ad;

public class o
extends GestureDetector {
    private final a a;
    private final f b;

    public o(Context context) {
        this(context, new a());
    }

    public o(Context context, a a2) {
        super(context, (GestureDetector.OnGestureListener)a2);
        this.a = a2;
        this.b = new f();
        this.setIsLongpressEnabled(false);
    }

    public i a(Context context, View view, View view2) {
        if (this.b == null) {
            return new i.a().a();
        }
        i.a a2 = new i.a().f(this.b.a).e(this.b.b).d(this.b.c).c(this.b.d).b(this.b.e).a(this.b.f).b(ad.a(view)).a(ad.a(view2)).c(ad.c(view)).d(ad.c(view2)).d(this.b.g).e(this.b.h).f(this.b.i).a((SparseArray<c.a>)this.b.l);
        int n2 = h.b().a() ? 1 : 2;
        return a2.b(n2).a("vessel").a(ad.e(context)).c(ad.g(context)).b(ad.f(context)).a();
    }

    void a() {
        this.a.a();
    }

    public boolean b() {
        return this.a.b();
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.b.a(motionEvent);
        return super.onTouchEvent(motionEvent);
    }

    static class a
    extends GestureDetector.SimpleOnGestureListener {
        boolean a = false;

        a() {
        }

        void a() {
            this.a = false;
        }

        boolean b() {
            return this.a;
        }

        public boolean onSingleTapUp(MotionEvent motionEvent) {
            this.a = true;
            return super.onSingleTapUp(motionEvent);
        }
    }

}


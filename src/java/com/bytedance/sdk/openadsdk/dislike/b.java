/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  com.bytedance.sdk.openadsdk.FilterWord
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.List
 */
package com.bytedance.sdk.openadsdk.dislike;

import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.t;
import com.bytedance.sdk.openadsdk.dislike.c;
import com.bytedance.sdk.openadsdk.dislike.e;
import java.util.List;

public class b
implements t {
    public e a;
    private final Context b;
    private c c;
    private boolean d;
    private t.a e;

    public b(Context context, String string, List<FilterWord> list, String string2) {
        if (!(context instanceof Activity)) {
            l.d("Dislike Initialization must use activity, please pass in TTAdManager.createAdNative(activity)");
        }
        this.b = context;
        this.a(string, list, string2);
    }

    private void a(String string, List<FilterWord> list, String string2) {
        e e2;
        this.c = new c(this.b, string, list);
        this.a = e2 = new e(this.b);
        e2.a(string, string2);
        this.a.a(new e.a(){

            @Override
            public void a() {
            }

            @Override
            public void a(int n2, FilterWord filterWord) {
                if (b.this.e != null) {
                    b.this.e.a(n2, filterWord.getName());
                }
                if (b.this.e != null) {
                    b.this.e.a();
                }
            }

            @Override
            public void b() {
            }

            @Override
            public void c() {
                b.this.a();
            }

            @Override
            public void d() {
                b.this.a();
            }
        });
        this.c.a(new c.a(){

            @Override
            public void a() {
                b.this.a(true);
                if (b.this.c != null && b.this.c.isShowing()) {
                    b.this.c.dismiss();
                }
                b.this.c();
            }

            @Override
            public void a(int n2, FilterWord filterWord) {
                try {
                    if (!filterWord.hasSecondOptions() && b.this.e != null) {
                        b.this.e.a(n2, filterWord.getName());
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("onDislikeSelected: ");
                    stringBuilder.append(n2);
                    stringBuilder.append(", ");
                    stringBuilder.append(filterWord.getName());
                    l.e("TTAdDislikeImpl", stringBuilder.toString());
                    return;
                }
                catch (Throwable throwable) {
                    l.c("TTAdDislikeImpl", "dislike callback selected error: ", throwable);
                    return;
                }
            }

            @Override
            public void b() {
                l.b("TTAdDislikeImpl", "onDislikeShow: ");
            }

            @Override
            public void c() {
                l.e("TTAdDislikeImpl", "onDislikeDismiss: ");
                try {
                    if (b.this.e != null) {
                        b.this.e.a();
                        return;
                    }
                }
                catch (Throwable throwable) {
                    l.c("TTAdDislikeImpl", "dislike callback cancel error: ", throwable);
                }
            }

            @Override
            public void d() {
                l.e("TTAdDislikeImpl", "onDislikeOptionBack: ");
            }
        });
    }

    private void c() {
        Context context = this.b;
        if (!(context instanceof Activity)) {
            return;
        }
        if (true ^ ((Activity)context).isFinishing() && !this.a.isShowing()) {
            this.a.show();
        }
    }

    @Override
    public void a() {
        Context context = this.b;
        boolean bl = context instanceof Activity && !((Activity)context).isFinishing();
        if (bl && !this.c.isShowing()) {
            this.c.show();
        }
    }

    @Override
    public void a(t.a a2) {
        this.e = a2;
    }

    public void a(String string) {
        c c2 = this.c;
        if (c2 != null) {
            c2.a(string);
        }
    }

    public void a(String string, List<FilterWord> list) {
        this.c.a(string, list);
    }

    public void a(boolean bl) {
        this.d = bl;
    }

    public boolean b() {
        return this.d;
    }

}


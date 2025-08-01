/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.webkit.WebView
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  com.ironsource.sdk.c.f
 *  com.ironsource.sdk.utils.Logger
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  org.json.JSONObject
 */
package com.ironsource.sdk.c;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.ironsource.sdk.a;
import com.ironsource.sdk.c.d;
import com.ironsource.sdk.c.f;
import com.ironsource.sdk.utils.Logger;
import org.json.JSONObject;

public final class b
extends FrameLayout
implements f {
    public d a;

    public b(d d2, Context context) {
        super(context);
        this.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(d2.d.a, d2.d.b));
        this.a = d2;
        this.addView((View)d2.b);
    }

    public final WebView a() {
        return this.a.b;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(String string, String string2) {
        b b2 = this;
        synchronized (b2) {
            d d2 = this.a;
            if (d2 != null && d2.c != null && this.a.b != null) {
                com.ironsource.sdk.b.b b3 = this.a.c;
                if (b3.a != null && b3.b != null) {
                    b3.a("containerWasRemoved", b3.a());
                }
                com.ironsource.environment.thread.a.a.a(new Runnable(this, string, string2){
                    private /* synthetic */ String a;
                    private /* synthetic */ String b;
                    private /* synthetic */ b c;
                    {
                        this.c = b2;
                        this.a = string;
                        this.b = string2;
                    }

                    public final void run() {
                        b b2 = this.c;
                        b2.removeView((View)b.a((b)b2).b);
                        this.c.a.a(this.a, this.b);
                        this.c.a = null;
                    }
                });
                return;
            }
            return;
        }
    }

    public final void a(String string, String string2, String string3) {
        d d2 = this.a;
        if (d2 == null) {
            return;
        }
        d2.a(string, string2, string3);
    }

    public final void a(JSONObject jSONObject, String string, String string2) {
        this.a.a(jSONObject, string, string2);
    }

    public final void b(JSONObject jSONObject, String string, String string2) {
        this.a.b(jSONObject, string, string2);
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    protected final void onVisibilityChanged(View view, int n2) {
        StringBuilder stringBuilder = new StringBuilder("onVisibilityChanged: ");
        stringBuilder.append(n2);
        Logger.i((String)"IronSourceAdContainer", (String)stringBuilder.toString());
        d d2 = this.a;
        if (d2 == null) {
            return;
        }
        try {
            d2.c.a("isVisible", n2, this.isShown());
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    protected final void onWindowVisibilityChanged(int n2) {
        StringBuilder stringBuilder = new StringBuilder("onWindowVisibilityChanged: ");
        stringBuilder.append(n2);
        Logger.i((String)"IronSourceAdContainer", (String)stringBuilder.toString());
        d d2 = this.a;
        if (d2 == null) {
            return;
        }
        try {
            d2.c.a("isWindowVisible", n2, this.isShown());
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

}


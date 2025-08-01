/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.foundation.c.a
 *  com.mbridge.msdk.foundation.c.a.a
 *  com.mbridge.msdk.foundation.c.a.a$a
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.same.report.q
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.mbridge.msdk.widget.FeedBackButton
 *  com.mbridge.msdk.widget.dialog.MBFeedBackDialog
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.ref.WeakReference
 *  java.util.concurrent.ConcurrentHashMap
 *  org.json.JSONArray
 */
package com.mbridge.msdk.foundation.c;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.mbridge.msdk.c.c;
import com.mbridge.msdk.c.d;
import com.mbridge.msdk.foundation.c.a.a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.widget.FeedBackButton;
import com.mbridge.msdk.widget.dialog.MBFeedBackDialog;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

public final class b {
    public static int a = -2;
    public static int b = -2;
    public static volatile boolean c;
    private final ConcurrentHashMap<String, com.mbridge.msdk.foundation.c.a.a> d = new ConcurrentHashMap();
    private final RelativeLayout.LayoutParams e = new RelativeLayout.LayoutParams(a, b);
    private c f;

    private b() {
    }

    public static b a() {
        return a.a;
    }

    private boolean a(Context context, MBFeedBackDialog mBFeedBackDialog) {
        Activity activity = this.a(context);
        if (activity != null && mBFeedBackDialog != null) {
            if (Build.VERSION.SDK_INT >= 17 && activity.isDestroyed()) {
                return false;
            }
            try {
                if (!mBFeedBackDialog.isShowing() && !activity.isFinishing()) {
                    mBFeedBackDialog.show();
                    return true;
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        return false;
    }

    private com.mbridge.msdk.foundation.c.a.a d(String string2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            string2 = com.mbridge.msdk.foundation.controller.b.d().h();
        }
        if (this.d.containsKey((Object)string2)) {
            return (com.mbridge.msdk.foundation.c.a.a)this.d.get((Object)string2);
        }
        return null;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public final Activity a(Context context) {
        Activity activity2;
        Activity activity;
        block5 : {
            Activity activity3;
            block6 : {
                void var4_11;
                block7 : {
                    Context context2 = com.mbridge.msdk.foundation.controller.b.d().c();
                    activity = null;
                    activity2 = context2 instanceof Activity ? (Activity)context2 : null;
                    try {
                        WeakReference<Activity> weakReference;
                        if (context instanceof Activity && (Build.VERSION.SDK_INT < 17 || !((Activity)context).isDestroyed())) {
                            activity2 = (Activity)context;
                        }
                        if ((weakReference = com.mbridge.msdk.foundation.controller.b.d().a()) == null || (activity3 = (Activity)weakReference.get()) == null || activity3.isFinishing() || Build.VERSION.SDK_INT >= 17 && activity3.isDestroyed()) break block5;
                        break block6;
                    }
                    catch (Exception exception) {
                        activity = activity2;
                        break block7;
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                }
                var4_11.printStackTrace();
                return activity;
            }
            activity2 = activity3;
        }
        activity = null;
        if (activity2 == null) return activity;
        boolean bl = activity2.isFinishing();
        activity = null;
        if (bl) return activity;
        if (Build.VERSION.SDK_INT < 17) return activity2;
        boolean bl2 = activity2.isDestroyed();
        if (!bl2) return activity2;
        return null;
    }

    public final com.mbridge.msdk.foundation.c.a.a a(String string2) {
        com.mbridge.msdk.foundation.c.a.a a2;
        if (TextUtils.isEmpty((CharSequence)string2)) {
            string2 = com.mbridge.msdk.foundation.controller.b.d().h();
        }
        if (!this.d.containsKey((Object)string2)) {
            a2 = new com.mbridge.msdk.foundation.c.a.a(string2);
            this.d.put((Object)string2, (Object)a2);
        } else {
            a2 = (com.mbridge.msdk.foundation.c.a.a)this.d.get((Object)string2);
        }
        if (a2 == null) {
            a2 = new com.mbridge.msdk.foundation.c.a.a(string2);
            this.d.put((Object)string2, (Object)a2);
        }
        return a2;
    }

    public final void a(String string2, int n2) {
        this.a(string2).b(n2);
    }

    public final void a(String string2, int n2, int n3, int n4, float f2, float f3, float f4, String string3, String string4, float f5, JSONArray jSONArray) {
        com.mbridge.msdk.foundation.c.a.a a2 = this.a(string2);
        Context context = com.mbridge.msdk.foundation.controller.b.d().g();
        a2.a(af.b(context, f2), af.b(context, f3), af.b(context, n2), af.b(context, n3), af.b(context, n4), f4, string3, string4, f5, jSONArray);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public final void a(String var1_1, int var2_2, int var3_3, String var4_4, String var5_5) {
        block2 : {
            var6_6 = new StringBuilder();
            var6_6.append(var1_1);
            var6_6.append("_");
            var6_6.append(1);
            var10_7 = this.d(var6_6.toString());
            if (var10_7 != null) break block2;
            var11_8 = new StringBuilder();
            var11_8.append(var1_1);
            var11_8.append("_");
            var11_8.append(2);
            var10_7 = this.d(var11_8.toString());
            if (var10_7 != null) ** GOTO lbl-1000
            var15_9 = new StringBuilder();
            var15_9.append(var1_1);
            var15_9.append("_");
            var15_9.append(3);
            var10_7 = this.d(var15_9.toString());
            if (var10_7 != null) ** GOTO lbl-1000
            var19_10 = new StringBuilder();
            var19_10.append(var1_1);
            var19_10.append("_");
            var19_10.append(4);
            var10_7 = this.d(var19_10.toString());
            if (var10_7 == null) {
                var10_7 = this.a(var1_1);
            } else lbl-1000: // 3 sources:
            {
                var10_7.b(0);
            }
        }
        if (var10_7 == null) return;
        var23_11 = var10_7.e();
        var24_12 = var23_11 != null ? var23_11.getCampaignUnitId() : "";
        var25_13 = var10_7.f();
        var26_14 = var10_7.g();
        var27_15 = TextUtils.isEmpty((CharSequence)var4_4) == false ? var4_4 : "";
        var28_16 = var23_11 != null ? var23_11.getAdType() : 0;
        q.a((CampaignEx)var23_11, (String)var24_12, (int)var25_13, (int)var26_14, (String)var27_15, (int)var2_2, (int)var28_16, (int)var3_3, (String)var5_5);
    }

    public final void a(String string2, int n2, ViewGroup viewGroup) {
        com.mbridge.msdk.foundation.c.a.a a2 = this.a(string2);
        if (a2.c() != null) {
            a2.a(n2);
            if (n2 == 0) {
                this.a(string2, com.mbridge.msdk.foundation.controller.b.d().g(), viewGroup, null, null);
            }
        }
    }

    public final void a(String string2, int n2, com.mbridge.msdk.foundation.c.a a2) {
        com.mbridge.msdk.foundation.c.a.a a3 = this.a(string2);
        a3.a(new a.a(string2, a2));
        if (n2 == 1) {
            a3.b();
            return;
        }
        a3.a();
    }

    public final void a(String string2, Context context, ViewGroup viewGroup, ViewGroup.LayoutParams layoutParams, com.mbridge.msdk.foundation.c.a a2) {
        FeedBackButton feedBackButton;
        if (!this.b()) {
            return;
        }
        com.mbridge.msdk.foundation.c.a.a a3 = this.a(string2);
        if (a2 != null) {
            a3.a(new a.a(string2, a2));
        }
        if ((feedBackButton = a3.c()) != null) {
            ViewGroup viewGroup2;
            Activity activity;
            if (layoutParams == null) {
                int n2 = af.b(com.mbridge.msdk.foundation.controller.b.d().g(), 10.0f);
                this.e.setMargins(n2, n2, n2, n2);
                layoutParams = this.e;
            }
            if ((viewGroup2 = (ViewGroup)feedBackButton.getParent()) != null) {
                viewGroup2.removeView((View)feedBackButton);
            }
            if ((activity = this.a(context)) != null && viewGroup == null) {
                viewGroup = (ViewGroup)activity.findViewById(16908290);
            }
            if (viewGroup != null) {
                viewGroup.removeView((View)feedBackButton);
                viewGroup.addView((View)feedBackButton, layoutParams);
            }
        }
    }

    public final void a(String string2, com.mbridge.msdk.foundation.c.a a2) {
        com.mbridge.msdk.foundation.c.a.a a3 = this.a(string2);
        if (a2 != null) {
            a3.a(new a.a(string2, a2));
        }
    }

    public final void a(String string2, CampaignEx campaignEx) {
        this.a(string2).a(campaignEx);
    }

    public final void a(String string2, FeedBackButton feedBackButton) {
        this.a(string2).a(feedBackButton);
    }

    public final void a(String string2, String string3) {
        this.a(string2).a(string3);
    }

    public final boolean a(String string2, Context context, MBFeedBackDialog mBFeedBackDialog) {
        if (mBFeedBackDialog == null) {
            aa.b((String)"", (String)"mbAlertDialog  is null");
            return false;
        }
        return this.a(context, mBFeedBackDialog);
    }

    public final FeedBackButton b(String string2) {
        return this.a(string2).c();
    }

    public final void b(String string2, int n2) {
        this.a(string2).c(n2);
    }

    public final boolean b() {
        c c2;
        this.f = c2 = d.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
        if (c2 == null) {
            this.f = d.a().b();
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void c(String string2) {
        try {
            com.mbridge.msdk.foundation.c.a.a a2 = this.d(string2);
            if (a2 != null) {
                a2.d();
            }
            this.d.remove((Object)string2);
            c = false;
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    static final class a {
        private static final b a = new b();
    }

}


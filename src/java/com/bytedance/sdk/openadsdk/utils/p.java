/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.Intent
 *  android.net.Uri
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  com.safedk.android.analytics.brandsafety.BrandSafetyUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.b;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.b.l;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;

public class p {
    public static void a(Activity activity, String string, final q q2, final String string2) {
        if (!p.a(activity, string)) {
            c.a(q2, string2, 0, 7, false);
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse((String)string));
        b.a((Context)activity, intent, new b.a(ac.b((Context)activity, intent)){
            final /* synthetic */ int c;
            {
                this.c = n2;
            }

            @Override
            public void a() {
                c.a(q2, string2, this.c, 0, true);
            }

            @Override
            public void a(Throwable throwable) {
                c.a(q2, string2, this.c, 6, false, throwable.toString());
            }
        });
    }

    public static boolean a(Activity activity) {
        if (activity == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 17 && activity.isDestroyed()) {
            return false;
        }
        return true ^ activity.isFinishing();
    }

    public static boolean a(Activity activity, String string) {
        return p.a(activity) && !TextUtils.isEmpty((CharSequence)string);
    }

    public static boolean b(Activity activity, String string, q q2, String string2) {
        if (!p.a(activity, string)) {
            return false;
        }
        Uri uri = Uri.parse((String)string);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        c.a(q2, string2, "open_url_app", null);
        try {
            p.safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, intent);
            l.a().a(q2, string2);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity activity, Intent intent) {
        Logger.d((String)"SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (intent == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick((Intent)intent, (String)"com.bytedance.sdk.openadsdk");
        activity.startActivity(intent);
    }

}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.ContextWrapper
 *  android.content.Intent
 *  android.os.Bundle
 *  android.view.View
 *  android.view.Window
 *  android.view.WindowInsets
 *  android.view.WindowInsets$Type
 *  android.view.WindowInsetsController
 *  com.safedk.android.analytics.brandsafety.BrandSafetyUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.impl.sdk.utils;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import com.applovin.impl.sdk.utils.h;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;

public class b {
    public static Activity a(View view) {
        if (view == null) {
            return null;
        }
        Context context = view.getContext();
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity)context;
            }
            context = ((ContextWrapper)context).getBaseContext();
        }
        return null;
    }

    public static void a(Context context, Class class_, final com.applovin.impl.sdk.a a2, final a a3) {
        a2.a(new com.applovin.impl.sdk.utils.a(){

            @Override
            public void onActivityCreated(Activity activity, Bundle bundle) {
                if (Class.this.isInstance((Object)activity)) {
                    a3.onActivityCreated(activity);
                }
            }

            @Override
            public void onActivityDestroyed(Activity activity) {
                if (Class.this.isInstance((Object)activity) && !activity.isChangingConfigurations()) {
                    a2.b(this);
                }
            }
        });
        b.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, new Intent(context, class_));
    }

    public static void a(boolean bl, Activity activity) {
        if (bl && h.j()) {
            WindowInsetsController windowInsetsController = activity.getWindow().getInsetsController();
            if (windowInsetsController != null) {
                windowInsetsController.setSystemBarsBehavior(2);
                windowInsetsController.hide(WindowInsets.Type.systemBars());
                return;
            }
            activity.getWindow().getDecorView().setSystemUiVisibility(5894);
            return;
        }
        activity.getWindow().getDecorView().setSystemUiVisibility(5894);
    }

    public static boolean a(Activity activity) {
        return activity == null || activity.isFinishing() || activity.isChangingConfigurations() || h.b() && activity.isDestroyed();
        {
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context context, Intent intent) {
        Logger.d((String)"SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (intent == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick((Intent)intent, (String)"com.applovin");
        context.startActivity(intent);
    }

    public static interface a<T extends Activity> {
        public void onActivityCreated(T var1);
    }

}


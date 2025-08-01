/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.ContextWrapper
 *  android.content.Intent
 *  android.view.View
 *  com.safedk.android.utils.Logger
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.bytedance.sdk.component.utils;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.view.View;
import com.safedk.android.utils.Logger;

public class b {
    public static Activity a(View view) {
        Context context;
        if (view == null) {
            return null;
        }
        Context context2 = view.getContext();
        if (context2 instanceof Activity) {
            return (Activity)context2;
        }
        View view2 = view.getRootView();
        if (view2 == null) {
            return null;
        }
        View view3 = view2.findViewById(16908290);
        if (view3 == null) {
            return null;
        }
        Context context3 = view3.getContext();
        if (context3 == null) {
            return null;
        }
        if (context3 instanceof Activity) {
            return (Activity)context3;
        }
        if (context3 instanceof ContextWrapper && (context = ((ContextWrapper)context3).getBaseContext()) instanceof Activity) {
            return (Activity)context;
        }
        return null;
    }

    public static boolean a(Context context, Intent intent, a a2) {
        block7 : {
            if (context != null) {
                block6 : {
                    if (intent == null) {
                        return false;
                    }
                    if (!(context instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    b.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                    if (a2 == null) break block6;
                    try {
                        a2.a();
                    }
                    catch (Throwable throwable) {
                        if (a2 == null) break block7;
                        a2.a(throwable);
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context context, Intent intent) {
        Logger.d((String)"SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (intent == null) {
            return;
        }
        context.startActivity(intent);
    }

    public static interface a {
        public void a();

        public void a(Throwable var1);
    }

}


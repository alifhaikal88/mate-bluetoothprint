/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.Intent
 *  android.util.Log
 *  com.vungle.ads.AnalyticsClient
 *  com.vungle.ads.internal.util.ActivityManager
 *  com.vungle.ads.internal.util.ActivityManager$Companion
 *  com.vungle.ads.internal.util.ActivityManager$LeftApplicationCallback
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.net.URISyntaxException
 *  kotlin.Metadata
 *  kotlin.jvm.JvmStatic
 *  kotlin.jvm.internal.Intrinsics
 */
package com.vungle.ads.internal.util;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.internal.ui.PresenterAdOpenCallback;
import com.vungle.ads.internal.util.ActivityManager;
import java.net.URISyntaxException;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\nH\u0002J@\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0007R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2={"Lcom/vungle/ads/internal/util/ExternalRouter;", "", "()V", "TAG", "", "kotlin.jvm.PlatformType", "getIntentFromUrl", "Landroid/content/Intent;", "url", "contextIsNotActivity", "", "launch", "deeplinkUrl", "context", "Landroid/content/Context;", "leftApplicationCallback", "Lcom/vungle/ads/internal/util/ActivityManager$LeftApplicationCallback;", "adOpenCallback", "Lcom/vungle/ads/internal/ui/PresenterAdOpenCallback;", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class ExternalRouter {
    public static final ExternalRouter INSTANCE = new ExternalRouter();
    private static final String TAG = "ExternalRouter";

    private ExternalRouter() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Intent getIntentFromUrl(String string, boolean bl) {
        Intent intent;
        block3 : {
            intent = null;
            try {
                CharSequence charSequence = string;
                intent = null;
                if (charSequence == null) return null;
                if (charSequence.length() != 0) break block3;
                return null;
            }
            catch (URISyntaxException uRISyntaxException) {
                String string2 = TAG;
                String string3 = uRISyntaxException.getLocalizedMessage();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("url format is not correct ");
                stringBuilder.append(string3);
                Log.e((String)string2, (String)stringBuilder.toString());
                return intent;
            }
        }
        boolean bl2 = false;
        if (bl2) {
            return null;
        }
        intent = Intent.parseUri((String)string, (int)0);
        if (intent == null) return intent;
        if (!bl) return intent;
        intent.setFlags(268435456);
        return intent;
    }

    @JvmStatic
    public static final boolean launch(String string, String string2, Context context, boolean bl, ActivityManager.LeftApplicationCallback leftApplicationCallback, PresenterAdOpenCallback presenterAdOpenCallback) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        CharSequence charSequence = string;
        boolean bl2 = true;
        boolean bl3 = charSequence == null || charSequence.length() == 0;
        if (bl3) {
            CharSequence charSequence2 = string2;
            boolean bl4 = charSequence2 == null || charSequence2.length() == 0;
            if (bl4) {
                return false;
            }
        }
        try {
            ExternalRouter externalRouter = INSTANCE;
            Intent intent = externalRouter.getIntentFromUrl(string, bl);
            Intent intent2 = externalRouter.getIntentFromUrl(string2, bl);
            ActivityManager.Companion.startWhenForeground(context, intent, intent2, leftApplicationCallback, presenterAdOpenCallback);
            return bl2;
        }
        catch (Exception exception) {
            if (charSequence != null && charSequence.length() != 0) {
                bl2 = false;
            }
            if (!bl2) {
                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Fail to open ");
                stringBuilder.append(string);
                AnalyticsClient.logError$vungle_ads_release$default((AnalyticsClient)analyticsClient, (int)312, (String)stringBuilder.toString(), (String)"", null, null, (int)24, null);
            } else {
                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Fail to open ");
                stringBuilder.append(string2);
                AnalyticsClient.logError$vungle_ads_release$default((AnalyticsClient)analyticsClient, (int)314, (String)stringBuilder.toString(), (String)"", null, null, (int)24, null);
            }
            String string3 = TAG;
            String string4 = exception.getLocalizedMessage();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Error while opening url");
            stringBuilder.append(string4);
            Log.e((String)string3, (String)stringBuilder.toString());
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Cannot open url ");
            stringBuilder2.append(string2);
            Log.d((String)string3, (String)stringBuilder2.toString());
            return false;
        }
    }
}


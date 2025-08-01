/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.Intent
 *  com.ironsource.environment.c
 *  com.safedk.android.analytics.brandsafety.BrandSafetyUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.Boolean
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.Intrinsics
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk.testSuite;

import android.content.Context;
import android.content.Intent;
import com.ironsource.environment.c;
import com.ironsource.mediationsdk.testSuite.TestSuiteActivity;
import com.ironsource.mediationsdk.testSuite.d;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002Jm\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\rH\u0002\u00a2\u0006\u0002\u0010\u0012J\b\u0010\u0013\u001a\u00020\rH\u0002JE\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\u0019\u00a8\u0006\u001a"}, d2={"Lcom/ironsource/mediationsdk/testSuite/TestSuiteHandler;", "", "()V", "createControllerDataString", "", "appKey", "sdkVersion", "bundleId", "appName", "appVersion", "consent", "", "initResponse", "Lorg/json/JSONObject;", "isRewardedVideoManual", "generalProperties", "adaptersVersions", "metaData", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lorg/json/JSONObject;ZLorg/json/JSONObject;Lorg/json/JSONObject;Lorg/json/JSONObject;)Ljava/lang/String;", "getMetaDataJson", "startTestSuite", "", "context", "Landroid/content/Context;", "testSuiteControllerUrl", "(Landroid/content/Context;Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Z)V", "mediationsdk_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class b {
    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context context, Intent intent) {
        Logger.d((String)"SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (intent == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick((Intent)intent, (String)"com.supersonicads");
        context.startActivity(intent);
    }

    public final void a(Context context, String string2, JSONObject jSONObject, String string3, String string4, Boolean bl, boolean bl2) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"appKey");
        Intrinsics.checkNotNullParameter((Object)jSONObject, (String)"initResponse");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"sdkVersion");
        Intrinsics.checkNotNullParameter((Object)string4, (String)"testSuiteControllerUrl");
        String string5 = d.a(context);
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        String string6 = c.d((Context)context, (String)d.a(context));
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        String string7 = c.c((Context)context, (String)d.a(context));
        JSONObject jSONObject2 = d.a();
        JSONObject jSONObject3 = d.c();
        JSONObject jSONObject4 = new JSONObject();
        Iterator iterator = ((Map)d.b()).entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = (Map.Entry)iterator.next();
            Object object = entry.getKey();
            Iterator iterator2 = iterator;
            jSONObject4.putOpt((String)object, (Object)new JSONArray((Collection)((List)entry.getValue())));
            iterator = iterator2;
        }
        Pair[] arrpair = new Pair[]{TuplesKt.to((Object)"deviceOS", (Object)"Android"), TuplesKt.to((Object)"appKey", (Object)string2), TuplesKt.to((Object)"sdkVersion", (Object)string3), TuplesKt.to((Object)"bundleId", (Object)string5), TuplesKt.to((Object)"appName", (Object)string6), TuplesKt.to((Object)"appVersion", (Object)string7), TuplesKt.to((Object)"initResponse", (Object)jSONObject), TuplesKt.to((Object)"isRvManual", (Object)bl2), TuplesKt.to((Object)"generalProperties", (Object)jSONObject2), TuplesKt.to((Object)"adaptersVersion", (Object)jSONObject3), TuplesKt.to((Object)"metaData", (Object)jSONObject4), TuplesKt.to((Object)"gdprConsent", (Object)bl)};
        String string8 = new JSONObject(MapsKt.mapOf((Pair[])arrpair)).toString();
        Intrinsics.checkNotNullExpressionValue((Object)string8, (String)"JSONObject(mapOf(\n      \u2026ent\n        )).toString()");
        Intent intent = new Intent(context, TestSuiteActivity.class);
        intent.setFlags(805306368);
        intent.putExtra("dataString", string8);
        intent.putExtra("controllerUrl", string4);
        b.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
    }
}


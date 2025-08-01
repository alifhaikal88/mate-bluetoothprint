/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.ironsource.mediationsdk.utils.k
 *  com.ironsource.mediationsdk.utils.k$a
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 *  kotlin.jvm.JvmStatic
 *  kotlin.jvm.internal.Intrinsics
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk;

import android.content.Context;
import com.ironsource.mediationsdk.p;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.mediationsdk.utils.k;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0016\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0004"}, d2={"Lcom/ironsource/mediationsdk/InitServerResponse;", "", "()V", "Companion", "mediationsdk_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class w {
    private static a a = new a(0);

    @JvmStatic
    public static final k a(Context context) {
        boolean bl;
        a a2 = a;
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        p p2 = a2.a(context);
        int n2 = ((CharSequence)p2.a).length();
        boolean bl2 = true;
        boolean bl3 = n2 > 0;
        if (!bl3 || !(bl = ((CharSequence)p2.c).length() > 0)) {
            bl2 = false;
        }
        if (!bl2) {
            p2 = null;
        }
        k k2 = null;
        if (p2 != null) {
            k2 = new k(context, p2.a, p2.b, p2.c);
            k2.e = k.a.b;
        }
        return k2;
    }

    @JvmStatic
    public static final boolean b(Context context) {
        boolean bl;
        a a2 = a;
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        p p2 = a2.a(context);
        boolean bl2 = ((CharSequence)p2.a).length() > 0;
        return bl2 && (bl = ((CharSequence)p2.c).length() > 0);
    }

    @Metadata(d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007\u00a8\u0006\r"}, d2={"Lcom/ironsource/mediationsdk/InitServerResponse$Companion;", "", "()V", "getCachedResponse", "Lorg/json/JSONObject;", "context", "Landroid/content/Context;", "isResponseCached", "", "loadFromCache", "Lcom/ironsource/mediationsdk/utils/ServerResponseWrapper;", "loadResponseFromCache", "Lcom/ironsource/mediationsdk/CachedResponse;", "mediationsdk_release"}, k=1, mv={1, 7, 1}, xi=48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte by) {
            this();
        }

        private static JSONObject b(Context context) {
            try {
                JSONObject jSONObject = new JSONObject(IronSourceUtils.getLastResponse(context));
                return jSONObject;
            }
            catch (JSONException jSONException) {
                return new JSONObject();
            }
        }

        @JvmStatic
        public final p a(Context context) {
            Intrinsics.checkNotNullParameter((Object)context, (String)"context");
            JSONObject jSONObject = a.b(context);
            String string2 = jSONObject.optString("appKey");
            String string3 = jSONObject.optString("userId");
            String string4 = jSONObject.optString("response");
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"cachedAppKey");
            Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"cachedUserId");
            Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"cachedSettings");
            return new p(string2, string3, string4);
        }
    }

}


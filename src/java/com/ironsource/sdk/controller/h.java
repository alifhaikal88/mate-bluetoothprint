/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.d
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.UUID
 *  kotlin.Metadata
 *  kotlin.jvm.JvmStatic
 *  kotlin.jvm.internal.Intrinsics
 *  org.json.JSONObject
 */
package com.ironsource.sdk.controller;

import com.ironsource.mediationsdk.d;
import com.ironsource.mediationsdk.e;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J4\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\fH&\u00a8\u0006\r"}, d2={"Lcom/ironsource/mediationsdk/auction/AuctionListener;", "Lcom/ironsource/mediationsdk/AuctionCompletionListener;", "onAuctionSuccess", "", "auctionData", "Lcom/ironsource/mediationsdk/AuctionDataUtils$AuctionData;", "auctionTrial", "", "elapsedTime", "", "troubleshootingRecoveryErrorCode", "troubleshootingRecoveryErrorMessage", "", "mediationsdk_release"}, k=1, mv={1, 7, 1}, xi=48)
public interface h
extends d {
    public void a(e.a var1, long var2, int var4, String var5);

    @Metadata(d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015"}, d2={"Lcom/ironsource/sdk/controller/ControllerMessage$CallbackToNative;", "", "msgId", "", "params", "Lorg/json/JSONObject;", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "getMsgId", "()Ljava/lang/String;", "getParams", "()Lorg/json/JSONObject;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "sdk5_release"}, k=1, mv={1, 7, 1}, xi=48)
    public static final class com.ironsource.sdk.controller.h$a {
        private static a b = new a(0);
        public final JSONObject a;
        private final String c;

        public com.ironsource.sdk.controller.h$a(String string, JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter((Object)string, (String)"msgId");
            this.c = string;
            this.a = jSONObject;
        }

        @JvmStatic
        public static final com.ironsource.sdk.controller.h$a a(String string) {
            Intrinsics.checkNotNullParameter((Object)string, (String)"jsonStr");
            JSONObject jSONObject = new JSONObject(string);
            String string2 = jSONObject.getString("msgId");
            JSONObject jSONObject2 = jSONObject.optJSONObject("params");
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"id");
            return new com.ironsource.sdk.controller.h$a(string2, jSONObject2);
        }

        public final String a() {
            return this.c;
        }

        public final boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof com.ironsource.sdk.controller.h$a)) {
                return false;
            }
            com.ironsource.sdk.controller.h$a a2 = (com.ironsource.sdk.controller.h$a)object;
            if (!Intrinsics.areEqual((Object)this.c, (Object)a2.c)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.a, (Object)a2.a);
        }

        public final int hashCode() {
            int n2 = 31 * this.c.hashCode();
            JSONObject jSONObject = this.a;
            int n3 = jSONObject == null ? 0 : jSONObject.hashCode();
            return n2 + n3;
        }

        public final String toString() {
            StringBuilder stringBuilder = new StringBuilder("CallbackToNative(msgId=");
            stringBuilder.append(this.c);
            stringBuilder.append(", params=");
            stringBuilder.append((Object)this.a);
            stringBuilder.append(')');
            return stringBuilder.toString();
        }

        @Metadata(d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007\u00a8\u0006\u0007"}, d2={"Lcom/ironsource/sdk/controller/ControllerMessage$CallbackToNative$Companion;", "", "()V", "createFromJsonString", "Lcom/ironsource/sdk/controller/ControllerMessage$CallbackToNative;", "jsonStr", "", "sdk5_release"}, k=1, mv={1, 7, 1}, xi=48)
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(byte by) {
                this();
            }
        }

    }

    @Metadata(d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0006H\u00c6\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0006\u0010\u001a\u001a\u00020\u0003J\t\u0010\u001b\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001c"}, d2={"Lcom/ironsource/sdk/controller/ControllerMessage$MessageToController;", "", "adId", "", "command", "params", "Lorg/json/JSONObject;", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V", "getAdId", "()Ljava/lang/String;", "getCommand", "msgId", "getMsgId", "setMsgId", "(Ljava/lang/String;)V", "getParams", "()Lorg/json/JSONObject;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "payloadString", "toString", "sdk5_release"}, k=1, mv={1, 7, 1}, xi=48)
    public static final class b {
        private final String a;
        private final String b;
        private final JSONObject c;
        private String d;

        public b(String string, String string2, JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter((Object)string, (String)"adId");
            Intrinsics.checkNotNullParameter((Object)string2, (String)"command");
            Intrinsics.checkNotNullParameter((Object)jSONObject, (String)"params");
            this.a = string;
            this.b = string2;
            this.c = jSONObject;
            String string3 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"randomUUID().toString()");
            this.d = string3;
        }

        public final String a() {
            return this.b;
        }

        public final String b() {
            return this.d;
        }

        public final String c() {
            String string = new JSONObject().put("msgId", (Object)this.d).put("adId", (Object)this.a).put("params", (Object)this.c).toString();
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"JSONObject()\n\t\t\t\t.put(Co\u2026, params)\n\t\t\t\t.toString()");
            return string;
        }

        public final boolean equals(Object object) {
            b b2 = object instanceof b ? (b)object : null;
            if (b2 == null) {
                return false;
            }
            if (this == b2) {
                return true;
            }
            return Intrinsics.areEqual((Object)this.d, (Object)b2.d) && Intrinsics.areEqual((Object)this.a, (Object)b2.a) && Intrinsics.areEqual((Object)this.b, (Object)b2.b) && Intrinsics.areEqual((Object)this.c.toString(), (Object)b2.c.toString());
        }

        public final int hashCode() {
            return super.hashCode();
        }

        public final String toString() {
            StringBuilder stringBuilder = new StringBuilder("MessageToController(adId=");
            stringBuilder.append(this.a);
            stringBuilder.append(", command=");
            stringBuilder.append(this.b);
            stringBuilder.append(", params=");
            stringBuilder.append((Object)this.c);
            stringBuilder.append(')');
            return stringBuilder.toString();
        }
    }

}


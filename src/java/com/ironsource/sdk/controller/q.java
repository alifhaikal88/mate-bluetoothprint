/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.ironsource.sdk.controller;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0004J\b\u0010\u0002\u001a\u00020\u0003H&\u00a8\u0006\u0005"}, d2={"Lcom/ironsource/sdk/controller/JSMethod;", "", "asString", "", "Base", "sdk5_release"}, k=1, mv={1, 7, 1}, xi=48)
public interface q {

    @Metadata(d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B3\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/ironsource/sdk/controller/JSMethod$Base;", "Lcom/ironsource/sdk/controller/JSMethod;", "funToCall", "", "parameters", "onSuccessCallback", "onFailCallback", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "asString", "sdk5_release"}, k=1, mv={1, 7, 1}, xi=48)
    public static final class a
    implements q {
        private final String a;
        private final String b;
        private final String c;
        private final String d;

        public a(String string) {
            Intrinsics.checkNotNullParameter((Object)string, (String)"funToCall");
            this(string, null, null, null, 14);
        }

        public a(String string, String string2) {
            Intrinsics.checkNotNullParameter((Object)string, (String)"funToCall");
            this(string, string2, null, null, 12);
        }

        public a(String string, String string2, String string3, String string4) {
            Intrinsics.checkNotNullParameter((Object)string, (String)"funToCall");
            this.a = string;
            this.b = string2;
            this.c = string3;
            this.d = string4;
        }

        private /* synthetic */ a(String string, String string2, String string3, String string4, int n2) {
            if ((n2 & 2) != 0) {
                string2 = "";
            }
            if ((n2 & 4) != 0) {
                string3 = "";
            }
            if ((n2 & 8) != 0) {
                string4 = "";
            }
            this(string, string2, string3, string4);
        }

        public final String a() {
            String string;
            boolean bl;
            boolean bl2;
            String string2;
            boolean bl3;
            boolean bl4;
            StringBuilder stringBuilder = new StringBuilder("SSA_CORE.SDKController.runFunction('");
            stringBuilder.append(this.a);
            String string3 = stringBuilder.toString();
            String string4 = this.b;
            boolean bl5 = true;
            boolean bl6 = string4 != null && (bl4 = ((CharSequence)string4).length() > 0) == bl5;
            if (bl6) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(string3);
                stringBuilder2.append("?parameters=");
                stringBuilder2.append(this.b);
                string3 = stringBuilder2.toString();
            }
            if (bl2 = (string = this.c) != null && (bl3 = ((CharSequence)string).length() > 0) == bl5) {
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append(string3);
                stringBuilder3.append("','");
                stringBuilder3.append(this.c);
                string3 = stringBuilder3.toString();
            }
            if ((string2 = this.d) == null || (bl = ((CharSequence)string2).length() > 0) != bl5) {
                bl5 = false;
            }
            if (bl5) {
                StringBuilder stringBuilder4 = new StringBuilder();
                stringBuilder4.append(string3);
                stringBuilder4.append("','");
                stringBuilder4.append(this.d);
                string3 = stringBuilder4.toString();
            }
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append(string3);
            stringBuilder5.append("');");
            return stringBuilder5.toString();
        }
    }

}


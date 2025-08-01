/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  android.util.Base64
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.o
 *  com.safedk.android.internal.partials.AppLovinVideoBridge
 *  java.io.UnsupportedEncodingException
 *  java.lang.CharSequence
 *  java.lang.Enum
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.List
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.ad;

import android.text.TextUtils;
import android.util.Base64;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.y;
import com.safedk.android.internal.partials.AppLovinVideoBridge;
import java.io.UnsupportedEncodingException;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

public class c {
    private final o a;
    private final String b;

    public c(String string, o o2) {
        if (!TextUtils.isEmpty((CharSequence)string)) {
            if (o2 != null) {
                this.b = string;
                this.a = o2;
                return;
            }
            throw new IllegalArgumentException("No sdk specified");
        }
        throw new IllegalArgumentException("Identifier is empty");
    }

    private String a(b<String> b2) {
        for (String string : this.a.b(b2)) {
            if (!this.b.startsWith(string)) continue;
            return string;
        }
        return null;
    }

    public String a() {
        return this.b;
    }

    public a b() {
        if (this.a((b<String>)b.bp) != null) {
            return a.b;
        }
        if (this.a((b<String>)b.bq) != null) {
            return a.c;
        }
        return a.a;
    }

    public String c() {
        String string = this.a((b<String>)b.bp);
        if (!TextUtils.isEmpty((CharSequence)string)) {
            return string;
        }
        String string2 = this.a((b<String>)b.bq);
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            return string2;
        }
        return null;
    }

    public JSONObject d() {
        if (this.b() == a.c) {
            int n2 = this.c().length();
            String string = AppLovinVideoBridge.stringInit((byte[])Base64.decode((String)this.b.substring(n2), (int)0), (String)"UTF-8");
            try {
                JSONObject jSONObject = new JSONObject(string);
                this.a.F();
                if (y.a()) {
                    y y2 = this.a.F();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Decoded token into ad response: ");
                    stringBuilder.append((Object)jSONObject);
                    y2.b("AdToken", stringBuilder.toString());
                }
                return jSONObject;
            }
            catch (JSONException jSONException) {
                try {
                    this.a.F();
                    if (y.a()) {
                        y y3 = this.a.F();
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Unable to decode token '");
                        stringBuilder.append(this.b);
                        stringBuilder.append("' into JSON");
                        y3.b("AdToken", stringBuilder.toString(), jSONException);
                    }
                    this.a.ag().a("AdToken", "decodeFullAdResponseStr", jSONException);
                }
                catch (UnsupportedEncodingException unsupportedEncodingException) {
                    this.a.F();
                    if (y.a()) {
                        y y4 = this.a.F();
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Unable to process ad response from token '");
                        stringBuilder.append(this.b);
                        stringBuilder.append("'");
                        y4.b("AdToken", stringBuilder.toString(), unsupportedEncodingException);
                    }
                    this.a.ag().a("AdToken", "decodeFullAdResponse", unsupportedEncodingException);
                }
            }
        }
        return null;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof c)) {
            return false;
        }
        c c2 = (c)object;
        String string = this.b;
        String string2 = c2.b;
        if (string != null) {
            return string.equals((Object)string2);
        }
        return string2 == null;
    }

    public int hashCode() {
        String string = this.b;
        if (string != null) {
            return string.hashCode();
        }
        return 0;
    }

    public String toString() {
        String string = StringUtils.prefixToIndex(32, this.b);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AdToken{id=");
        stringBuilder.append(string);
        stringBuilder.append(", type=");
        stringBuilder.append((Object)this.b());
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a;
        public static final /* enum */ a b;
        public static final /* enum */ a c;
        private static final /* synthetic */ a[] e;
        private final String d;

        static {
            a a2;
            a a3;
            a a4;
            a = a4 = new a("UNSPECIFIED");
            b = a3 = new a("REGULAR");
            c = a2 = new a("AD_RESPONSE_JSON");
            e = new a[]{a4, a3, a2};
        }

        private a(String string2) {
            this.d = string2;
        }

        public static a valueOf(String string) {
            return (a)Enum.valueOf(a.class, (String)string);
        }

        public static a[] values() {
            return (a[])e.clone();
        }

        public String toString() {
            return this.d;
        }
    }

}


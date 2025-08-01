/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.webkit.URLUtil
 *  com.applovin.impl.sdk.utils.r
 *  com.applovin.impl.sdk.w
 *  java.lang.Enum
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Locale
 *  java.util.Map
 */
package com.applovin.impl.a;

import android.net.Uri;
import android.webkit.URLUtil;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.r;
import com.applovin.impl.sdk.w;
import java.util.Locale;
import java.util.Map;

public class n {
    private Uri a;
    private Uri b;
    private a c;
    private String d;
    private int e;
    private int f;
    private int g;

    private n() {
    }

    private static a a(String string) {
        if (StringUtils.isValidString(string)) {
            if ("progressive".equalsIgnoreCase(string)) {
                return a.a;
            }
            if ("streaming".equalsIgnoreCase(string)) {
                return a.b;
            }
        }
        return a.a;
    }

    public static n a(r r2, com.applovin.impl.sdk.n n2) {
        if (r2 != null) {
            if (n2 != null) {
                block7 : {
                    block6 : {
                        String string = r2.c();
                        if (!URLUtil.isValidUrl((String)string)) break block6;
                        Uri uri = Uri.parse((String)string);
                        n n3 = new n();
                        n3.a = uri;
                        n3.b = uri;
                        n3.g = StringUtils.parseInt((String)r2.b().get((Object)"bitrate"));
                        n3.c = n.a((String)r2.b().get((Object)"delivery"));
                        n3.f = StringUtils.parseInt((String)r2.b().get((Object)"height"));
                        n3.e = StringUtils.parseInt((String)r2.b().get((Object)"width"));
                        n3.d = ((String)r2.b().get((Object)"type")).toLowerCase(Locale.ENGLISH);
                        return n3;
                    }
                    try {
                        if (w.a()) {
                            n2.A().e("VastVideoFile", "Unable to create video file. Could not find URL.");
                        }
                    }
                    catch (Throwable throwable) {
                        if (!w.a()) break block7;
                        n2.A().b("VastVideoFile", "Error occurred while initializing", throwable);
                    }
                }
                return null;
            }
            throw new IllegalArgumentException("No sdk specified.");
        }
        throw new IllegalArgumentException("No node specified.");
    }

    public Uri a() {
        return this.a;
    }

    public void a(Uri uri) {
        this.b = uri;
    }

    public Uri b() {
        return this.b;
    }

    public String c() {
        return this.d;
    }

    public int d() {
        return this.g;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof n)) {
            return false;
        }
        n n2 = (n)object;
        if (this.e != n2.e) {
            return false;
        }
        if (this.f != n2.f) {
            return false;
        }
        if (this.g != n2.g) {
            return false;
        }
        Uri uri = this.a;
        if (uri != null ? !uri.equals((Object)n2.a) : n2.a != null) {
            return false;
        }
        Uri uri2 = this.b;
        if (uri2 != null ? !uri2.equals((Object)n2.b) : n2.b != null) {
            return false;
        }
        if (this.c != n2.c) {
            return false;
        }
        String string = this.d;
        String string2 = n2.d;
        if (string != null) {
            return string.equals((Object)string2);
        }
        return string2 == null;
    }

    public int hashCode() {
        Uri uri = this.a;
        int n2 = uri != null ? uri.hashCode() : 0;
        int n3 = n2 * 31;
        Uri uri2 = this.b;
        int n4 = uri2 != null ? uri2.hashCode() : 0;
        int n5 = 31 * (n3 + n4);
        a a2 = this.c;
        int n6 = a2 != null ? a2.hashCode() : 0;
        int n7 = 31 * (n5 + n6);
        String string = this.d;
        int n8 = 0;
        if (string != null) {
            n8 = string.hashCode();
        }
        return 31 * (31 * (31 * (n7 + n8) + this.e) + this.f) + this.g;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VastVideoFile{sourceVideoUri=");
        stringBuilder.append((Object)this.a);
        stringBuilder.append(", videoUri=");
        stringBuilder.append((Object)this.b);
        stringBuilder.append(", deliveryType=");
        stringBuilder.append((Object)this.c);
        stringBuilder.append(", fileType='");
        stringBuilder.append(this.d);
        stringBuilder.append('\'');
        stringBuilder.append(", width=");
        stringBuilder.append(this.e);
        stringBuilder.append(", height=");
        stringBuilder.append(this.f);
        stringBuilder.append(", bitrate=");
        stringBuilder.append(this.g);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a();
        public static final /* enum */ a b = new a();
        private static final /* synthetic */ a[] c;

        static {
            a[] arra = new a[]{a, b};
            c = arra;
        }

        public static a valueOf(String string) {
            return (a)Enum.valueOf(a.class, (String)string);
        }

        public static a[] values() {
            return (a[])c.clone();
        }
    }

}


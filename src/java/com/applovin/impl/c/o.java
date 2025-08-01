/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.webkit.URLUtil
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.aa
 *  java.lang.Enum
 *  java.lang.IllegalArgumentException
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Locale
 *  java.util.Map
 */
package com.applovin.impl.c;

import android.net.Uri;
import android.webkit.URLUtil;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.aa;
import com.applovin.impl.sdk.y;
import java.util.Locale;
import java.util.Map;

public class o {
    private Uri a;
    private Uri b;
    private a c;
    private String d;
    private int e;
    private int f;
    private long g;

    private o() {
    }

    private static long a(aa aa2) {
        Map map = aa2.b();
        long l2 = StringUtils.parseLong((String)map.get((Object)"bitrate"), 0L);
        if (l2 != 0L) {
            return l2;
        }
        return (StringUtils.parseLong((String)map.get((Object)"minBitrate"), 0L) + StringUtils.parseLong((String)map.get((Object)"maxBitrate"), 0L)) / 2L;
    }

    private static a a(String string2) {
        if (StringUtils.isValidString(string2)) {
            if ("progressive".equalsIgnoreCase(string2)) {
                return a.a;
            }
            if ("streaming".equalsIgnoreCase(string2)) {
                return a.b;
            }
        }
        return a.a;
    }

    public static o a(aa aa2, com.applovin.impl.sdk.o o2) {
        if (aa2 != null) {
            if (o2 != null) {
                block7 : {
                    String string2 = aa2.c();
                    if (!URLUtil.isValidUrl((String)string2)) break block7;
                    Uri uri = Uri.parse((String)string2);
                    o o3 = new o();
                    o3.a = uri;
                    o3.b = uri;
                    o3.g = o.a(aa2);
                    o3.c = o.a((String)aa2.b().get((Object)"delivery"));
                    o3.f = StringUtils.parseInt((String)aa2.b().get((Object)"height"));
                    o3.e = StringUtils.parseInt((String)aa2.b().get((Object)"width"));
                    o3.d = ((String)aa2.b().get((Object)"type")).toLowerCase(Locale.ENGLISH);
                    return o3;
                }
                try {
                    o2.F();
                    if (y.a()) {
                        o2.F().e("VastVideoFile", "Unable to create video file. Could not find URL.");
                    }
                }
                catch (Throwable throwable) {
                    o2.F();
                    if (y.a()) {
                        o2.F().b("VastVideoFile", "Error occurred while initializing", throwable);
                    }
                    o2.ag().a("VastVideoFile", throwable);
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

    public long d() {
        return this.g;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof o)) {
            return false;
        }
        o o2 = (o)object;
        if (this.e != o2.e) {
            return false;
        }
        if (this.f != o2.f) {
            return false;
        }
        if (this.g != o2.g) {
            return false;
        }
        Uri uri = this.a;
        if (uri != null ? !uri.equals((Object)o2.a) : o2.a != null) {
            return false;
        }
        Uri uri2 = this.b;
        if (uri2 != null ? !uri2.equals((Object)o2.b) : o2.b != null) {
            return false;
        }
        if (this.c != o2.c) {
            return false;
        }
        String string2 = this.d;
        String string3 = o2.d;
        if (string2 != null) {
            return string2.equals((Object)string3);
        }
        return string3 == null;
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
        String string2 = this.d;
        int n8 = 0;
        if (string2 != null) {
            n8 = string2.hashCode();
        }
        return 31 * (31 * (31 * (n7 + n8) + this.e) + this.f) + Long.valueOf((long)this.g).hashCode();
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
        public static final /* enum */ a a;
        public static final /* enum */ a b;
        private static final /* synthetic */ a[] c;

        static {
            a a2;
            a a3;
            a = a3 = new a();
            b = a2 = new a();
            c = new a[]{a3, a2};
        }

        public static a valueOf(String string2) {
            return (a)Enum.valueOf(a.class, (String)string2);
        }

        public static a[] values() {
            return (a[])c.clone();
        }
    }

}


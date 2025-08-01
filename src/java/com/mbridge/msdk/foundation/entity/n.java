/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.controller.authoritycontroller.a
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  java.io.UnsupportedEncodingException
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuffer
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.net.URLEncoder
 *  java.util.Iterator
 *  java.util.List
 */
package com.mbridge.msdk.foundation.entity;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.a;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.w;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.List;

public final class n {
    public static int a = 1;
    public static int b;
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private String G;
    private String H;
    private int I = 0;
    private int J;
    private int K = 0;
    private String L;
    private String M;
    private String c;
    private String d;
    private String e;
    private String f;
    private int g;
    private String h;
    private int i;
    private int j;
    private int k;
    private String l;
    private String m;
    private int n;
    private int o;
    private String p;
    private long q;
    private int r = 0;
    private String s;
    private String t;
    private String u;
    private String v;
    private String w;
    private String x;
    private String y;
    private String z;

    public n() {
    }

    public n(Context context, CampaignEx campaignEx, int n2, String string2, long l2, int n3) {
        int n4;
        if (n3 != 1) {
            if (n3 != 287 && n3 != 94) {
                if (n3 == 95) {
                    this.f = "2000025";
                }
            } else {
                this.f = "2000022";
            }
        } else {
            this.f = "2000022";
        }
        this.g = n4 = w.r(context);
        this.h = w.a(context, n4);
        this.k = campaignEx.getVideoLength();
        try {
            String string3 = campaignEx.getNoticeUrl() == null ? campaignEx.getClickURL() : campaignEx.getNoticeUrl();
            this.l = URLEncoder.encode((String)string3, (String)"utf-8");
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        this.o = n2;
        this.p = string2;
        if (l2 == 0L) {
            l2 = campaignEx.getVideoSize();
        }
        this.q = l2;
    }

    public n(String string2) {
        this.C = string2;
    }

    public n(String string2, int n2, int n3, int n4, int n5, String string3, String string4, int n6, String string5, int n7, String string6) {
        this.f = string2;
        this.g = n2;
        this.h = string6;
        this.i = n3;
        this.j = n4;
        this.k = n5;
        try {
            if (!TextUtils.isEmpty((CharSequence)string3)) {
                this.l = URLEncoder.encode((String)string3, (String)"utf-8");
            }
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            unsupportedEncodingException.printStackTrace();
        }
        this.m = string4;
        this.o = n6;
        this.p = string5;
        this.q = n7;
    }

    public n(String string2, int n2, int n3, String string3, int n4, String string4, int n5, String string5) {
        this.f = string2;
        this.g = n2;
        this.h = string5;
        this.k = n3;
        try {
            if (!TextUtils.isEmpty((CharSequence)string3)) {
                this.l = URLEncoder.encode((String)string3, (String)"utf-8");
            }
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            unsupportedEncodingException.printStackTrace();
        }
        this.o = n4;
        this.p = string4;
        this.q = n5;
    }

    public n(String string2, int n2, String string3, String string4, String string5) {
        this.f = string2;
        this.h = string5;
        this.g = n2;
        try {
            if (!TextUtils.isEmpty((CharSequence)string3)) {
                this.l = URLEncoder.encode((String)string3, (String)"utf-8");
            }
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            unsupportedEncodingException.printStackTrace();
        }
        this.m = string4;
    }

    public n(String string2, int n2, String string3, String string4, String string5, String string6, String string7, String string8) {
        this.f = string2;
        this.o = n2;
        this.p = string3;
        try {
            if (!TextUtils.isEmpty((CharSequence)string4)) {
                this.E = URLEncoder.encode((String)string4, (String)"utf-8");
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        this.w = string5;
        this.v = string6;
        this.m = string7;
        this.D = string8;
        if (Integer.valueOf((String)string3) > a.n) {
            this.o = 2;
        }
    }

    public n(String string2, String string3, String string4, String string5, String string6, int n2) {
        this.f = string2;
        this.w = string3;
        this.s = string4;
        this.u = string5;
        this.v = string6;
        this.g = n2;
    }

    public n(String string2, String string3, String string4, String string5, String string6, int n2, int n3, String string7) {
        this.f = string2;
        this.w = string3;
        this.s = string4;
        this.u = string5;
        this.v = string6;
        this.g = n2;
        this.m = string7;
        this.n = n3;
    }

    public n(String string2, String string3, String string4, String string5, String string6, String string7, int n2, String string8) {
        this.f = string2;
        this.A = string3;
        this.y = string4;
        this.B = string5;
        this.v = string6;
        this.w = string7;
        this.g = n2;
        this.h = string8;
    }

    public static String a(n n2) {
        if (n2 != null) {
            StringBuffer stringBuffer = new StringBuffer();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("key=");
            stringBuilder.append(n2.f);
            stringBuilder.append("&");
            stringBuffer.append(stringBuilder.toString());
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("cid=");
            stringBuilder2.append(n2.w);
            stringBuilder2.append("&");
            stringBuffer.append(stringBuilder2.toString());
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("unit_id=");
            stringBuilder3.append(n2.v);
            stringBuilder3.append("&");
            stringBuffer.append(stringBuilder3.toString());
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("network_type=");
            stringBuilder4.append(n2.g);
            stringBuilder4.append("&");
            stringBuffer.append(stringBuilder4.toString());
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append("rid=");
            stringBuilder5.append(n2.s);
            stringBuilder5.append("&");
            stringBuffer.append(stringBuilder5.toString());
            StringBuilder stringBuilder6 = new StringBuilder();
            stringBuilder6.append("rid_n=");
            stringBuilder6.append(n2.u);
            stringBuilder6.append("&");
            stringBuffer.append(stringBuilder6.toString());
            StringBuilder stringBuilder7 = new StringBuilder();
            stringBuilder7.append("reason=");
            stringBuilder7.append(n2.w());
            stringBuffer.append(stringBuilder7.toString());
            stringBuffer.append("\n");
            return stringBuffer.toString();
        }
        return null;
    }

    public static String a(List<n> list) {
        if (list != null && list.size() > 0) {
            StringBuffer stringBuffer = new StringBuffer();
            for (n n2 : list) {
                if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_general_data")) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("key=");
                    stringBuilder.append(n2.f);
                    stringBuilder.append("&");
                    stringBuffer.append(stringBuilder.toString());
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("network_type=");
                    stringBuilder2.append(n2.g);
                    stringBuilder2.append("&");
                    stringBuffer.append(stringBuilder2.toString());
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("network_str=");
                    stringBuilder3.append(n2.h);
                    stringBuilder3.append("&");
                    stringBuffer.append(stringBuilder3.toString());
                    StringBuilder stringBuilder4 = new StringBuilder();
                    stringBuilder4.append("reason=");
                    stringBuilder4.append(n2.w());
                    stringBuilder4.append("&");
                    stringBuffer.append(stringBuilder4.toString());
                    StringBuilder stringBuilder5 = new StringBuilder();
                    stringBuilder5.append("cid=");
                    stringBuilder5.append(n2.w);
                    stringBuilder5.append("&");
                    stringBuffer.append(stringBuilder5.toString());
                    StringBuilder stringBuilder6 = new StringBuilder();
                    stringBuilder6.append("video_url=");
                    stringBuilder6.append(n2.F);
                    stringBuilder6.append("&");
                    stringBuffer.append(stringBuilder6.toString());
                    StringBuilder stringBuilder7 = new StringBuilder();
                    stringBuilder7.append("rid=");
                    stringBuilder7.append(n2.s);
                    stringBuilder7.append("&");
                    stringBuffer.append(stringBuilder7.toString());
                    StringBuilder stringBuilder8 = new StringBuilder();
                    stringBuilder8.append("rid_n=");
                    stringBuilder8.append(n2.u);
                    stringBuilder8.append("&");
                    stringBuffer.append(stringBuilder8.toString());
                    StringBuilder stringBuilder9 = new StringBuilder();
                    stringBuilder9.append("unit_id=");
                    stringBuilder9.append(n2.v);
                    stringBuilder9.append("&");
                    stringBuffer.append(stringBuilder9.toString());
                    StringBuilder stringBuilder10 = new StringBuilder();
                    stringBuilder10.append("offer_url=");
                    stringBuilder10.append(n2.l);
                    stringBuffer.append(stringBuilder10.toString());
                    stringBuffer.append("\n");
                    continue;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("key=");
                stringBuilder.append(n2.f);
                stringBuilder.append("&");
                stringBuffer.append(stringBuilder.toString());
                StringBuilder stringBuilder11 = new StringBuilder();
                stringBuilder11.append("reason=");
                stringBuilder11.append(n2.w());
                stringBuilder11.append("&");
                stringBuffer.append(stringBuilder11.toString());
                StringBuilder stringBuilder12 = new StringBuilder();
                stringBuilder12.append("cid=");
                stringBuilder12.append(n2.w);
                stringBuilder12.append("&");
                stringBuffer.append(stringBuilder12.toString());
                StringBuilder stringBuilder13 = new StringBuilder();
                stringBuilder13.append("video_url=");
                stringBuilder13.append(n2.F);
                stringBuilder13.append("&");
                stringBuffer.append(stringBuilder13.toString());
                StringBuilder stringBuilder14 = new StringBuilder();
                stringBuilder14.append("rid=");
                stringBuilder14.append(n2.s);
                stringBuilder14.append("&");
                stringBuffer.append(stringBuilder14.toString());
                StringBuilder stringBuilder15 = new StringBuilder();
                stringBuilder15.append("rid_n=");
                stringBuilder15.append(n2.u);
                stringBuilder15.append("&");
                stringBuffer.append(stringBuilder15.toString());
                StringBuilder stringBuilder16 = new StringBuilder();
                stringBuilder16.append("unit_id=");
                stringBuilder16.append(n2.v);
                stringBuilder16.append("&");
                stringBuffer.append(stringBuilder16.toString());
                StringBuilder stringBuilder17 = new StringBuilder();
                stringBuilder17.append("offer_url=");
                stringBuilder17.append(n2.l);
                stringBuffer.append(stringBuilder17.toString());
                stringBuffer.append("\n");
            }
            return stringBuffer.toString();
        }
        return null;
    }

    public static String b(n n2) {
        if (n2 != null) {
            StringBuffer stringBuffer = new StringBuffer();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("key=");
            stringBuilder.append(n2.f);
            stringBuilder.append("&");
            stringBuffer.append(stringBuilder.toString());
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("cid=");
            stringBuilder2.append(n2.w);
            stringBuilder2.append("&");
            stringBuffer.append(stringBuilder2.toString());
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("unit_id=");
            stringBuilder3.append(n2.v);
            stringBuilder3.append("&");
            stringBuffer.append(stringBuilder3.toString());
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("network_type=");
            stringBuilder4.append(n2.g);
            stringBuilder4.append("&");
            stringBuffer.append(stringBuilder4.toString());
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append("mraid_type=");
            stringBuilder5.append(n2.I);
            stringBuilder5.append("&");
            stringBuffer.append(stringBuilder5.toString());
            StringBuilder stringBuilder6 = new StringBuilder();
            stringBuilder6.append("rid_n=");
            stringBuilder6.append(n2.u);
            stringBuilder6.append("&");
            stringBuffer.append(stringBuilder6.toString());
            StringBuilder stringBuilder7 = new StringBuilder();
            stringBuilder7.append("rid=");
            stringBuilder7.append(n2.s);
            stringBuffer.append(stringBuilder7.toString());
            return stringBuffer.toString();
        }
        return null;
    }

    public static String b(List<n> list) {
        if (list != null && list.size() > 0) {
            StringBuffer stringBuffer = new StringBuffer();
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                n n2 = (n)iterator.next();
                if (n2.c != null) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("resource_type=");
                    stringBuilder.append(n2.c);
                    stringBuilder.append("&");
                    stringBuffer.append(stringBuilder.toString());
                }
                if (n2.e != null) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("creative=");
                    stringBuilder.append(n2.e);
                    stringBuilder.append("&");
                    stringBuffer.append(stringBuilder.toString());
                }
                boolean bl = com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_general_data");
                Iterator iterator2 = iterator;
                if (bl) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("key=");
                    stringBuilder.append(n2.f);
                    stringBuilder.append("&");
                    stringBuffer.append(stringBuilder.toString());
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("network_type=");
                    stringBuilder2.append(n2.g);
                    stringBuilder2.append("&");
                    stringBuffer.append(stringBuilder2.toString());
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("network_str=");
                    stringBuilder3.append(n2.h);
                    stringBuilder3.append("&");
                    stringBuffer.append(stringBuilder3.toString());
                    StringBuilder stringBuilder4 = new StringBuilder();
                    stringBuilder4.append("result=");
                    stringBuilder4.append(n2.o);
                    stringBuilder4.append("&");
                    stringBuffer.append(stringBuilder4.toString());
                    StringBuilder stringBuilder5 = new StringBuilder();
                    stringBuilder5.append("duration=");
                    stringBuilder5.append(n2.p);
                    stringBuilder5.append("&");
                    stringBuffer.append(stringBuilder5.toString());
                    StringBuilder stringBuilder6 = new StringBuilder();
                    stringBuilder6.append("video_size=");
                    stringBuilder6.append(n2.q);
                    stringBuilder6.append("&");
                    stringBuffer.append(stringBuilder6.toString());
                    StringBuilder stringBuilder7 = new StringBuilder();
                    stringBuilder7.append("video_length=");
                    stringBuilder7.append(n2.k);
                    stringBuilder7.append("&");
                    stringBuffer.append(stringBuilder7.toString());
                    StringBuilder stringBuilder8 = new StringBuilder();
                    stringBuilder8.append("reason=");
                    stringBuilder8.append(n2.w());
                    stringBuilder8.append("&");
                    stringBuffer.append(stringBuilder8.toString());
                    StringBuilder stringBuilder9 = new StringBuilder();
                    stringBuilder9.append("cid=");
                    stringBuilder9.append(n2.w);
                    stringBuilder9.append("&");
                    stringBuffer.append(stringBuilder9.toString());
                    StringBuilder stringBuilder10 = new StringBuilder();
                    stringBuilder10.append("video_url=");
                    stringBuilder10.append(n2.F);
                    stringBuilder10.append("&");
                    stringBuffer.append(stringBuilder10.toString());
                    StringBuilder stringBuilder11 = new StringBuilder();
                    stringBuilder11.append("rid=");
                    stringBuilder11.append(n2.s);
                    stringBuilder11.append("&");
                    stringBuffer.append(stringBuilder11.toString());
                    StringBuilder stringBuilder12 = new StringBuilder();
                    stringBuilder12.append("rid_n=");
                    stringBuilder12.append(n2.u);
                    stringBuilder12.append("&");
                    stringBuffer.append(stringBuilder12.toString());
                    StringBuilder stringBuilder13 = new StringBuilder();
                    stringBuilder13.append("unit_id=");
                    stringBuilder13.append(n2.v);
                    stringBuilder13.append("&");
                    stringBuffer.append(stringBuilder13.toString());
                    StringBuilder stringBuilder14 = new StringBuilder();
                    stringBuilder14.append("offer_url=");
                    stringBuilder14.append(n2.l);
                    stringBuffer.append(stringBuilder14.toString());
                    stringBuffer.append("\n");
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("key=");
                    stringBuilder.append(n2.f);
                    stringBuilder.append("&");
                    stringBuffer.append(stringBuilder.toString());
                    StringBuilder stringBuilder15 = new StringBuilder();
                    stringBuilder15.append("result=");
                    stringBuilder15.append(n2.o);
                    stringBuilder15.append("&");
                    stringBuffer.append(stringBuilder15.toString());
                    StringBuilder stringBuilder16 = new StringBuilder();
                    stringBuilder16.append("duration=");
                    stringBuilder16.append(n2.p);
                    stringBuilder16.append("&");
                    stringBuffer.append(stringBuilder16.toString());
                    StringBuilder stringBuilder17 = new StringBuilder();
                    stringBuilder17.append("video_size=");
                    stringBuilder17.append(n2.q);
                    stringBuilder17.append("&");
                    stringBuffer.append(stringBuilder17.toString());
                    StringBuilder stringBuilder18 = new StringBuilder();
                    stringBuilder18.append("video_length=");
                    stringBuilder18.append(n2.k);
                    stringBuilder18.append("&");
                    stringBuffer.append(stringBuilder18.toString());
                    StringBuilder stringBuilder19 = new StringBuilder();
                    stringBuilder19.append("reason=");
                    stringBuilder19.append(n2.w());
                    stringBuilder19.append("&");
                    stringBuffer.append(stringBuilder19.toString());
                    StringBuilder stringBuilder20 = new StringBuilder();
                    stringBuilder20.append("cid=");
                    stringBuilder20.append(n2.w);
                    stringBuilder20.append("&");
                    stringBuffer.append(stringBuilder20.toString());
                    StringBuilder stringBuilder21 = new StringBuilder();
                    stringBuilder21.append("video_url=");
                    stringBuilder21.append(n2.F);
                    stringBuilder21.append("&");
                    stringBuffer.append(stringBuilder21.toString());
                    StringBuilder stringBuilder22 = new StringBuilder();
                    stringBuilder22.append("rid=");
                    stringBuilder22.append(n2.s);
                    stringBuilder22.append("&");
                    stringBuffer.append(stringBuilder22.toString());
                    StringBuilder stringBuilder23 = new StringBuilder();
                    stringBuilder23.append("rid_n=");
                    stringBuilder23.append(n2.u);
                    stringBuilder23.append("&");
                    stringBuffer.append(stringBuilder23.toString());
                    StringBuilder stringBuilder24 = new StringBuilder();
                    stringBuilder24.append("unit_id=");
                    stringBuilder24.append(n2.v);
                    stringBuilder24.append("&");
                    stringBuffer.append(stringBuilder24.toString());
                    StringBuilder stringBuilder25 = new StringBuilder();
                    stringBuilder25.append("offer_url=");
                    stringBuilder25.append(n2.l);
                    stringBuffer.append(stringBuilder25.toString());
                    stringBuffer.append("\n");
                }
                iterator = iterator2;
            }
            return stringBuffer.toString();
        }
        return null;
    }

    public static String c(n n2) {
        if (n2 != null) {
            StringBuffer stringBuffer = new StringBuffer();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("key=");
            stringBuilder.append(n2.f);
            stringBuilder.append("&");
            stringBuffer.append(stringBuilder.toString());
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("result=");
            stringBuilder2.append(n2.o);
            stringBuilder2.append("&");
            stringBuffer.append(stringBuilder2.toString());
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("duration=");
            stringBuilder3.append(n2.p);
            stringBuilder3.append("&");
            stringBuffer.append(stringBuilder3.toString());
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("cid=");
            stringBuilder4.append(n2.w);
            stringBuilder4.append("&");
            stringBuffer.append(stringBuilder4.toString());
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append("reason=");
            stringBuilder5.append(n2.w());
            stringBuilder5.append("&");
            stringBuffer.append(stringBuilder5.toString());
            StringBuilder stringBuilder6 = new StringBuilder();
            stringBuilder6.append("ad_type=");
            stringBuilder6.append(n2.H);
            stringBuilder6.append("&");
            stringBuffer.append(stringBuilder6.toString());
            StringBuilder stringBuilder7 = new StringBuilder();
            stringBuilder7.append("unit_id=");
            stringBuilder7.append(n2.v);
            stringBuilder7.append("&");
            stringBuffer.append(stringBuilder7.toString());
            StringBuilder stringBuilder8 = new StringBuilder();
            stringBuilder8.append("devid=");
            stringBuilder8.append(n2.d);
            stringBuilder8.append("&");
            stringBuffer.append(stringBuilder8.toString());
            StringBuilder stringBuilder9 = new StringBuilder();
            stringBuilder9.append("mraid_type=");
            stringBuilder9.append(n2.I);
            stringBuilder9.append("&");
            stringBuffer.append(stringBuilder9.toString());
            StringBuilder stringBuilder10 = new StringBuilder();
            stringBuilder10.append("network_type=");
            stringBuilder10.append(n2.g);
            stringBuilder10.append("&");
            stringBuffer.append(stringBuilder10.toString());
            if (!TextUtils.isEmpty((CharSequence)n2.E)) {
                StringBuilder stringBuilder11 = new StringBuilder();
                stringBuilder11.append("endcard_url=");
                stringBuilder11.append(n2.E);
                stringBuilder11.append("&");
                stringBuffer.append(stringBuilder11.toString());
            }
            if (!TextUtils.isEmpty((CharSequence)n2.D)) {
                StringBuilder stringBuilder12 = new StringBuilder();
                stringBuilder12.append("type=");
                stringBuilder12.append(n2.D);
                stringBuilder12.append("&");
                stringBuffer.append(stringBuilder12.toString());
            }
            if (n2.c != null) {
                StringBuilder stringBuilder13 = new StringBuilder();
                stringBuilder13.append("resource_type=");
                stringBuilder13.append(n2.c);
                stringBuilder13.append("&");
                stringBuffer.append(stringBuilder13.toString());
            }
            StringBuilder stringBuilder14 = new StringBuilder();
            stringBuilder14.append("rid_n=");
            stringBuilder14.append(n2.u);
            stringBuilder14.append("&");
            stringBuffer.append(stringBuilder14.toString());
            StringBuilder stringBuilder15 = new StringBuilder();
            stringBuilder15.append("rid=");
            stringBuilder15.append(n2.s);
            stringBuffer.append(stringBuilder15.toString());
            stringBuffer.append("\n");
            return stringBuffer.toString();
        }
        return null;
    }

    public static String c(List<n> list) {
        if (list != null && list.size() > 0) {
            StringBuffer stringBuffer = new StringBuffer();
            for (n n2 : list) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("key=");
                stringBuilder.append(n2.f);
                stringBuilder.append("&");
                stringBuffer.append(stringBuilder.toString());
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("result=");
                stringBuilder2.append(n2.o);
                stringBuilder2.append("&");
                stringBuffer.append(stringBuilder2.toString());
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("duration=");
                stringBuilder3.append(n2.p);
                stringBuilder3.append("&");
                stringBuffer.append(stringBuilder3.toString());
                StringBuilder stringBuilder4 = new StringBuilder();
                stringBuilder4.append("endcard_url=");
                stringBuilder4.append(n2.E);
                stringBuilder4.append("&");
                stringBuffer.append(stringBuilder4.toString());
                StringBuilder stringBuilder5 = new StringBuilder();
                stringBuilder5.append("cid=");
                stringBuilder5.append(n2.w);
                stringBuilder5.append("&");
                stringBuffer.append(stringBuilder5.toString());
                StringBuilder stringBuilder6 = new StringBuilder();
                stringBuilder6.append("unit_id=");
                stringBuilder6.append(n2.v);
                stringBuilder6.append("&");
                stringBuffer.append(stringBuilder6.toString());
                StringBuilder stringBuilder7 = new StringBuilder();
                stringBuilder7.append("reason=");
                stringBuilder7.append(n2.w());
                stringBuilder7.append("&");
                stringBuffer.append(stringBuilder7.toString());
                StringBuilder stringBuilder8 = new StringBuilder();
                stringBuilder8.append("ad_type=");
                stringBuilder8.append(n2.H);
                stringBuilder8.append("&");
                stringBuffer.append(stringBuilder8.toString());
                StringBuilder stringBuilder9 = new StringBuilder();
                stringBuilder9.append("rid=");
                stringBuilder9.append(n2.s);
                stringBuilder9.append("&");
                stringBuffer.append(stringBuilder9.toString());
                StringBuilder stringBuilder10 = new StringBuilder();
                stringBuilder10.append("rid_n=");
                stringBuilder10.append(n2.u);
                stringBuilder10.append("&");
                stringBuffer.append(stringBuilder10.toString());
                StringBuilder stringBuilder11 = new StringBuilder();
                stringBuilder11.append("type=");
                stringBuilder11.append(n2.D);
                stringBuilder11.append("&");
                stringBuffer.append(stringBuilder11.toString());
                StringBuilder stringBuilder12 = new StringBuilder();
                stringBuilder12.append("adspace_t=");
                stringBuilder12.append(n2.J);
                stringBuffer.append(stringBuilder12.toString());
                stringBuffer.append("\n");
            }
            return stringBuffer.toString();
        }
        return null;
    }

    public static String d(n n2) {
        if (n2 != null) {
            StringBuffer stringBuffer = new StringBuffer();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("key=");
            stringBuilder.append(n2.f);
            stringBuilder.append("&");
            stringBuffer.append(stringBuilder.toString());
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("result=");
            stringBuilder2.append(n2.o);
            stringBuilder2.append("&");
            stringBuffer.append(stringBuilder2.toString());
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("duration=");
            stringBuilder3.append(n2.p);
            stringBuilder3.append("&");
            stringBuffer.append(stringBuilder3.toString());
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("cid=");
            stringBuilder4.append(n2.w);
            stringBuilder4.append("&");
            stringBuffer.append(stringBuilder4.toString());
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append("unit_id=");
            stringBuilder5.append(n2.v);
            stringBuilder5.append("&");
            stringBuffer.append(stringBuilder5.toString());
            StringBuilder stringBuilder6 = new StringBuilder();
            stringBuilder6.append("reason=");
            stringBuilder6.append(n2.w());
            stringBuilder6.append("&");
            stringBuffer.append(stringBuilder6.toString());
            StringBuilder stringBuilder7 = new StringBuilder();
            stringBuilder7.append("ad_type=");
            stringBuilder7.append(n2.H);
            stringBuilder7.append("&");
            stringBuffer.append(stringBuilder7.toString());
            StringBuilder stringBuilder8 = new StringBuilder();
            stringBuilder8.append("rid=");
            stringBuilder8.append(n2.s);
            stringBuilder8.append("&");
            stringBuffer.append(stringBuilder8.toString());
            StringBuilder stringBuilder9 = new StringBuilder();
            stringBuilder9.append("rid_n=");
            stringBuilder9.append(n2.u);
            stringBuilder9.append("&");
            stringBuffer.append(stringBuilder9.toString());
            StringBuilder stringBuilder10 = new StringBuilder();
            stringBuilder10.append("network_type=");
            stringBuilder10.append(n2.g);
            stringBuilder10.append("&");
            stringBuffer.append(stringBuilder10.toString());
            StringBuilder stringBuilder11 = new StringBuilder();
            stringBuilder11.append("mraid_type=");
            stringBuilder11.append(n2.I);
            stringBuilder11.append("&");
            stringBuffer.append(stringBuilder11.toString());
            StringBuilder stringBuilder12 = new StringBuilder();
            stringBuilder12.append("devid=");
            stringBuilder12.append(n2.d);
            stringBuilder12.append("&");
            stringBuffer.append(stringBuilder12.toString());
            if (n2.c != null) {
                StringBuilder stringBuilder13 = new StringBuilder();
                stringBuilder13.append("resource_type=");
                stringBuilder13.append(n2.c);
                stringBuilder13.append("&");
                stringBuffer.append(stringBuilder13.toString());
            }
            if (!TextUtils.isEmpty((CharSequence)n2.E)) {
                StringBuilder stringBuilder14 = new StringBuilder();
                stringBuilder14.append("endcard_url=");
                stringBuilder14.append(n2.E);
                stringBuilder14.append("&");
                stringBuffer.append(stringBuilder14.toString());
            }
            StringBuilder stringBuilder15 = new StringBuilder();
            stringBuilder15.append("type=");
            stringBuilder15.append(n2.D);
            stringBuffer.append(stringBuilder15.toString());
            return stringBuffer.toString();
        }
        return null;
    }

    public static String d(List<n> list) {
        if (list != null && list.size() > 0) {
            StringBuffer stringBuffer = new StringBuffer();
            for (n n2 : list) {
                if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_general_data")) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("key=");
                    stringBuilder.append(n2.f);
                    stringBuilder.append("&");
                    stringBuffer.append(stringBuilder.toString());
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("network_type=");
                    stringBuilder2.append(n2.g);
                    stringBuilder2.append("&");
                    stringBuffer.append(stringBuilder2.toString());
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("result=");
                    stringBuilder3.append(n2.o);
                    stringBuilder3.append("&");
                    stringBuffer.append(stringBuilder3.toString());
                    StringBuilder stringBuilder4 = new StringBuilder();
                    stringBuilder4.append("cid=");
                    stringBuilder4.append(n2.w);
                    stringBuilder4.append("&");
                    stringBuffer.append(stringBuilder4.toString());
                    StringBuilder stringBuilder5 = new StringBuilder();
                    stringBuilder5.append("template_url=");
                    stringBuilder5.append(n2.x);
                    stringBuilder5.append("&");
                    stringBuffer.append(stringBuilder5.toString());
                    StringBuilder stringBuilder6 = new StringBuilder();
                    stringBuilder6.append("reason=");
                    stringBuilder6.append(n2.w());
                    stringBuilder6.append("&");
                    stringBuffer.append(stringBuilder6.toString());
                    StringBuilder stringBuilder7 = new StringBuilder();
                    stringBuilder7.append("rid=");
                    stringBuilder7.append(n2.s);
                    stringBuilder7.append("&");
                    stringBuffer.append(stringBuilder7.toString());
                    StringBuilder stringBuilder8 = new StringBuilder();
                    stringBuilder8.append("rid_n=");
                    stringBuilder8.append(n2.u);
                    stringBuilder8.append("&");
                    stringBuffer.append(stringBuilder8.toString());
                    StringBuilder stringBuilder9 = new StringBuilder();
                    stringBuilder9.append("unit_id=");
                    stringBuilder9.append(n2.v);
                    stringBuilder9.append("&");
                    stringBuffer.append(stringBuilder9.toString());
                    stringBuffer.append("\n");
                    continue;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("key=");
                stringBuilder.append(n2.f);
                stringBuilder.append("&");
                stringBuffer.append(stringBuilder.toString());
                StringBuilder stringBuilder10 = new StringBuilder();
                stringBuilder10.append("result=");
                stringBuilder10.append(n2.o);
                stringBuilder10.append("&");
                stringBuffer.append(stringBuilder10.toString());
                StringBuilder stringBuilder11 = new StringBuilder();
                stringBuilder11.append("cid=");
                stringBuilder11.append(n2.w);
                stringBuilder11.append("&");
                stringBuffer.append(stringBuilder11.toString());
                StringBuilder stringBuilder12 = new StringBuilder();
                stringBuilder12.append("template_url=");
                stringBuilder12.append(n2.x);
                stringBuilder12.append("&");
                stringBuffer.append(stringBuilder12.toString());
                StringBuilder stringBuilder13 = new StringBuilder();
                stringBuilder13.append("reason=");
                stringBuilder13.append(n2.w());
                stringBuilder13.append("&");
                stringBuffer.append(stringBuilder13.toString());
                StringBuilder stringBuilder14 = new StringBuilder();
                stringBuilder14.append("rid=");
                stringBuilder14.append(n2.s);
                stringBuilder14.append("&");
                stringBuffer.append(stringBuilder14.toString());
                StringBuilder stringBuilder15 = new StringBuilder();
                stringBuilder15.append("rid_n=");
                stringBuilder15.append(n2.u);
                stringBuilder15.append("&");
                stringBuffer.append(stringBuilder15.toString());
                StringBuilder stringBuilder16 = new StringBuilder();
                stringBuilder16.append("unit_id=");
                stringBuilder16.append(n2.v);
                stringBuilder16.append("&");
                stringBuffer.append(stringBuilder16.toString());
                stringBuffer.append("\n");
            }
            return stringBuffer.toString();
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String e(n n2) {
        if (n2 == null) return null;
        try {
            StringBuffer stringBuffer = new StringBuffer();
            boolean bl = com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_general_data");
            if (bl) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("key=");
                stringBuilder.append(n2.f);
                stringBuilder.append("&");
                stringBuffer.append(stringBuilder.toString());
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("error=");
                stringBuilder2.append(af.d(n2.z));
                stringBuilder2.append("&");
                stringBuffer.append(stringBuilder2.toString());
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("template_url=");
                stringBuilder3.append(af.d(n2.x));
                stringBuilder3.append("&");
                stringBuffer.append(stringBuilder3.toString());
                StringBuilder stringBuilder4 = new StringBuilder();
                stringBuilder4.append("unit_id=");
                stringBuilder4.append(af.d(n2.v));
                stringBuilder4.append("&");
                stringBuffer.append(stringBuilder4.toString());
                StringBuilder stringBuilder5 = new StringBuilder();
                stringBuilder5.append("cid=");
                stringBuilder5.append(af.d(n2.w));
                stringBuilder5.append("&");
                stringBuffer.append(stringBuilder5.toString());
                StringBuilder stringBuilder6 = new StringBuilder();
                stringBuilder6.append("network_str=");
                stringBuilder6.append(n2.h);
                stringBuilder6.append("&");
                stringBuffer.append(stringBuilder6.toString());
                StringBuilder stringBuilder7 = new StringBuilder();
                stringBuilder7.append("network_type=");
                stringBuilder7.append(n2.g);
                stringBuffer.append(stringBuilder7.toString());
                return stringBuffer.toString();
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("key=");
                stringBuilder.append(n2.f);
                stringBuilder.append("&");
                stringBuffer.append(stringBuilder.toString());
                StringBuilder stringBuilder8 = new StringBuilder();
                stringBuilder8.append("error=");
                stringBuilder8.append(af.d(n2.z));
                stringBuilder8.append("&");
                stringBuffer.append(stringBuilder8.toString());
                StringBuilder stringBuilder9 = new StringBuilder();
                stringBuilder9.append("template_url=");
                stringBuilder9.append(af.d(n2.x));
                stringBuilder9.append("&");
                stringBuffer.append(stringBuilder9.toString());
                StringBuilder stringBuilder10 = new StringBuilder();
                stringBuilder10.append("unit_id=");
                stringBuilder10.append(af.d(n2.v));
                stringBuilder10.append("&");
                stringBuffer.append(stringBuilder10.toString());
                StringBuilder stringBuilder11 = new StringBuilder();
                stringBuilder11.append("cid=");
                stringBuilder11.append(af.d(n2.w));
                stringBuilder11.append("&");
                stringBuffer.append(stringBuilder11.toString());
            }
            return stringBuffer.toString();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return null;
    }

    public static String e(List<n> list) {
        if (list != null && list.size() > 0) {
            StringBuffer stringBuffer = new StringBuffer();
            for (n n2 : list) {
                if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_general_data")) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("key=");
                    stringBuilder.append(n2.f);
                    stringBuilder.append("&");
                    stringBuffer.append(stringBuilder.toString());
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("network_type=");
                    stringBuilder2.append(n2.g);
                    stringBuilder2.append("&");
                    stringBuffer.append(stringBuilder2.toString());
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("cid=");
                    stringBuilder3.append(n2.w);
                    stringBuilder3.append("&");
                    stringBuffer.append(stringBuilder3.toString());
                    StringBuilder stringBuilder4 = new StringBuilder();
                    stringBuilder4.append("image_url=");
                    stringBuilder4.append(n2.G);
                    stringBuilder4.append("&");
                    stringBuffer.append(stringBuilder4.toString());
                    StringBuilder stringBuilder5 = new StringBuilder();
                    stringBuilder5.append("reason=");
                    stringBuilder5.append(n2.w());
                    stringBuilder5.append("&");
                    stringBuffer.append(stringBuilder5.toString());
                    StringBuilder stringBuilder6 = new StringBuilder();
                    stringBuilder6.append("rid=");
                    stringBuilder6.append(n2.s);
                    stringBuilder6.append("&");
                    stringBuffer.append(stringBuilder6.toString());
                    StringBuilder stringBuilder7 = new StringBuilder();
                    stringBuilder7.append("rid_n=");
                    stringBuilder7.append(n2.u);
                    stringBuilder7.append("&");
                    stringBuffer.append(stringBuilder7.toString());
                    StringBuilder stringBuilder8 = new StringBuilder();
                    stringBuilder8.append("unit_id=");
                    stringBuilder8.append(n2.v);
                    stringBuilder8.append("&");
                    stringBuffer.append(stringBuilder8.toString());
                    stringBuffer.append("\n");
                    continue;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("key=");
                stringBuilder.append(n2.f);
                stringBuilder.append("&");
                stringBuffer.append(stringBuilder.toString());
                StringBuilder stringBuilder9 = new StringBuilder();
                stringBuilder9.append("cid=");
                stringBuilder9.append(n2.w);
                stringBuilder9.append("&");
                stringBuffer.append(stringBuilder9.toString());
                StringBuilder stringBuilder10 = new StringBuilder();
                stringBuilder10.append("image_url=");
                stringBuilder10.append(n2.G);
                stringBuilder10.append("&");
                stringBuffer.append(stringBuilder10.toString());
                StringBuilder stringBuilder11 = new StringBuilder();
                stringBuilder11.append("reason=");
                stringBuilder11.append(n2.w());
                stringBuilder11.append("&");
                stringBuffer.append(stringBuilder11.toString());
                StringBuilder stringBuilder12 = new StringBuilder();
                stringBuilder12.append("rid=");
                stringBuilder12.append(n2.s);
                stringBuilder12.append("&");
                stringBuffer.append(stringBuilder12.toString());
                StringBuilder stringBuilder13 = new StringBuilder();
                stringBuilder13.append("rid_n=");
                stringBuilder13.append(n2.u);
                stringBuilder13.append("&");
                stringBuffer.append(stringBuilder13.toString());
                StringBuilder stringBuilder14 = new StringBuilder();
                stringBuilder14.append("unit_id=");
                stringBuilder14.append(n2.v);
                stringBuilder14.append("&");
                stringBuffer.append(stringBuilder14.toString());
                stringBuffer.append("\n");
            }
            return stringBuffer.toString();
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String f(n n2) {
        if (n2 == null) return null;
        try {
            StringBuffer stringBuffer = new StringBuffer();
            boolean bl = com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_general_data");
            if (bl) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("key=");
                stringBuilder.append(n2.f);
                stringBuilder.append("&");
                stringBuffer.append(stringBuilder.toString());
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("event=");
                stringBuilder2.append(af.d(n2.A));
                stringBuilder2.append("&");
                stringBuffer.append(stringBuilder2.toString());
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("template=");
                stringBuilder3.append(af.d(n2.y));
                stringBuilder3.append("&");
                stringBuffer.append(stringBuilder3.toString());
                StringBuilder stringBuilder4 = new StringBuilder();
                stringBuilder4.append("layout=");
                stringBuilder4.append(af.d(n2.B));
                stringBuilder4.append("&");
                stringBuffer.append(stringBuilder4.toString());
                StringBuilder stringBuilder5 = new StringBuilder();
                stringBuilder5.append("unit_id=");
                stringBuilder5.append(af.d(n2.v));
                stringBuilder5.append("&");
                stringBuffer.append(stringBuilder5.toString());
                StringBuilder stringBuilder6 = new StringBuilder();
                stringBuilder6.append("cid=");
                stringBuilder6.append(af.d(n2.w));
                stringBuilder6.append("&");
                stringBuffer.append(stringBuilder6.toString());
                StringBuilder stringBuilder7 = new StringBuilder();
                stringBuilder7.append("network_str=");
                stringBuilder7.append(n2.h);
                stringBuilder7.append("&");
                stringBuffer.append(stringBuilder7.toString());
                StringBuilder stringBuilder8 = new StringBuilder();
                stringBuilder8.append("network_type=");
                stringBuilder8.append(n2.g);
                stringBuffer.append(stringBuilder8.toString());
                return stringBuffer.toString();
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("key=");
                stringBuilder.append(n2.f);
                stringBuilder.append("&");
                stringBuffer.append(stringBuilder.toString());
                StringBuilder stringBuilder9 = new StringBuilder();
                stringBuilder9.append("event=");
                stringBuilder9.append(af.d(n2.A));
                stringBuilder9.append("&");
                stringBuffer.append(stringBuilder9.toString());
                StringBuilder stringBuilder10 = new StringBuilder();
                stringBuilder10.append("template=");
                stringBuilder10.append(af.d(n2.y));
                stringBuilder10.append("&");
                stringBuffer.append(stringBuilder10.toString());
                StringBuilder stringBuilder11 = new StringBuilder();
                stringBuilder11.append("layout=");
                stringBuilder11.append(af.d(n2.B));
                stringBuilder11.append("&");
                stringBuffer.append(stringBuilder11.toString());
                StringBuilder stringBuilder12 = new StringBuilder();
                stringBuilder12.append("unit_id=");
                stringBuilder12.append(af.d(n2.v));
                stringBuilder12.append("&");
                stringBuffer.append(stringBuilder12.toString());
                StringBuilder stringBuilder13 = new StringBuilder();
                stringBuilder13.append("cid=");
                stringBuilder13.append(af.d(n2.w));
                stringBuilder13.append("&");
                stringBuffer.append(stringBuilder13.toString());
            }
            return stringBuffer.toString();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return null;
    }

    public static String f(List<n> list) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    StringBuffer stringBuffer = new StringBuffer();
                    Iterator iterator = list.iterator();
                    while (iterator.hasNext()) {
                        stringBuffer.append(((n)iterator.next()).C);
                        stringBuffer.append("\n");
                    }
                    String string2 = stringBuffer.toString();
                    return string2;
                }
            }
            catch (Throwable throwable) {
                aa.b("VideoReportData", throwable.getMessage(), throwable);
            }
        }
        return null;
    }

    public static String g(n n2) {
        if (n2 != null) {
            StringBuffer stringBuffer = new StringBuffer();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("key=");
            stringBuilder.append(n2.f);
            stringBuilder.append("&");
            stringBuffer.append(stringBuilder.toString());
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("cid=");
            stringBuilder2.append(n2.w);
            stringBuilder2.append("&");
            stringBuffer.append(stringBuilder2.toString());
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("rid=");
            stringBuilder3.append(n2.s);
            stringBuilder3.append("&");
            stringBuffer.append(stringBuilder3.toString());
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("rid_n=");
            stringBuilder4.append(n2.u);
            stringBuilder4.append("&");
            stringBuffer.append(stringBuilder4.toString());
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append("unit_id=");
            stringBuilder5.append(n2.v);
            stringBuilder5.append("&");
            stringBuffer.append(stringBuilder5.toString());
            StringBuilder stringBuilder6 = new StringBuilder();
            stringBuilder6.append("network_type=");
            stringBuilder6.append(n2.g);
            stringBuilder6.append("&");
            stringBuffer.append(stringBuilder6.toString());
            StringBuilder stringBuilder7 = new StringBuilder();
            stringBuilder7.append("mraid_type=");
            stringBuilder7.append(n2.I);
            stringBuilder7.append("&");
            stringBuffer.append(stringBuilder7.toString());
            stringBuffer.append("platform=1");
            return stringBuffer.toString();
        }
        return "";
    }

    public static String h(n n2) {
        if (n2 != null) {
            StringBuffer stringBuffer = new StringBuffer();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("key=");
            stringBuilder.append(n2.f);
            stringBuilder.append("&");
            stringBuffer.append(stringBuilder.toString());
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("cid=");
            stringBuilder2.append(n2.w);
            stringBuilder2.append("&");
            stringBuffer.append(stringBuilder2.toString());
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("rid=");
            stringBuilder3.append(n2.s);
            stringBuilder3.append("&");
            stringBuffer.append(stringBuilder3.toString());
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("rid_n=");
            stringBuilder4.append(n2.u);
            stringBuilder4.append("&");
            stringBuffer.append(stringBuilder4.toString());
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append("unit_id=");
            stringBuilder5.append(n2.v);
            stringBuilder5.append("&");
            stringBuffer.append(stringBuilder5.toString());
            StringBuilder stringBuilder6 = new StringBuilder();
            stringBuilder6.append("reason=");
            stringBuilder6.append(n2.w());
            stringBuilder6.append("&");
            stringBuffer.append(stringBuilder6.toString());
            StringBuilder stringBuilder7 = new StringBuilder();
            stringBuilder7.append("case=");
            stringBuilder7.append(n2.n);
            stringBuilder7.append("&");
            stringBuffer.append(stringBuilder7.toString());
            StringBuilder stringBuilder8 = new StringBuilder();
            stringBuilder8.append("network_type=");
            stringBuilder8.append(n2.g);
            stringBuffer.append(stringBuilder8.toString());
            return stringBuffer.toString();
        }
        return "";
    }

    public final String A() {
        return this.h;
    }

    public final int B() {
        return this.i;
    }

    public final int C() {
        return this.o;
    }

    public final String a() {
        return this.c;
    }

    public final void a(int n2) {
        this.K = n2;
    }

    public final void a(String string2) {
        this.c = string2;
    }

    public final String b() {
        return this.d;
    }

    public final void b(int n2) {
        this.I = n2;
    }

    public final void b(String string2) {
        this.d = string2;
    }

    public final String c() {
        return this.e;
    }

    public final void c(int n2) {
        this.J = n2;
    }

    public final void c(String string2) {
        this.e = URLEncoder.encode((String)string2);
    }

    public final int d() {
        return this.K;
    }

    public final void d(int n2) {
        this.g = n2;
    }

    public final void d(String string2) {
        try {
            if (!TextUtils.isEmpty((CharSequence)string2)) {
                this.G = URLEncoder.encode((String)string2, (String)"utf-8");
                return;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public final String e() {
        return this.G;
    }

    public final void e(int n2) {
        this.o = n2;
    }

    public final void e(String string2) {
        try {
            if (!TextUtils.isEmpty((CharSequence)string2)) {
                this.F = URLEncoder.encode((String)string2, (String)"utf-8");
                return;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public final String f() {
        return this.F;
    }

    public final void f(String string2) {
        try {
            if (!TextUtils.isEmpty((CharSequence)string2)) {
                this.E = URLEncoder.encode((String)string2, (String)"utf-8");
                return;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public final String g() {
        return this.E;
    }

    public final void g(String string2) {
        this.D = string2;
    }

    public final String h() {
        return this.D;
    }

    public final void h(String string2) {
        this.H = string2;
    }

    public final String i() {
        return this.H;
    }

    public final void i(String string2) {
        try {
            if (!TextUtils.isEmpty((CharSequence)string2)) {
                this.x = URLEncoder.encode((String)string2, (String)"utf-8");
                return;
            }
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            unsupportedEncodingException.printStackTrace();
        }
    }

    public final String j() {
        return this.x;
    }

    public final void j(String string2) {
        this.z = string2;
    }

    public final int k() {
        return this.I;
    }

    public final void k(String string2) {
        this.L = string2;
    }

    public final int l() {
        return this.J;
    }

    public final void l(String string2) {
        this.M = string2;
    }

    public final String m() {
        return this.L;
    }

    public final void m(String string2) {
        this.s = string2;
    }

    public final String n() {
        return this.M;
    }

    public final void n(String string2) {
        this.t = string2;
    }

    public final String o() {
        return this.s;
    }

    public final void o(String string2) {
        this.u = string2;
    }

    public final String p() {
        return this.u;
    }

    public final void p(String string2) {
        this.v = string2;
    }

    public final String q() {
        return this.v;
    }

    public final void q(String string2) {
        this.w = string2;
    }

    public final String r() {
        return this.w;
    }

    public final void r(String string2) {
        this.f = string2;
    }

    public final String s() {
        return this.f;
    }

    public final void s(String string2) {
        this.m = string2;
    }

    public final int t() {
        return this.j;
    }

    public final void t(String string2) {
        this.p = string2;
    }

    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RewardReportData [key=");
        stringBuilder.append(this.f);
        stringBuilder.append(", networkType=");
        stringBuilder.append(this.g);
        stringBuilder.append(", isCompleteView=");
        stringBuilder.append(this.i);
        stringBuilder.append(", watchedMillis=");
        stringBuilder.append(this.j);
        stringBuilder.append(", videoLength=");
        stringBuilder.append(this.k);
        stringBuilder.append(", offerUrl=");
        stringBuilder.append(this.l);
        stringBuilder.append(", reason=");
        stringBuilder.append(this.m);
        stringBuilder.append(", result=");
        stringBuilder.append(this.o);
        stringBuilder.append(", duration=");
        stringBuilder.append(this.p);
        stringBuilder.append(", videoSize=");
        stringBuilder.append(this.q);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    public final int u() {
        return this.k;
    }

    public final void u(String string2) {
        this.h = string2;
    }

    public final String v() {
        return this.l;
    }

    public final String w() {
        if (TextUtils.isEmpty((CharSequence)this.m)) {
            return "";
        }
        return this.m;
    }

    public final String x() {
        return this.p;
    }

    public final long y() {
        return this.q;
    }

    public final int z() {
        return this.g;
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.adexpress.b.m
 *  com.bytedance.sdk.component.adexpress.dynamic.c.i
 *  com.bytedance.sdk.component.adexpress.dynamic.c.j
 *  java.lang.CharSequence
 *  java.lang.CloneNotSupportedException
 *  java.lang.Cloneable
 *  java.lang.Float
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.component.adexpress.dynamic.c;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.b.m;
import com.bytedance.sdk.component.adexpress.dynamic.b.e;
import com.bytedance.sdk.component.adexpress.dynamic.b.f;
import com.bytedance.sdk.component.adexpress.dynamic.b.h;
import com.bytedance.sdk.component.adexpress.dynamic.c.i;
import com.bytedance.sdk.component.adexpress.dynamic.c.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class a {
    public Map<String, c> a = new HashMap();
    public Map<String, c> b = new HashMap();
    public Map<String, c> c = new HashMap();
    private double d = Math.random();
    private double e;
    private int f;
    private double g;
    private String h;
    private m i;

    public a(double d2, int n2, double d3, String string, m m2) {
        this.e = d2;
        this.f = n2;
        this.g = d3;
        this.h = string;
        this.i = m2;
    }

    private c a(String string, b b2, boolean bl, boolean bl2, int n2, h h2) {
        JSONObject jSONObject = b.a(b2);
        return j.a((String)string, (String)h2.j().b(), (String)jSONObject.toString(), (boolean)bl, (boolean)bl2, (int)n2, (h)h2, (double)this.e, (int)this.f, (double)this.g, (String)this.h, (m)this.i);
    }

    private void a(h h2, c c2) {
        String string = this.e(h2);
        this.a.put((Object)string, (Object)c2);
    }

    private void a(List<List<h>> list, float f2, float f3) {
        if (list != null) {
            if (list.size() <= 0) {
                return;
            }
            Iterator iterator = list.iterator();
            int n2 = 0;
            boolean bl = false;
            while (iterator.hasNext()) {
                if (!this.a((List<h>)((List)iterator.next()), false)) continue;
                bl = true;
            }
            ArrayList arrayList = new ArrayList();
            for (List list2 : list) {
                a a2 = new a();
                boolean bl2 = this.a((List<h>)list2, bl ^ true);
                c c2 = this.b((List<h>)list2, f2, f3);
                float f4 = bl2 ? 1.0f : c2.b;
                a2.a = f4;
                a2.b = bl2 ^ true;
                arrayList.add((Object)a2);
            }
            List list3 = i.a((float)f3, (List)arrayList);
            while (n2 < list.size()) {
                if (((a)arrayList.get((int)n2)).a != ((a)list3.get((int)n2)).a) {
                    List list4 = (List)list.get(n2);
                    this.c((List<h>)list4);
                    this.b((List<h>)list4, f2, ((a)list3.get((int)n2)).a);
                }
                ++n2;
            }
        }
    }

    private void a(List<a> list, float f2, List<h> list2) {
        Iterator iterator = list.iterator();
        float f3 = 0.0f;
        while (iterator.hasNext()) {
            a a2 = (a)iterator.next();
            if (!a2.b) continue;
            f3 += a2.a;
        }
        if (f3 > f2) {
            int n2 = 0;
            int n3 = 0;
            for (int i2 = 0; i2 < list2.size(); ++i2) {
                if (!((a)list.get((int)i2)).b || !((h)list2.get(i2)).t()) continue;
                ++n3;
            }
            if (n3 > 0) {
                float f4 = (float)(Math.ceil((double)(1000.0f * ((f3 - f2) / (float)n3))) / 1000.0);
                while (n2 < list2.size()) {
                    a a3 = (a)list.get(n2);
                    if (a3.b && ((h)list2.get(n2)).t()) {
                        a3.a -= f4;
                    }
                    ++n2;
                }
            }
        }
    }

    private void a(List<h> list, c c2) {
        String string = this.d(list);
        this.b.put((Object)string, (Object)c2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean a(List<h> list, boolean bl) {
        for (h h2 : list) {
            f f2 = h2.j().e();
            String string = f2.z();
            if (TextUtils.equals((CharSequence)string, (CharSequence)"flex")) {
                do {
                    return true;
                    break;
                } while (true);
            }
            if (!bl || (!TextUtils.equals((CharSequence)f2.A(), (CharSequence)"flex") || !TextUtils.equals((CharSequence)f2.z(), (CharSequence)"scale") || (Integer)e.a.get((Object)h2.j().b()) != 7) && !TextUtils.equals((CharSequence)string, (CharSequence)"flex")) continue;
            return true;
        }
        boolean bl2 = false;
        if (bl2) {
            return true;
        }
        Iterator iterator = list.iterator();
        do {
            if (!iterator.hasNext()) return false;
        } while (!this.c((h)iterator.next()));
        return true;
    }

    private c b(List<h> list, float f2, float f3) {
        c c2 = this.a(list);
        if (c2 == null || c2.a == 0.0f && c2.b == 0.0f) {
            c2 = this.c(list, f2, f3);
            this.a(list, c2);
        }
        return c2;
    }

    private boolean b(h h2) {
        if (h2 == null) {
            return false;
        }
        if (TextUtils.equals((CharSequence)h2.j().e().z(), (CharSequence)"flex")) {
            return true;
        }
        return this.c(h2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private boolean b(List<h> var1_1) {
        var2_2 = var1_1.iterator();
        while (var2_2.hasNext()) {
            if (!TextUtils.equals((CharSequence)((h)var2_2.next()).j().e().A(), (CharSequence)"flex")) continue;
            return true;
        }
        var3_3 = false;
        if (var3_3) {
            return true;
        }
        var4_4 = var1_1.iterator();
        block1 : do {
            var5_5 = false;
            block2 : do lbl-1000: // 3 sources:
            {
                if (var4_4.hasNext() == false) return var5_5;
                var6_6 = (h)var4_4.next();
                if (!TextUtils.equals((CharSequence)var6_6.j().e().A(), (CharSequence)"auto") || (var7_7 = var6_6.q()) == null) ** GOTO lbl-1000
                var8_8 = var7_7.iterator();
                var9_9 = 0;
                do {
                    if (!var8_8.hasNext()) continue block2;
                    var10_10 = (List)var8_8.next();
                    ++var9_9;
                    if (!this.b((List<h>)var10_10)) continue block1;
                    if (var9_9 != var10_10.size()) continue;
                    var5_5 = true;
                } while (true);
                break;
            } while (true);
            break;
        } while (true);
    }

    private c c(List<h> list, float f2, float f3) {
        this.d(list);
        c c2 = new c();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (h h2 : list) {
            f f4 = h2.j().e();
            if (f4.V() == 1 || f4.V() == 2) {
                arrayList.add((Object)h2);
            }
            if (f4.V() == 1 || f4.V() == 2) continue;
            arrayList2.add((Object)h2);
        }
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            this.c((h)iterator.next(), f2, f3);
        }
        if (arrayList2.size() <= 0) {
            return c2;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator iterator2 = arrayList2.iterator();
        while (iterator2.hasNext()) {
            arrayList3.add((Object)Float.valueOf((float)this.c((h)((h)iterator2.next()), (float)f2, (float)f3).a));
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i2 = 0; i2 < arrayList2.size(); ++i2) {
            h h3 = (h)arrayList2.get(i2);
            String string = h3.j().e().A();
            float f5 = h3.h();
            boolean bl = TextUtils.equals((CharSequence)string, (CharSequence)"flex");
            if (TextUtils.equals((CharSequence)string, (CharSequence)"auto")) {
                List<List<h>> list2 = h3.q();
                if (list2 != null && list2.size() > 0) {
                    Iterator iterator3 = list2.iterator();
                    while (iterator3.hasNext()) {
                        if (!this.b((List<h>)((List)iterator3.next()))) continue;
                        bl = true;
                        break;
                    }
                } else {
                    bl = false;
                }
            }
            a a2 = new a();
            if (!bl) {
                f5 = ((Float)arrayList3.get(i2)).floatValue();
            }
            a2.a = f5;
            a2.b = bl ^ true;
            float f6 = 0.0f;
            if (bl) {
                f6 = ((Float)arrayList3.get(i2)).floatValue();
            }
            a2.c = f6;
            arrayList4.add((Object)a2);
        }
        this.a((List<a>)arrayList4, f2, (List<h>)arrayList2);
        List list3 = i.a((float)f2, (List)arrayList4);
        float f7 = 0.0f;
        for (int i3 = 0; i3 < arrayList2.size(); ++i3) {
            f7 += ((a)list3.get((int)i3)).a;
            if (((Float)arrayList3.get(i3)).floatValue() == ((a)list3.get((int)i3)).a) continue;
            this.d((h)arrayList2.get(i3));
        }
        Iterator iterator4 = arrayList2.iterator();
        int n2 = 0;
        boolean bl = false;
        while (iterator4.hasNext()) {
            h h4 = (h)iterator4.next();
            ++n2;
            if (!this.b(h4)) {
                bl = false;
                break;
            }
            if (n2 != arrayList2.size()) continue;
            bl = true;
        }
        float f8 = 0.0f;
        if (bl) {
            f8 = f3;
        }
        ArrayList arrayList5 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); ++i4) {
            h h5 = (h)arrayList2.get(i4);
            c c3 = this.c(h5, ((a)list3.get((int)i4)).a, f3);
            if (!this.b(h5)) {
                f8 = Math.max((float)f8, (float)c3.b);
            }
            arrayList5.add((Object)c3);
        }
        ArrayList arrayList6 = new ArrayList();
        Iterator iterator5 = arrayList5.iterator();
        while (iterator5.hasNext()) {
            arrayList6.add((Object)Float.valueOf((float)((c)iterator5.next()).b));
        }
        if (!bl) {
            for (int i5 = 0; i5 < arrayList2.size(); ++i5) {
                h h6 = (h)arrayList2.get(i5);
                if (!this.b(h6) || ((Float)arrayList6.get(i5)).floatValue() == f8) continue;
                this.d(h6);
                this.c(h6, ((a)list3.get((int)i5)).a, f8);
            }
        }
        c2.a = f7;
        c2.b = f8;
        return c2;
    }

    private void c(List<h> list) {
        if (list != null) {
            if (list.size() <= 0) {
                return;
            }
            String string = this.d(list);
            this.b.remove((Object)string);
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                this.d((h)iterator.next());
            }
        }
    }

    private boolean c(h h2) {
        if (h2.r()) {
            return false;
        }
        if (!TextUtils.equals((CharSequence)h2.j().e().z(), (CharSequence)"auto")) {
            return false;
        }
        List<List<h>> list = h2.q();
        if (list != null) {
            if (list.size() <= 0) {
                return false;
            }
            if (list.size() == 1) {
                Iterator iterator = ((List)list.get(0)).iterator();
                while (iterator.hasNext()) {
                    if (this.b((h)iterator.next())) continue;
                    return false;
                }
                return true;
            }
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                if (!this.a((List<h>)((List)iterator.next()), true)) continue;
                return true;
            }
        }
        return false;
    }

    private String d(List<h> list) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); ++i2) {
            String string = ((h)list.get(i2)).c();
            if (i2 < -1 + list.size()) {
                stringBuilder.append(string);
                stringBuilder.append("-");
                continue;
            }
            stringBuilder.append(string);
        }
        return stringBuilder.toString();
    }

    private void d(h h2) {
        String string = this.e(h2);
        this.a.remove((Object)string);
        List<List<h>> list = h2.q();
        if (list != null) {
            if (list.size() <= 0) {
                return;
            }
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                this.c((List<h>)((List)iterator.next()));
            }
        }
    }

    private c e(h h2, float f2, float f3) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(h2.c());
        stringBuilder.append("_");
        stringBuilder.append(f2);
        stringBuilder.append("_");
        stringBuilder.append(f3);
        String string = stringBuilder.toString();
        if (this.c.containsKey((Object)string)) {
            return (c)this.c.get((Object)string);
        }
        c c2 = this.f(h2, f2, f3);
        this.c.put((Object)string, (Object)c2);
        return c2;
    }

    private String e(h h2) {
        return h2.c();
    }

    private c f(h h2, float f2, float f3) {
        new c();
        f f4 = h2.j().e();
        h2.j().c();
        f4.S();
        float f5 = f4.r();
        int n2 = f4.R();
        double d2 = f4.Q();
        int n3 = f4.T();
        boolean bl = f4.K();
        boolean bl2 = f4.U();
        int n4 = f4.L();
        b b2 = new b();
        b2.a = f5;
        b2.b = n2;
        b2.c = n3;
        b2.d = d2;
        b2.e = f2;
        return this.a(h2.j().c(), b2, bl, bl2, n4, h2);
    }

    public c a(h h2) {
        String string = this.e(h2);
        return (c)this.a.get((Object)string);
    }

    /*
     * Enabled aggressive block sorting
     */
    public c a(h h2, float f2, float f3) {
        float f4;
        float f5;
        String string;
        float f6;
        block12 : {
            float f7;
            block15 : {
                float f8;
                float f9;
                block13 : {
                    float f10;
                    String string2;
                    block14 : {
                        block11 : {
                            if (TextUtils.isEmpty((CharSequence)h2.j().c()) && h2.j().e().ab() == null) {
                                return new c(0.0f, 0.0f);
                            }
                            if (TextUtils.equals((CharSequence)h2.j().b(), (CharSequence)"creative-playable-bait")) {
                                return new c(0.0f, 0.0f);
                            }
                            f7 = h2.h();
                            f5 = h2.i();
                            f f11 = h2.j().e();
                            string2 = f11.A();
                            string = f11.z();
                            f6 = h2.m();
                            f4 = h2.n();
                            f10 = h2.o();
                            f9 = h2.p();
                            if (!TextUtils.equals((CharSequence)string2, (CharSequence)"fixed")) break block11;
                            f2 = Math.min((float)f7, (float)f2);
                            if (!TextUtils.equals((CharSequence)string, (CharSequence)"auto")) break block12;
                            f8 = this.b((h)h2, (float)(f2 - f10), (float)(f3 - f9)).b;
                            break block13;
                        }
                        if (!TextUtils.equals((CharSequence)string2, (CharSequence)"auto")) break block14;
                        c c2 = this.b(h2, f2 - f10, f3 - f9);
                        f2 = f10 + c2.a;
                        if (!TextUtils.equals((CharSequence)string, (CharSequence)"auto")) break block12;
                        f8 = c2.b;
                        break block13;
                    }
                    if (!TextUtils.equals((CharSequence)string2, (CharSequence)"flex")) break block15;
                    if (!TextUtils.equals((CharSequence)string, (CharSequence)"auto")) break block12;
                    f8 = this.b((h)h2, (float)(f2 - f10), (float)(f3 - f9)).b;
                }
                f5 = f8 + f9;
                break block12;
            }
            f2 = f7;
        }
        if (TextUtils.equals((CharSequence)string, (CharSequence)"scale")) {
            float f12 = f4 + (float)Math.round((float)((f2 - f6) / f5));
            if (f12 > f3) {
                f2 = f6 + (float)Math.round((float)(f5 * (f3 - f4)));
            } else {
                f3 = f12;
            }
        } else if (TextUtils.equals((CharSequence)string, (CharSequence)"fixed")) {
            f3 = Math.min((float)(f5 + f4), (float)f3);
        } else if (!TextUtils.equals((CharSequence)string, (CharSequence)"flex")) {
            f3 = f5;
        }
        c c3 = new c();
        c3.a = f2;
        c3.b = f3;
        return c3;
    }

    public c a(List<h> list) {
        String string = this.d(list);
        return (c)this.b.get((Object)string);
    }

    public void a() {
        this.c.clear();
        this.a.clear();
        this.b.clear();
    }

    public c b(h h2, float f2, float f3) {
        c c2 = new c();
        if (h2.j().e() == null) {
            return c2;
        }
        c c3 = this.e(h2, f2, f3);
        float f4 = c3.a;
        float f5 = c3.b;
        c2.a = Math.min((float)f4, (float)f2);
        c2.b = Math.min((float)f5, (float)f3);
        return c2;
    }

    public c c(h h2, float f2, float f3) {
        if (h2 == null) {
            return null;
        }
        c c2 = this.a(h2);
        if (c2 == null || c2.a == 0.0f && c2.b == 0.0f) {
            c2 = this.d(h2, f2, f3);
            this.a(h2, c2);
        }
        return c2;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public c d(h var1_1, float var2_2, float var3_3) {
        block18 : {
            block15 : {
                block17 : {
                    block16 : {
                        var4_4 = new c();
                        var5_5 = 0.0f;
                        if (var3_3 <= 0.0f || var2_2 <= 0.0f) break block15;
                        if (var1_1.r()) {
                            return this.a(var1_1, var2_2, var3_3);
                        }
                        var6_6 = var1_1.h();
                        var7_7 = var1_1.i();
                        var8_8 = var1_1.o();
                        var9_9 = var1_1.p();
                        var10_10 = var1_1.j().e();
                        var11_11 = var10_10.A();
                        var12_12 = var10_10.z();
                        var13_13 = !TextUtils.equals((CharSequence)var11_11, (CharSequence)"flex") && !TextUtils.equals((CharSequence)var11_11, (CharSequence)"auto") ? Math.min((float)var6_6, (float)var2_2) : var2_2;
                        var14_14 = var13_13 - var8_8;
                        if (!TextUtils.equals((CharSequence)var12_12, (CharSequence)"scale")) break block16;
                        var15_15 = var9_9 + (float)Math.round((float)(var14_14 / var7_7));
                        if (!(var15_15 > var3_3)) break block17;
                        var14_14 = Math.round((float)(var7_7 * (var3_3 - var9_9)));
                        ** GOTO lbl-1000
                    }
                    if (!TextUtils.equals((CharSequence)var12_12, (CharSequence)"auto") && !TextUtils.equals((CharSequence)var12_12, (CharSequence)"flex")) {
                        var15_15 = Math.min((float)var7_7, (float)var3_3);
                    } else lbl-1000: // 2 sources:
                    {
                        var15_15 = var3_3;
                    }
                }
                var16_16 = var15_15 - var9_9;
                var17_17 = var1_1.q();
                var18_18 = var17_17.iterator();
                var19_19 = 0.0f;
                var20_20 = 0.0f;
                break block18;
            }
            var4_4.a = 0.0f;
            var4_4.b = 0.0f;
            return var4_4;
        }
        while (var18_18.hasNext()) {
            var27_21 = var18_18.next();
            var28_22 = var18_18;
            var29_23 = (List)var27_21;
            var30_24 = var4_4;
            var31_25 = this.b((List<h>)var29_23, var14_14, var16_16);
            if (this.b((List<h>)var29_23)) {
                var5_5 += 1.0f;
            } else {
                var19_19 = Math.max((float)var19_19, (float)var31_25.a);
            }
            var32_26 = var1_1.j().b();
            var33_27 = var5_5;
            var20_20 = var32_26.equals((Object)"carousel") ? Math.max((float)var1_1.i(), (float)var31_25.b) : (var20_20 += var31_25.b);
            var4_4 = var30_24;
            var18_18 = var28_22;
            var5_5 = var33_27;
        }
        var21_28 = var4_4;
        if (TextUtils.equals((CharSequence)var11_11, (CharSequence)"auto")) {
            if (var5_5 == (float)var17_17.size()) {
                var14_14 = var2_2;
            } else {
                for (List var25_30 : var17_17) {
                    this.c((List<h>)var25_30);
                    this.b((List<h>)var25_30, var19_19, var16_16);
                }
                var14_14 = var19_19;
            }
        }
        if (TextUtils.equals((CharSequence)var12_12, (CharSequence)"auto")) {
            if (var20_20 <= var3_3) {
                var16_16 = var20_20;
            } else {
                this.a(var17_17, var14_14, var16_16);
            }
        } else if ((TextUtils.equals((CharSequence)var12_12, (CharSequence)"fixed") || TextUtils.equals((CharSequence)var12_12, (CharSequence)"flex")) && var16_16 < var20_20) {
            this.a(var17_17, var14_14, var16_16);
        }
        var22_31 = var14_14 + var8_8;
        var23_32 = var16_16 + var9_9;
        var21_28.a = Math.min((float)var22_31, (float)var2_2);
        var21_28.b = Math.min((float)var23_32, (float)var3_3);
        return var21_28;
    }

    static class a
    implements Cloneable {
        float a;
        boolean b;
        float c;

        a() {
        }

        public Object clone() {
            try {
                a a2 = (a)super.clone();
                return a2;
            }
            catch (CloneNotSupportedException cloneNotSupportedException) {
                cloneNotSupportedException.printStackTrace();
                return null;
            }
        }
    }

    static class b {
        float a;
        int b;
        int c;
        double d;
        float e;

        b() {
        }

        static JSONObject a(b b2) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("fontSize", (double)b2.a);
                jSONObject.put("letterSpacing", b2.b);
                jSONObject.put("lineHeight", b2.d);
                jSONObject.put("maxWidth", (double)b2.e);
                jSONObject.put("fontWeight", b2.c);
                return jSONObject;
            }
            catch (JSONException jSONException) {
                jSONException.printStackTrace();
                return jSONObject;
            }
        }
    }

    static class c {
        float a;
        float b;

        public c() {
        }

        public c(float f2, float f3) {
            this.a = f2;
            this.b = f3;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("UnitSize{width=");
            stringBuilder.append(this.a);
            stringBuilder.append(", height=");
            stringBuilder.append(this.b);
            stringBuilder.append('}');
            return stringBuilder.toString();
        }
    }

}


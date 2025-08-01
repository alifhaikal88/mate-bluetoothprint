/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  com.bytedance.sdk.component.d.c.c.c
 *  com.bytedance.sdk.component.d.i
 *  com.bytedance.sdk.component.d.l
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.WeakHashMap
 */
package com.bytedance.sdk.component.d.a;

import android.widget.ImageView;
import com.bytedance.sdk.component.d.c.c.c;
import com.bytedance.sdk.component.d.i;
import com.bytedance.sdk.component.d.l;
import java.util.WeakHashMap;

public class b {
    public static l a() {
        return new l(){
            private WeakHashMap<String, String> a = new WeakHashMap();

            private String a(String string) {
                String string2 = (String)this.a.get((Object)string);
                if (string2 == null) {
                    string2 = c.a((String)string);
                    this.a.put((Object)string, (Object)string2);
                }
                return string2;
            }

            public String a(i i2) {
                StringBuilder stringBuilder = new StringBuilder(i2.a());
                stringBuilder.append("#width=");
                stringBuilder.append(i2.b());
                stringBuilder.append("#height=");
                stringBuilder.append(i2.c());
                stringBuilder.append("#scaletype=");
                stringBuilder.append((Object)i2.d());
                return this.a(stringBuilder.toString());
            }

            public String b(i i2) {
                return this.a(i2.a());
            }
        };
    }

}


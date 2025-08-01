/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashMap
 *  java.util.Map
 */
package com.bytedance.sdk.component.adexpress.dynamic.b;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.b.f;
import java.util.HashMap;
import java.util.Map;

public class e {
    public static final Map<String, Integer> a;
    private String b;
    private String c;
    private f d;
    private f e;
    private String f;

    static {
        HashMap hashMap;
        a = hashMap = new HashMap();
        hashMap.put((Object)"root", (Object)8);
        Integer n2 = 6;
        hashMap.put((Object)"footer", (Object)n2);
        hashMap.put((Object)"empty", (Object)n2);
        Integer n3 = 0;
        hashMap.put((Object)"title", (Object)n3);
        hashMap.put((Object)"subtitle", (Object)n3);
        hashMap.put((Object)"source", (Object)n3);
        hashMap.put((Object)"score-count", (Object)n3);
        hashMap.put((Object)"text_star", (Object)n3);
        hashMap.put((Object)"text", (Object)n3);
        hashMap.put((Object)"tag-group", (Object)17);
        hashMap.put((Object)"app-version", (Object)n3);
        hashMap.put((Object)"development-name", (Object)n3);
        hashMap.put((Object)"privacy-detail", (Object)23);
        Integer n4 = 1;
        hashMap.put((Object)"image", (Object)n4);
        hashMap.put((Object)"image-wide", (Object)n4);
        hashMap.put((Object)"image-square", (Object)n4);
        hashMap.put((Object)"image-long", (Object)n4);
        hashMap.put((Object)"image-splash", (Object)n4);
        hashMap.put((Object)"image-cover", (Object)n4);
        hashMap.put((Object)"app-icon", (Object)n4);
        hashMap.put((Object)"icon-download", (Object)n4);
        hashMap.put((Object)"logoad", (Object)4);
        hashMap.put((Object)"logounion", (Object)5);
        hashMap.put((Object)"logo-union", (Object)9);
        Integer n5 = 3;
        hashMap.put((Object)"dislike", (Object)n5);
        hashMap.put((Object)"close", (Object)n5);
        hashMap.put((Object)"close-fill", (Object)n5);
        hashMap.put((Object)"webview-close", (Object)22);
        hashMap.put((Object)"feedback-dislike", (Object)12);
        Integer n6 = 2;
        hashMap.put((Object)"button", (Object)n6);
        hashMap.put((Object)"downloadWithIcon", (Object)n6);
        hashMap.put((Object)"downloadButton", (Object)n6);
        hashMap.put((Object)"fillButton", (Object)n6);
        hashMap.put((Object)"laceButton", (Object)n6);
        hashMap.put((Object)"cardButton", (Object)n6);
        hashMap.put((Object)"colourMixtureButton", (Object)n6);
        hashMap.put((Object)"arrowButton", (Object)n4);
        hashMap.put((Object)"download-progress-button", (Object)n6);
        hashMap.put((Object)"vessel", (Object)n2);
        hashMap.put((Object)"image-group", (Object)n2);
        hashMap.put((Object)"custom-component-vessel", (Object)n2);
        hashMap.put((Object)"carousel", (Object)24);
        hashMap.put((Object)"carousel-vessel", (Object)26);
        hashMap.put((Object)"leisure-interact", (Object)25);
        Integer n7 = 7;
        hashMap.put((Object)"video-hd", (Object)n7);
        hashMap.put((Object)"video", (Object)n7);
        hashMap.put((Object)"video-vd", (Object)n7);
        hashMap.put((Object)"video-sq", (Object)n7);
        hashMap.put((Object)"muted", (Object)10);
        hashMap.put((Object)"star", (Object)11);
        hashMap.put((Object)"skip-countdowns", (Object)19);
        hashMap.put((Object)"skip-with-countdowns-skip-btn", (Object)21);
        Integer n8 = 13;
        hashMap.put((Object)"skip-with-countdowns-video-countdown", (Object)n8);
        hashMap.put((Object)"skip-with-countdowns-skip-countdown", (Object)20);
        hashMap.put((Object)"skip-with-time", (Object)14);
        hashMap.put((Object)"skip-with-time-countdown", (Object)n8);
        hashMap.put((Object)"skip-with-time-skip-btn", (Object)15);
        hashMap.put((Object)"skip", (Object)27);
        hashMap.put((Object)"timedown", (Object)n8);
        hashMap.put((Object)"icon", (Object)16);
        hashMap.put((Object)"scoreCountWithIcon", (Object)n2);
        hashMap.put((Object)"split-line", (Object)18);
        hashMap.put((Object)"creative-playable-bait", (Object)n3);
        hashMap.put((Object)"score-count-type-2", (Object)n3);
    }

    public int a() {
        Map<String, Integer> map;
        if (TextUtils.isEmpty((CharSequence)this.b)) {
            return 0;
        }
        if (this.b.equals((Object)"logo")) {
            String string;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.b);
            stringBuilder.append(this.c);
            this.b = string = stringBuilder.toString();
            if (string.contains((CharSequence)"logoad")) {
                return 4;
            }
            if (this.b.contains((CharSequence)"logounion")) {
                return 5;
            }
        }
        if ((map = a).get((Object)this.b) != null) {
            return (Integer)map.get((Object)this.b);
        }
        return -1;
    }

    public void a(f f2) {
        this.d = f2;
    }

    public void a(String string) {
        this.b = string;
    }

    public String b() {
        return this.b;
    }

    public void b(f f2) {
        this.e = f2;
    }

    public void b(String string) {
        this.c = string;
    }

    public String c() {
        return this.c;
    }

    public void c(String string) {
        this.f = string;
    }

    public String d() {
        return this.f;
    }

    public f e() {
        return this.d;
    }

    public int f() {
        return this.d.ai();
    }

    public f g() {
        return this.e;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DynamicLayoutBrick{type='");
        stringBuilder.append(this.b);
        stringBuilder.append('\'');
        stringBuilder.append(", data='");
        stringBuilder.append(this.c);
        stringBuilder.append('\'');
        stringBuilder.append(", value=");
        stringBuilder.append((Object)this.d);
        stringBuilder.append(", themeValue=");
        stringBuilder.append((Object)this.e);
        stringBuilder.append(", dataExtraInfo='");
        stringBuilder.append(this.f);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}


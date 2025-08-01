/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.bytedance.sdk.openadsdk.core.g.b.c
 *  com.bytedance.sdk.openadsdk.core.g.d
 *  com.bytedance.sdk.openadsdk.core.g.j
 *  java.io.IOException
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 *  java.util.List
 *  java.util.Set
 *  org.xmlpull.v1.XmlPullParser
 *  org.xmlpull.v1.XmlPullParserException
 */
package com.bytedance.sdk.openadsdk.core.g.a.a;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.g.a.a.a;
import com.bytedance.sdk.openadsdk.core.g.a.a.d;
import com.bytedance.sdk.openadsdk.core.g.a.a.e;
import com.bytedance.sdk.openadsdk.core.g.c;
import com.bytedance.sdk.openadsdk.core.g.j;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class b {
    public static com.bytedance.sdk.openadsdk.core.g.a a(Context context, XmlPullParser xmlPullParser, List<com.bytedance.sdk.openadsdk.core.g.b.c> list, int n2, double d2) throws IOException, XmlPullParserException {
        xmlPullParser.require(2, e.g, "InLine");
        com.bytedance.sdk.openadsdk.core.g.a a2 = new com.bytedance.sdk.openadsdk.core.g.a();
        block18 : do {
            if (xmlPullParser.next() == 3 && "InLine".equals((Object)xmlPullParser.getName())) {
                a2.a().j(list);
                return a2;
            }
            if (xmlPullParser.getEventType() != 2) continue;
            String string = xmlPullParser.getName();
            string.hashCode();
            int n3 = -1;
            switch (string.hashCode()) {
                default: {
                    break;
                }
                case 2114088489: {
                    if (!string.equals((Object)"Impression")) break;
                    n3 = 6;
                    break;
                }
                case 501930965: {
                    if (!string.equals((Object)"AdTitle")) break;
                    n3 = 5;
                    break;
                }
                case 184043572: {
                    if (!string.equals((Object)"Extensions")) break;
                    n3 = 4;
                    break;
                }
                case 67232232: {
                    if (!string.equals((Object)"Error")) break;
                    n3 = 3;
                    break;
                }
                case -56677412: {
                    if (!string.equals((Object)"Description")) break;
                    n3 = 2;
                    break;
                }
                case -1692490108: {
                    if (!string.equals((Object)"Creatives")) break;
                    n3 = 1;
                    break;
                }
                case -2077435339: {
                    if (!string.equals((Object)"AdVerifications")) break;
                    n3 = 0;
                }
            }
            switch (n3) {
                default: {
                    e.a(xmlPullParser);
                    continue block18;
                }
                case 6: {
                    a2.a().a(e.a(xmlPullParser, string));
                    continue block18;
                }
                case 5: {
                    a2.a(e.b(xmlPullParser, string));
                    continue block18;
                }
                case 4: {
                    do {
                        if (xmlPullParser.getEventType() == 3 && "Extensions".equals((Object)xmlPullParser.getName())) continue block18;
                        xmlPullParser.next();
                        if (xmlPullParser.getEventType() != 2 || !"AdVerifications".equals((Object)xmlPullParser.getName())) continue;
                        a2.a(d.a(xmlPullParser));
                    } while (true);
                }
                case 3: {
                    list.addAll(e.a(xmlPullParser, string));
                    continue block18;
                }
                case 2: {
                    a2.b(e.b(xmlPullParser, string));
                    continue block18;
                }
                case 1: {
                    if (!TextUtils.isEmpty((CharSequence)a2.g()) && a2.c() != null) {
                        e.a(xmlPullParser);
                        continue block18;
                    }
                    do {
                        if (xmlPullParser.next() == 3) continue block18;
                        if (xmlPullParser.getEventType() != 2) continue;
                        if ("Creative".equals((Object)xmlPullParser.getName())) {
                            b.a(context, xmlPullParser, a2, n2, d2);
                            continue;
                        }
                        e.a(xmlPullParser);
                    } while (true);
                }
                case 0: 
            }
            a2.a(d.a(xmlPullParser));
        } while (true);
    }

    public static void a(Context context, XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.g.a a2, int n2, double d2) throws IOException, XmlPullParserException {
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() != 2) continue;
            if ("Linear".equals((Object)xmlPullParser.getName()) && TextUtils.isEmpty((CharSequence)a2.g())) {
                com.bytedance.sdk.openadsdk.core.g.a.a.c.a(xmlPullParser, a2, n2, d2);
                continue;
            }
            if ("CompanionAds".equals((Object)xmlPullParser.getName()) && a2.c() == null) {
                a2.a(a.a(context, xmlPullParser));
                continue;
            }
            e.a(xmlPullParser);
        }
    }
}


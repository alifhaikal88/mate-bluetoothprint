/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.bytedance.sdk.openadsdk.core.g.j
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashSet
 *  java.util.Set
 *  org.xmlpull.v1.XmlPullParser
 *  org.xmlpull.v1.XmlPullParserException
 */
package com.bytedance.sdk.openadsdk.core.g.a.a;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.g.a.a.e;
import com.bytedance.sdk.openadsdk.core.g.j;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class d {
    public static Set<j> a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (xmlPullParser == null) {
            return new HashSet();
        }
        HashSet hashSet = new HashSet();
        block10 : while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() != 2) continue;
            if ("Verification".equals((Object)xmlPullParser.getName())) {
                String string = xmlPullParser.getAttributeValue(e.g, "vendor");
                String string2 = null;
                String string3 = null;
                String string4 = null;
                block11 : do {
                    if (xmlPullParser.getEventType() == 3 && "Verification".equals((Object)xmlPullParser.getName())) {
                        j j2;
                        if (TextUtils.isEmpty(string2) || (j2 = j.a((String)"omid", string2, (String)string, string3, string4)) == null) continue block10;
                        hashSet.add((Object)j2);
                        continue block10;
                    }
                    xmlPullParser.next();
                    if (xmlPullParser.getEventType() != 2) continue;
                    String string5 = xmlPullParser.getName();
                    string5.hashCode();
                    int n2 = -1;
                    switch (string5.hashCode()) {
                        default: {
                            break;
                        }
                        case 1749252741: {
                            if (!string5.equals((Object)"VerificationParameters")) break;
                            n2 = 2;
                            break;
                        }
                        case 1561251035: {
                            if (!string5.equals((Object)"JavaScriptResource")) break;
                            n2 = 1;
                            break;
                        }
                        case 1335132887: {
                            if (!string5.equals((Object)"Tracking")) break;
                            n2 = 0;
                        }
                    }
                    switch (n2) {
                        default: {
                            continue block11;
                        }
                        case 2: {
                            string3 = e.b(xmlPullParser, "VerificationParameters");
                            continue block11;
                        }
                        case 1: {
                            if (!"omid".equals((Object)xmlPullParser.getAttributeValue(e.g, "apiFramework"))) continue block11;
                            string2 = e.b(xmlPullParser, "JavaScriptResource");
                            continue block11;
                        }
                        case 0: 
                    }
                    if (!"verificationNotExecuted".equals((Object)xmlPullParser.getAttributeValue(e.g, "event"))) continue;
                    string4 = e.b(xmlPullParser, "Tracking");
                } while (true);
            }
            e.a(xmlPullParser);
        }
        return hashSet;
    }
}


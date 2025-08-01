/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  org.xmlpull.v1.XmlPullParser
 *  org.xmlpull.v1.XmlPullParserException
 */
package com.applovin.exoplayer2.l;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public final class aj {
    public static boolean a(XmlPullParser xmlPullParser) throws XmlPullParserException {
        return xmlPullParser.getEventType() == 3;
    }

    public static boolean a(XmlPullParser xmlPullParser, String string) throws XmlPullParserException {
        return aj.a(xmlPullParser) && xmlPullParser.getName().equals((Object)string);
    }

    public static boolean b(XmlPullParser xmlPullParser) throws XmlPullParserException {
        return xmlPullParser.getEventType() == 2;
    }

    public static boolean b(XmlPullParser xmlPullParser, String string) throws XmlPullParserException {
        return aj.b(xmlPullParser) && xmlPullParser.getName().equals((Object)string);
    }

    public static String c(XmlPullParser xmlPullParser, String string) {
        int n2 = xmlPullParser.getAttributeCount();
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!xmlPullParser.getAttributeName(i2).equals((Object)string)) continue;
            return xmlPullParser.getAttributeValue(i2);
        }
        return null;
    }
}


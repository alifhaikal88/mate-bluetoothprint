/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  org.xmlpull.v1.XmlPullParser
 *  org.xmlpull.v1.XmlPullParserException
 */
package com.mbridge.msdk.playercommon.exoplayer2.util;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public final class XmlPullParserUtil {
    private XmlPullParserUtil() {
    }

    public static String getAttributeValue(XmlPullParser xmlPullParser, String string) {
        int n2 = xmlPullParser.getAttributeCount();
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!xmlPullParser.getAttributeName(i2).equals((Object)string)) continue;
            return xmlPullParser.getAttributeValue(i2);
        }
        return null;
    }

    public static String getAttributeValueIgnorePrefix(XmlPullParser xmlPullParser, String string) {
        int n2 = xmlPullParser.getAttributeCount();
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!XmlPullParserUtil.stripPrefix(xmlPullParser.getAttributeName(i2)).equals((Object)string)) continue;
            return xmlPullParser.getAttributeValue(i2);
        }
        return null;
    }

    public static boolean isEndTag(XmlPullParser xmlPullParser) throws XmlPullParserException {
        return xmlPullParser.getEventType() == 3;
    }

    public static boolean isEndTag(XmlPullParser xmlPullParser, String string) throws XmlPullParserException {
        return XmlPullParserUtil.isEndTag(xmlPullParser) && xmlPullParser.getName().equals((Object)string);
    }

    public static boolean isStartTag(XmlPullParser xmlPullParser) throws XmlPullParserException {
        return xmlPullParser.getEventType() == 2;
    }

    public static boolean isStartTag(XmlPullParser xmlPullParser, String string) throws XmlPullParserException {
        return XmlPullParserUtil.isStartTag(xmlPullParser) && xmlPullParser.getName().equals((Object)string);
    }

    public static boolean isStartTagIgnorePrefix(XmlPullParser xmlPullParser, String string) throws XmlPullParserException {
        return XmlPullParserUtil.isStartTag(xmlPullParser) && XmlPullParserUtil.stripPrefix(xmlPullParser.getName()).equals((Object)string);
    }

    private static String stripPrefix(String string) {
        int n2 = string.indexOf(58);
        if (n2 == -1) {
            return string;
        }
        return string.substring(n2 + 1);
    }
}


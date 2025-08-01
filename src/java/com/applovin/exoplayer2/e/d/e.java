/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.ai
 *  com.applovin.exoplayer2.e.d.b
 *  com.applovin.exoplayer2.e.d.b$a
 *  com.applovin.exoplayer2.l.aj
 *  com.applovin.exoplayer2.l.q
 *  java.io.IOException
 *  java.io.Reader
 *  java.io.StringReader
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.NumberFormatException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 *  org.xmlpull.v1.XmlPullParser
 *  org.xmlpull.v1.XmlPullParserException
 *  org.xmlpull.v1.XmlPullParserFactory
 */
package com.applovin.exoplayer2.e.d;

import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.common.a.s;
import com.applovin.exoplayer2.e.d.b;
import com.applovin.exoplayer2.l.aj;
import com.applovin.exoplayer2.l.q;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

final class e {
    private static final String[] a = new String[]{"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    private static final String[] b = new String[]{"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    private static final String[] c = new String[]{"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    private static s<b.a> a(XmlPullParser xmlPullParser, String string2, String string3) throws XmlPullParserException, IOException {
        s.a<b.a> a2 = s.i();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(":Item");
        String string4 = stringBuilder.toString();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(string2);
        stringBuilder2.append(":Directory");
        String string5 = stringBuilder2.toString();
        do {
            xmlPullParser.next();
            if (!aj.b((XmlPullParser)xmlPullParser, (String)string4)) continue;
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(string3);
            stringBuilder3.append(":Mime");
            String string6 = stringBuilder3.toString();
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append(string3);
            stringBuilder4.append(":Semantic");
            String string7 = stringBuilder4.toString();
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append(string3);
            stringBuilder5.append(":Length");
            String string8 = stringBuilder5.toString();
            StringBuilder stringBuilder6 = new StringBuilder();
            stringBuilder6.append(string3);
            stringBuilder6.append(":Padding");
            String string9 = stringBuilder6.toString();
            String string10 = aj.c((XmlPullParser)xmlPullParser, (String)string6);
            String string11 = aj.c((XmlPullParser)xmlPullParser, (String)string7);
            String string12 = aj.c((XmlPullParser)xmlPullParser, (String)string8);
            String string13 = aj.c((XmlPullParser)xmlPullParser, (String)string9);
            if (string10 != null && string11 != null) {
                long l2 = string12 != null ? Long.parseLong((String)string12) : 0L;
                long l3 = string13 != null ? Long.parseLong((String)string13) : 0L;
                b.a a3 = new b.a(string10, string11, l2, l3);
                a2.b(a3);
                continue;
            }
            return s.g();
        } while (!aj.a((XmlPullParser)xmlPullParser, (String)string5));
        return a2.a();
    }

    public static b a(String string2) throws IOException {
        try {
            b b2 = e.b(string2);
            return b2;
        }
        catch (ai | NumberFormatException | XmlPullParserException throwable) {
            q.c((String)"MotionPhotoXmpParser", (String)"Ignoring unexpected XMP metadata");
            return null;
        }
    }

    private static boolean a(XmlPullParser xmlPullParser) {
        String[] arrstring = a;
        int n2 = arrstring.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            String string2 = aj.c((XmlPullParser)xmlPullParser, (String)arrstring[i2]);
            if (string2 == null) continue;
            int n3 = Integer.parseInt((String)string2);
            boolean bl = false;
            if (n3 == 1) {
                bl = true;
            }
            return bl;
        }
        return false;
    }

    private static long b(XmlPullParser xmlPullParser) {
        String[] arrstring = b;
        int n2 = arrstring.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            String string2 = aj.c((XmlPullParser)xmlPullParser, (String)arrstring[i2]);
            if (string2 == null) continue;
            long l2 = Long.parseLong((String)string2);
            if (l2 == -1L) {
                return -9223372036854775807L;
            }
            return l2;
        }
        return -9223372036854775807L;
    }

    private static b b(String string2) throws XmlPullParserException, IOException {
        ai ai2;
        XmlPullParser xmlPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParser.setInput((Reader)new StringReader(string2));
        xmlPullParser.next();
        if (aj.b((XmlPullParser)xmlPullParser, (String)"x:xmpmeta")) {
            long l2 = -9223372036854775807L;
            s<Object> s2 = s.g();
            do {
                xmlPullParser.next();
                if (aj.b((XmlPullParser)xmlPullParser, (String)"rdf:Description")) {
                    if (!e.a(xmlPullParser)) {
                        return null;
                    }
                    l2 = e.b(xmlPullParser);
                    s2 = e.c(xmlPullParser);
                    continue;
                }
                if (aj.b((XmlPullParser)xmlPullParser, (String)"Container:Directory")) {
                    s2 = e.a(xmlPullParser, "Container", "Item");
                    continue;
                }
                if (!aj.b((XmlPullParser)xmlPullParser, (String)"GContainer:Directory")) continue;
                s2 = e.a(xmlPullParser, "GContainer", "GContainerItem");
            } while (!aj.a((XmlPullParser)xmlPullParser, (String)"x:xmpmeta"));
            if (s2.isEmpty()) {
                return null;
            }
            return new b(l2, s2);
        }
        ai2 = ai.b((String)"Couldn't find xmp metadata", null);
        throw ai2;
    }

    private static s<b.a> c(XmlPullParser xmlPullParser) {
        String[] arrstring = c;
        int n2 = arrstring.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            String string2 = aj.c((XmlPullParser)xmlPullParser, (String)arrstring[i2]);
            if (string2 == null) continue;
            long l2 = Long.parseLong((String)string2);
            b.a a2 = new b.a("image/jpeg", "Primary", 0L, 0L);
            b.a a3 = new b.a("video/mp4", "MotionPhoto", l2, 0L);
            return s.a(a2, a3);
        }
        return s.g();
    }
}


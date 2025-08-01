/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Xml
 *  com.applovin.impl.sdk.o
 *  java.lang.Exception
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.Arrays
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.Stack
 *  java.util.concurrent.TimeUnit
 *  org.xml.sax.Attributes
 *  org.xml.sax.ContentHandler
 *  org.xml.sax.Locator
 *  org.xml.sax.SAXException
 */
package com.applovin.impl.sdk.utils;

import android.util.Xml;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.aa;
import com.applovin.impl.sdk.y;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.TimeUnit;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;

public class ab {
    private final y a;
    private Stack<a> b;
    private StringBuilder c;
    private long d;
    private a e;

    ab(o o2) {
        if (o2 != null) {
            this.a = o2.F();
            return;
        }
        throw new IllegalArgumentException("No sdk specified.");
    }

    public static aa a(String string2, o o2) throws SAXException {
        return new ab(o2).a(string2);
    }

    private Map<String, String> a(Attributes attributes) {
        if (attributes != null) {
            int n2 = attributes.getLength();
            HashMap hashMap = new HashMap(n2);
            for (int i2 = 0; i2 < n2; ++i2) {
                hashMap.put((Object)attributes.getQName(i2), (Object)attributes.getValue(i2));
            }
            return hashMap;
        }
        return Collections.emptyMap();
    }

    public aa a(String string2) throws SAXException {
        if (string2 != null) {
            this.c = new StringBuilder();
            this.b = new Stack();
            this.e = null;
            Xml.parse((String)string2, (ContentHandler)new ContentHandler(){

                public void characters(char[] arrc, int n2, int n3) {
                    String string2 = new String(Arrays.copyOfRange((char[])arrc, (int)n2, (int)n3)).trim();
                    if (StringUtils.isValidString(string2)) {
                        ab.this.c.append(string2);
                    }
                }

                public void endDocument() {
                    long l2 = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()) - ab.this.d;
                    ab.this.a;
                    if (y.a()) {
                        y y2 = ab.this.a;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Finished parsing in ");
                        stringBuilder.append(l2);
                        stringBuilder.append(" seconds");
                        y2.b("XmlParser", stringBuilder.toString());
                    }
                }

                public void endElement(String string2, String string3, String string4) {
                    ab ab2 = ab.this;
                    ab2.e = (a)ab2.b.pop();
                    ab.this.e.d(ab.this.c.toString().trim());
                    ab.this.c.setLength(0);
                }

                public void endPrefixMapping(String string2) {
                }

                public void ignorableWhitespace(char[] arrc, int n2, int n3) {
                }

                public void processingInstruction(String string2, String string3) {
                }

                public void setDocumentLocator(Locator locator) {
                }

                public void skippedEntity(String string2) {
                }

                public void startDocument() {
                    ab.this.a;
                    if (y.a()) {
                        ab.this.a.b("XmlParser", "Begin parsing...");
                    }
                    ab.this.d = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
                }

                /*
                 * Enabled aggressive block sorting
                 * Enabled unnecessary exception pruning
                 * Enabled aggressive exception aggregation
                 */
                public void startElement(String string2, String string3, String string4, Attributes attributes) throws SAXException {
                    try {
                        boolean bl = ab.this.b.isEmpty();
                        a a2 = null;
                        if (!bl) {
                            a2 = (a)ab.this.b.peek();
                        }
                        a a3 = new a(string3, (Map<String, String>)ab.this.a(attributes), a2);
                        if (a2 != null) {
                            a2.a(a3);
                        }
                        ab.this.b.push((Object)a3);
                        return;
                    }
                    catch (Exception exception) {
                        ab.this.a;
                        if (y.a()) {
                            y y2 = ab.this.a;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Unable to process element <");
                            stringBuilder.append(string3);
                            stringBuilder.append(">");
                            y2.b("XmlParser", stringBuilder.toString(), exception);
                        }
                        throw new SAXException("Failed to start element", exception);
                    }
                }

                public void startPrefixMapping(String string2, String string3) {
                }
            });
            a a2 = this.e;
            if (a2 != null) {
                return a2;
            }
            throw new SAXException("Unable to parse XML into node");
        }
        throw new IllegalArgumentException("Unable to parse. No XML specified.");
    }

    private static class a
    extends aa {
        a(String string2, Map<String, String> map, aa aa2) {
            super(string2, map, aa2);
        }

        void a(aa aa2) {
            if (aa2 != null) {
                this.c.add((Object)aa2);
                return;
            }
            throw new IllegalArgumentException("None specified.");
        }

        void d(String string2) {
            this.b = string2;
        }
    }

}


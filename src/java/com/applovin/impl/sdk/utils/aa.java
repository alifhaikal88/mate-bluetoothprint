/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.List
 *  java.util.Map
 */
package com.applovin.impl.sdk.utils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class aa {
    public static final aa a = new aa();
    protected String b;
    protected final List<aa> c;
    private final aa d;
    private final String e;
    private final Map<String, String> f;

    private aa() {
        this.d = null;
        this.e = "";
        this.f = Collections.emptyMap();
        this.b = "";
        this.c = Collections.emptyList();
    }

    public aa(String string2, Map<String, String> map, aa aa2) {
        this.d = aa2;
        this.e = string2;
        this.f = Collections.unmodifiableMap(map);
        this.c = new ArrayList();
    }

    public String a() {
        return this.e;
    }

    public List<aa> a(String string2) {
        IllegalArgumentException illegalArgumentException;
        if (string2 != null) {
            ArrayList arrayList = new ArrayList(this.c.size());
            for (aa aa2 : this.c) {
                if (!string2.equalsIgnoreCase(aa2.a())) continue;
                arrayList.add((Object)aa2);
            }
            return arrayList;
        }
        illegalArgumentException = new IllegalArgumentException("No name specified.");
        throw illegalArgumentException;
    }

    public aa b(String string2) {
        IllegalArgumentException illegalArgumentException;
        if (string2 != null) {
            for (aa aa2 : this.c) {
                if (!string2.equalsIgnoreCase(aa2.a())) continue;
                return aa2;
            }
            return null;
        }
        illegalArgumentException = new IllegalArgumentException("No name specified.");
        throw illegalArgumentException;
    }

    public Map<String, String> b() {
        return this.f;
    }

    public aa c(String string2) {
        IllegalArgumentException illegalArgumentException;
        if (string2 != null) {
            if (this.c.size() > 0) {
                ArrayList arrayList = new ArrayList();
                arrayList.add((Object)this);
                while (!arrayList.isEmpty()) {
                    aa aa2 = (aa)arrayList.get(0);
                    arrayList.remove(0);
                    if (string2.equalsIgnoreCase(aa2.a())) {
                        return aa2;
                    }
                    arrayList.addAll(aa2.d());
                }
            }
            return null;
        }
        illegalArgumentException = new IllegalArgumentException("No name specified.");
        throw illegalArgumentException;
    }

    public String c() {
        return this.b;
    }

    public List<aa> d() {
        return Collections.unmodifiableList(this.c);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("XmlNode{elementName='");
        stringBuilder.append(this.e);
        stringBuilder.append('\'');
        stringBuilder.append(", text='");
        stringBuilder.append(this.b);
        stringBuilder.append('\'');
        stringBuilder.append(", attributes=");
        stringBuilder.append(this.f);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.Writer
 *  java.lang.Boolean
 *  java.lang.Enum
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.List
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.apm.insight.l;

import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class m {
    final Writer a;
    private final List<a> b = new ArrayList();

    public m(Writer writer) {
        this.a = writer;
    }

    private void a(a a2) {
        List<a> list = this.b;
        list.set(-1 + list.size(), (Object)a2);
    }

    private void a(JSONArray jSONArray) {
        this.a();
        for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
            this.a(jSONArray.get(i2));
        }
        this.b();
    }

    public static void a(JSONArray jSONArray, Writer writer) {
        new m(writer).a(jSONArray);
        writer.flush();
    }

    private void a(JSONObject jSONObject) {
        this.c();
        Iterator iterator = jSONObject.keys();
        while (iterator.hasNext()) {
            String string2 = (String)iterator.next();
            Object object = jSONObject.get(string2);
            this.a(string2).a(object);
        }
        this.d();
    }

    public static void a(JSONObject jSONObject, Writer writer) {
        new m(writer).a(jSONObject);
        writer.flush();
    }

    /*
     * Enabled aggressive block sorting
     */
    private void b(String string2) {
        this.a.write("\"");
        int n2 = string2.length();
        int n3 = 0;
        do {
            block11 : {
                String string3;
                Writer writer;
                block12 : {
                    block7 : {
                        block8 : {
                            char c2;
                            block10 : {
                                block9 : {
                                    if (n3 >= n2) {
                                        this.a.write("\"");
                                        return;
                                    }
                                    c2 = string2.charAt(n3);
                                    if (c2 == '\f') break block7;
                                    if (c2 == '\r') break block8;
                                    if (c2 == '\"' || c2 == '/' || c2 == '\\') break block9;
                                    switch (c2) {
                                        default: {
                                            if (c2 > '\u001f') break block10;
                                            Writer writer2 = this.a;
                                            Object[] arrobject = new Object[]{(int)c2};
                                            writer2.write(String.format((String)"\\u%04x", (Object[])arrobject));
                                            break block11;
                                        }
                                        case '\n': {
                                            writer = this.a;
                                            string3 = "\\n";
                                            break;
                                        }
                                        case '\t': {
                                            writer = this.a;
                                            string3 = "\\t";
                                            break;
                                        }
                                        case '\b': {
                                            writer = this.a;
                                            string3 = "\\b";
                                            break;
                                        }
                                    }
                                    break block12;
                                }
                                this.a.write(92);
                            }
                            this.a.write((int)c2);
                            break block11;
                        }
                        writer = this.a;
                        string3 = "\\r";
                        break block12;
                    }
                    writer = this.a;
                    string3 = "\\f";
                }
                writer.write(string3);
            }
            ++n3;
        } while (true);
    }

    private a e() {
        List<a> list = this.b;
        return (a)((Object)list.get(-1 + list.size()));
    }

    private void f() {
        block4 : {
            block3 : {
                a a2;
                block2 : {
                    a2 = this.e();
                    if (a2 != a.e) break block2;
                    this.a.write(44);
                    break block3;
                }
                if (a2 != a.c) break block4;
            }
            this.a(a.d);
            return;
        }
        throw new JSONException("Nesting problem");
    }

    /*
     * Enabled aggressive block sorting
     */
    private void g() {
        a a2;
        block8 : {
            a a3;
            block7 : {
                block6 : {
                    if (this.b.isEmpty()) {
                        return;
                    }
                    a2 = this.e();
                    if (a2 != a.a) break block6;
                    a3 = a.b;
                    break block7;
                }
                if (a2 == a.b) {
                    this.a.write(44);
                    return;
                }
                if (a2 != a.d) break block8;
                this.a.write(":");
                a3 = a.e;
            }
            this.a(a3);
            return;
        }
        if (a2 == a.f) {
            return;
        }
        JSONException jSONException = new JSONException("Nesting problem");
        throw jSONException;
    }

    public m a() {
        return this.a(a.a, "[");
    }

    m a(a a2, a a3, String string2) {
        this.e();
        List<a> list = this.b;
        list.remove(-1 + list.size());
        this.a.write(string2);
        return this;
    }

    m a(a a2, String string2) {
        this.g();
        this.b.add((Object)a2);
        this.a.write(string2);
        return this;
    }

    /*
     * Enabled aggressive block sorting
     */
    public m a(Object object) {
        if (object instanceof JSONArray) {
            this.a((JSONArray)object);
            return this;
        }
        if (object instanceof JSONObject) {
            this.a((JSONObject)object);
            return this;
        }
        this.g();
        if (object != null && object != JSONObject.NULL) {
            String string2;
            Writer writer;
            if (object instanceof Boolean) {
                writer = this.a;
                string2 = String.valueOf((Object)object);
            } else {
                if (!(object instanceof Number)) {
                    this.b(object.toString());
                    return this;
                }
                writer = this.a;
                string2 = JSONObject.numberToString((Number)((Number)object));
            }
            writer.write(string2);
            return this;
        }
        this.a.write("null");
        return this;
    }

    public m a(String string2) {
        this.f();
        this.b(string2);
        return this;
    }

    public m b() {
        return this.a(a.a, a.b, "]");
    }

    public m c() {
        return this.a(a.c, "{");
    }

    public m d() {
        return this.a(a.c, a.e, "}");
    }

    public String toString() {
        return "";
    }

    static final class a
    extends Enum<a> {
        public static final /* enum */ a a;
        public static final /* enum */ a b;
        public static final /* enum */ a c;
        public static final /* enum */ a d;
        public static final /* enum */ a e;
        public static final /* enum */ a f;
        private static final /* synthetic */ a[] g;

        static {
            a a2;
            a a3;
            a a4;
            a a5;
            a a6;
            a a7;
            a = a3 = new a();
            b = a2 = new a();
            c = a6 = new a();
            d = a5 = new a();
            e = a7 = new a();
            f = a4 = new a();
            g = new a[]{a3, a2, a6, a5, a7, a4};
        }

        public static a valueOf(String string2) {
            return (a)Enum.valueOf(a.class, (String)string2);
        }

        public static a[] values() {
            return (a[])g.clone();
        }
    }

}


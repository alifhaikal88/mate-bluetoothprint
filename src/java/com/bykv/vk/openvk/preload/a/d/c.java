/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.Closeable
 *  java.io.Flushable
 *  java.io.IOException
 *  java.io.Writer
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.IllegalArgumentException
 *  java.lang.IllegalStateException
 *  java.lang.Long
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Arrays
 *  java.util.Objects
 */
package com.bykv.vk.openvk.preload.a.d;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;
import java.util.Objects;

public class c
implements Closeable,
Flushable {
    private static final String[] a = new String[128];
    private static final String[] b;
    public boolean c;
    public boolean d;
    public boolean e;
    private final Writer f;
    private int[] g = new int[32];
    private int h = 0;
    private String i;
    private String j;
    private String k;

    static {
        for (int i2 = 0; i2 <= 31; ++i2) {
            String[] arrstring = a;
            Object[] arrobject = new Object[]{i2};
            arrstring[i2] = String.format((String)"\\u%04x", (Object[])arrobject);
        }
        String[] arrstring = a;
        arrstring[34] = "\\\"";
        arrstring[92] = "\\\\";
        arrstring[9] = "\\t";
        arrstring[8] = "\\b";
        arrstring[10] = "\\n";
        arrstring[13] = "\\r";
        arrstring[12] = "\\f";
        String[] arrstring2 = (String[])arrstring.clone();
        b = arrstring2;
        arrstring2[60] = "\\u003c";
        arrstring2[62] = "\\u003e";
        arrstring2[38] = "\\u0026";
        arrstring2[61] = "\\u003d";
        arrstring2[39] = "\\u0027";
    }

    public c(Writer writer) {
        this.a(6);
        this.j = ":";
        this.e = true;
        Objects.requireNonNull((Object)writer, (String)"out == null");
        this.f = writer;
    }

    private c a(int n2, char c2) throws IOException {
        this.j();
        this.a(n2);
        this.f.write((int)c2);
        return this;
    }

    private c a(int n2, int n3, char c2) throws IOException {
        int n4 = this.f();
        if (n4 != n3 && n4 != n2) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.k == null) {
            this.h = -1 + this.h;
            if (n4 == n3) {
                this.h();
            }
            this.f.write((int)c2);
            return this;
        }
        StringBuilder stringBuilder = new StringBuilder("Dangling name: ");
        stringBuilder.append(this.k);
        throw new IllegalStateException(stringBuilder.toString());
    }

    private void a(int n2) {
        int n3 = this.h;
        int[] arrn = this.g;
        if (n3 == arrn.length) {
            this.g = Arrays.copyOf((int[])arrn, (int)(n3 * 2));
        }
        int[] arrn2 = this.g;
        int n4 = this.h;
        this.h = n4 + 1;
        arrn2[n4] = n2;
    }

    private void b(int n2) {
        this.g[-1 + this.h] = n2;
    }

    private void d(String string2) throws IOException {
        String[] arrstring = this.d ? b : a;
        this.f.write(34);
        int n2 = string2.length();
        int n3 = 0;
        for (int i2 = 0; i2 < n2; ++i2) {
            String string3;
            char c2 = string2.charAt(i2);
            if (c2 < '') {
                string3 = arrstring[c2];
                if (string3 == null) {
                    continue;
                }
            } else if (c2 == '\u2028') {
                string3 = "\\u2028";
            } else {
                if (c2 != '\u2029') continue;
                string3 = "\\u2029";
            }
            if (n3 < i2) {
                this.f.write(string2, n3, i2 - n3);
            }
            this.f.write(string3);
            n3 = i2 + 1;
        }
        if (n3 < n2) {
            this.f.write(string2, n3, n2 - n3);
        }
        this.f.write(34);
    }

    private int f() {
        int n2 = this.h;
        if (n2 != 0) {
            return this.g[n2 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    private void g() throws IOException {
        if (this.k != null) {
            this.i();
            this.d(this.k);
            this.k = null;
        }
    }

    private void h() throws IOException {
        if (this.i == null) {
            return;
        }
        this.f.write(10);
        int n2 = this.h;
        for (int i2 = 1; i2 < n2; ++i2) {
            this.f.write(this.i);
        }
    }

    private void i() throws IOException {
        block4 : {
            block3 : {
                int n2;
                block2 : {
                    n2 = this.f();
                    if (n2 != 5) break block2;
                    this.f.write(44);
                    break block3;
                }
                if (n2 != 3) break block4;
            }
            this.h();
            this.b(4);
            return;
        }
        throw new IllegalStateException("Nesting problem.");
    }

    private void j() throws IOException {
        int n2 = this.f();
        if (n2 != 1) {
            if (n2 != 2) {
                if (n2 != 4) {
                    if (n2 != 6) {
                        if (n2 == 7) {
                            if (!this.c) {
                                throw new IllegalStateException("JSON must have only one top-level value.");
                            }
                        } else {
                            throw new IllegalStateException("Nesting problem.");
                        }
                    }
                    this.b(7);
                    return;
                }
                this.f.append((CharSequence)this.j);
                this.b(5);
                return;
            }
            this.f.append(',');
            this.h();
            return;
        }
        this.b(2);
        this.h();
    }

    public c a() throws IOException {
        this.g();
        return this.a(1, '[');
    }

    public c a(long l2) throws IOException {
        this.g();
        this.j();
        this.f.write(Long.toString((long)l2));
        return this;
    }

    public c a(Boolean bl) throws IOException {
        if (bl == null) {
            return this.e();
        }
        this.g();
        this.j();
        Writer writer = this.f;
        String string2 = bl != false ? "true" : "false";
        writer.write(string2);
        return this;
    }

    public c a(Number number) throws IOException {
        if (number == null) {
            return this.e();
        }
        this.g();
        String string2 = number.toString();
        if (!this.c && (string2.equals((Object)"-Infinity") || string2.equals((Object)"Infinity") || string2.equals((Object)"NaN"))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(String.valueOf((Object)number)));
        }
        this.j();
        this.f.append((CharSequence)string2);
        return this;
    }

    public c a(String string2) throws IOException {
        Objects.requireNonNull((Object)string2, (String)"name == null");
        if (this.k == null) {
            if (this.h != 0) {
                this.k = string2;
                return this;
            }
            throw new IllegalStateException("JsonWriter is closed.");
        }
        throw new IllegalStateException();
    }

    public c a(boolean bl) throws IOException {
        this.g();
        this.j();
        Writer writer = this.f;
        String string2 = bl ? "true" : "false";
        writer.write(string2);
        return this;
    }

    public c b() throws IOException {
        return this.a(1, 2, ']');
    }

    public c b(String string2) throws IOException {
        if (string2 == null) {
            return this.e();
        }
        this.g();
        this.j();
        this.d(string2);
        return this;
    }

    public c c() throws IOException {
        this.g();
        return this.a(3, '{');
    }

    public final void c(String string2) {
        if (string2.length() == 0) {
            this.i = null;
            this.j = ":";
            return;
        }
        this.i = string2;
        this.j = ": ";
    }

    public void close() throws IOException {
        this.f.close();
        int n2 = this.h;
        if (n2 <= 1 && (n2 != 1 || this.g[n2 - 1] == 7)) {
            this.h = 0;
            return;
        }
        throw new IOException("Incomplete document");
    }

    public c d() throws IOException {
        return this.a(3, 5, '}');
    }

    public c e() throws IOException {
        if (this.k != null) {
            if (this.e) {
                this.g();
            } else {
                this.k = null;
                return this;
            }
        }
        this.j();
        this.f.write("null");
        return this;
    }

    public void flush() throws IOException {
        if (this.h != 0) {
            this.f.flush();
            return;
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }
}


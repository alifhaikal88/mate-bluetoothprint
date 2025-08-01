/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.adcolony.sdk.b0
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.text.SimpleDateFormat
 *  java.util.Date
 *  java.util.Locale
 */
package com.adcolony.sdk;

import com.adcolony.sdk.b0;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

class f0 {
    static final SimpleDateFormat e = new SimpleDateFormat("yyyyMMdd'T'HHmmss.SSSZ", Locale.US);
    private Date a;
    private int b;
    private b0 c;
    protected String d;

    f0() {
    }

    b0 a() {
        return this.c;
    }

    String b() {
        int n2 = this.b;
        if (n2 != -1) {
            if (n2 != 0) {
                if (n2 != 1) {
                    if (n2 != 2) {
                        if (n2 != 3) {
                            return "UNKNOWN LOG LEVEL";
                        }
                        return "Debug";
                    }
                    return "Info";
                }
                return "Warn";
            }
            return "Error";
        }
        return "Fatal";
    }

    String c() {
        return this.d;
    }

    String d() {
        return e.format(this.a);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.d());
        stringBuilder.append(" ");
        stringBuilder.append(this.b());
        stringBuilder.append("/");
        stringBuilder.append(this.a().a());
        stringBuilder.append(": ");
        stringBuilder.append(this.c());
        return stringBuilder.toString();
    }

    static class a {
        protected f0 a = new f0();

        a() {
        }

        a a(int n2) {
            this.a.b = n2;
            return this;
        }

        a a(b0 b02) {
            this.a.c = b02;
            return this;
        }

        a a(String string) {
            this.a.d = string;
            return this;
        }

        f0 a() {
            if (this.a.a == null) {
                this.a.a = new Date(System.currentTimeMillis());
            }
            return this.a;
        }
    }

}


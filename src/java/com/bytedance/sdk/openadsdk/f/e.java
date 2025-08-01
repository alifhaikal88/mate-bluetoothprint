/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.component.d.c.a
 *  com.bytedance.sdk.component.d.c.c
 *  com.bytedance.sdk.component.d.i
 *  com.bytedance.sdk.component.d.s
 *  com.bytedance.sdk.component.utils.l
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 */
package com.bytedance.sdk.openadsdk.f;

import com.bytedance.sdk.component.d.c.a;
import com.bytedance.sdk.component.d.c.c;
import com.bytedance.sdk.component.d.i;
import com.bytedance.sdk.component.d.s;
import com.bytedance.sdk.component.utils.l;

public class e
implements s {
    private static int a;
    private long b = 0L;
    private long c;
    private boolean d;
    private final String e;

    public e() {
        a = 1 + a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("image_request_");
        stringBuilder.append(a);
        this.e = stringBuilder.toString();
    }

    private String c(String string2, i i2) {
        if (string2 != null) {
            string2.hashCode();
            int n2 = -1;
            switch (string2.hashCode()) {
                default: {
                    break;
                }
                case 2067979407: {
                    if (!string2.equals((Object)"cache_policy")) break;
                    n2 = 10;
                    break;
                }
                case 1718821013: {
                    if (!string2.equals((Object)"generate_key")) break;
                    n2 = 9;
                    break;
                }
                case 1478448621: {
                    if (!string2.equals((Object)"net_request")) break;
                    n2 = 8;
                    break;
                }
                case 1017400004: {
                    if (!string2.equals((Object)"memory_cache")) break;
                    n2 = 7;
                    break;
                }
                case -1076854124: {
                    if (!string2.equals((Object)"check_duplicate")) break;
                    n2 = 6;
                    break;
                }
                case -1281977283: {
                    if (!string2.equals((Object)"failed")) break;
                    n2 = 5;
                    break;
                }
                case -1335717394: {
                    if (!string2.equals((Object)"decode")) break;
                    n2 = 4;
                    break;
                }
                case -1428113824: {
                    if (!string2.equals((Object)"disk_cache")) break;
                    n2 = 3;
                    break;
                }
                case -1442758754: {
                    if (!string2.equals((Object)"image_type")) break;
                    n2 = 2;
                    break;
                }
                case -1584526165: {
                    if (!string2.equals((Object)"raw_cache")) break;
                    n2 = 1;
                    break;
                }
                case -1867169789: {
                    if (!string2.equals((Object)"success")) break;
                    n2 = 0;
                }
            }
            switch (n2) {
                default: {
                    return string2;
                }
                case 10: {
                    return "cache policy";
                }
                case 9: {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("generate key:");
                    stringBuilder.append(i2.e());
                    return stringBuilder.toString();
                }
                case 8: {
                    return "net request";
                }
                case 7: {
                    return "memory cache";
                }
                case 6: {
                    return "duplicate request";
                }
                case 5: {
                    a a2;
                    if (i2 instanceof c && (a2 = ((c)i2).q()) != null) {
                        Throwable throwable = a2.c();
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("fail\uff1acode:");
                        stringBuilder.append(a2.a());
                        stringBuilder.append(", msg:");
                        stringBuilder.append(a2.b());
                        stringBuilder.append(", exception:");
                        String string3 = throwable != null ? throwable.getMessage() : "null \r\n";
                        stringBuilder.append(string3);
                        return stringBuilder.toString();
                    }
                    return "fail";
                }
                case 4: {
                    return "decode";
                }
                case 3: {
                    return "disk cache";
                }
                case 2: {
                    return "image type\uff1a";
                }
                case 1: {
                    return "raw cache";
                }
                case 0: 
            }
            return "success";
        }
        return string2;
    }

    public void a(String string2, i i2) {
        if (!this.d) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("start ");
            stringBuilder.append(this.e);
            stringBuilder.append(" request:");
            stringBuilder.append(i2.a());
            stringBuilder.append(", width:");
            stringBuilder.append(i2.b());
            stringBuilder.append(",height:");
            stringBuilder.append(i2.c());
            l.b((String)"ImageLoaderStep", (String)stringBuilder.toString());
            this.d = true;
        }
        this.b = System.currentTimeMillis();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.e);
        stringBuilder.append(" start:");
        stringBuilder.append(this.c(string2, i2));
        l.b((String)"ImageLoaderStep", (String)stringBuilder.toString());
    }

    public void b(String string2, i i2) {
        long l2 = System.currentTimeMillis() - this.b;
        this.c = l2 + this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.e);
        stringBuilder.append(" end:");
        stringBuilder.append(this.c(string2, i2));
        stringBuilder.append(",cost\uff1a");
        stringBuilder.append(l2);
        stringBuilder.append(" ms");
        stringBuilder.append("\uff0c total\uff1a");
        stringBuilder.append(this.c);
        stringBuilder.append("\r\n");
        l.b((String)"ImageLoaderStep", (String)stringBuilder.toString());
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.UUID
 */
package com.applovin.impl.sdk;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class t {
    private final String a = UUID.randomUUID().toString();
    private final String b;
    private final Map<String, Object> c;
    private final long d;

    public t(String string, Map<String, String> map, Map<String, Object> map2) {
        HashMap hashMap;
        this.b = string;
        this.c = hashMap = new HashMap();
        hashMap.putAll(map);
        hashMap.put((Object)"applovin_sdk_super_properties", map2);
        this.d = System.currentTimeMillis();
    }

    public String a() {
        return this.b;
    }

    public Map<String, Object> b() {
        return this.c;
    }

    public long c() {
        return this.d;
    }

    public String d() {
        return this.a;
    }

    public boolean equals(Object object) {
        block6 : {
            boolean bl;
            block8 : {
                block9 : {
                    String string;
                    block7 : {
                        bl = true;
                        if (this == object) {
                            return bl;
                        }
                        if (object == null) break block6;
                        if (this.getClass() != object.getClass()) {
                            return false;
                        }
                        t t2 = (t)object;
                        if (this.d != t2.d) {
                            return false;
                        }
                        String string2 = this.b;
                        if (string2 != null ? !string2.equals((Object)t2.b) : t2.b != null) {
                            return false;
                        }
                        Map<String, Object> map = this.c;
                        if (map != null ? !map.equals(t2.c) : t2.c != null) {
                            return false;
                        }
                        String string3 = this.a;
                        string = t2.a;
                        if (string3 == null) break block7;
                        if (string3.equals((Object)string)) break block8;
                        break block9;
                    }
                    if (string == null) {
                        return bl;
                    }
                }
                bl = false;
            }
            return bl;
        }
        return false;
    }

    public int hashCode() {
        String string = this.b;
        int n2 = string != null ? string.hashCode() : 0;
        int n3 = n2 * 31;
        Map<String, Object> map = this.c;
        int n4 = map != null ? map.hashCode() : 0;
        int n5 = 31 * (n3 + n4);
        long l2 = this.d;
        int n6 = 31 * (n5 + (int)(l2 ^ l2 >>> 32));
        String string2 = this.a;
        int n7 = 0;
        if (string2 != null) {
            n7 = string2.hashCode();
        }
        return n6 + n7;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Event{name='");
        stringBuilder.append(this.b);
        stringBuilder.append('\'');
        stringBuilder.append(", id='");
        stringBuilder.append(this.a);
        stringBuilder.append('\'');
        stringBuilder.append(", creationTimestampMillis=");
        stringBuilder.append(this.d);
        stringBuilder.append(", parameters=");
        stringBuilder.append(this.c);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.a.b.a
 *  com.bykv.vk.openvk.preload.a.b.g
 *  java.lang.Boolean
 *  java.lang.Byte
 *  java.lang.Class
 *  java.lang.Double
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.Short
 *  java.lang.String
 *  java.math.BigInteger
 */
package com.bykv.vk.openvk.preload.a;

import com.bykv.vk.openvk.preload.a.b.a;
import com.bykv.vk.openvk.preload.a.b.g;
import com.bykv.vk.openvk.preload.a.k;
import java.math.BigInteger;

public final class p
extends k {
    public final Object a;

    public p(Boolean bl) {
        this.a = a.a((Object)bl);
    }

    public p(Number number) {
        this.a = a.a((Object)number);
    }

    public p(String string2) {
        this.a = a.a((Object)string2);
    }

    private static boolean a(p p2) {
        Object object = p2.a;
        if (object instanceof Number) {
            Number number = (Number)object;
            return number instanceof BigInteger || number instanceof Long || number instanceof Integer || number instanceof Short || number instanceof Byte;
            {
            }
        }
        return false;
    }

    @Override
    public final Number a() {
        Object object = this.a;
        if (object instanceof String) {
            return new g((String)object);
        }
        return (Number)object;
    }

    @Override
    public final String b() {
        Object object = this.a;
        if (object instanceof Number) {
            return this.a().toString();
        }
        if (object instanceof Boolean) {
            return ((Boolean)object).toString();
        }
        return (String)object;
    }

    @Override
    public final double c() {
        if (this.a instanceof Number) {
            return this.a().doubleValue();
        }
        return Double.parseDouble((String)this.b());
    }

    @Override
    public final long d() {
        if (this.a instanceof Number) {
            return this.a().longValue();
        }
        return Long.parseLong((String)this.b());
    }

    @Override
    public final int e() {
        if (this.a instanceof Number) {
            return this.a().intValue();
        }
        return Integer.parseInt((String)this.b());
    }

    public final boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            p p2 = (p)object;
            if (this.a == null) {
                return p2.a == null;
            }
            if (p.a(this) && p.a(p2)) {
                return this.a().longValue() == p2.a().longValue();
            }
            Object object2 = this.a;
            if (object2 instanceof Number && p2.a instanceof Number) {
                double d2;
                double d3 = this.a().doubleValue();
                if (d3 != (d2 = p2.a().doubleValue())) {
                    return Double.isNaN((double)d3) && Double.isNaN((double)d2);
                }
                return true;
            }
            return object2.equals(p2.a);
        }
        return false;
    }

    @Override
    public final boolean f() {
        Object object = this.a;
        if (object instanceof Boolean) {
            return (Boolean)object;
        }
        return Boolean.parseBoolean((String)this.b());
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final int hashCode() {
        long l2;
        if (this.a == null) {
            return 31;
        }
        if (p.a(this)) {
            l2 = this.a().longValue();
            do {
                return (int)(l2 ^ l2 >>> 32);
                break;
            } while (true);
        }
        Object object = this.a;
        if (!(object instanceof Number)) return object.hashCode();
        l2 = Double.doubleToLongBits((double)this.a().doubleValue());
        return (int)(l2 ^ l2 >>> 32);
    }
}


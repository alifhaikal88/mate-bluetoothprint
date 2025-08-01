/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.e.g
 *  java.lang.Boolean
 *  java.lang.Double
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Date
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 */
package com.applovin.exoplayer2.e.c;

import com.applovin.exoplayer2.e.c.d;
import com.applovin.exoplayer2.e.g;
import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.l.y;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

final class c
extends d {
    private long b = -9223372036854775807L;
    private long[] c = new long[0];
    private long[] d = new long[0];

    public c() {
        super((x)new g());
    }

    private static Object a(y y2, int n2) {
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 != 2) {
                    if (n2 != 3) {
                        if (n2 != 8) {
                            if (n2 != 10) {
                                if (n2 != 11) {
                                    return null;
                                }
                                return c.i(y2);
                            }
                            return c.f(y2);
                        }
                        return c.h(y2);
                    }
                    return c.g(y2);
                }
                return c.e(y2);
            }
            return c.c(y2);
        }
        return c.d(y2);
    }

    private static int b(y y2) {
        return y2.h();
    }

    private static Boolean c(y y2) {
        int n2;
        int n3 = y2.h();
        if (n3 != (n2 = 1)) {
            n2 = 0;
        }
        return (boolean)n2;
    }

    private static Double d(y y2) {
        return Double.longBitsToDouble((long)y2.s());
    }

    private static String e(y y2) {
        int n2 = y2.i();
        int n3 = y2.c();
        y2.e(n2);
        return new String(y2.d(), n3, n2);
    }

    private static ArrayList<Object> f(y y2) {
        int n2 = y2.w();
        ArrayList arrayList = new ArrayList(n2);
        for (int i2 = 0; i2 < n2; ++i2) {
            Object object = c.a(y2, c.b(y2));
            if (object == null) continue;
            arrayList.add(object);
        }
        return arrayList;
    }

    private static HashMap<String, Object> g(y y2) {
        HashMap hashMap = new HashMap();
        do {
            String string = c.e(y2);
            int n2 = c.b(y2);
            if (n2 == 9) {
                return hashMap;
            }
            Object object = c.a(y2, n2);
            if (object == null) continue;
            hashMap.put((Object)string, object);
        } while (true);
    }

    private static HashMap<String, Object> h(y y2) {
        int n2 = y2.w();
        HashMap hashMap = new HashMap(n2);
        for (int i2 = 0; i2 < n2; ++i2) {
            String string = c.e(y2);
            Object object = c.a(y2, c.b(y2));
            if (object == null) continue;
            hashMap.put((Object)string, object);
        }
        return hashMap;
    }

    private static Date i(y y2) {
        Date date = new Date((long)c.d(y2).doubleValue());
        y2.e(2);
        return date;
    }

    public long a() {
        return this.b;
    }

    @Override
    protected boolean a(y y2) {
        return true;
    }

    @Override
    protected boolean a(y y2, long l2) {
        Object object;
        double d2;
        if (c.b(y2) != 2) {
            return false;
        }
        if (!"onMetaData".equals((Object)c.e(y2))) {
            return false;
        }
        if (c.b(y2) != 8) {
            return false;
        }
        HashMap<String, Object> hashMap = c.h(y2);
        Object object2 = hashMap.get((Object)"duration");
        if (object2 instanceof Double && (d2 = ((Double)object2).doubleValue()) > 0.0) {
            this.b = (long)(d2 * 1000000.0);
        }
        if ((object = hashMap.get((Object)"keyframes")) instanceof Map) {
            Map map = (Map)object;
            Object object3 = map.get((Object)"filepositions");
            Object object4 = map.get((Object)"times");
            if (object3 instanceof List && object4 instanceof List) {
                List list = (List)object3;
                List list2 = (List)object4;
                int n2 = list2.size();
                this.c = new long[n2];
                this.d = new long[n2];
                for (int i2 = 0; i2 < n2; ++i2) {
                    Object object5 = list.get(i2);
                    Object object6 = list2.get(i2);
                    if (object6 instanceof Double && object5 instanceof Double) {
                        this.c[i2] = (long)(1000000.0 * (Double)object6);
                        this.d[i2] = ((Double)object5).longValue();
                        continue;
                    }
                    this.c = new long[0];
                    this.d = new long[0];
                    break;
                }
            }
        }
        return false;
    }

    public long[] b() {
        return this.c;
    }

    public long[] c() {
        return this.d;
    }
}


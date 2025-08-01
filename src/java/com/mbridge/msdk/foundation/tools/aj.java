/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.foundation.tools.FastKV
 *  com.mbridge.msdk.foundation.tools.FastKV$a
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Iterator
 *  java.util.LinkedHashSet
 *  java.util.Set
 */
package com.mbridge.msdk.foundation.tools;

import com.mbridge.msdk.foundation.tools.FastKV;
import com.mbridge.msdk.foundation.tools.m;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

final class aj
implements FastKV.a<Set<String>> {
    static final aj a = new aj();

    private aj() {
    }

    public final /* synthetic */ Object a(byte[] arrby, int n2, int n3) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (n3 > 0) {
            m m2 = new m(arrby, n2);
            int n4 = n2 + n3;
            while (m2.b < n4) {
                byte[] arrby2 = m2.a;
                int n5 = m2.b;
                m2.b = n5 + 1;
                int n6 = arrby2[n5];
                if (n6 >> 7 != 0) {
                    int n7 = n6 & 127;
                    byte[] arrby3 = m2.a;
                    int n8 = m2.b;
                    m2.b = n8 + 1;
                    n6 = n7 | arrby3[n8] << 7;
                    if (n6 >> 14 != 0) {
                        int n9 = n6 & 16383;
                        byte[] arrby4 = m2.a;
                        int n10 = m2.b;
                        m2.b = n10 + 1;
                        n6 = n9 | arrby4[n10] << 14;
                        if (n6 >> 21 != 0) {
                            int n11 = n6 & 2097151;
                            byte[] arrby5 = m2.a;
                            int n12 = m2.b;
                            m2.b = n12 + 1;
                            n6 = n11 | arrby5[n12] << 21;
                            if (n6 >> 28 != 0) {
                                int n13 = n6 & 268435455;
                                byte[] arrby6 = m2.a;
                                int n14 = m2.b;
                                m2.b = n14 + 1;
                                n6 = n13 | arrby6[n14] << 28;
                            }
                        }
                    }
                }
                linkedHashSet.add((Object)m2.b(n6));
            }
            if (m2.b == n4) {
                return linkedHashSet;
            }
            throw new IllegalArgumentException("Invalid String set");
        }
        return linkedHashSet;
    }

    public final String a() {
        return "StringSet";
    }

    public final /* synthetic */ byte[] a(Object object) {
        Set set = (Set)object;
        boolean bl = set.isEmpty();
        int n2 = 0;
        if (bl) {
            return new byte[0];
        }
        int n3 = set.size();
        int[] arrn = new int[n3];
        String[] arrstring = new String[n3];
        Iterator iterator = set.iterator();
        int n4 = 0;
        int n5 = 0;
        while (iterator.hasNext()) {
            String string = (String)iterator.next();
            if (string == null) {
                n4 += 5;
                arrn[n5] = -1;
            } else {
                int n6 = m.b(string);
                arrstring[n5] = string;
                arrn[n5] = n6;
                int n7 = n6 >> 7 == 0 ? 1 : (n6 >> 14 == 0 ? 2 : (n6 >> 21 == 0 ? 3 : (n6 >> 28 == 0 ? 4 : 5)));
                n4 += n7 + n6;
            }
            ++n5;
        }
        m m2 = new m(n4);
        while (n2 < n3) {
            int n8 = arrn[n2];
            int n9 = m2.b;
            int n10 = n8;
            while ((n10 & -128) != 0) {
                byte[] arrby = m2.a;
                int n11 = n9 + 1;
                arrby[n9] = (byte)(128 | n10 & 127);
                n10 >>>= 7;
                n9 = n11;
            }
            byte[] arrby = m2.a;
            int n12 = n9 + 1;
            arrby[n9] = (byte)n10;
            m2.b = n12;
            if (n8 >= 0) {
                m2.a(arrstring[n2]);
            }
            ++n2;
        }
        return m2.a;
    }
}


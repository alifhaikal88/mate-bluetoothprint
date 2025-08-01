/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Point
 *  android.graphics.Rect
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzf
 *  java.lang.Double
 *  java.lang.Math
 *  java.lang.Object
 *  java.util.Arrays
 *  java.util.Iterator
 *  java.util.List
 */
package com.google.mlkit.vision.text.internal;

import android.graphics.Point;
import android.graphics.Rect;
import com.google.android.gms.internal.mlkit_vision_text_common.zzf;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

final class zza {
    static Rect zza(List list) {
        Iterator iterator = list.iterator();
        int n = Integer.MIN_VALUE;
        int n2 = Integer.MIN_VALUE;
        int n3 = Integer.MAX_VALUE;
        int n4 = Integer.MAX_VALUE;
        while (iterator.hasNext()) {
            Point point = (Point)iterator.next();
            n3 = Math.min((int)n3, (int)point.x);
            n = Math.max((int)n, (int)point.x);
            n4 = Math.min((int)n4, (int)point.y);
            n2 = Math.max((int)n2, (int)point.y);
        }
        return new Rect(n3, n4, n, n2);
    }

    static List zzb(zzf zzf2) {
        Point point;
        Object[] arrobject = new Point[4];
        double d2 = Math.sin((double)Math.toRadians((double)zzf2.zze));
        double d3 = Math.cos((double)Math.toRadians((double)zzf2.zze));
        arrobject[0] = new Point(zzf2.zza, zzf2.zzb);
        double d4 = zzf2.zza;
        double d5 = zzf2.zzc;
        Double.isNaN((double)d5);
        double d6 = d5 * d3;
        double d7 = zzf2.zzb;
        Double.isNaN((double)d5);
        double d8 = d5 * d2;
        Double.isNaN((double)d7);
        double d9 = d7 + d8;
        Double.isNaN((double)d4);
        arrobject[1] = point = new Point((int)(d4 + d6), (int)d9);
        double d10 = point.x;
        double d11 = zzf2.zzd;
        Double.isNaN((double)d11);
        double d12 = d11 * d2;
        double d13 = arrobject[1].y;
        double d14 = zzf2.zzd;
        Double.isNaN((double)d14);
        double d15 = d14 * d3;
        Double.isNaN((double)d13);
        double d16 = d13 + d15;
        Double.isNaN((double)d10);
        arrobject[2] = new Point((int)(d10 - d12), (int)d16);
        arrobject[3] = new Point(arrobject[0].x + (arrobject[2].x - arrobject[1].x), arrobject[0].y + (arrobject[2].y - arrobject[1].y));
        return Arrays.asList((Object[])arrobject);
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Matrix
 *  android.graphics.Point
 *  android.graphics.Rect
 *  android.graphics.RectF
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbabb
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbabc
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zboy
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbpd
 *  java.lang.Double
 *  java.lang.Math
 *  java.lang.Object
 *  java.util.Arrays
 *  java.util.Iterator
 *  java.util.List
 */
package com.google.mlkit.vision.text.pipeline;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbabb;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbabc;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zboy;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbpd;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

final class zbf {
    static Rect zba(List list, Matrix matrix) {
        Iterator iterator = list.iterator();
        int n2 = Integer.MIN_VALUE;
        int n3 = Integer.MIN_VALUE;
        int n4 = Integer.MAX_VALUE;
        int n5 = Integer.MAX_VALUE;
        while (iterator.hasNext()) {
            Point point = (Point)iterator.next();
            n4 = Math.min((int)n4, (int)point.x);
            n2 = Math.max((int)n2, (int)point.x);
            n5 = Math.min((int)n5, (int)point.y);
            n3 = Math.max((int)n3, (int)point.y);
        }
        RectF rectF = new RectF((float)n4, (float)n5, (float)n2, (float)n3);
        if (matrix != null) {
            matrix.mapRect(rectF);
        }
        Rect rect = new Rect();
        rectF.round(rect);
        return rect;
    }

    static zbpd zbb(zbabc zbabc2) {
        if (zbabc2.zbi()) {
            return zbabc2.zbc().zbd();
        }
        if (zbabc2.zbH()) {
            return zbabc2.zbf().zbc();
        }
        return zbabc2.zbe();
    }

    static List zbc(zbpd zbpd2) {
        Point point;
        Object[] arrobject = new Point[4];
        double d2 = Math.sin((double)Math.toRadians((double)zbpd2.zba()));
        double d3 = Math.cos((double)Math.toRadians((double)zbpd2.zba()));
        arrobject[0] = new Point(zbpd2.zbd(), zbpd2.zbe());
        double d4 = zbpd2.zbd();
        double d5 = zbpd2.zbf();
        Double.isNaN((double)d5);
        double d6 = d5 * d3;
        double d7 = zbpd2.zbe();
        double d8 = zbpd2.zbf();
        Double.isNaN((double)d8);
        double d9 = d8 * d2;
        Double.isNaN((double)d7);
        double d10 = d7 + d9;
        Double.isNaN((double)d4);
        arrobject[1] = point = new Point((int)(d4 + d6), (int)d10);
        double d11 = point.x;
        double d12 = zbpd2.zbc();
        Double.isNaN((double)d12);
        double d13 = d12 * d2;
        double d14 = arrobject[1].y;
        double d15 = zbpd2.zbc();
        Double.isNaN((double)d15);
        double d16 = d15 * d3;
        Double.isNaN((double)d14);
        double d17 = d14 + d16;
        Double.isNaN((double)d11);
        arrobject[2] = new Point((int)(d11 - d13), (int)d17);
        arrobject[3] = new Point(arrobject[0].x + (arrobject[2].x - arrobject[1].x), arrobject[0].y + (arrobject[2].y - arrobject[1].y));
        return Arrays.asList((Object[])arrobject);
    }
}


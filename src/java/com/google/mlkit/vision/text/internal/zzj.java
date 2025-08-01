/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Matrix
 *  android.graphics.Point
 *  android.graphics.Rect
 *  android.util.SparseArray
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzab
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzbk
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzbn
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzbx
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzcs
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzf
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzl
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzu
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzv
 *  com.google.mlkit.vision.text.Text
 *  com.google.mlkit.vision.text.Text$Line
 *  com.google.mlkit.vision.text.Text$TextBlock
 *  java.lang.Double
 *  java.lang.Integer
 *  java.lang.Iterable
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.Comparator
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 */
package com.google.mlkit.vision.text.internal;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.SparseArray;
import com.google.android.gms.internal.mlkit_vision_text_common.zzab;
import com.google.android.gms.internal.mlkit_vision_text_common.zzbk;
import com.google.android.gms.internal.mlkit_vision_text_common.zzbn;
import com.google.android.gms.internal.mlkit_vision_text_common.zzbx;
import com.google.android.gms.internal.mlkit_vision_text_common.zzcs;
import com.google.android.gms.internal.mlkit_vision_text_common.zzl;
import com.google.android.gms.internal.mlkit_vision_text_common.zzu;
import com.google.android.gms.internal.mlkit_vision_text_common.zzv;
import com.google.mlkit.vision.text.Text;
import com.google.mlkit.vision.text.internal.zza;
import com.google.mlkit.vision.text.internal.zze;
import com.google.mlkit.vision.text.internal.zzf;
import com.google.mlkit.vision.text.internal.zzg;
import com.google.mlkit.vision.text.internal.zzi;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

final class zzj {
    static final zzv zza = zzv.zza((String)"\n");
    private static final Comparator zzb = zzi.zza;

    static Text zza(zzl[] arrzzl, Matrix matrix) {
        SparseArray sparseArray = new SparseArray();
        for (zzl zzl2 : arrzzl) {
            SparseArray sparseArray2 = (SparseArray)sparseArray.get(zzl2.zzj);
            if (sparseArray2 == null) {
                sparseArray2 = new SparseArray();
                sparseArray.append(zzl2.zzj, (Object)sparseArray2);
            }
            sparseArray2.append(zzl2.zzk, (Object)zzl2);
        }
        zzbk zzbk2 = new zzbk();
        int n = 0;
        while (n < sparseArray.size()) {
            SparseArray sparseArray3 = (SparseArray)sparseArray.valueAt(n);
            zzbk zzbk3 = new zzbk();
            for (int i2 = 0; i2 < sparseArray3.size(); ++i2) {
                zzbk3.zza((Object)((zzl)sparseArray3.valueAt(i2)));
            }
            zzbn zzbn2 = zzbk3.zzb();
            List list = zzbx.zza((List)zzbn2, (zzu)new zze(matrix));
            com.google.android.gms.internal.mlkit_vision_text_common.zzf zzf2 = ((zzl)zzbn2.get((int)0)).zzb;
            zzcs zzcs2 = zzbn2.zzj(0);
            int n2 = Integer.MIN_VALUE;
            int n3 = Integer.MIN_VALUE;
            int n4 = Integer.MAX_VALUE;
            int n5 = Integer.MAX_VALUE;
            while (zzcs2.hasNext()) {
                int n6;
                Point point;
                int n7;
                com.google.android.gms.internal.mlkit_vision_text_common.zzf zzf3 = ((zzl)zzcs2.next()).zzb;
                int n8 = -zzf2.zza;
                int n9 = -zzf2.zzb;
                float f2 = zzf2.zze;
                zzcs zzcs3 = zzcs2;
                double d2 = Math.sin((double)Math.toRadians((double)f2));
                float f3 = zzf2.zze;
                SparseArray sparseArray4 = sparseArray;
                int n10 = n;
                double d3 = Math.cos((double)Math.toRadians((double)f3));
                Point[] arrpoint = new Point[4];
                zzbk zzbk4 = zzbk2;
                int n11 = zzf3.zza;
                List list2 = list;
                arrpoint[0] = point = new Point(n11, zzf3.zzb);
                point.offset(n8, n9);
                double d4 = arrpoint[0].x;
                Double.isNaN((double)d4);
                double d5 = d4 * d3;
                double d6 = arrpoint[0].y;
                Double.isNaN((double)d6);
                double d7 = d6 * d2;
                int n12 = n3;
                double d8 = -arrpoint[0].x;
                Double.isNaN((double)d8);
                double d9 = d8 * d2;
                double d10 = arrpoint[0].y;
                Double.isNaN((double)d10);
                double d11 = d10 * d3;
                Point point2 = arrpoint[0];
                point2.x = n7 = (int)(d5 + d7);
                Point point3 = arrpoint[0];
                point3.y = n6 = (int)(d9 + d11);
                arrpoint[1] = new Point(n7 + zzf3.zzc, n6);
                arrpoint[2] = new Point(n7 + zzf3.zzc, n6 + zzf3.zzd);
                arrpoint[3] = new Point(n7, n6 + zzf3.zzd);
                n3 = n12;
                for (int i3 = 0; i3 < 4; ++i3) {
                    Point point4 = arrpoint[i3];
                    n4 = Math.min((int)n4, (int)point4.x);
                    n2 = Math.max((int)n2, (int)point4.x);
                    n5 = Math.min((int)n5, (int)point4.y);
                    n3 = Math.max((int)n3, (int)point4.y);
                }
                zzcs2 = zzcs3;
                sparseArray = sparseArray4;
                n = n10;
                zzbk2 = zzbk4;
                list = list2;
            }
            zzbk zzbk5 = zzbk2;
            SparseArray sparseArray5 = sparseArray;
            int n13 = n;
            int n14 = n3;
            List list3 = list;
            int n15 = zzf2.zza;
            int n16 = zzf2.zzb;
            double d12 = Math.sin((double)Math.toRadians((double)zzf2.zze));
            double d13 = Math.cos((double)Math.toRadians((double)zzf2.zze));
            Object[] arrobject = new Point[]{new Point(n4, n5), new Point(n2, n5), new Point(n2, n14), new Point(n4, n14)};
            int n17 = 4;
            for (int i4 = 0; i4 < n17; ++i4) {
                double d14 = ((Point)arrobject[i4]).x;
                Double.isNaN((double)d14);
                double d15 = d14 * d13;
                double d16 = ((Point)arrobject[i4]).y;
                Double.isNaN((double)d16);
                double d17 = d16 * d12;
                double d18 = ((Point)arrobject[i4]).x;
                Double.isNaN((double)d18);
                double d19 = d18 * d12;
                double d20 = ((Point)arrobject[i4]).y;
                Double.isNaN((double)d20);
                double d21 = d20 * d13;
                ((Point)arrobject[i4]).x = (int)(d15 - d17);
                ((Point)arrobject[i4]).y = (int)(d19 + d21);
                arrobject[i4].offset(n15, n16);
                n17 = 4;
            }
            List list4 = Arrays.asList((Object[])arrobject);
            Text.TextBlock textBlock = new Text.TextBlock(zza.zzb((Iterable)zzbx.zza((List)list3, (zzu)zzf.zza)), zza.zza(list4), list4, zzj.zzb(list3), matrix, list3);
            zzbk5.zza((Object)textBlock);
            n = n13 + 1;
            zzbk2 = zzbk5;
            sparseArray = sparseArray5;
        }
        zzbn zzbn3 = zzbk2.zzb();
        return new Text(zza.zzb((Iterable)zzbx.zza((List)zzbn3, (zzu)zzg.zza)), (List)zzbn3);
    }

    private static String zzb(List list) {
        HashMap hashMap = new HashMap();
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            String string = ((Text.Line)iterator.next()).getRecognizedLanguage();
            int n = hashMap.containsKey((Object)string) ? (Integer)hashMap.get((Object)string) : 0;
            hashMap.put((Object)string, (Object)(n + 1));
        }
        Set set = hashMap.entrySet();
        if (set.isEmpty()) {
            return "und";
        }
        String string = (String)((Map.Entry)Collections.max((Collection)set, (Comparator)zzb)).getKey();
        if (zzab.zzb((String)string)) {
            return "und";
        }
        return string;
    }
}


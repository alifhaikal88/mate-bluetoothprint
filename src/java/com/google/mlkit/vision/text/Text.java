/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Matrix
 *  android.graphics.Point
 *  android.graphics.Rect
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzbx
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzsa
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzsc
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzse
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzsg
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzsk
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzu
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.List
 */
package com.google.mlkit.vision.text;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import com.google.android.gms.internal.mlkit_vision_text_common.zzbx;
import com.google.android.gms.internal.mlkit_vision_text_common.zzsa;
import com.google.android.gms.internal.mlkit_vision_text_common.zzsc;
import com.google.android.gms.internal.mlkit_vision_text_common.zzse;
import com.google.android.gms.internal.mlkit_vision_text_common.zzsg;
import com.google.android.gms.internal.mlkit_vision_text_common.zzsk;
import com.google.android.gms.internal.mlkit_vision_text_common.zzu;
import com.google.mlkit.vision.common.internal.CommonConvertUtils;
import com.google.mlkit.vision.text.zza;
import com.google.mlkit.vision.text.zzb;
import com.google.mlkit.vision.text.zzc;
import com.google.mlkit.vision.text.zzd;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Text {
    private final List zza;
    private final String zzb;

    public Text(zzsg zzsg2, Matrix matrix) {
        ArrayList arrayList = new ArrayList();
        this.zza = arrayList;
        this.zzb = zzsg2.zza();
        arrayList.addAll((Collection)zzbx.zza((List)zzsg2.zzb(), (zzu)new zza(matrix)));
    }

    public Text(String string2, List list) {
        ArrayList arrayList = new ArrayList();
        this.zza = arrayList;
        arrayList.addAll((Collection)list);
        this.zzb = string2;
    }

    public String getText() {
        return this.zzb;
    }

    public List<TextBlock> getTextBlocks() {
        return Collections.unmodifiableList((List)this.zza);
    }

    public static class Element
    extends TextBase {
        private final List zza;
        private final float zzb;
        private final float zzc;

        Element(zzsc zzsc2, Matrix matrix) {
            super(zzsc2.zze(), zzsc2.zzc(), zzsc2.zzf(), zzsc2.zzd(), matrix);
            this.zzb = zzsc2.zzb();
            this.zzc = zzsc2.zza();
            List list = zzsc2.zzg();
            if (list == null) {
                list = new ArrayList();
            }
            this.zza = zzbx.zza((List)list, (zzu)new zzb(matrix));
        }

        public Element(String string2, Rect rect, List list, String string3, Matrix matrix, float f2, float f3, List list2) {
            super(string2, rect, list, string3, matrix);
            this.zzb = f2;
            this.zzc = f3;
            this.zza = list2;
        }

        public float getAngle() {
            return this.zzc;
        }

        public float getConfidence() {
            return this.zzb;
        }

        public List<Symbol> getSymbols() {
            Element element = this;
            synchronized (element) {
                List list = this.zza;
                return list;
            }
        }

        public String getText() {
            return this.zza();
        }
    }

    public static class Line
    extends TextBase {
        private final List zza;
        private final float zzb;
        private final float zzc;

        Line(zzse zzse2, Matrix matrix, float f2, float f3) {
            super(zzse2.zze(), zzse2.zzc(), zzse2.zzf(), zzse2.zzd(), matrix);
            this.zza = zzbx.zza((List)zzse2.zzg(), (zzu)new zzc(matrix));
            this.zzb = f2;
            this.zzc = f3;
        }

        public Line(String string2, Rect rect, List list, String string3, Matrix matrix, List list2, float f2, float f3) {
            super(string2, rect, list, string3, matrix);
            this.zza = list2;
            this.zzb = f2;
            this.zzc = f3;
        }

        public float getAngle() {
            return this.zzc;
        }

        public float getConfidence() {
            return this.zzb;
        }

        public List<Element> getElements() {
            Line line = this;
            synchronized (line) {
                List list = this.zza;
                return list;
            }
        }

        public String getText() {
            return this.zza();
        }
    }

    public static class Symbol
    extends TextBase {
        private final float zza;
        private final float zzb;

        Symbol(zzsk zzsk2, Matrix matrix) {
            super(zzsk2.zzd(), zzsk2.zzc(), zzsk2.zze(), "", matrix);
            this.zza = zzsk2.zzb();
            this.zzb = zzsk2.zza();
        }

        public float getAngle() {
            return this.zzb;
        }

        public float getConfidence() {
            return this.zza;
        }

        public String getText() {
            return this.zza();
        }
    }

    static class TextBase {
        private final String zza;
        private final Rect zzb;
        private final Point[] zzc;
        private final String zzd;

        TextBase(String string2, Rect rect, List list, String string3, Matrix matrix) {
            this.zza = string2;
            Rect rect2 = new Rect(rect);
            if (matrix != null) {
                CommonConvertUtils.transformRect(rect2, matrix);
            }
            this.zzb = rect2;
            Point[] arrpoint = new Point[list.size()];
            for (int i2 = 0; i2 < list.size(); ++i2) {
                arrpoint[i2] = new Point((Point)list.get(i2));
            }
            if (matrix != null) {
                CommonConvertUtils.transformPointArray(arrpoint, matrix);
            }
            this.zzc = arrpoint;
            this.zzd = string3;
        }

        public Rect getBoundingBox() {
            return this.zzb;
        }

        public Point[] getCornerPoints() {
            return this.zzc;
        }

        public String getRecognizedLanguage() {
            return this.zzd;
        }

        protected final String zza() {
            String string2 = this.zza;
            if (string2 == null) {
                string2 = "";
            }
            return string2;
        }
    }

    public static class TextBlock
    extends TextBase {
        private final List zza;

        TextBlock(zzsa zzsa2, Matrix matrix) {
            super(zzsa2.zzc(), zzsa2.zza(), zzsa2.zzd(), zzsa2.zzb(), matrix);
            this.zza = zzbx.zza((List)zzsa2.zze(), (zzu)new zzd(matrix));
        }

        public TextBlock(String string2, Rect rect, List list, String string3, Matrix matrix, List list2) {
            super(string2, rect, list, string3, matrix);
            this.zza = list2;
        }

        public List<Line> getLines() {
            TextBlock textBlock = this;
            synchronized (textBlock) {
                List list = this.zza;
                return list;
            }
        }

        public String getText() {
            return this.zza();
        }
    }

}


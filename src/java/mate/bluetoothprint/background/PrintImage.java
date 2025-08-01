/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Bitmap
 *  android.graphics.Bitmap$Config
 *  android.graphics.Color
 *  java.io.ByteArrayOutputStream
 *  java.io.IOException
 *  java.lang.Double
 *  java.lang.Enum
 *  java.lang.Math
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.String
 */
package mate.bluetoothprint.background;

import android.graphics.Bitmap;
import android.graphics.Color;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class PrintImage {
    private int bm_height;
    private Bitmap bm_print;
    private Bitmap bm_source;
    private int bm_width;
    private int[] pixels;
    public boolean resized = false;

    public PrintImage(Bitmap bitmap) {
        this.bm_source = bitmap;
        this.resized = false;
        int n = bitmap.getWidth();
        int n2 = this.bm_source.getHeight();
        if (n > 2000) {
            int n3 = (int)Math.floor((double)((float)2000 / (float)n * (float)n2));
            this.bm_source = this.getResizedBitmap(this.bm_source, 2000, n3);
        } else {
            this.resized = true;
            double d = n / 8;
            double d2 = Math.floor((double)d);
            double d3 = n;
            Double.isNaN((double)d3);
            if (d2 != d3 / 8.0) {
                int n4 = (int)Math.floor((double)d);
                int n5 = (int)Math.floor((double)((float)n4 / (float)n * (float)n2));
                this.bm_source = this.getResizedBitmap(this.bm_source, n4, n5);
            }
        }
        if (this.bm_source == null) {
            this.bm_source = Bitmap.createBitmap((int)50, (int)50, (Bitmap.Config)Bitmap.Config.ARGB_8888);
        }
        this.bm_width = this.bm_source.getWidth();
        this.bm_height = this.bm_source.getHeight();
        this.pixels = new int[n * n2];
    }

    public void Dither_Floyd_Steinberg(int n) {
        int n2;
        Bitmap bitmap;
        int n3 = this.bm_width;
        int n4 = this.bm_height;
        int n5 = n - 128;
        Bitmap bitmap2 = this.bm_print;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        Bitmap bitmap3 = this.bm_source;
        this.bm_print = bitmap = bitmap3.copy(bitmap3.getConfig(), true);
        int[] arrn = this.pixels;
        int n6 = this.bm_width;
        bitmap.getPixels(arrn, 0, n6, 0, 0, n6, this.bm_height);
        int n7 = n3 + 1;
        int n8 = n4 + 1;
        int[] arrn2 = new int[n7 * n8];
        for (int i = 0; i < (n2 = n8 - 1); ++i) {
            int n9;
            for (int j = 0; j < (n9 = n7 - 1); ++j) {
                if (j != n9 && i != n2) {
                    int n10;
                    int n11 = this.pixels[j + i * this.bm_width];
                    arrn2[j + n7 * i] = n10 = n5 + (76 * Color.red((int)n11) + 151 * Color.blue((int)n11) + 29 * Color.green((int)n11)) / 256;
                    continue;
                }
                arrn2[j + n7 * i] = 0;
            }
        }
        for (int i = 0; i < n8 - 2; ++i) {
            for (int j = 0; j < n7 - 2; ++j) {
                int n12 = j + i * n7;
                int n13 = arrn2[n12];
                int n14 = n13 < 128 ? 0 : 255;
                int n15 = n13 - n14;
                arrn2[n12] = n14;
                int n16 = n12 + 1;
                arrn2[n16] = arrn2[n16] + n15 * 7 / 16;
                int n17 = n7 + (n12 - 1);
                arrn2[n17] = arrn2[n17] + n15 * 3 / 16;
                int n18 = n12 + n7;
                arrn2[n18] = arrn2[n18] + n15 * 5 / 16;
                int n19 = n16 + n7;
                arrn2[n19] = arrn2[n19] + n15 / 16;
            }
        }
        for (int i = 0; i < n2; ++i) {
            for (int j = 0; j < n7 - 1; ++j) {
                int n20 = arrn2[j + n7 * i] == 0 ? -16777216 : -1;
                this.pixels[j + i * this.bm_width] = n20;
            }
        }
        Bitmap bitmap4 = this.bm_print;
        int[] arrn3 = this.pixels;
        int n21 = this.bm_width;
        bitmap4.setPixels(arrn3, 0, n21, 0, 0, n21, this.bm_height);
    }

    public void Dither_Matrix_2x2(int n) {
        Bitmap bitmap;
        int n2;
        int[] arrn = new int[]{32, 160, 222, 96};
        int n3 = n - 128;
        Bitmap bitmap2 = this.bm_print;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        Bitmap bitmap3 = this.bm_source;
        this.bm_print = bitmap = bitmap3.copy(bitmap3.getConfig(), true);
        int[] arrn2 = this.pixels;
        int n4 = this.bm_width;
        bitmap.getPixels(arrn2, 0, n4, 0, 0, n4, this.bm_height);
        for (int i = 0; i < (n2 = this.bm_height); ++i) {
            int n5;
            for (int j = 0; j < (n5 = this.bm_width); ++j) {
                int n6 = this.pixels[j + n5 * i];
                int n7 = n3 + (76 * Color.red((int)n6) + 150 * Color.blue((int)n6) + 30 * Color.green((int)n6)) / 256 < arrn[j % 2 + 2 * (i % 2)] ? -16777216 : -1;
                this.pixels[j + i * this.bm_width] = n7;
            }
        }
        Bitmap bitmap4 = this.bm_print;
        int[] arrn3 = this.pixels;
        int n8 = this.bm_width;
        bitmap4.setPixels(arrn3, 0, n8, 0, 0, n8, n2);
    }

    public void Dither_Matrix_4x4(int n) {
        Bitmap bitmap;
        int n2;
        int[] arrn = new int[]{15, 143, 47, 175, 207, 79, 239, 111, 63, 191, 31, 159, 255, 127, 223, 95};
        int n3 = n - 128;
        Bitmap bitmap2 = this.bm_print;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        Bitmap bitmap3 = this.bm_source;
        this.bm_print = bitmap = bitmap3.copy(bitmap3.getConfig(), true);
        int[] arrn2 = this.pixels;
        int n4 = this.bm_width;
        bitmap.getPixels(arrn2, 0, n4, 0, 0, n4, this.bm_height);
        for (int i = 0; i < (n2 = this.bm_height); ++i) {
            int n5;
            for (int j = 0; j < (n5 = this.bm_width); ++j) {
                int n6 = this.pixels[j + n5 * i];
                int n7 = n3 + (76 * Color.red((int)n6) + 150 * Color.blue((int)n6) + 30 * Color.green((int)n6)) / 256 < arrn[j % 4 + 4 * (i % 4)] ? -16777216 : -1;
                this.pixels[j + i * this.bm_width] = n7;
            }
        }
        Bitmap bitmap4 = this.bm_print;
        int[] arrn3 = this.pixels;
        int n8 = this.bm_width;
        bitmap4.setPixels(arrn3, 0, n8, 0, 0, n8, n2);
    }

    public void Dither_Threshold(int n) {
        Bitmap bitmap;
        int n2;
        int n3 = n - 128;
        Bitmap bitmap2 = this.bm_print;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        Bitmap bitmap3 = this.bm_source;
        this.bm_print = bitmap = bitmap3.copy(bitmap3.getConfig(), true);
        int[] arrn = this.pixels;
        int n4 = this.bm_width;
        bitmap.getPixels(arrn, 0, n4, 0, 0, n4, this.bm_height);
        for (int i = 0; i < (n2 = this.bm_height); ++i) {
            int n5;
            for (int j = 0; j < (n5 = this.bm_width); ++j) {
                int n6 = this.pixels[j + n5 * i];
                int n7 = n3 + (76 * Color.red((int)n6) + 150 * Color.blue((int)n6) + 30 * Color.green((int)n6)) / 256 < 128 ? -16777216 : -1;
                this.pixels[j + i * this.bm_width] = n7;
            }
        }
        Bitmap bitmap4 = this.bm_print;
        int[] arrn2 = this.pixels;
        int n8 = this.bm_width;
        bitmap4.setPixels(arrn2, 0, n8, 0, 0, n8, n2);
    }

    public void PrepareImage(dither dither2, int n) {
        int n2 = 1.$SwitchMap$mate$bluetoothprint$background$PrintImage$dither[dither2.ordinal()];
        if (n2 != 1) {
            if (n2 != 2) {
                if (n2 != 3) {
                    if (n2 != 4) {
                        return;
                    }
                    this.Dither_Threshold(n);
                    return;
                }
                this.Dither_Matrix_4x4(n);
                return;
            }
            this.Dither_Matrix_2x2(n);
            return;
        }
        this.Dither_Floyd_Steinberg(n);
    }

    public int getHeight() {
        return this.bm_height;
    }

    public byte[] getPrintImageData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int n = this.bm_width;
        byte by = (byte)(n / 8 / 256);
        byte by2 = (byte)(n / 8 % 256);
        int n2 = this.bm_height;
        byte by3 = (byte)(n2 / 256);
        byte by4 = (byte)(n2 % 256);
        try {
            byteArrayOutputStream.write(new byte[]{29, 118, 48, 0, by2, by, by4, by3});
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        for (int i = 0; i < this.bm_height; ++i) {
            for (int j = 0; j < this.bm_width / 8; ++j) {
                int n3 = 0;
                for (int k = 0; k < 8; ++k) {
                    n3 <<= 1;
                    if (this.pixels[k + j * 8 + i * this.bm_width] != -16777216) continue;
                    n3 |= 1;
                }
                byteArrayOutputStream.write((int)((byte)n3));
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    /*
     * Exception decompiling
     */
    public Bitmap getResizedBitmap(Bitmap var1, int var2, int var3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    public int getWidth() {
        return this.bm_width;
    }

    public static final class dither
    extends Enum<dither> {
        private static final /* synthetic */ dither[] $VALUES;
        public static final /* enum */ dither floyd_steinberg = new dither();
        public static final /* enum */ dither matrix_2x2 = new dither();
        public static final /* enum */ dither matrix_4x4 = new dither();
        public static final /* enum */ dither threshold = new dither();

        static {
            $VALUES = arrdither = new dither[]{dither.floyd_steinberg, dither.matrix_2x2, dither.matrix_4x4, dither.threshold};
        }

        public static dither valueOf(String string) {
            return (dither)Enum.valueOf(dither.class, (String)string);
        }

        public static dither[] values() {
            return (dither[])$VALUES.clone();
        }
    }

}


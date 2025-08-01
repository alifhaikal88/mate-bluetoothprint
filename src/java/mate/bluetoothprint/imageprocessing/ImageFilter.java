/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.graphics.Bitmap$Config
 *  android.graphics.Canvas
 *  android.graphics.Color
 *  android.graphics.ColorFilter
 *  android.graphics.ColorMatrix
 *  android.graphics.ColorMatrixColorFilter
 *  android.graphics.Paint
 *  java.lang.Double
 *  java.lang.Math
 *  java.lang.Object
 *  java.nio.Buffer
 *  java.nio.IntBuffer
 *  mate.bluetoothprint.imageprocessing.Blur
 */
package mate.bluetoothprint.imageprocessing;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import java.nio.Buffer;
import java.nio.IntBuffer;
import mate.bluetoothprint.imageprocessing.Blur;

public class ImageFilter {
    private static Bitmap ColorDodgeBlend(Bitmap bitmap, Bitmap bitmap2) {
        Bitmap bitmap3 = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        Bitmap bitmap4 = bitmap2.copy(Bitmap.Config.ARGB_8888, false);
        IntBuffer intBuffer = IntBuffer.allocate((int)(bitmap3.getWidth() * bitmap3.getHeight()));
        bitmap3.copyPixelsToBuffer((Buffer)intBuffer);
        intBuffer.rewind();
        IntBuffer intBuffer2 = IntBuffer.allocate((int)(bitmap4.getWidth() * bitmap4.getHeight()));
        bitmap4.copyPixelsToBuffer((Buffer)intBuffer2);
        intBuffer2.rewind();
        IntBuffer intBuffer3 = IntBuffer.allocate((int)(bitmap3.getWidth() * bitmap3.getHeight()));
        intBuffer3.rewind();
        while (intBuffer3.position() < intBuffer3.limit()) {
            int n2 = intBuffer2.get();
            int n3 = intBuffer.get();
            int n4 = Color.red((int)n2);
            int n5 = Color.green((int)n2);
            int n6 = Color.blue((int)n2);
            int n7 = Color.red((int)n3);
            int n8 = Color.green((int)n3);
            int n9 = Color.blue((int)n3);
            intBuffer3.put(Color.argb((int)255, (int)ImageFilter.colordodge(n4, n7), (int)ImageFilter.colordodge(n5, n8), (int)ImageFilter.colordodge(n6, n9)));
        }
        intBuffer3.rewind();
        bitmap3.copyPixelsFromBuffer((Buffer)intBuffer3);
        bitmap4.recycle();
        return bitmap3;
    }

    private static int adjustBrightness(int n2, float f) {
        float[] arrf = new float[3];
        Color.colorToHSV((int)n2, (float[])arrf);
        arrf[2] = f;
        return Color.HSVToColor((float[])arrf);
    }

    private static int clamp(int n2) {
        return Math.min((int)Math.max((int)n2, (int)0), (int)255);
    }

    private static int colordodge(int n2, int n3) {
        float f = n3;
        float f2 = n2;
        if (f != 255.0f) {
            f = Math.min((float)255.0f, (float)((float)((long)f2 << 8) / (255.0f - f)));
        }
        return (int)f;
    }

    private static int convertToBlackAndWhite(int n2) {
        int n3 = Color.red((int)n2);
        int n4 = Color.green((int)n2);
        int n5 = (Color.blue((int)n2) + (n3 + n4)) / 3;
        return Color.rgb((int)n5, (int)n5, (int)n5);
    }

    private static int convertToBlackWhite(int n2) {
        int n3 = Color.red((int)n2);
        int n4 = Color.green((int)n2);
        int n5 = Color.blue((int)n2);
        double d = n3;
        Double.isNaN((double)d);
        double d2 = d * 0.299;
        double d3 = n4;
        Double.isNaN((double)d3);
        double d4 = d2 + d3 * 0.587;
        double d5 = n5;
        Double.isNaN((double)d5);
        if ((int)(d4 + d5 * 0.114) < 127) {
            return -16777216;
        }
        return -1;
    }

    private static Bitmap createInvertedBitmap(Bitmap bitmap) {
        ColorMatrixColorFilter colorMatrixColorFilter = new ColorMatrixColorFilter(new ColorMatrix(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
        Bitmap bitmap2 = Bitmap.createBitmap((int)bitmap.getWidth(), (int)bitmap.getHeight(), (Bitmap.Config)Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap2);
        Paint paint = new Paint();
        paint.setColorFilter((ColorFilter)colorMatrixColorFilter);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmap2;
    }

    private static void distributeError(Bitmap bitmap, int n2, int n3, int n4, int n5, int n6) {
        int n7 = bitmap.getPixel(n2, n3);
        int n8 = Color.alpha((int)n7);
        int n9 = Color.red((int)n7);
        int n10 = Color.green((int)n7);
        int n11 = Color.blue((int)n7);
        int n12 = n4 * n5 / n6;
        bitmap.setPixel(n2, n3, Color.argb((int)n8, (int)ImageFilter.clamp(n9 + n12), (int)ImageFilter.clamp(n10 + n12), (int)ImageFilter.clamp(n11 + n12)));
    }

    private static void distributeError(int[] arrn, int n2, int n3, int n4, int n5, int n6) {
        int[][] arrarrn = new int[][]{{0, 0, 0, 8, 4}, {2, 4, 8, 4, 2}};
        for (int i = 0; i < 2; ++i) {
            for (int i2 = -2; i2 <= 2; ++i2) {
                int n7 = n4 + i2;
                int n8 = n5 + i;
                if (n7 < 0 || n7 >= n2 || n8 < 0 || n8 >= n3) continue;
                int n9 = n7 + n8 * n2;
                int n10 = arrn[n9];
                int n11 = Color.red((int)n10);
                int n12 = Color.green((int)n10);
                int n13 = Color.blue((int)n10);
                int[] arrn2 = arrarrn[i];
                int n14 = i2 + 2;
                int n15 = n11 + n6 * arrn2[n14] / 32;
                int n16 = n12 + n6 * arrarrn[i][n14] / 32;
                int n17 = n13 + n6 * arrarrn[i][n14] / 32;
                arrn[n9] = Color.rgb((int)Math.max((int)0, (int)Math.min((int)255, (int)n15)), (int)Math.max((int)0, (int)Math.min((int)255, (int)n16)), (int)Math.max((int)0, (int)Math.min((int)255, (int)n17)));
            }
        }
    }

    private static int findClosestColor(int n2, int[][] arrn, int n3) {
        int n4 = Color.red((int)n2);
        int n5 = Color.green((int)n2);
        int n6 = Color.blue((int)n2);
        int n7 = Integer.MAX_VALUE;
        for (int i = 0; i < n3; ++i) {
            int n8 = arrn[i][0];
            int n9 = n4 - n8;
            int n10 = n9 * n9;
            int n11 = arrn[i][1];
            int n12 = n5 - n11;
            int n13 = n10 + n12 * n12;
            int n14 = arrn[i][2];
            int n15 = n6 - n14;
            int n16 = n13 + n15 * n15;
            if (n16 >= n7) continue;
            n2 = Color.rgb((int)n8, (int)n11, (int)n14);
            n7 = n16;
        }
        return n2;
    }

    private static Bitmap getAtkinsonFilter(Bitmap bitmap) {
        Bitmap bitmap2 = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        int n2 = bitmap2.getWidth();
        int n3 = bitmap2.getHeight();
        for (int i = 0; i < n3; ++i) {
            int n4 = 0;
            while (n4 < n2) {
                int n5;
                int n6;
                int n7;
                int n8;
                int n9;
                int n10;
                int n11 = bitmap2.getPixel(n4, i);
                int n12 = ImageFilter.convertToBlackWhite(n11);
                bitmap2.setPixel(n4, i, n12);
                int n13 = ImageFilter.getQuantizationError(n11, n12);
                int n14 = n4 + 1;
                if (n14 < n2) {
                    ImageFilter.distributeError(bitmap2, n14, i, n13, 1, 8);
                }
                if ((n8 = n4 + 2) < n2) {
                    ImageFilter.distributeError(bitmap2, n8, i, n13, 1, 8);
                }
                if ((n10 = n4 - 1) >= 0 && (n6 = i + 1) < n3) {
                    ImageFilter.distributeError(bitmap2, n10, n6, n13, 1, 8);
                }
                if ((n7 = i + 1) < n3) {
                    ImageFilter.distributeError(bitmap2, n4, n7, n13, 1, 8);
                }
                if ((n5 = i + 2) < n3) {
                    int n15 = n4;
                    n9 = n5;
                    ImageFilter.distributeError(bitmap2, n15, n5, n13, 1, 8);
                } else {
                    n9 = n5;
                }
                if (n14 < n2 && n7 < n3) {
                    ImageFilter.distributeError(bitmap2, n14, n7, n13, 1, 8);
                }
                if (n10 >= 0 && n9 < n3) {
                    ImageFilter.distributeError(bitmap2, n10, n9, n13, 1, 8);
                }
                n4 = n14;
            }
        }
        return bitmap2;
    }

    private static Bitmap getBayerFilter(Bitmap bitmap) {
        Bitmap bitmap2 = bitmap.copy(bitmap.getConfig(), true);
        int n2 = bitmap2.getWidth();
        int n3 = bitmap2.getHeight();
        int[][] arrarrn = new int[][]{{0, 8, 2, 10}, {12, 4, 14, 6}, {3, 11, 1, 9}, {15, 7, 13, 5}};
        for (int i = 0; i < n3; ++i) {
            for (int i2 = 0; i2 < n2; ++i2) {
                int n4 = ImageFilter.convertToBlackAndWhite(bitmap2.getPixel(i2, i));
                double d = arrarrn[i2 % 4][i % 4];
                Double.isNaN((double)d);
                int n5 = (int)(15.9375 * (d + 0.5));
                int n6 = Color.red((int)n4) > n5 ? Color.rgb((int)255, (int)255, (int)255) : Color.rgb((int)0, (int)0, (int)0);
                bitmap2.setPixel(i2, i, n6);
            }
        }
        return bitmap2;
    }

    private static Bitmap getBestContrastFilter(Bitmap bitmap) {
        Bitmap bitmap2 = bitmap.copy(bitmap.getConfig(), true);
        int n2 = bitmap2.getWidth();
        int n3 = bitmap2.getHeight();
        int n4 = n2 * n3;
        int[] arrn = new int[n4];
        bitmap2.getPixels(arrn, 0, n2, 0, 0, n2, n3);
        float f = 1.0f;
        float f2 = 0.0f;
        int n5 = 0;
        do {
            if (n5 >= n4) break;
            float f3 = ImageFilter.getLuminance2(arrn[n5]);
            if (f3 < f) {
                f = f3;
            }
            if (f3 > f2) {
                f2 = f3;
            }
            ++n5;
        } while (true);
        for (int i = 0; i < n4; ++i) {
            int n6 = arrn[i];
            arrn[i] = ImageFilter.adjustBrightness(n6, (ImageFilter.getLuminance2(n6) - f) / (f2 - f));
        }
        bitmap2.setPixels(arrn, 0, n2, 0, 0, n2, n3);
        return bitmap2;
    }

    private static Bitmap getBlackAndWhiteFilter(Bitmap bitmap) {
        Bitmap bitmap2 = bitmap.copy(bitmap.getConfig(), true);
        int n2 = bitmap2.getWidth();
        int n3 = bitmap2.getHeight();
        int n4 = n2 * n3;
        int[] arrn = new int[n4];
        bitmap2.getPixels(arrn, 0, n2, 0, 0, n2, n3);
        for (int i = 0; i < n4; ++i) {
            int n5 = arrn[i];
            int n6 = Color.red((int)n5);
            Color.green((int)n5);
            Color.blue((int)n5);
            float f = n6;
            float f2 = Math.max((float)0.0f, (float)Math.min((float)255.0f, (float)(f - 91.8f)));
            float f3 = Math.max((float)0.0f, (float)Math.min((float)255.0f, (float)(2.0f * (f - 63.75f))));
            int n7 = (int)f2;
            Color.rgb((int)n7, (int)n7, (int)n7);
            int n8 = Color.alpha((int)n5);
            int n9 = (int)f3;
            arrn[i] = Color.argb((int)n8, (int)n9, (int)n9, (int)n9);
        }
        bitmap2.setPixels(arrn, 0, n2, 0, 0, n2, n3);
        return bitmap2;
    }

    private static Bitmap getBurkesFilter(Bitmap bitmap) {
        Bitmap bitmap2 = bitmap.copy(bitmap.getConfig(), true);
        int n2 = bitmap2.getWidth();
        int n3 = bitmap2.getHeight();
        int[] arrn = new int[n2 * n3];
        bitmap2.getPixels(arrn, 0, n2, 0, 0, n2, n3);
        for (int i = 0; i < n3; ++i) {
            for (int i2 = 0; i2 < n2; ++i2) {
                int n4 = i2 + i * n2;
                int n5 = arrn[n4];
                int n6 = Color.red((int)n5);
                int n7 = Color.green((int)n5);
                int n8 = (Color.blue((int)n5) + (n6 + n7)) / 3;
                int n9 = n8 < 128 ? 0 : 255;
                int n10 = n8 - n9;
                ImageFilter.distributeError(arrn, n2, n3, i2, i, n10);
                arrn[n4] = Color.rgb((int)n9, (int)n9, (int)n9);
            }
        }
        bitmap2.setPixels(arrn, 0, n2, 0, 0, n2, n3);
        return bitmap2;
    }

    private static Bitmap getDitheringFilter(Bitmap bitmap) {
        Bitmap bitmap2 = bitmap.copy(bitmap.getConfig(), true);
        int n2 = bitmap2.getWidth();
        int n3 = bitmap2.getHeight();
        int n4 = 5;
        int[][] arrarrn = new int[n4][];
        arrarrn[0] = new int[]{0, 0, 0};
        arrarrn[1] = new int[]{255, 255, 255};
        arrarrn[2] = new int[]{255, 0, 0};
        arrarrn[3] = new int[]{0, 255, 0};
        arrarrn[4] = new int[]{0, 0, 255};
        for (int i = 0; i < n3; ++i) {
            int n5 = 0;
            while (n5 < n2) {
                int n6;
                int n7;
                int n8;
                int n9 = bitmap2.getPixel(n5, i);
                int n10 = ImageFilter.findClosestColor(n9, arrarrn, n4);
                bitmap2.setPixel(n5, i, n10);
                int n11 = Color.red((int)n9) - Color.red((int)n10);
                int n12 = Color.green((int)n9) - Color.green((int)n10);
                int n13 = Color.blue((int)n9) - Color.blue((int)n10);
                int n14 = n5 + 1;
                if (n14 < n2) {
                    int n15 = bitmap2.getPixel(n14, i);
                    int n16 = Color.red((int)n15);
                    int n17 = Color.green((int)n15);
                    int n18 = Color.blue((int)n15);
                    int n19 = n16 + n11 * 7 / 16;
                    int n20 = n17 + n12 * 7 / 16;
                    int n21 = n18 + n13 * 7 / 16;
                    bitmap2.setPixel(n14, i, Color.rgb((int)ImageFilter.clamp(n19), (int)ImageFilter.clamp(n20), (int)ImageFilter.clamp(n21)));
                }
                if ((n6 = n5 - 1) >= 0 && (n7 = i + 1) < n3) {
                    int n22 = bitmap2.getPixel(n6, n7);
                    int n23 = Color.red((int)n22);
                    int n24 = Color.green((int)n22);
                    int n25 = Color.blue((int)n22);
                    int n26 = n23 + n11 * 3 / 16;
                    int n27 = n24 + n12 * 3 / 16;
                    int n28 = n25 + n13 * 3 / 16;
                    bitmap2.setPixel(n6, n7, Color.rgb((int)ImageFilter.clamp(n26), (int)ImageFilter.clamp(n27), (int)ImageFilter.clamp(n28)));
                }
                if ((n8 = i + 1) < n3) {
                    int n29 = bitmap2.getPixel(n5, n8);
                    int n30 = Color.red((int)n29);
                    int n31 = Color.green((int)n29);
                    int n32 = Color.blue((int)n29);
                    int n33 = n30 + n11 * 5 / 16;
                    int n34 = n31 + n12 * 5 / 16;
                    int n35 = n32 + n13 * 5 / 16;
                    bitmap2.setPixel(n5, n8, Color.rgb((int)ImageFilter.clamp(n33), (int)ImageFilter.clamp(n34), (int)ImageFilter.clamp(n35)));
                }
                if (n14 < n2 && n8 < n3) {
                    int n36 = bitmap2.getPixel(n14, n8);
                    int n37 = Color.red((int)n36);
                    int n38 = Color.green((int)n36);
                    int n39 = Color.blue((int)n36);
                    int n40 = n37 + n11 * 1 / 16;
                    int n41 = n38 + n12 * 1 / 16;
                    int n42 = n39 + n13 * 1 / 16;
                    bitmap2.setPixel(n14, n8, Color.rgb((int)ImageFilter.clamp(n40), (int)ImageFilter.clamp(n41), (int)ImageFilter.clamp(n42)));
                }
                n5 = n14;
                n4 = 5;
            }
            n4 = 5;
        }
        return bitmap2;
    }

    private static Bitmap getGrayscaleFilter(Bitmap bitmap) {
        int n2 = bitmap.getHeight();
        Bitmap bitmap2 = Bitmap.createBitmap((int)bitmap.getWidth(), (int)n2, (Bitmap.Config)Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap2);
        Paint paint = new Paint();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        paint.setColorFilter((ColorFilter)new ColorMatrixColorFilter(colorMatrix));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmap2;
    }

    public static Bitmap getImageEffect(Context context, Bitmap bitmap, int n2) {
        if (bitmap == null) {
            return null;
        }
        if (n2 != 1) {
            switch (n2) {
                default: {
                    return bitmap;
                }
                case 10: {
                    return ImageFilter.getSieraFilter(bitmap);
                }
                case 9: {
                    return ImageFilter.getBurkesFilter(bitmap);
                }
                case 8: {
                    return ImageFilter.getAtkinsonFilter(bitmap);
                }
                case 7: {
                    return ImageFilter.getSketchFilter(bitmap, context);
                }
                case 6: {
                    return ImageFilter.getBayerFilter(bitmap);
                }
                case 5: {
                    return ImageFilter.getDitheringFilter(bitmap);
                }
                case 4: 
            }
            return ImageFilter.getBlackAndWhiteFilter(bitmap);
        }
        return ImageFilter.getGrayscaleFilter(bitmap);
    }

    private static int getLuminance(int n2) {
        int n3 = Color.red((int)n2);
        int n4 = Color.green((int)n2);
        int n5 = Color.blue((int)n2);
        double d = n3;
        Double.isNaN((double)d);
        double d2 = d * 0.299;
        double d3 = n4;
        Double.isNaN((double)d3);
        double d4 = d2 + d3 * 0.587;
        double d5 = n5;
        Double.isNaN((double)d5);
        return (int)(d4 + d5 * 0.114);
    }

    private static float getLuminance2(int n2) {
        float[] arrf = new float[3];
        Color.colorToHSV((int)n2, (float[])arrf);
        return arrf[2];
    }

    private static int getQuantizationError(int n2, int n3) {
        return ImageFilter.getLuminance(n2) - ImageFilter.getLuminance(n3);
    }

    private static Bitmap getSieraFilter(Bitmap bitmap) {
        Bitmap bitmap2 = bitmap.copy(bitmap.getConfig(), true);
        int n2 = bitmap2.getWidth();
        int n3 = bitmap2.getHeight();
        int[] arrn = new int[n2 * n3];
        bitmap2.getPixels(arrn, 0, n2, 0, 0, n2, n3);
        for (int i = 0; i < n3; ++i) {
            for (int i2 = 0; i2 < n2; ++i2) {
                int n4 = i2 + i * n2;
                int n5 = arrn[n4];
                int n6 = Color.red((int)n5);
                int n7 = Color.green((int)n5);
                int n8 = (Color.blue((int)n5) + (n6 + n7)) / 3;
                int n9 = n8 > 127 ? n8 - 255 : n8;
                int n10 = n8 > 127 ? 255 : 0;
                int n11 = n10 + n9 * 2 / 3;
                arrn[n4] = Color.rgb((int)Math.max((int)0, (int)Math.min((int)255, (int)n11)), (int)Math.max((int)0, (int)Math.min((int)255, (int)n11)), (int)Math.max((int)0, (int)Math.min((int)255, (int)n11)));
            }
        }
        bitmap2.setPixels(arrn, 0, n2, 0, 0, n2, n3);
        return bitmap2;
    }

    private static Bitmap getSketchFilter(Bitmap bitmap, Context context) {
        Bitmap bitmap2 = ImageFilter.toGrayscale(bitmap);
        return ImageFilter.ColorDodgeBlend(Blur.blur((Context)context, (Bitmap)ImageFilter.createInvertedBitmap(bitmap2)), bitmap2);
    }

    private static Bitmap toGrayscale(Bitmap bitmap) {
        int n2 = bitmap.getHeight();
        Bitmap bitmap2 = Bitmap.createBitmap((int)bitmap.getWidth(), (int)n2, (Bitmap.Config)Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmap2);
        Paint paint = new Paint();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        paint.setColorFilter((ColorFilter)new ColorMatrixColorFilter(colorMatrix));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmap2;
    }
}


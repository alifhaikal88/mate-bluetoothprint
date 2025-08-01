/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  I
 *  android.graphics.Bitmap
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.reflect.Array
 */
package com.mbridge.msdk.foundation.tools;

import android.graphics.Bitmap;
import java.lang.reflect.Array;

public final class l {
    public static int a = 2048;

    public static Bitmap a(Bitmap bitmap, int n2) {
        int n3 = n2 <= 0 ? 10 : n2;
        Bitmap bitmap2 = Bitmap.createScaledBitmap((Bitmap)bitmap, (int)(bitmap.getWidth() / n3), (int)(bitmap.getHeight() / n3), (boolean)false);
        int n4 = bitmap2.getWidth();
        int n5 = bitmap2.getHeight();
        int n6 = n4 * n5;
        int[] arrn = new int[n6];
        bitmap2.getPixels(arrn, 0, n4, 0, 0, n4, n5);
        int n7 = n4 - 1;
        int n8 = n5 - 1;
        int[] arrn2 = new int[n6];
        int[] arrn3 = new int[n6];
        int[] arrn4 = new int[n6];
        int[] arrn5 = new int[Math.max((int)n4, (int)n5)];
        int[] arrn6 = new int[20736];
        for (int i2 = 0; i2 < 20736; ++i2) {
            arrn6[i2] = i2 / 81;
        }
        int[] arrn7 = new int[2];
        arrn7[1] = 3;
        arrn7[0] = 17;
        int[][] arrn8 = (int[][])Array.newInstance(I.class, (int[])arrn7);
        int n9 = 0;
        int n10 = 0;
        int n11 = 0;
        do {
            int n12 = 8;
            if (n9 >= n5) break;
            int n13 = 0;
            int n14 = 0;
            int n15 = 0;
            int n16 = 0;
            int n17 = 0;
            int n18 = 0;
            int n19 = 0;
            int n20 = 0;
            int n21 = 0;
            for (int i3 = -8; i3 <= n12; ++i3) {
                int n22 = arrn[n10 + Math.min((int)n7, (int)Math.max((int)i3, (int)0))];
                int[] arrn9 = arrn8[i3 + 8];
                arrn9[0] = (n22 & 16711680) >> 16;
                arrn9[1] = (n22 & 65280) >> 8;
                arrn9[2] = n22 & 255;
                int n23 = 9 - Math.abs((int)i3);
                n13 += n23 * arrn9[0];
                n14 += n23 * arrn9[1];
                n15 += n23 * arrn9[2];
                if (i3 > 0) {
                    n19 += arrn9[0];
                    n20 += arrn9[1];
                    n21 += arrn9[2];
                } else {
                    n16 += arrn9[0];
                    n17 += arrn9[1];
                    n18 += arrn9[2];
                }
                n12 = 8;
            }
            int n24 = 8;
            for (int i4 = 0; i4 < n4; ++i4) {
                arrn2[n10] = arrn6[n13];
                arrn3[n10] = arrn6[n14];
                arrn4[n10] = arrn6[n15];
                int n25 = n13 - n16;
                int n26 = n14 - n17;
                int n27 = n15 - n18;
                int[] arrn10 = arrn8[(17 + (n24 - 8)) % 17];
                int n28 = n16 - arrn10[0];
                int n29 = n17 - arrn10[1];
                int n30 = n18 - arrn10[2];
                if (n9 == 0) {
                    arrn5[i4] = Math.min((int)(1 + (i4 + 8)), (int)n7);
                }
                int n31 = arrn[n11 + arrn5[i4]];
                arrn10[0] = (n31 & 16711680) >> 16;
                arrn10[1] = (n31 & 65280) >> 8;
                arrn10[2] = n31 & 255;
                int n32 = n19 + arrn10[0];
                int n33 = n20 + arrn10[1];
                int n34 = n21 + arrn10[2];
                n13 = n25 + n32;
                n14 = n26 + n33;
                n15 = n27 + n34;
                n24 = (n24 + 1) % 17;
                int[] arrn11 = arrn8[n24 % 17];
                n16 = n28 + arrn11[0];
                n17 = n29 + arrn11[1];
                n18 = n30 + arrn11[2];
                n19 = n32 - arrn11[0];
                n20 = n33 - arrn11[1];
                n21 = n34 - arrn11[2];
                ++n10;
            }
            n11 += n4;
            ++n9;
        } while (true);
        for (int i5 = 0; i5 < n4; ++i5) {
            int n35 = -8 * n4;
            Bitmap bitmap3 = bitmap2;
            int[] arrn12 = arrn5;
            int n36 = 0;
            int n37 = 8;
            int n38 = 0;
            int n39 = 0;
            int n40 = 0;
            int n41 = 0;
            int n42 = 0;
            int n43 = 0;
            int n44 = 0;
            int n45 = 0;
            for (int i6 = -8; i6 <= n37; ++i6) {
                int n46 = i5 + Math.max((int)0, (int)n35);
                int[] arrn13 = arrn8[i6 + 8];
                arrn13[0] = arrn2[n46];
                arrn13[1] = arrn3[n46];
                arrn13[2] = arrn4[n46];
                int n47 = 9 - Math.abs((int)i6);
                n36 += n47 * arrn2[n46];
                n38 += n47 * arrn3[n46];
                n39 += n47 * arrn4[n46];
                if (i6 > 0) {
                    n43 += arrn13[0];
                    n44 += arrn13[1];
                    n45 += arrn13[2];
                } else {
                    n40 += arrn13[0];
                    n41 += arrn13[1];
                    n42 += arrn13[2];
                }
                if (i6 < n8) {
                    n35 += n4;
                }
                n37 = 8;
            }
            int n48 = i5;
            int n49 = 8;
            for (int i7 = 0; i7 < n5; ++i7) {
                int[] arrn14;
                arrn[n48] = -16777216 & arrn[n48] | arrn6[n36] << 16 | arrn6[n38] << 8 | arrn6[n39];
                int n50 = n36 - n40;
                int n51 = n38 - n41;
                int n52 = n39 - n42;
                int[] arrn15 = arrn8[(17 + (n49 - 8)) % 17];
                int n53 = n40 - arrn15[0];
                int n54 = n41 - arrn15[1];
                int n55 = n42 - arrn15[2];
                if (i5 == 0) {
                    arrn14 = arrn6;
                    arrn12[i7] = n4 * Math.min((int)(i7 + 9), (int)n8);
                } else {
                    arrn14 = arrn6;
                }
                int n56 = i5 + arrn12[i7];
                arrn15[0] = arrn2[n56];
                arrn15[1] = arrn3[n56];
                arrn15[2] = arrn4[n56];
                int n57 = n43 + arrn15[0];
                int n58 = n44 + arrn15[1];
                int n59 = n45 + arrn15[2];
                n36 = n50 + n57;
                n38 = n51 + n58;
                n39 = n52 + n59;
                n49 = (n49 + 1) % 17;
                int[] arrn16 = arrn8[n49];
                n40 = n53 + arrn16[0];
                n41 = n54 + arrn16[1];
                n42 = n55 + arrn16[2];
                n43 = n57 - arrn16[0];
                n44 = n58 - arrn16[1];
                n45 = n59 - arrn16[2];
                n48 += n4;
                arrn6 = arrn14;
            }
            bitmap2 = bitmap3;
            arrn5 = arrn12;
        }
        Bitmap bitmap4 = bitmap2;
        bitmap4.setPixels(arrn, 0, n4, 0, 0, n4, n5);
        return bitmap4;
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.util.Arrays
 *  java.util.Random
 */
package com.applovin.exoplayer2.h;

import java.util.Arrays;
import java.util.Random;

public interface z {
    public int a();

    public int a(int var1);

    public z a(int var1, int var2);

    public int b();

    public int b(int var1);

    public z b(int var1, int var2);

    public int c();

    public z d();

    public static class a
    implements z {
        private final Random a;
        private final int[] b;
        private final int[] c;

        public a(int n2) {
            this(n2, new Random());
        }

        private a(int n2, Random random) {
            this(a.a(n2, random), random);
        }

        private a(int[] arrn, Random random) {
            this.b = arrn;
            this.a = random;
            this.c = new int[arrn.length];
            int n2 = 0;
            while (n2 < arrn.length) {
                this.c[arrn[n2]] = n2++;
            }
        }

        private static int[] a(int n2, Random random) {
            int[] arrn = new int[n2];
            int n3 = 0;
            while (n3 < n2) {
                int n4 = n3 + 1;
                int n5 = random.nextInt(n4);
                arrn[n3] = arrn[n5];
                arrn[n5] = n3;
                n3 = n4;
            }
            return arrn;
        }

        @Override
        public int a() {
            return this.b.length;
        }

        @Override
        public int a(int n2) {
            int n3 = 1 + this.c[n2];
            int[] arrn = this.b;
            if (n3 < arrn.length) {
                return arrn[n3];
            }
            return -1;
        }

        @Override
        public z a(int n2, int n3) {
            int[] arrn;
            int[] arrn2 = new int[n3];
            int[] arrn3 = new int[n3];
            int n4 = 0;
            int n5 = 0;
            while (n5 < n3) {
                arrn2[n5] = this.a.nextInt(1 + this.b.length);
                Random random = this.a;
                int n6 = n5 + 1;
                int n7 = random.nextInt(n6);
                arrn3[n5] = arrn3[n7];
                arrn3[n7] = n5 + n2;
                n5 = n6;
            }
            Arrays.sort((int[])arrn2);
            int[] arrn4 = new int[n3 + this.b.length];
            int n8 = 0;
            int n9 = 0;
            while (n4 < n3 + (arrn = this.b).length) {
                if (n8 < n3 && n9 == arrn2[n8]) {
                    int n10 = n8 + 1;
                    arrn4[n4] = arrn3[n8];
                    n8 = n10;
                } else {
                    int n11 = n9 + 1;
                    arrn4[n4] = arrn[n9];
                    if (arrn4[n4] >= n2) {
                        arrn4[n4] = n3 + arrn4[n4];
                    }
                    n9 = n11;
                }
                ++n4;
            }
            return new a(arrn4, new Random(this.a.nextLong()));
        }

        @Override
        public int b() {
            int[] arrn = this.b;
            if (arrn.length > 0) {
                return arrn[-1 + arrn.length];
            }
            return -1;
        }

        @Override
        public int b(int n2) {
            int n3 = this.c[n2];
            int n4 = -1;
            int n5 = n3 + n4;
            if (n5 >= 0) {
                n4 = this.b[n5];
            }
            return n4;
        }

        @Override
        public z b(int n2, int n3) {
            int[] arrn;
            int n4 = n3 - n2;
            int[] arrn2 = new int[this.b.length - n4];
            int n5 = 0;
            for (int i2 = 0; i2 < (arrn = this.b).length; ++i2) {
                if (arrn[i2] >= n2 && arrn[i2] < n3) {
                    ++n5;
                    continue;
                }
                int n6 = i2 - n5;
                int n7 = arrn[i2] >= n2 ? arrn[i2] - n4 : arrn[i2];
                arrn2[n6] = n7;
            }
            return new a(arrn2, new Random(this.a.nextLong()));
        }

        @Override
        public int c() {
            int[] arrn = this.b;
            if (arrn.length > 0) {
                return arrn[0];
            }
            return -1;
        }

        @Override
        public z d() {
            return new a(0, new Random(this.a.nextLong()));
        }
    }

}


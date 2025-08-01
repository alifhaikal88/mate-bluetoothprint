/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.util.Arrays
 *  java.util.Random
 */
package com.mbridge.msdk.playercommon.exoplayer2.source;

import java.util.Arrays;
import java.util.Random;

public interface ShuffleOrder {
    public ShuffleOrder cloneAndClear();

    public ShuffleOrder cloneAndInsert(int var1, int var2);

    public ShuffleOrder cloneAndRemove(int var1);

    public int getFirstIndex();

    public int getLastIndex();

    public int getLength();

    public int getNextIndex(int var1);

    public int getPreviousIndex(int var1);

    public static class DefaultShuffleOrder
    implements ShuffleOrder {
        private final int[] indexInShuffled;
        private final Random random;
        private final int[] shuffled;

        public DefaultShuffleOrder(int n) {
            this(n, new Random());
        }

        public DefaultShuffleOrder(int n, long l) {
            this(n, new Random(l));
        }

        private DefaultShuffleOrder(int n, Random random) {
            this(DefaultShuffleOrder.createShuffledList(n, random), random);
        }

        private DefaultShuffleOrder(int[] arrn, Random random) {
            this.shuffled = arrn;
            this.random = random;
            this.indexInShuffled = new int[arrn.length];
            int n = 0;
            while (n < arrn.length) {
                this.indexInShuffled[arrn[n]] = n++;
            }
        }

        private static int[] createShuffledList(int n, Random random) {
            int[] arrn = new int[n];
            int n2 = 0;
            while (n2 < n) {
                int n3 = n2 + 1;
                int n4 = random.nextInt(n3);
                arrn[n2] = arrn[n4];
                arrn[n4] = n2;
                n2 = n3;
            }
            return arrn;
        }

        @Override
        public ShuffleOrder cloneAndClear() {
            return new DefaultShuffleOrder(0, new Random(this.random.nextLong()));
        }

        @Override
        public ShuffleOrder cloneAndInsert(int n, int n2) {
            int[] arrn;
            int[] arrn2 = new int[n2];
            int[] arrn3 = new int[n2];
            int n3 = 0;
            int n4 = 0;
            while (n4 < n2) {
                arrn2[n4] = this.random.nextInt(1 + this.shuffled.length);
                Random random = this.random;
                int n5 = n4 + 1;
                int n6 = random.nextInt(n5);
                arrn3[n4] = arrn3[n6];
                arrn3[n6] = n4 + n;
                n4 = n5;
            }
            Arrays.sort((int[])arrn2);
            int[] arrn4 = new int[n2 + this.shuffled.length];
            int n7 = 0;
            int n8 = 0;
            while (n3 < n2 + (arrn = this.shuffled).length) {
                if (n7 < n2 && n8 == arrn2[n7]) {
                    int n9 = n7 + 1;
                    arrn4[n3] = arrn3[n7];
                    n7 = n9;
                } else {
                    int n10 = n8 + 1;
                    arrn4[n3] = arrn[n8];
                    if (arrn4[n3] >= n) {
                        arrn4[n3] = n2 + arrn4[n3];
                    }
                    n8 = n10;
                }
                ++n3;
            }
            return new DefaultShuffleOrder(arrn4, new Random(this.random.nextLong()));
        }

        @Override
        public ShuffleOrder cloneAndRemove(int n) {
            int[] arrn;
            int[] arrn2 = new int[this.shuffled.length - 1];
            boolean bl = false;
            for (int i = 0; i < (arrn = this.shuffled).length; ++i) {
                if (arrn[i] == n) {
                    bl = true;
                    continue;
                }
                int n2 = bl ? i - 1 : i;
                int n3 = arrn[i] > n ? arrn[i] - 1 : arrn[i];
                arrn2[n2] = n3;
            }
            return new DefaultShuffleOrder(arrn2, new Random(this.random.nextLong()));
        }

        @Override
        public int getFirstIndex() {
            int[] arrn = this.shuffled;
            if (arrn.length > 0) {
                return arrn[0];
            }
            return -1;
        }

        @Override
        public int getLastIndex() {
            int[] arrn = this.shuffled;
            if (arrn.length > 0) {
                return arrn[-1 + arrn.length];
            }
            return -1;
        }

        @Override
        public int getLength() {
            return this.shuffled.length;
        }

        @Override
        public int getNextIndex(int n) {
            int n2 = 1 + this.indexInShuffled[n];
            int[] arrn = this.shuffled;
            if (n2 < arrn.length) {
                return arrn[n2];
            }
            return -1;
        }

        @Override
        public int getPreviousIndex(int n) {
            int n2 = this.indexInShuffled[n];
            int n3 = -1;
            int n4 = n2 + n3;
            if (n4 >= 0) {
                n3 = this.shuffled[n4];
            }
            return n3;
        }
    }

    public static final class UnshuffledShuffleOrder
    implements ShuffleOrder {
        private final int length;

        public UnshuffledShuffleOrder(int n) {
            this.length = n;
        }

        @Override
        public final ShuffleOrder cloneAndClear() {
            return new UnshuffledShuffleOrder(0);
        }

        @Override
        public final ShuffleOrder cloneAndInsert(int n, int n2) {
            return new UnshuffledShuffleOrder(n2 + this.length);
        }

        @Override
        public final ShuffleOrder cloneAndRemove(int n) {
            return new UnshuffledShuffleOrder(-1 + this.length);
        }

        @Override
        public final int getFirstIndex() {
            if (this.length > 0) {
                return 0;
            }
            return -1;
        }

        @Override
        public final int getLastIndex() {
            int n = this.length;
            if (n > 0) {
                return n - 1;
            }
            return -1;
        }

        @Override
        public final int getLength() {
            return this.length;
        }

        @Override
        public final int getNextIndex(int n) {
            int n2 = n + 1;
            if (n2 < this.length) {
                return n2;
            }
            return -1;
        }

        @Override
        public final int getPreviousIndex(int n) {
            int n2 = -1;
            int n3 = n + n2;
            if (n3 >= 0) {
                n2 = n3;
            }
            return n2;
        }
    }

}


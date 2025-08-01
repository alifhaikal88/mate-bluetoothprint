/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.ai
 *  com.applovin.exoplayer2.l.q
 *  com.applovin.exoplayer2.l.x
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.UnsupportedOperationException
 */
package com.applovin.exoplayer2.b;

import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.x;

public final class a {
    private static final int[] a = new int[]{96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
    private static final int[] b = new int[]{0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    private static int a(x x2) {
        int n2 = x2.c(5);
        if (n2 == 31) {
            n2 = 32 + x2.c(6);
        }
        return n2;
    }

    public static a a(x x2, boolean bl) throws ai {
        int n2;
        int n3 = a.a(x2);
        int n4 = a.b(x2);
        int n5 = x2.c(4);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("mp4a.40.");
        stringBuilder.append(n3);
        String string2 = stringBuilder.toString();
        if (n3 == 5 || n3 == 29) {
            n4 = a.b(x2);
            n3 = a.a(x2);
            if (n3 == 22) {
                n5 = x2.c(4);
            }
        }
        if (bl) {
            if (n3 != 1 && n3 != 2 && n3 != 3 && n3 != 4 && n3 != 6 && n3 != 7 && n3 != 17) {
                switch (n3) {
                    default: {
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("Unsupported audio object type: ");
                        stringBuilder2.append(n3);
                        throw ai.a((String)stringBuilder2.toString());
                    }
                    case 19: 
                    case 20: 
                    case 21: 
                    case 22: 
                    case 23: 
                }
            }
            a.a(x2, n3, n5);
            switch (n3) {
                default: {
                    break;
                }
                case 17: 
                case 19: 
                case 20: 
                case 21: 
                case 22: 
                case 23: {
                    int n6 = x2.c(2);
                    if (n6 != 2 && n6 != 3) break;
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("Unsupported epConfig: ");
                    stringBuilder3.append(n6);
                    throw ai.a((String)stringBuilder3.toString());
                }
            }
        }
        if ((n2 = b[n5]) != -1) {
            return new a(n4, n2, string2);
        }
        throw ai.b(null, null);
    }

    public static a a(byte[] arrby) throws ai {
        return a.a(new x(arrby), false);
    }

    private static void a(x x2, int n2, int n3) {
        if (x2.e()) {
            q.c((String)"AacUtil", (String)"Unexpected frameLengthFlag = 1");
        }
        if (x2.e()) {
            x2.b(14);
        }
        boolean bl = x2.e();
        if (n3 != 0) {
            if (n2 == 6 || n2 == 20) {
                x2.b(3);
            }
            if (bl) {
                if (n2 == 22) {
                    x2.b(16);
                }
                if (n2 == 17 || n2 == 19 || n2 == 20 || n2 == 23) {
                    x2.b(3);
                }
                x2.b(1);
            }
            return;
        }
        throw new UnsupportedOperationException();
    }

    public static byte[] a(int n2, int n3, int n4) {
        byte[] arrby = new byte[]{(byte)(248 & n2 << 3 | 7 & n3 >> 1), (byte)(128 & n3 << 7 | 120 & n4 << 3)};
        return arrby;
    }

    private static int b(x x2) throws ai {
        int n2 = x2.c(4);
        if (n2 == 15) {
            return x2.c(24);
        }
        if (n2 < 13) {
            return a[n2];
        }
        throw ai.b(null, null);
    }

    public static final class a {
        public final int a;
        public final int b;
        public final String c;

        private a(int n2, int n3, String string2) {
            this.a = n2;
            this.b = n3;
            this.c = string2;
        }
    }

}


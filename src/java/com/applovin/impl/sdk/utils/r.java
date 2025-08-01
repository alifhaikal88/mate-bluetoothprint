/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  android.util.Base64
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.w
 *  com.safedk.android.internal.partials.AppLovinVideoBridge
 *  java.io.ByteArrayInputStream
 *  java.io.ByteArrayOutputStream
 *  java.io.IOException
 *  java.io.UnsupportedEncodingException
 *  java.lang.CharSequence
 *  java.lang.Enum
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.nio.Buffer
 *  java.nio.ByteBuffer
 *  java.nio.ByteOrder
 *  java.security.MessageDigest
 *  java.security.NoSuchAlgorithmException
 *  java.util.Arrays
 */
package com.applovin.impl.sdk.utils;

import android.text.TextUtils;
import android.util.Base64;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.safedk.android.internal.partials.AppLovinVideoBridge;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

public class r {
    private static final byte[] a = new byte[]{-83, -98, -53, -112, -29, -118, 55, 117, 59, 8, -12, -15, 73, 110, -67, 57, 117, 4, -26, 97, 66, -12, 125, 91, -119, -103, -30, 114, 123, 54, 51, -77};
    private static final byte[] b;

    static {
        byte[] arrby = new byte[32];
        b = arrby;
        System.arraycopy((Object)new byte[]{18, 12, 28, 20, 17, 23, 26, 9, 21, 3, 14, 29, 4, 0, 2, 7, 10, 29, 6, 20, 1}, (int)0, (Object)arrby, (int)0, (int)21);
    }

    private static int a(byte[] arrby, byte by) {
        if (arrby != null) {
            if (arrby.length == 0) {
                return -1;
            }
            for (int i2 = 0; i2 < arrby.length; ++i2) {
                if (arrby[i2] != by) continue;
                return i2;
            }
        }
        return -1;
    }

    public static a a(byte[] arrby) {
        if (arrby != null && arrby.length != 0) {
            char c2 = (char)arrby[0];
            if (c2 == '2') {
                return a.c;
            }
            if (c2 == '{') {
                return a.a;
            }
            return a.b;
        }
        return a.a;
    }

    public static String a(String string2, long l2, a a2, String string3, o o2) {
        if (string3 != null) {
            if (string3.length() >= 80) {
                if (TextUtils.isEmpty((CharSequence)string2)) {
                    return string2;
                }
                if (a.a == a2) {
                    return string2;
                }
                byte[] arrby = a.c == a2 ? r.a(string2, l2, true, string3, o2) : r.a(string2, l2, string3, o2);
                if (arrby != null) {
                    return new String(arrby);
                }
                return null;
            }
            throw new IllegalArgumentException("SDK key is too short");
        }
        throw new IllegalArgumentException("No SDK key specified");
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private static String a(String string2, String string3, o o2) {
        void var7_34;
        block11 : {
            byte[] arrby4;
            int n2;
            ByteArrayInputStream byteArrayInputStream;
            ByteArrayOutputStream byteArrayOutputStream;
            byte[] arrby3;
            long l5;
            int n4;
            int n5;
            int n6;
            block10 : {
                String[] arrstring = string2.split(":");
                String string5 = arrstring[0];
                if (!"1".equals((Object)string5)) return null;
                if (arrstring.length != 4) {
                    return null;
                }
                String string4 = arrstring[1];
                String string6 = arrstring[2];
                byte[] arrby = r.a(arrstring[3]);
                if (!string3.endsWith(string6)) {
                    return null;
                }
                byte[] arrby2 = a;
                if (!r.a(arrby2, o2).equals((Object)string4)) return null;
                n2 = 32;
                arrby3 = r.a(string3.substring(0, n2), arrby2, o2);
                byteArrayInputStream = new ByteArrayInputStream(arrby);
                long l2 = (long)(255 & (byteArrayInputStream.read() ^ arrby3[0])) << 0;
                int n3 = byteArrayInputStream.read();
                byte by = arrby3[1];
                long l3 = 255 & (n3 ^ by);
                n4 = 8;
                long l4 = l2 | l3 << n4;
                l5 = l4 | (long)(255 & (byteArrayInputStream.read() ^ arrby3[2])) << 16 | (long)(255 & (byteArrayInputStream.read() ^ arrby3[3])) << 24 | (long)(255 & (byteArrayInputStream.read() ^ arrby3[4])) << n2 | (long)(255 & (byteArrayInputStream.read() ^ arrby3[5])) << 40 | (long)(255 & (byteArrayInputStream.read() ^ arrby3[6])) << 48 | (long)(255 & (byteArrayInputStream.read() ^ arrby3[7])) << 56;
                byteArrayOutputStream = new ByteArrayOutputStream();
                arrby4 = new byte[n4];
                n5 = byteArrayInputStream.read(arrby4);
                n6 = 0;
                break block10;
                catch (IOException iOException) {
                    // empty catch block
                    break block11;
                }
            }
            while (n5 >= 0) {
                ByteArrayInputStream byteArrayInputStream2 = byteArrayInputStream;
                long l6 = l5 + (long)n6;
                long l7 = -4417276706812531889L * (l6 ^ l6 >> 33);
                long l8 = -8796714831421723037L * (l7 ^ l7 >> 29);
                long l9 = l8 ^ l8 >> n2;
                byteArrayOutputStream.write((int)((byte)((long)(arrby4[0] ^ arrby3[(n6 + 0) % arrby3.length]) ^ 255L & l9 >> 0)));
                byteArrayOutputStream.write((int)((byte)((long)(arrby4[1] ^ arrby3[(n6 + 1) % arrby3.length]) ^ 255L & l9 >> n4)));
                byteArrayOutputStream.write((int)((byte)((long)(arrby4[2] ^ arrby3[(n6 + 2) % arrby3.length]) ^ 255L & l9 >> 16)));
                byteArrayOutputStream.write((int)((byte)((long)(arrby4[3] ^ arrby3[(n6 + 3) % arrby3.length]) ^ 255L & l9 >> 24)));
                byteArrayOutputStream.write((int)((byte)((long)(arrby4[4] ^ arrby3[(n6 + 4) % arrby3.length]) ^ 255L & l9 >> 32)));
                int n7 = arrby4[5] ^ arrby3[(n6 + 5) % arrby3.length];
                long l10 = l5;
                byteArrayOutputStream.write((int)((byte)((long)n7 ^ 255L & l9 >> 40)));
                byteArrayOutputStream.write((int)((byte)((long)(arrby4[6] ^ arrby3[(n6 + 6) % arrby3.length]) ^ 255L & l9 >> 48)));
                byteArrayOutputStream.write((int)((byte)((long)(arrby4[7] ^ arrby3[(n6 + 7) % arrby3.length]) ^ 255L & l9 >> 56)));
                int n8 = byteArrayInputStream2.read(arrby4);
                n6 += 8;
                byteArrayInputStream = byteArrayInputStream2;
                n5 = n8;
                l5 = l10;
                n4 = 8;
                n2 = 32;
            }
            try {
                return AppLovinVideoBridge.stringInit((byte[])byteArrayOutputStream.toByteArray(), (String)"UTF-8").trim();
            }
            catch (IOException iOException) {}
        }
        y.d("AppLovinSdk", "Failed to read bytes", (Throwable)var7_34);
        o2.ag().a("AppLovinSdk", "decode", (Throwable)var7_34);
        return null;
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            o2.ag().a("AppLovinSdk", "decode", unsupportedEncodingException);
            RuntimeException runtimeException = new RuntimeException("UTF-8 encoding not found", (Throwable)unsupportedEncodingException);
            throw runtimeException;
        }
    }

    private static String a(byte[] arrby, o o2) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance((String)"SHA-1");
            messageDigest.update(arrby);
            String string2 = StringUtils.toHexString(messageDigest.digest());
            return string2;
        }
        catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            o2.ag().a("AppLovinSdk", "SHA1", noSuchAlgorithmException);
            throw new RuntimeException("SHA-1 algorithm not found", (Throwable)noSuchAlgorithmException);
        }
    }

    public static String a(byte[] arrby, String string2, o o2) {
        if (string2 != null) {
            if (string2.length() >= 80) {
                if (arrby == null) {
                    return null;
                }
                if (arrby.length == 0) {
                    return "";
                }
                a a2 = r.a(arrby);
                if (a.a == a2) {
                    return new String(arrby);
                }
                if (a2 == a.c) {
                    return r.b(arrby, string2, o2);
                }
                return r.a(new String(arrby), string2, o2);
            }
            throw new IllegalArgumentException("SDK key is too short");
        }
        throw new IllegalArgumentException("No SDK key specified");
    }

    private static byte[] a(String string2) {
        return Base64.decode((String)r.b(string2), (int)0);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private static byte[] a(String var0, long var1_1, String var3_2, o var4_3) {
        var5_4 = "UTF-8";
        var6_5 = 32;
        try {
            var8_6 = var3_2.substring(var6_5);
            var9_7 = var3_2.substring(0, var6_5);
            var10_8 = var0.getBytes(var5_4);
            var11_9 = r.a(var9_7, r.a, var4_3);
            var12_10 = new ByteArrayOutputStream();
            var12_10.write((byte)(255L & var1_1 >> 0) ^ var11_9[0]);
            var12_10.write((byte)(255L & var1_1 >> 8) ^ var11_9[1]);
            var12_10.write((byte)(255L & var1_1 >> 16) ^ var11_9[2]);
            var12_10.write((byte)(255L & var1_1 >> 24) ^ var11_9[3]);
            var12_10.write((byte)(255L & var1_1 >> var6_5) ^ var11_9[4]);
            var12_10.write((byte)(255L & var1_1 >> 40) ^ var11_9[5]);
            var12_10.write((byte)(255L & var1_1 >> 48) ^ var11_9[6]);
            var12_10.write((byte)(255L & var1_1 >> 56) ^ var11_9[7]);
            ** for (var13_11 = 0;
            ; var13_11 < var10_8.length; var13_11 += 8)
        }
        catch (UnsupportedEncodingException var7_39) {
            var4_3.ag().a("AppLovinSdk", "encode", var7_39);
            return null;
        }
lbl-1000: // 1 sources:
        {
            var14_12 = var1_1 + (long)var13_11;
            var16_13 = -4417276706812531889L * (var14_12 ^ var14_12 >> 33);
            var18_14 = -8796714831421723037L * (var16_13 ^ var16_13 >> 29);
            var20_15 = var18_14 ^ var18_14 >> var6_5;
            var22_16 = var13_11 + 0;
            var23_17 = var22_16 >= var10_8.length ? 0 : var10_8[var22_16];
            var24_18 = var23_17 ^ var11_9[var22_16 % var11_9.length];
            var25_19 = var5_4;
            var12_10.write((int)((byte)((long)var24_18 ^ 255L & var20_15 >> 0)));
            var26_20 = var13_11 + 1;
            var27_21 = var26_20 >= var10_8.length ? 0 : var10_8[var26_20];
            var12_10.write((int)((byte)((long)(var27_21 ^ var11_9[var26_20 % var11_9.length]) ^ 255L & var20_15 >> 8)));
            var28_22 = var13_11 + 2;
            var29_23 = var28_22 >= var10_8.length ? 0 : var10_8[var28_22];
            var12_10.write((int)((byte)((long)(var29_23 ^ var11_9[var28_22 % var11_9.length]) ^ 255L & var20_15 >> 16)));
            var30_24 = var13_11 + 3;
            var31_25 = var30_24 >= var10_8.length ? 0 : var10_8[var30_24];
            var12_10.write((int)((byte)((long)(var31_25 ^ var11_9[var30_24 % var11_9.length]) ^ 255L & var20_15 >> 24)));
            var32_26 = var13_11 + 4;
            var33_27 = var32_26 >= var10_8.length ? 0 : var10_8[var32_26];
            var12_10.write((int)((byte)((long)(var33_27 ^ var11_9[var32_26 % var11_9.length]) ^ 255L & var20_15 >> 32)));
            var34_28 = var13_11 + 5;
            var35_29 = var34_28 >= var10_8.length ? 0 : var10_8[var34_28];
            var12_10.write((int)((byte)((long)(var35_29 ^ var11_9[var34_28 % var11_9.length]) ^ 255L & var20_15 >> 40)));
            var36_30 = var13_11 + 6;
            var37_31 = var36_30 >= var10_8.length ? 0 : var10_8[var36_30];
            var12_10.write((int)((byte)((long)(var37_31 ^ var11_9[var36_30 % var11_9.length]) ^ 255L & var20_15 >> 48)));
            var38_32 = var13_11 + 7;
            var39_33 = var38_32 >= var10_8.length ? 0 : var10_8[var38_32];
            var12_10.write((int)((byte)((long)(var39_33 ^ var11_9[var38_32 % var11_9.length]) ^ 255L & var20_15 >> 56)));
            var5_4 = var25_19;
            var6_5 = 32;
            continue;
        }
lbl55: // 1 sources:
        var40_34 = var5_4;
        var41_35 = r.b(var12_10.toByteArray());
        var42_36 = r.a(r.a, var4_3);
        var43_37 = new StringBuilder();
        var43_37.append("1:");
        var43_37.append(var42_36);
        var43_37.append(":");
        var43_37.append(var8_6);
        var43_37.append(":");
        var43_37.append(var41_35);
        return var43_37.toString().getBytes(var40_34);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static byte[] a(String string2, long l2, boolean bl, String string3, o o2) {
        try {
            ByteBuffer byteBuffer;
            byte[] arrby = string2.getBytes("UTF-8");
            int n2 = arrby.length;
            String string4 = string3.substring(32);
            String string5 = string3.substring(0, 32);
            byte[] arrby2 = b;
            byte[] arrby3 = r.a(string5, arrby2, o2);
            long l3 = l2 ^ w.d((byte[])arrby3);
            byte[] arrby4 = String.format((String)"2:%s:%s:", (Object[])new Object[]{r.a(arrby2, o2), string4}).getBytes();
            ByteBuffer byteBuffer2 = ByteBuffer.allocate((int)16);
            byteBuffer2.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer2.putLong((long)n2);
            byteBuffer2.putLong(l3);
            byteBuffer2.flip();
            byte[] arrby5 = r.a(w.b((byte[])arrby), l2, arrby3);
            if (bl) {
                byte[] arrby6 = r.b(byteBuffer2.array()).getBytes();
                byte[] arrby7 = r.b(arrby5).getBytes();
                byteBuffer = ByteBuffer.allocate((int)(arrby4.length + arrby6.length + arrby7.length));
                byteBuffer.put(arrby4);
                byteBuffer.put(arrby6);
                byteBuffer.put(arrby7);
            } else {
                byteBuffer = ByteBuffer.allocate((int)(arrby4.length + byteBuffer2.remaining() + arrby5.length));
                byteBuffer.put(arrby4);
                byteBuffer.put(byteBuffer2);
                byteBuffer.put(arrby5);
            }
            byteBuffer.flip();
            return byteBuffer.array();
        }
        catch (IOException iOException) {
            o2.ag().a("AppLovinSdk", "encode2", iOException);
            return null;
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            o2.ag().a("AppLovinSdk", "encode2", unsupportedEncodingException);
            throw new RuntimeException("UTF-8 encoding not found", (Throwable)unsupportedEncodingException);
        }
    }

    private static byte[] a(String string2, byte[] arrby, o o2) throws UnsupportedEncodingException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance((String)"SHA-256");
            messageDigest.update(arrby);
            messageDigest.update(string2.getBytes("UTF-8"));
            byte[] arrby2 = messageDigest.digest();
            return arrby2;
        }
        catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            o2.ag().a("AppLovinSdk", "SHA256", noSuchAlgorithmException);
            throw new RuntimeException("SHA-256 algorithm not found", (Throwable)noSuchAlgorithmException);
        }
    }

    private static byte[] a(byte[] arrby, long l2, byte[] arrby2) {
        byte[] arrby3 = Arrays.copyOf((byte[])arrby, (int)arrby.length);
        long l3 = l2;
        for (int i2 = 0; i2 < arrby.length; ++i2) {
            int n2 = i2 % 8;
            if (n2 == 0) {
                long l4 = l2 + (long)i2;
                long l5 = -4417276706812531889L * (l4 ^ l4 >>> 33);
                long l6 = -8796714831421723037L * (l5 ^ l5 >>> 29);
                l3 = l6 ^ l6 >>> 32;
            }
            int n3 = n2 * 8;
            byte by = arrby3[i2];
            byte by2 = arrby2[i2 % arrby2.length];
            arrby3[i2] = (byte)(255L & l3 >> n3 ^ (long)by2 ^ (long)by);
        }
        return arrby3;
    }

    private static String b(String string2) {
        return string2.replace('-', '+').replace('_', '/').replace('*', '=');
    }

    private static String b(byte[] arrby) throws UnsupportedEncodingException {
        return r.c(Base64.encode((byte[])arrby, (int)2));
    }

    private static String b(byte[] arrby, String string2, o o2) {
        int n2;
        block4 : {
            n2 = r.c(arrby, string2, o2);
            if (n2 != 0) break block4;
            return null;
        }
        try {
            byte[] arrby2 = Arrays.copyOfRange((byte[])arrby, (int)n2, (int)arrby.length);
            long l2 = w.a((byte[])arrby2, (int)8);
            byte[] arrby3 = r.a(string2.substring(0, 32), b, o2);
            long l3 = l2 ^ w.d((byte[])arrby3);
            String string3 = AppLovinVideoBridge.stringInit((byte[])w.c((byte[])r.a(Arrays.copyOfRange((byte[])arrby2, (int)16, (int)arrby2.length), l3, arrby3)), (String)"UTF-8");
            return string3;
        }
        catch (IOException iOException) {
            y.d("AppLovinSdk", "Failed to ungzip decode", iOException);
            o2.ag().a("AppLovinSdk", "decode2", iOException);
            return null;
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            o2.ag().a("AppLovinSdk", "decode2", unsupportedEncodingException);
            throw new RuntimeException("UTF-8 encoding not found", (Throwable)unsupportedEncodingException);
        }
    }

    public static byte[] b(String string2, long l2, a a2, String string3, o o2) {
        if (string3 != null) {
            if (string3.length() >= 80) {
                if (TextUtils.isEmpty((CharSequence)string2)) {
                    return string2.getBytes();
                }
                if (a.a == a2) {
                    return string2.getBytes();
                }
                if (a.c == a2) {
                    return r.a(string2, l2, false, string3, o2);
                }
                return r.a(string2, l2, string3, o2);
            }
            throw new IllegalArgumentException("SDK key is too short");
        }
        throw new IllegalArgumentException("No SDK key specified");
    }

    private static int c(byte[] arrby, String string2, o o2) {
        if (arrby != null && arrby.length != 0) {
            if (TextUtils.isEmpty((CharSequence)string2)) {
                return 0;
            }
            int n2 = r.a(arrby, (byte)58);
            if (n2 < 0) {
                return 0;
            }
            int n3 = n2 + 1;
            byte[] arrby2 = r.a(b, o2).getBytes();
            int n4 = n3 + arrby2.length;
            if (arrby.length > n4) {
                if (arrby[n4] != 58) {
                    return 0;
                }
                int n5 = 1 + (n4 + 54);
                if (arrby.length > n5) {
                    if (arrby[n5] != 58) {
                        return 0;
                    }
                    if (!Arrays.equals((byte[])Arrays.copyOfRange((byte[])arrby, (int)n3, (int)(n3 + arrby2.length)), (byte[])arrby2)) {
                        return 0;
                    }
                    int n6 = n5 + 1;
                    if (n6 + 8 > arrby.length) {
                        return 0;
                    }
                    return n6;
                }
            }
        }
        return 0;
    }

    private static String c(byte[] arrby) throws UnsupportedEncodingException {
        return AppLovinVideoBridge.stringInit((byte[])arrby, (String)"UTF-8").replace('+', '-').replace('/', '_').replace('=', '*');
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a;
        public static final /* enum */ a b;
        public static final /* enum */ a c;
        private static final /* synthetic */ a[] e;
        private final int d;

        static {
            a a2;
            a a3;
            a a4;
            a = a3 = new a(-1);
            b = a4 = new a(0);
            c = a2 = new a(1);
            e = new a[]{a3, a4, a2};
        }

        private a(int n3) {
            this.d = n3;
        }

        public static a a(int n2) {
            if (n2 == 0) {
                return b;
            }
            if (n2 == 1) {
                return c;
            }
            return b;
        }

        public static a valueOf(String string2) {
            return (a)Enum.valueOf(a.class, (String)string2);
        }

        public static a[] values() {
            return (a[])e.clone();
        }

        public int a() {
            return this.d;
        }
    }

}


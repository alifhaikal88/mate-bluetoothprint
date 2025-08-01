/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  android.util.Base64
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.security.Key
 *  java.security.MessageDigest
 *  java.security.Provider
 *  java.security.Security
 *  java.security.spec.AlgorithmParameterSpec
 *  javax.crypto.Cipher
 *  javax.crypto.spec.IvParameterSpec
 *  javax.crypto.spec.SecretKeySpec
 */
package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import android.util.Base64;
import java.security.Key;
import java.security.MessageDigest;
import java.security.Provider;
import java.security.Security;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public final class a {
    private static byte[] a;
    private static byte[] b;

    static {
        block2 : {
            a = new byte[32];
            b = new byte[16];
            if (TextUtils.isEmpty((CharSequence)"ebmclXzZOhtU2sRlZxGL8A")) break block2;
            try {
                byte[] arrby = MessageDigest.getInstance((String)"sha-384").digest("ebmclXzZOhtU2sRlZxGL8A".getBytes());
                System.arraycopy((Object)arrby, (int)0, (Object)a, (int)0, (int)32);
                System.arraycopy((Object)arrby, (int)32, (Object)b, (int)0, (int)16);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public static String a(String string) {
        return a.a(string, a, b);
    }

    private static String a(String string, byte[] arrby, byte[] arrby2) {
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(arrby2);
            SecretKeySpec secretKeySpec = new SecretKeySpec(arrby, "AES");
            Security.addProvider((Provider)new a());
            Cipher cipher = Cipher.getInstance((String)"AES/CBC/PKCS7PADDING");
            cipher.init(1, (Key)secretKeySpec, (AlgorithmParameterSpec)ivParameterSpec);
            String string2 = new String(Base64.encode((byte[])cipher.doFinal(string.getBytes()), (int)0));
            return string2;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public static final class a
    extends Provider {
        public a() {
            super("Crypto", 1.0, "HARMONY (SHA1 digest; SecureRandom; SHA1withDSA signature)");
            this.put((Object)"SecureRandom.SHA1PRNG", (Object)"org.apache.harmony.security.provider.crypto.SHA1PRNG_SecureRandomImpl");
            this.put((Object)"SecureRandom.SHA1PRNG ImplementedIn", (Object)"Software");
        }
    }

}


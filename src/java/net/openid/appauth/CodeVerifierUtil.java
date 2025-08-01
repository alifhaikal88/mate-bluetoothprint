/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Base64
 *  dalvik.annotation.MethodParameters
 *  java.io.UnsupportedEncodingException
 *  java.lang.CharSequence
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.security.MessageDigest
 *  java.security.NoSuchAlgorithmException
 *  java.security.SecureRandom
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 */
package net.openid.appauth;

import android.util.Base64;
import dalvik.annotation.MethodParameters;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.openid.appauth.Preconditions;
import net.openid.appauth.internal.Logger;

public final class CodeVerifierUtil {
    public static final int DEFAULT_CODE_VERIFIER_ENTROPY = 64;
    public static final int MAX_CODE_VERIFIER_ENTROPY = 96;
    public static final int MAX_CODE_VERIFIER_LENGTH = 128;
    public static final int MIN_CODE_VERIFIER_ENTROPY = 32;
    public static final int MIN_CODE_VERIFIER_LENGTH = 43;
    private static final int PKCE_BASE64_ENCODE_SETTINGS = 11;
    private static final Pattern REGEX_CODE_VERIFIER = Pattern.compile((String)"^[0-9a-zA-Z\\-\\.\\_\\~]{43,128}$");

    private CodeVerifierUtil() {
        throw new IllegalStateException("This type is not intended to be instantiated");
    }

    @MethodParameters(accessFlags={0}, names={"codeVerifier"})
    public static void checkCodeVerifier(String string2) {
        int n2 = string2.length();
        boolean bl = true;
        boolean bl2 = 43 <= n2;
        Preconditions.checkArgument(bl2, "codeVerifier length is shorter than allowed by the PKCE specification");
        if (string2.length() > 128) {
            bl = false;
        }
        Preconditions.checkArgument(bl, "codeVerifier length is longer than allowed by the PKCE specification");
        Preconditions.checkArgument(REGEX_CODE_VERIFIER.matcher((CharSequence)string2).matches(), "codeVerifier string contains illegal characters");
    }

    @MethodParameters(accessFlags={0}, names={"codeVerifier"})
    public static String deriveCodeVerifierChallenge(String string2) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance((String)"SHA-256");
            messageDigest.update(string2.getBytes("ISO_8859_1"));
            String string3 = Base64.encodeToString((byte[])messageDigest.digest(), (int)11);
            return string3;
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            Logger.error("ISO-8859-1 encoding not supported on this device!", new Object[]{unsupportedEncodingException});
            throw new IllegalStateException("ISO-8859-1 encoding not supported", (Throwable)unsupportedEncodingException);
        }
        catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            Logger.warn("SHA-256 is not supported on this device! Using plain challenge", new Object[]{noSuchAlgorithmException});
            return string2;
        }
    }

    public static String generateRandomCodeVerifier() {
        return CodeVerifierUtil.generateRandomCodeVerifier(new SecureRandom(), 64);
    }

    @MethodParameters(accessFlags={0, 0}, names={"entropySource", "entropyBytes"})
    public static String generateRandomCodeVerifier(SecureRandom secureRandom, int n2) {
        Preconditions.checkNotNull(secureRandom, "entropySource cannot be null");
        boolean bl = true;
        boolean bl2 = 32 <= n2;
        Preconditions.checkArgument(bl2, "entropyBytes is less than the minimum permitted");
        if (n2 > 96) {
            bl = false;
        }
        Preconditions.checkArgument(bl, "entropyBytes is greater than the maximum permitted");
        byte[] arrby = new byte[n2];
        secureRandom.nextBytes(arrby);
        return Base64.encodeToString((byte[])arrby, (int)11);
    }

    public static String getCodeVerifierChallengeMethod() {
        try {
            MessageDigest.getInstance((String)"SHA-256");
            return "S256";
        }
        catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            return "plain";
        }
    }
}


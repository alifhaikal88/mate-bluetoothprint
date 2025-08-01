/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.Class
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.security.GeneralSecurityException
 *  java.security.KeyStore
 */
package com.google.api.client.googleapis;

import com.google.api.client.util.SecurityUtils;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.security.KeyStore;

public final class GoogleUtils {
    public static final Integer BUGFIX_VERSION;
    public static final Integer MAJOR_VERSION;
    public static final Integer MINOR_VERSION;
    public static final String VERSION;
    static KeyStore certTrustStore;

    static {
        Integer n2;
        Integer n3;
        Integer n4;
        MAJOR_VERSION = n2 = Integer.valueOf((int)1);
        MINOR_VERSION = n3 = Integer.valueOf((int)26);
        BUGFIX_VERSION = n4 = Integer.valueOf((int)0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((Object)n2);
        stringBuilder.append(".");
        stringBuilder.append((Object)n3);
        stringBuilder.append(".");
        stringBuilder.append((Object)n4);
        stringBuilder.append("-SNAPSHOT");
        VERSION = stringBuilder.toString().toString();
    }

    private GoogleUtils() {
    }

    public static KeyStore getCertificateTrustStore() throws IOException, GeneralSecurityException {
        Class<GoogleUtils> class_ = GoogleUtils.class;
        synchronized (GoogleUtils.class) {
            if (certTrustStore == null) {
                certTrustStore = SecurityUtils.getJavaKeyStore();
                InputStream inputStream = GoogleUtils.class.getResourceAsStream("google.jks");
                SecurityUtils.loadKeyStore(certTrustStore, inputStream, "notasecret");
            }
            KeyStore keyStore = certTrustStore;
            // ** MonitorExit[var3] (shouldn't be in output)
            return keyStore;
        }
    }
}


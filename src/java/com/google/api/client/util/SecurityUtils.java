/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.ByteArrayInputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.InputStreamReader
 *  java.io.Reader
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.security.GeneralSecurityException
 *  java.security.InvalidKeyException
 *  java.security.Key
 *  java.security.KeyFactory
 *  java.security.KeyStore
 *  java.security.KeyStore$LoadStoreParameter
 *  java.security.KeyStoreException
 *  java.security.NoSuchAlgorithmException
 *  java.security.PrivateKey
 *  java.security.PublicKey
 *  java.security.Signature
 *  java.security.SignatureException
 *  java.security.cert.Certificate
 *  java.security.cert.CertificateException
 *  java.security.cert.CertificateFactory
 *  java.security.cert.X509Certificate
 *  java.security.spec.KeySpec
 *  java.security.spec.PKCS8EncodedKeySpec
 *  java.util.Collection
 *  java.util.Iterator
 *  java.util.List
 *  javax.net.ssl.X509TrustManager
 */
package com.google.api.client.util;

import com.google.api.client.util.PemReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.X509TrustManager;

public final class SecurityUtils {
    private SecurityUtils() {
    }

    public static KeyStore createMtlsKeyStore(InputStream inputStream) throws GeneralSecurityException, IOException {
        KeyStore keyStore = KeyStore.getInstance((String)"JKS");
        PemReader.Section section = null;
        keyStore.load(null);
        PemReader pemReader = new PemReader((Reader)new InputStreamReader(inputStream));
        PemReader.Section section2 = null;
        do {
            PemReader.Section section3;
            if (section != null && section2 != null || (section3 = pemReader.readNextSection()) == null) {
                if (section != null) {
                    if (section2 != null) {
                        X509Certificate x509Certificate = (X509Certificate)CertificateFactory.getInstance((String)"X.509").generateCertificate((InputStream)new ByteArrayInputStream(section.getBase64DecodedBytes()));
                        PKCS8EncodedKeySpec pKCS8EncodedKeySpec = new PKCS8EncodedKeySpec(section2.getBase64DecodedBytes());
                        keyStore.setKeyEntry("alias", (Key)KeyFactory.getInstance((String)x509Certificate.getPublicKey().getAlgorithm()).generatePrivate((KeySpec)pKCS8EncodedKeySpec), new char[0], (Certificate[])new X509Certificate[]{x509Certificate});
                        return keyStore;
                    }
                    throw new IllegalArgumentException("private key is missing from certAndKey string");
                }
                throw new IllegalArgumentException("certificate is missing from certAndKey string");
            }
            if (section == null && "CERTIFICATE".equals((Object)section3.getTitle())) {
                section = section3;
                continue;
            }
            if (!"PRIVATE KEY".equals((Object)section3.getTitle())) continue;
            section2 = section3;
        } while (true);
    }

    public static KeyStore getDefaultKeyStore() throws KeyStoreException {
        return KeyStore.getInstance((String)KeyStore.getDefaultType());
    }

    public static Signature getEs256SignatureAlgorithm() throws NoSuchAlgorithmException {
        return Signature.getInstance((String)"SHA256withECDSA");
    }

    public static KeyStore getJavaKeyStore() throws KeyStoreException {
        return KeyStore.getInstance((String)"JKS");
    }

    public static KeyStore getPkcs12KeyStore() throws KeyStoreException {
        return KeyStore.getInstance((String)"PKCS12");
    }

    public static PrivateKey getPrivateKey(KeyStore keyStore, String string, String string2) throws GeneralSecurityException {
        return (PrivateKey)keyStore.getKey(string, string2.toCharArray());
    }

    public static KeyFactory getRsaKeyFactory() throws NoSuchAlgorithmException {
        return KeyFactory.getInstance((String)"RSA");
    }

    public static Signature getSha1WithRsaSignatureAlgorithm() throws NoSuchAlgorithmException {
        return Signature.getInstance((String)"SHA1withRSA");
    }

    public static Signature getSha256WithRsaSignatureAlgorithm() throws NoSuchAlgorithmException {
        return Signature.getInstance((String)"SHA256withRSA");
    }

    public static CertificateFactory getX509CertificateFactory() throws CertificateException {
        return CertificateFactory.getInstance((String)"X.509");
    }

    public static void loadKeyStore(KeyStore keyStore, InputStream inputStream, String string) throws IOException, GeneralSecurityException {
        try {
            keyStore.load(inputStream, string.toCharArray());
            return;
        }
        finally {
            inputStream.close();
        }
    }

    public static void loadKeyStoreFromCertificates(KeyStore keyStore, CertificateFactory certificateFactory, InputStream inputStream) throws GeneralSecurityException {
        Iterator iterator = certificateFactory.generateCertificates(inputStream).iterator();
        int n2 = 0;
        while (iterator.hasNext()) {
            Certificate certificate = (Certificate)iterator.next();
            keyStore.setCertificateEntry(String.valueOf((int)n2), certificate);
            ++n2;
        }
    }

    public static PrivateKey loadPrivateKeyFromKeyStore(KeyStore keyStore, InputStream inputStream, String string, String string2, String string3) throws IOException, GeneralSecurityException {
        SecurityUtils.loadKeyStore(keyStore, inputStream, string);
        return SecurityUtils.getPrivateKey(keyStore, string2, string3);
    }

    public static byte[] sign(Signature signature, PrivateKey privateKey, byte[] arrby) throws InvalidKeyException, SignatureException {
        signature.initSign(privateKey);
        signature.update(arrby);
        return signature.sign();
    }

    /*
     * Exception decompiling
     */
    public static X509Certificate verify(Signature var0, X509TrustManager var1, List<String> var2, byte[] var3, byte[] var4) throws InvalidKeyException, SignatureException {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl63.1 : ACONST_NULL : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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

    public static boolean verify(Signature signature, PublicKey publicKey, byte[] arrby, byte[] arrby2) throws InvalidKeyException, SignatureException {
        signature.initVerify(publicKey);
        signature.update(arrby2);
        try {
            boolean bl = signature.verify(arrby);
            return bl;
        }
        catch (SignatureException signatureException) {
            return false;
        }
    }
}


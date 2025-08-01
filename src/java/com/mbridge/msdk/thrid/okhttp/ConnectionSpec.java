/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.thrid.okhttp.CipherSuite
 *  com.mbridge.msdk.thrid.okhttp.TlsVersion
 *  com.mbridge.msdk.thrid.okhttp.internal.Util
 *  java.lang.IllegalArgumentException
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Arrays
 *  java.util.Comparator
 *  java.util.List
 *  javax.annotation.Nullable
 *  javax.net.ssl.SSLSocket
 */
package com.mbridge.msdk.thrid.okhttp;

import com.mbridge.msdk.thrid.okhttp.CipherSuite;
import com.mbridge.msdk.thrid.okhttp.TlsVersion;
import com.mbridge.msdk.thrid.okhttp.internal.Util;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;

public final class ConnectionSpec {
    private static final CipherSuite[] APPROVED_CIPHER_SUITES;
    public static final ConnectionSpec CLEARTEXT;
    public static final ConnectionSpec COMPATIBLE_TLS;
    public static final ConnectionSpec MODERN_TLS;
    private static final CipherSuite[] RESTRICTED_CIPHER_SUITES;
    public static final ConnectionSpec RESTRICTED_TLS;
    @Nullable
    final String[] cipherSuites;
    final boolean supportsTlsExtensions;
    final boolean tls;
    @Nullable
    final String[] tlsVersions;

    static {
        CipherSuite[] arrcipherSuite = new CipherSuite[]{CipherSuite.TLS_AES_128_GCM_SHA256, CipherSuite.TLS_AES_256_GCM_SHA384, CipherSuite.TLS_CHACHA20_POLY1305_SHA256, CipherSuite.TLS_AES_128_CCM_SHA256, CipherSuite.TLS_AES_256_CCM_8_SHA256, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256};
        RESTRICTED_CIPHER_SUITES = arrcipherSuite;
        CipherSuite[] arrcipherSuite2 = new CipherSuite[]{CipherSuite.TLS_AES_128_GCM_SHA256, CipherSuite.TLS_AES_256_GCM_SHA384, CipherSuite.TLS_CHACHA20_POLY1305_SHA256, CipherSuite.TLS_AES_128_CCM_SHA256, CipherSuite.TLS_AES_256_CCM_8_SHA256, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA, CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA, CipherSuite.TLS_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_RSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_RSA_WITH_AES_128_CBC_SHA, CipherSuite.TLS_RSA_WITH_AES_256_CBC_SHA, CipherSuite.TLS_RSA_WITH_3DES_EDE_CBC_SHA};
        APPROVED_CIPHER_SUITES = arrcipherSuite2;
        Builder builder = new Builder(true).cipherSuites(arrcipherSuite);
        TlsVersion[] arrtlsVersion = new TlsVersion[]{TlsVersion.TLS_1_3, TlsVersion.TLS_1_2};
        RESTRICTED_TLS = builder.tlsVersions(arrtlsVersion).supportsTlsExtensions(true).build();
        Builder builder2 = new Builder(true).cipherSuites(arrcipherSuite2);
        TlsVersion[] arrtlsVersion2 = new TlsVersion[]{TlsVersion.TLS_1_3, TlsVersion.TLS_1_2, TlsVersion.TLS_1_1, TlsVersion.TLS_1_0};
        MODERN_TLS = builder2.tlsVersions(arrtlsVersion2).supportsTlsExtensions(true).build();
        Builder builder3 = new Builder(true).cipherSuites(arrcipherSuite2);
        TlsVersion[] arrtlsVersion3 = new TlsVersion[]{TlsVersion.TLS_1_0};
        COMPATIBLE_TLS = builder3.tlsVersions(arrtlsVersion3).supportsTlsExtensions(true).build();
        CLEARTEXT = new Builder(false).build();
    }

    ConnectionSpec(Builder builder) {
        this.tls = builder.tls;
        this.cipherSuites = builder.cipherSuites;
        this.tlsVersions = builder.tlsVersions;
        this.supportsTlsExtensions = builder.supportsTlsExtensions;
    }

    private ConnectionSpec supportedSpec(SSLSocket sSLSocket, boolean bl) {
        String[] arrstring = this.cipherSuites != null ? Util.intersect((Comparator)CipherSuite.ORDER_BY_NAME, (String[])sSLSocket.getEnabledCipherSuites(), (String[])this.cipherSuites) : sSLSocket.getEnabledCipherSuites();
        String[] arrstring2 = this.tlsVersions != null ? Util.intersect((Comparator)Util.NATURAL_ORDER, (String[])sSLSocket.getEnabledProtocols(), (String[])this.tlsVersions) : sSLSocket.getEnabledProtocols();
        String[] arrstring3 = sSLSocket.getSupportedCipherSuites();
        int n = Util.indexOf((Comparator)CipherSuite.ORDER_BY_NAME, (String[])arrstring3, (String)"TLS_FALLBACK_SCSV");
        if (bl && n != -1) {
            arrstring = Util.concat((String[])arrstring, (String)arrstring3[n]);
        }
        return new Builder(this).cipherSuites(arrstring).tlsVersions(arrstring2).build();
    }

    void apply(SSLSocket sSLSocket, boolean bl) {
        String[] arrstring;
        ConnectionSpec connectionSpec = this.supportedSpec(sSLSocket, bl);
        String[] arrstring2 = connectionSpec.tlsVersions;
        if (arrstring2 != null) {
            sSLSocket.setEnabledProtocols(arrstring2);
        }
        if ((arrstring = connectionSpec.cipherSuites) != null) {
            sSLSocket.setEnabledCipherSuites(arrstring);
        }
    }

    @Nullable
    public List<CipherSuite> cipherSuites() {
        String[] arrstring = this.cipherSuites;
        if (arrstring != null) {
            return CipherSuite.forJavaNames((String[])arrstring);
        }
        return null;
    }

    public boolean equals(@Nullable Object object) {
        if (!(object instanceof ConnectionSpec)) {
            return false;
        }
        if (object == this) {
            return true;
        }
        ConnectionSpec connectionSpec = (ConnectionSpec)object;
        boolean bl = this.tls;
        if (bl != connectionSpec.tls) {
            return false;
        }
        if (bl) {
            if (!Arrays.equals((Object[])this.cipherSuites, (Object[])connectionSpec.cipherSuites)) {
                return false;
            }
            if (!Arrays.equals((Object[])this.tlsVersions, (Object[])connectionSpec.tlsVersions)) {
                return false;
            }
            if (this.supportsTlsExtensions != connectionSpec.supportsTlsExtensions) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        if (this.tls) {
            return 31 * (31 * (527 + Arrays.hashCode((Object[])this.cipherSuites)) + Arrays.hashCode((Object[])this.tlsVersions)) + (true ^ this.supportsTlsExtensions);
        }
        return 17;
    }

    public boolean isCompatible(SSLSocket sSLSocket) {
        if (!this.tls) {
            return false;
        }
        if (this.tlsVersions != null && !Util.nonEmptyIntersection((Comparator)Util.NATURAL_ORDER, (String[])this.tlsVersions, (String[])sSLSocket.getEnabledProtocols())) {
            return false;
        }
        return this.cipherSuites == null || Util.nonEmptyIntersection((Comparator)CipherSuite.ORDER_BY_NAME, (String[])this.cipherSuites, (String[])sSLSocket.getEnabledCipherSuites());
    }

    public boolean isTls() {
        return this.tls;
    }

    public boolean supportsTlsExtensions() {
        return this.supportsTlsExtensions;
    }

    @Nullable
    public List<TlsVersion> tlsVersions() {
        String[] arrstring = this.tlsVersions;
        if (arrstring != null) {
            return TlsVersion.forJavaNames((String[])arrstring);
        }
        return null;
    }

    public String toString() {
        if (!this.tls) {
            return "ConnectionSpec()";
        }
        String[] arrstring = this.cipherSuites;
        String string2 = "[all enabled]";
        String string3 = arrstring != null ? this.cipherSuites().toString() : string2;
        if (this.tlsVersions != null) {
            string2 = this.tlsVersions().toString();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ConnectionSpec(cipherSuites=");
        stringBuilder.append(string3);
        stringBuilder.append(", tlsVersions=");
        stringBuilder.append(string2);
        stringBuilder.append(", supportsTlsExtensions=");
        stringBuilder.append(this.supportsTlsExtensions);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public static final class Builder {
        @Nullable
        String[] cipherSuites;
        boolean supportsTlsExtensions;
        boolean tls;
        @Nullable
        String[] tlsVersions;

        public Builder(ConnectionSpec connectionSpec) {
            this.tls = connectionSpec.tls;
            this.cipherSuites = connectionSpec.cipherSuites;
            this.tlsVersions = connectionSpec.tlsVersions;
            this.supportsTlsExtensions = connectionSpec.supportsTlsExtensions;
        }

        Builder(boolean bl) {
            this.tls = bl;
        }

        public Builder allEnabledCipherSuites() {
            if (this.tls) {
                this.cipherSuites = null;
                return this;
            }
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }

        public Builder allEnabledTlsVersions() {
            if (this.tls) {
                this.tlsVersions = null;
                return this;
            }
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }

        public ConnectionSpec build() {
            return new ConnectionSpec(this);
        }

        public /* varargs */ Builder cipherSuites(CipherSuite ... arrcipherSuite) {
            IllegalStateException illegalStateException;
            if (this.tls) {
                String[] arrstring = new String[arrcipherSuite.length];
                for (int i = 0; i < arrcipherSuite.length; ++i) {
                    arrstring[i] = arrcipherSuite[i].javaName;
                }
                return this.cipherSuites(arrstring);
            }
            illegalStateException = new IllegalStateException("no cipher suites for cleartext connections");
            throw illegalStateException;
        }

        public /* varargs */ Builder cipherSuites(String ... arrstring) {
            if (this.tls) {
                if (arrstring.length != 0) {
                    this.cipherSuites = (String[])arrstring.clone();
                    return this;
                }
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }

        public Builder supportsTlsExtensions(boolean bl) {
            if (this.tls) {
                this.supportsTlsExtensions = bl;
                return this;
            }
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }

        public /* varargs */ Builder tlsVersions(TlsVersion ... arrtlsVersion) {
            IllegalStateException illegalStateException;
            if (this.tls) {
                String[] arrstring = new String[arrtlsVersion.length];
                for (int i = 0; i < arrtlsVersion.length; ++i) {
                    arrstring[i] = arrtlsVersion[i].javaName;
                }
                return this.tlsVersions(arrstring);
            }
            illegalStateException = new IllegalStateException("no TLS versions for cleartext connections");
            throw illegalStateException;
        }

        public /* varargs */ Builder tlsVersions(String ... arrstring) {
            if (this.tls) {
                if (arrstring.length != 0) {
                    this.tlsVersions = (String[])arrstring.clone();
                    return this;
                }
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }
    }

}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.net.HttpURLConnection
 *  java.net.InetSocketAddress
 *  java.net.Proxy
 *  java.net.Proxy$Type
 *  java.net.SocketAddress
 *  java.net.URL
 *  java.security.GeneralSecurityException
 *  java.security.KeyStore
 *  java.util.Arrays
 *  javax.net.ssl.HostnameVerifier
 *  javax.net.ssl.HttpsURLConnection
 *  javax.net.ssl.SSLContext
 *  javax.net.ssl.SSLSocketFactory
 */
package com.google.api.client.http.javanet;

import com.google.api.client.http.HttpTransport;
import com.google.api.client.http.LowLevelHttpRequest;
import com.google.api.client.http.javanet.ConnectionFactory;
import com.google.api.client.http.javanet.DefaultConnectionFactory;
import com.google.api.client.http.javanet.NetHttpRequest;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.SecurityUtils;
import com.google.api.client.util.SslUtils;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.URL;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.Arrays;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;

public final class NetHttpTransport
extends HttpTransport {
    private static final String SHOULD_USE_PROXY_FLAG = "com.google.api.client.should_use_proxy";
    private static final String[] SUPPORTED_METHODS;
    private final ConnectionFactory connectionFactory;
    private final HostnameVerifier hostnameVerifier;
    private final boolean isMtls;
    private final SSLSocketFactory sslSocketFactory;

    static {
        Object[] arrobject = new String[]{"DELETE", "GET", "HEAD", "OPTIONS", "POST", "PUT", "TRACE"};
        SUPPORTED_METHODS = arrobject;
        Arrays.sort((Object[])arrobject);
    }

    public NetHttpTransport() {
        this((ConnectionFactory)null, null, null, false);
    }

    NetHttpTransport(ConnectionFactory connectionFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, boolean bl) {
        this.connectionFactory = this.getConnectionFactory(connectionFactory);
        this.sslSocketFactory = sSLSocketFactory;
        this.hostnameVerifier = hostnameVerifier;
        this.isMtls = bl;
    }

    NetHttpTransport(Proxy proxy, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, boolean bl) {
        this(new DefaultConnectionFactory(proxy), sSLSocketFactory, hostnameVerifier, bl);
    }

    private static Proxy defaultProxy() {
        return new Proxy(Proxy.Type.HTTP, (SocketAddress)new InetSocketAddress(System.getProperty((String)"https.proxyHost"), Integer.parseInt((String)System.getProperty((String)"https.proxyPort"))));
    }

    private ConnectionFactory getConnectionFactory(ConnectionFactory connectionFactory) {
        if (connectionFactory == null) {
            if (System.getProperty((String)SHOULD_USE_PROXY_FLAG) != null) {
                return new DefaultConnectionFactory(NetHttpTransport.defaultProxy());
            }
            connectionFactory = new DefaultConnectionFactory();
        }
        return connectionFactory;
    }

    @Override
    protected NetHttpRequest buildRequest(String string, String string2) throws IOException {
        Preconditions.checkArgument(this.supportsMethod(string), "HTTP method %s not supported", string);
        URL uRL = new URL(string2);
        HttpURLConnection httpURLConnection = this.connectionFactory.openConnection(uRL);
        httpURLConnection.setRequestMethod(string);
        if (httpURLConnection instanceof HttpsURLConnection) {
            SSLSocketFactory sSLSocketFactory;
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection)httpURLConnection;
            HostnameVerifier hostnameVerifier = this.hostnameVerifier;
            if (hostnameVerifier != null) {
                httpsURLConnection.setHostnameVerifier(hostnameVerifier);
            }
            if ((sSLSocketFactory = this.sslSocketFactory) != null) {
                httpsURLConnection.setSSLSocketFactory(sSLSocketFactory);
            }
        }
        return new NetHttpRequest(httpURLConnection);
    }

    @Override
    public boolean isMtls() {
        return this.isMtls;
    }

    @Override
    public boolean supportsMethod(String string) {
        return Arrays.binarySearch((Object[])SUPPORTED_METHODS, (Object)string) >= 0;
    }

    public static final class Builder {
        private ConnectionFactory connectionFactory;
        private HostnameVerifier hostnameVerifier;
        private boolean isMtls;
        private Proxy proxy;
        private SSLSocketFactory sslSocketFactory;

        public NetHttpTransport build() {
            if (System.getProperty((String)NetHttpTransport.SHOULD_USE_PROXY_FLAG) != null) {
                this.setProxy(NetHttpTransport.defaultProxy());
            }
            if (this.proxy == null) {
                return new NetHttpTransport(this.connectionFactory, this.sslSocketFactory, this.hostnameVerifier, this.isMtls);
            }
            return new NetHttpTransport(this.proxy, this.sslSocketFactory, this.hostnameVerifier, this.isMtls);
        }

        public Builder doNotValidateCertificate() throws GeneralSecurityException {
            this.hostnameVerifier = SslUtils.trustAllHostnameVerifier();
            this.sslSocketFactory = SslUtils.trustAllSSLContext().getSocketFactory();
            return this;
        }

        public HostnameVerifier getHostnameVerifier() {
            return this.hostnameVerifier;
        }

        public SSLSocketFactory getSslSocketFactory() {
            return this.sslSocketFactory;
        }

        public Builder setConnectionFactory(ConnectionFactory connectionFactory) {
            this.connectionFactory = connectionFactory;
            return this;
        }

        public Builder setHostnameVerifier(HostnameVerifier hostnameVerifier) {
            this.hostnameVerifier = hostnameVerifier;
            return this;
        }

        public Builder setProxy(Proxy proxy) {
            this.proxy = proxy;
            return this;
        }

        public Builder setSslSocketFactory(SSLSocketFactory sSLSocketFactory) {
            this.sslSocketFactory = sSLSocketFactory;
            return this;
        }

        public Builder trustCertificates(KeyStore keyStore) throws GeneralSecurityException {
            SSLContext sSLContext = SslUtils.getTlsSslContext();
            SslUtils.initSslContext(sSLContext, keyStore, SslUtils.getPkixTrustManagerFactory());
            return this.setSslSocketFactory(sSLContext.getSocketFactory());
        }

        public Builder trustCertificates(KeyStore keyStore, KeyStore keyStore2, String string) throws GeneralSecurityException {
            if (keyStore2 != null && keyStore2.size() > 0) {
                this.isMtls = true;
            }
            SSLContext sSLContext = SslUtils.getTlsSslContext();
            SslUtils.initSslContext(sSLContext, keyStore, SslUtils.getPkixTrustManagerFactory(), keyStore2, string, SslUtils.getDefaultKeyManagerFactory());
            return this.setSslSocketFactory(sSLContext.getSocketFactory());
        }

        public Builder trustCertificatesFromJavaKeyStore(InputStream inputStream, String string) throws GeneralSecurityException, IOException {
            KeyStore keyStore = SecurityUtils.getJavaKeyStore();
            SecurityUtils.loadKeyStore(keyStore, inputStream, string);
            return this.trustCertificates(keyStore);
        }

        public Builder trustCertificatesFromStream(InputStream inputStream) throws GeneralSecurityException, IOException {
            KeyStore keyStore = SecurityUtils.getJavaKeyStore();
            keyStore.load(null, null);
            SecurityUtils.loadKeyStoreFromCertificates(keyStore, SecurityUtils.getX509CertificateFactory(), inputStream);
            return this.trustCertificates(keyStore);
        }
    }

}


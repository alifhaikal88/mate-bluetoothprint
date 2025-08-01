/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.auth.oauth2.ClientParametersAuthentication
 *  com.google.api.client.auth.oauth2.Credential
 *  com.google.api.client.auth.oauth2.Credential$AccessMethod
 *  com.google.api.client.auth.oauth2.Credential$Builder
 *  com.google.api.client.auth.oauth2.CredentialRefreshListener
 *  com.google.api.client.auth.oauth2.TokenResponse
 *  com.google.api.client.googleapis.auth.oauth2.DefaultCredentialProvider
 *  com.google.api.client.googleapis.auth.oauth2.GoogleClientSecrets
 *  com.google.api.client.googleapis.auth.oauth2.GoogleClientSecrets$Details
 *  com.google.api.client.http.HttpExecuteInterceptor
 *  com.google.api.client.http.HttpRequestInitializer
 *  com.google.api.client.json.JsonFactory
 *  com.google.api.client.json.webtoken.JsonWebSignature
 *  com.google.api.client.json.webtoken.JsonWebSignature$Header
 *  com.google.api.client.util.Preconditions
 *  java.io.File
 *  java.io.FileInputStream
 *  java.io.FileReader
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.Reader
 *  java.io.StringReader
 *  java.lang.Class
 *  java.lang.Iterable
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.nio.charset.Charset
 *  java.security.GeneralSecurityException
 *  java.security.NoSuchAlgorithmException
 *  java.security.PrivateKey
 *  java.security.spec.InvalidKeySpecException
 *  java.security.spec.KeySpec
 *  java.security.spec.PKCS8EncodedKeySpec
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.List
 */
package com.google.api.client.googleapis.auth.oauth2;

import com.google.api.client.auth.oauth2.BearerToken;
import com.google.api.client.auth.oauth2.ClientParametersAuthentication;
import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.auth.oauth2.CredentialRefreshListener;
import com.google.api.client.auth.oauth2.TokenRequest;
import com.google.api.client.auth.oauth2.TokenResponse;
import com.google.api.client.googleapis.auth.oauth2.DefaultCredentialProvider;
import com.google.api.client.googleapis.auth.oauth2.GoogleClientSecrets;
import com.google.api.client.googleapis.auth.oauth2.OAuth2Utils;
import com.google.api.client.googleapis.util.Utils;
import com.google.api.client.http.GenericUrl;
import com.google.api.client.http.HttpExecuteInterceptor;
import com.google.api.client.http.HttpRequestInitializer;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.json.GenericJson;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.JsonObjectParser;
import com.google.api.client.json.webtoken.JsonWebSignature;
import com.google.api.client.json.webtoken.JsonWebToken;
import com.google.api.client.util.Clock;
import com.google.api.client.util.Joiner;
import com.google.api.client.util.PemReader;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.SecurityUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class GoogleCredential
extends Credential {
    static final String SERVICE_ACCOUNT_FILE_TYPE = "service_account";
    static final String USER_FILE_TYPE = "authorized_user";
    private static DefaultCredentialProvider defaultCredentialProvider = new DefaultCredentialProvider();
    private String serviceAccountId;
    private PrivateKey serviceAccountPrivateKey;
    private String serviceAccountPrivateKeyId;
    private String serviceAccountProjectId;
    private Collection<String> serviceAccountScopes;
    private String serviceAccountUser;

    public GoogleCredential() {
        this(new Builder());
    }

    protected GoogleCredential(Builder builder) {
        super((Credential.Builder)builder);
        if (builder.serviceAccountPrivateKey == null) {
            boolean bl = builder.serviceAccountId == null && builder.serviceAccountScopes == null && builder.serviceAccountUser == null;
            Preconditions.checkArgument((boolean)bl);
            return;
        }
        this.serviceAccountId = (String)Preconditions.checkNotNull((Object)builder.serviceAccountId);
        this.serviceAccountProjectId = builder.serviceAccountProjectId;
        Object object = builder.serviceAccountScopes == null ? Collections.emptyList() : Collections.unmodifiableCollection(builder.serviceAccountScopes);
        this.serviceAccountScopes = object;
        this.serviceAccountPrivateKey = builder.serviceAccountPrivateKey;
        this.serviceAccountPrivateKeyId = builder.serviceAccountPrivateKeyId;
        this.serviceAccountUser = builder.serviceAccountUser;
    }

    public static GoogleCredential fromStream(InputStream inputStream) throws IOException {
        return GoogleCredential.fromStream(inputStream, Utils.getDefaultTransport(), Utils.getDefaultJsonFactory());
    }

    public static GoogleCredential fromStream(InputStream inputStream, HttpTransport httpTransport, JsonFactory jsonFactory) throws IOException {
        Preconditions.checkNotNull((Object)inputStream);
        Preconditions.checkNotNull((Object)httpTransport);
        Preconditions.checkNotNull((Object)jsonFactory);
        GenericJson genericJson = new JsonObjectParser(jsonFactory).parseAndClose(inputStream, OAuth2Utils.UTF_8, GenericJson.class);
        String string = (String)genericJson.get("type");
        if (string != null) {
            if (USER_FILE_TYPE.equals((Object)string)) {
                return GoogleCredential.fromStreamUser(genericJson, httpTransport, jsonFactory);
            }
            if (SERVICE_ACCOUNT_FILE_TYPE.equals((Object)string)) {
                return GoogleCredential.fromStreamServiceAccount(genericJson, httpTransport, jsonFactory);
            }
            throw new IOException(String.format((String)"Error reading credentials from stream, 'type' value '%s' not recognized. Expecting '%s' or '%s'.", (Object[])new Object[]{string, USER_FILE_TYPE, SERVICE_ACCOUNT_FILE_TYPE}));
        }
        throw new IOException("Error reading credentials from stream, 'type' field not specified.");
    }

    private static GoogleCredential fromStreamServiceAccount(GenericJson genericJson, HttpTransport httpTransport, JsonFactory jsonFactory) throws IOException {
        String string = (String)genericJson.get("client_id");
        String string2 = (String)genericJson.get("client_email");
        String string3 = (String)genericJson.get("private_key");
        String string4 = (String)genericJson.get("private_key_id");
        if (string != null && string2 != null && string3 != null && string4 != null) {
            String string5;
            PrivateKey privateKey = GoogleCredential.privateKeyFromPkcs8(string3);
            List list = Collections.emptyList();
            Builder builder = new Builder().setTransport(httpTransport).setJsonFactory(jsonFactory).setServiceAccountId(string2).setServiceAccountScopes((Collection<String>)list).setServiceAccountPrivateKey(privateKey).setServiceAccountPrivateKeyId(string4);
            String string6 = (String)genericJson.get("token_uri");
            if (string6 != null) {
                builder.setTokenServerEncodedUrl(string6);
            }
            if ((string5 = (String)genericJson.get("project_id")) != null) {
                builder.setServiceAccountProjectId(string5);
            }
            return builder.build();
        }
        throw new IOException("Error reading service account credential from stream, expecting  'client_id', 'client_email', 'private_key' and 'private_key_id'.");
    }

    private static GoogleCredential fromStreamUser(GenericJson genericJson, HttpTransport httpTransport, JsonFactory jsonFactory) throws IOException {
        String string = (String)genericJson.get("client_id");
        String string2 = (String)genericJson.get("client_secret");
        String string3 = (String)genericJson.get("refresh_token");
        if (string != null && string2 != null && string3 != null) {
            Credential credential = new Builder().setClientSecrets(string, string2).setTransport(httpTransport).setJsonFactory(jsonFactory).build();
            credential.setRefreshToken(string3);
            credential.refreshToken();
            return credential;
        }
        throw new IOException("Error reading user credential from stream,  expecting 'client_id', 'client_secret' and 'refresh_token'.");
    }

    public static GoogleCredential getApplicationDefault() throws IOException {
        return GoogleCredential.getApplicationDefault(Utils.getDefaultTransport(), Utils.getDefaultJsonFactory());
    }

    public static GoogleCredential getApplicationDefault(HttpTransport httpTransport, JsonFactory jsonFactory) throws IOException {
        Preconditions.checkNotNull((Object)httpTransport);
        Preconditions.checkNotNull((Object)jsonFactory);
        return defaultCredentialProvider.getDefaultCredential(httpTransport, jsonFactory);
    }

    private static PrivateKey privateKeyFromPkcs8(String string) throws IOException {
        PemReader.Section section = PemReader.readFirstSectionAndClose((Reader)new StringReader(string), "PRIVATE KEY");
        if (section != null) {
            void var3_6;
            PKCS8EncodedKeySpec pKCS8EncodedKeySpec = new PKCS8EncodedKeySpec(section.getBase64DecodedBytes());
            try {
                PrivateKey privateKey = SecurityUtils.getRsaKeyFactory().generatePrivate((KeySpec)pKCS8EncodedKeySpec);
                return privateKey;
            }
            catch (InvalidKeySpecException invalidKeySpecException) {
            }
            catch (NoSuchAlgorithmException noSuchAlgorithmException) {
                // empty catch block
            }
            throw OAuth2Utils.exceptionWithCause(new IOException("Unexpected exception reading PKCS data"), (Throwable)var3_6);
        }
        throw new IOException("Invalid PKCS8 data.");
    }

    public GoogleCredential createDelegated(String string) {
        if (this.serviceAccountPrivateKey == null) {
            return this;
        }
        return this.toBuilder().setServiceAccountUser(string).build();
    }

    public GoogleCredential createScoped(Collection<String> collection) {
        if (this.serviceAccountPrivateKey == null) {
            return this;
        }
        return this.toBuilder().setServiceAccountScopes(collection).build();
    }

    public boolean createScopedRequired() {
        boolean bl;
        block5 : {
            block4 : {
                if (this.serviceAccountPrivateKey == null) {
                    return false;
                }
                Collection<String> collection = this.serviceAccountScopes;
                if (collection == null) break block4;
                boolean bl2 = collection.isEmpty();
                bl = false;
                if (!bl2) break block5;
            }
            bl = true;
        }
        return bl;
    }

    protected TokenResponse executeRefreshToken() throws IOException {
        if (this.serviceAccountPrivateKey == null) {
            return super.executeRefreshToken();
        }
        JsonWebSignature.Header header = new JsonWebSignature.Header();
        header.setAlgorithm("RS256");
        header.setType("JWT");
        header.setKeyId(this.serviceAccountPrivateKeyId);
        JsonWebToken.Payload payload = new JsonWebToken.Payload();
        long l2 = this.getClock().currentTimeMillis();
        payload.setIssuer(this.serviceAccountId);
        payload.setAudience(this.getTokenServerEncodedUrl());
        long l3 = l2 / 1000L;
        payload.setIssuedAtTimeSeconds(l3);
        payload.setExpirationTimeSeconds(l3 + 3600L);
        payload.setSubject(this.serviceAccountUser);
        payload.put("scope", (Object)Joiner.on(' ').join((Iterable<?>)this.serviceAccountScopes));
        try {
            String string = JsonWebSignature.signUsingRsaSha256((PrivateKey)this.serviceAccountPrivateKey, (JsonFactory)this.getJsonFactory(), (JsonWebSignature.Header)header, (JsonWebToken.Payload)payload);
            TokenRequest tokenRequest = new TokenRequest(this.getTransport(), this.getJsonFactory(), new GenericUrl(this.getTokenServerEncodedUrl()), "urn:ietf:params:oauth:grant-type:jwt-bearer");
            tokenRequest.put("assertion", (Object)string);
            TokenResponse tokenResponse = tokenRequest.execute();
            return tokenResponse;
        }
        catch (GeneralSecurityException generalSecurityException) {
            IOException iOException = new IOException();
            iOException.initCause((Throwable)generalSecurityException);
            throw iOException;
        }
    }

    public final String getServiceAccountId() {
        return this.serviceAccountId;
    }

    public final PrivateKey getServiceAccountPrivateKey() {
        return this.serviceAccountPrivateKey;
    }

    public final String getServiceAccountPrivateKeyId() {
        return this.serviceAccountPrivateKeyId;
    }

    public final String getServiceAccountProjectId() {
        return this.serviceAccountProjectId;
    }

    public final Collection<String> getServiceAccountScopes() {
        return this.serviceAccountScopes;
    }

    public final String getServiceAccountScopesAsString() {
        if (this.serviceAccountScopes == null) {
            return null;
        }
        return Joiner.on(' ').join((Iterable<?>)this.serviceAccountScopes);
    }

    public final String getServiceAccountUser() {
        return this.serviceAccountUser;
    }

    public GoogleCredential setAccessToken(String string) {
        return (GoogleCredential)super.setAccessToken(string);
    }

    public GoogleCredential setExpirationTimeMilliseconds(Long l2) {
        return (GoogleCredential)super.setExpirationTimeMilliseconds(l2);
    }

    public GoogleCredential setExpiresInSeconds(Long l2) {
        return (GoogleCredential)super.setExpiresInSeconds(l2);
    }

    public GoogleCredential setFromTokenResponse(TokenResponse tokenResponse) {
        return (GoogleCredential)super.setFromTokenResponse(tokenResponse);
    }

    public GoogleCredential setRefreshToken(String string) {
        if (string != null) {
            boolean bl = this.getJsonFactory() != null && this.getTransport() != null && this.getClientAuthentication() != null;
            Preconditions.checkArgument((boolean)bl, (Object)"Please use the Builder and call setJsonFactory, setTransport and setClientSecrets");
        }
        return (GoogleCredential)super.setRefreshToken(string);
    }

    public Builder toBuilder() {
        Credential.Builder builder = new Builder().setServiceAccountPrivateKey(this.serviceAccountPrivateKey).setServiceAccountPrivateKeyId(this.serviceAccountPrivateKeyId).setServiceAccountId(this.serviceAccountId).setServiceAccountProjectId(this.serviceAccountProjectId).setServiceAccountUser(this.serviceAccountUser).setServiceAccountScopes(this.serviceAccountScopes).setTokenServerEncodedUrl(this.getTokenServerEncodedUrl()).setTransport(this.getTransport()).setJsonFactory(this.getJsonFactory()).setClock(this.getClock());
        builder.setClientAuthentication(this.getClientAuthentication());
        return builder;
    }

    public static class Builder
    extends Credential.Builder {
        String serviceAccountId;
        PrivateKey serviceAccountPrivateKey;
        String serviceAccountPrivateKeyId;
        String serviceAccountProjectId;
        Collection<String> serviceAccountScopes;
        String serviceAccountUser;

        public Builder() {
            super(BearerToken.authorizationHeaderAccessMethod());
            this.setTokenServerEncodedUrl("https://oauth2.googleapis.com/token");
        }

        public Builder addRefreshListener(CredentialRefreshListener credentialRefreshListener) {
            return (Builder)super.addRefreshListener(credentialRefreshListener);
        }

        public GoogleCredential build() {
            return new GoogleCredential(this);
        }

        public final String getServiceAccountId() {
            return this.serviceAccountId;
        }

        public final PrivateKey getServiceAccountPrivateKey() {
            return this.serviceAccountPrivateKey;
        }

        public final String getServiceAccountPrivateKeyId() {
            return this.serviceAccountPrivateKeyId;
        }

        public final String getServiceAccountProjectId() {
            return this.serviceAccountProjectId;
        }

        public final Collection<String> getServiceAccountScopes() {
            return this.serviceAccountScopes;
        }

        public final String getServiceAccountUser() {
            return this.serviceAccountUser;
        }

        public Builder setClientAuthentication(HttpExecuteInterceptor httpExecuteInterceptor) {
            return (Builder)super.setClientAuthentication(httpExecuteInterceptor);
        }

        public Builder setClientSecrets(GoogleClientSecrets googleClientSecrets) {
            GoogleClientSecrets.Details details = googleClientSecrets.getDetails();
            this.setClientAuthentication((HttpExecuteInterceptor)new ClientParametersAuthentication(details.getClientId(), details.getClientSecret()));
            return this;
        }

        public Builder setClientSecrets(String string, String string2) {
            this.setClientAuthentication((HttpExecuteInterceptor)new ClientParametersAuthentication(string, string2));
            return this;
        }

        public Builder setClock(Clock clock) {
            return (Builder)super.setClock(clock);
        }

        public Builder setJsonFactory(JsonFactory jsonFactory) {
            return (Builder)super.setJsonFactory(jsonFactory);
        }

        public Builder setRefreshListeners(Collection<CredentialRefreshListener> collection) {
            return (Builder)super.setRefreshListeners(collection);
        }

        public Builder setRequestInitializer(HttpRequestInitializer httpRequestInitializer) {
            return (Builder)super.setRequestInitializer(httpRequestInitializer);
        }

        public Builder setServiceAccountId(String string) {
            this.serviceAccountId = string;
            return this;
        }

        public Builder setServiceAccountPrivateKey(PrivateKey privateKey) {
            this.serviceAccountPrivateKey = privateKey;
            return this;
        }

        public Builder setServiceAccountPrivateKeyFromP12File(File file) throws GeneralSecurityException, IOException {
            this.setServiceAccountPrivateKeyFromP12File((InputStream)new FileInputStream(file));
            return this;
        }

        public Builder setServiceAccountPrivateKeyFromP12File(InputStream inputStream) throws GeneralSecurityException, IOException {
            this.serviceAccountPrivateKey = SecurityUtils.loadPrivateKeyFromKeyStore(SecurityUtils.getPkcs12KeyStore(), inputStream, "notasecret", "privatekey", "notasecret");
            return this;
        }

        public Builder setServiceAccountPrivateKeyFromPemFile(File file) throws GeneralSecurityException, IOException {
            byte[] arrby = PemReader.readFirstSectionAndClose((Reader)new FileReader(file), "PRIVATE KEY").getBase64DecodedBytes();
            this.serviceAccountPrivateKey = SecurityUtils.getRsaKeyFactory().generatePrivate((KeySpec)new PKCS8EncodedKeySpec(arrby));
            return this;
        }

        public Builder setServiceAccountPrivateKeyId(String string) {
            this.serviceAccountPrivateKeyId = string;
            return this;
        }

        public Builder setServiceAccountProjectId(String string) {
            this.serviceAccountProjectId = string;
            return this;
        }

        public Builder setServiceAccountScopes(Collection<String> collection) {
            this.serviceAccountScopes = collection;
            return this;
        }

        public Builder setServiceAccountUser(String string) {
            this.serviceAccountUser = string;
            return this;
        }

        public Builder setTokenServerEncodedUrl(String string) {
            return (Builder)super.setTokenServerEncodedUrl(string);
        }

        public Builder setTokenServerUrl(GenericUrl genericUrl) {
            return (Builder)super.setTokenServerUrl(genericUrl);
        }

        public Builder setTransport(HttpTransport httpTransport) {
            return (Builder)super.setTransport(httpTransport);
        }
    }

}


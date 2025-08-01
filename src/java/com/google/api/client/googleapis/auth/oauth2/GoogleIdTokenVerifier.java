/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.auth.openidconnect.IdToken
 *  com.google.api.client.auth.openidconnect.IdTokenVerifier
 *  com.google.api.client.auth.openidconnect.IdTokenVerifier$Builder
 *  com.google.api.client.googleapis.auth.oauth2.GoogleIdToken
 *  com.google.api.client.http.HttpTransport
 *  com.google.api.client.json.JsonFactory
 *  com.google.api.client.util.Clock
 *  com.google.api.client.util.Preconditions
 *  java.io.IOException
 *  java.lang.Deprecated
 *  java.lang.Object
 *  java.lang.String
 *  java.security.GeneralSecurityException
 *  java.security.PublicKey
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Iterator
 *  java.util.List
 */
package com.google.api.client.googleapis.auth.oauth2;

import com.google.api.client.auth.openidconnect.IdToken;
import com.google.api.client.auth.openidconnect.IdTokenVerifier;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import com.google.api.client.googleapis.auth.oauth2.GooglePublicKeysManager;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.util.Clock;
import com.google.api.client.util.Preconditions;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.PublicKey;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class GoogleIdTokenVerifier
extends IdTokenVerifier {
    private final GooglePublicKeysManager publicKeys;

    protected GoogleIdTokenVerifier(Builder builder) {
        super((IdTokenVerifier.Builder)builder);
        this.publicKeys = builder.publicKeys;
    }

    public GoogleIdTokenVerifier(GooglePublicKeysManager googlePublicKeysManager) {
        this(new Builder(googlePublicKeysManager));
    }

    public GoogleIdTokenVerifier(HttpTransport httpTransport, JsonFactory jsonFactory) {
        this(new Builder(httpTransport, jsonFactory));
    }

    @Deprecated
    public final long getExpirationTimeMilliseconds() {
        return this.publicKeys.getExpirationTimeMilliseconds();
    }

    public final JsonFactory getJsonFactory() {
        return this.publicKeys.getJsonFactory();
    }

    @Deprecated
    public final String getPublicCertsEncodedUrl() {
        return this.publicKeys.getPublicCertsEncodedUrl();
    }

    @Deprecated
    public final List<PublicKey> getPublicKeys() throws GeneralSecurityException, IOException {
        return this.publicKeys.getPublicKeys();
    }

    public final GooglePublicKeysManager getPublicKeysManager() {
        return this.publicKeys;
    }

    public final HttpTransport getTransport() {
        return this.publicKeys.getTransport();
    }

    @Deprecated
    public GoogleIdTokenVerifier loadPublicCerts() throws GeneralSecurityException, IOException {
        this.publicKeys.refresh();
        return this;
    }

    public GoogleIdToken verify(String string) throws GeneralSecurityException, IOException {
        GoogleIdToken googleIdToken = GoogleIdToken.parse((JsonFactory)this.getJsonFactory(), (String)string);
        if (this.verify(googleIdToken)) {
            return googleIdToken;
        }
        return null;
    }

    public boolean verify(GoogleIdToken googleIdToken) throws GeneralSecurityException, IOException {
        if (!super.verify((IdToken)googleIdToken)) {
            return false;
        }
        Iterator iterator = this.publicKeys.getPublicKeys().iterator();
        while (iterator.hasNext()) {
            if (!googleIdToken.verifySignature((PublicKey)iterator.next())) continue;
            return true;
        }
        return false;
    }

    public static class Builder
    extends IdTokenVerifier.Builder {
        GooglePublicKeysManager publicKeys;

        public Builder(GooglePublicKeysManager googlePublicKeysManager) {
            this.publicKeys = (GooglePublicKeysManager)Preconditions.checkNotNull((Object)googlePublicKeysManager);
            this.setIssuers((Collection)Arrays.asList((Object[])new String[]{"accounts.google.com", "https://accounts.google.com"}));
        }

        public Builder(HttpTransport httpTransport, JsonFactory jsonFactory) {
            this(new GooglePublicKeysManager(httpTransport, jsonFactory));
        }

        public GoogleIdTokenVerifier build() {
            return new GoogleIdTokenVerifier(this);
        }

        public final JsonFactory getJsonFactory() {
            return this.publicKeys.getJsonFactory();
        }

        public final GooglePublicKeysManager getPublicCerts() {
            return this.publicKeys;
        }

        @Deprecated
        public final String getPublicCertsEncodedUrl() {
            return this.publicKeys.getPublicCertsEncodedUrl();
        }

        public final HttpTransport getTransport() {
            return this.publicKeys.getTransport();
        }

        public Builder setAcceptableTimeSkewSeconds(long l2) {
            return (Builder)super.setAcceptableTimeSkewSeconds(l2);
        }

        public Builder setAudience(Collection<String> collection) {
            return (Builder)super.setAudience(collection);
        }

        public Builder setClock(Clock clock) {
            return (Builder)super.setClock(clock);
        }

        public Builder setIssuer(String string) {
            return (Builder)super.setIssuer(string);
        }

        public Builder setIssuers(Collection<String> collection) {
            return (Builder)super.setIssuers(collection);
        }

        @Deprecated
        public Builder setPublicCertsEncodedUrl(String string) {
            this.publicKeys = new GooglePublicKeysManager.Builder(this.getTransport(), this.getJsonFactory()).setPublicCertsEncodedUrl(string).setClock(this.publicKeys.getClock()).build();
            return this;
        }
    }

}


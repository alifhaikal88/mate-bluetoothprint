/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.json.JsonFactory
 *  com.google.api.client.json.webtoken.JsonWebSignature
 *  com.google.api.client.json.webtoken.JsonWebSignature$Header
 *  com.google.api.client.json.webtoken.JsonWebSignature$Parser
 *  java.io.IOException
 *  java.lang.Boolean
 *  java.lang.Class
 *  java.lang.CloneNotSupportedException
 *  java.lang.Deprecated
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.security.GeneralSecurityException
 *  java.util.List
 */
package com.google.api.client.googleapis.auth.oauth2;

import com.google.api.client.auth.openidconnect.IdToken;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier;
import com.google.api.client.json.GenericJson;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.webtoken.JsonWebSignature;
import com.google.api.client.json.webtoken.JsonWebToken;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.List;

public class GoogleIdToken
extends IdToken {
    public GoogleIdToken(JsonWebSignature.Header header, Payload payload, byte[] arrby, byte[] arrby2) {
        super(header, payload, arrby, arrby2);
    }

    public static GoogleIdToken parse(JsonFactory jsonFactory, String string) throws IOException {
        JsonWebSignature jsonWebSignature = JsonWebSignature.parser((JsonFactory)jsonFactory).setPayloadClass(Payload.class).parse(string);
        return new GoogleIdToken(jsonWebSignature.getHeader(), (Payload)jsonWebSignature.getPayload(), jsonWebSignature.getSignatureBytes(), jsonWebSignature.getSignedContentBytes());
    }

    @Override
    public Payload getPayload() {
        return (Payload)super.getPayload();
    }

    public boolean verify(GoogleIdTokenVerifier googleIdTokenVerifier) throws GeneralSecurityException, IOException {
        return googleIdTokenVerifier.verify(this);
    }

    public static class Payload
    extends IdToken.Payload {
        @Key(value="email")
        private String email;
        @Key(value="email_verified")
        private Object emailVerified;
        @Key(value="hd")
        private String hostedDomain;

        @Override
        public Payload clone() {
            return (Payload)super.clone();
        }

        public String getEmail() {
            return this.email;
        }

        public Boolean getEmailVerified() {
            Object object = this.emailVerified;
            if (object == null) {
                return null;
            }
            if (object instanceof Boolean) {
                return (Boolean)object;
            }
            return Boolean.valueOf((String)((String)object));
        }

        public String getHostedDomain() {
            return this.hostedDomain;
        }

        @Deprecated
        public String getIssuee() {
            return this.getAuthorizedParty();
        }

        @Deprecated
        public String getUserId() {
            return this.getSubject();
        }

        @Override
        public Payload set(String string, Object object) {
            return (Payload)super.set(string, object);
        }

        @Override
        public Payload setAccessTokenHash(String string) {
            return (Payload)super.setAccessTokenHash(string);
        }

        @Override
        public Payload setAudience(Object object) {
            return (Payload)super.setAudience(object);
        }

        @Override
        public Payload setAuthorizationTimeSeconds(Long l2) {
            return (Payload)super.setAuthorizationTimeSeconds(l2);
        }

        @Override
        public Payload setAuthorizedParty(String string) {
            return (Payload)super.setAuthorizedParty(string);
        }

        @Override
        public Payload setClassReference(String string) {
            return (Payload)super.setClassReference(string);
        }

        public Payload setEmail(String string) {
            this.email = string;
            return this;
        }

        public Payload setEmailVerified(Boolean bl) {
            this.emailVerified = bl;
            return this;
        }

        @Override
        public Payload setExpirationTimeSeconds(Long l2) {
            return (Payload)super.setExpirationTimeSeconds(l2);
        }

        public Payload setHostedDomain(String string) {
            this.hostedDomain = string;
            return this;
        }

        @Override
        public Payload setIssuedAtTimeSeconds(Long l2) {
            return (Payload)super.setIssuedAtTimeSeconds(l2);
        }

        @Deprecated
        public Payload setIssuee(String string) {
            return this.setAuthorizedParty(string);
        }

        @Override
        public Payload setIssuer(String string) {
            return (Payload)super.setIssuer(string);
        }

        @Override
        public Payload setJwtId(String string) {
            return (Payload)super.setJwtId(string);
        }

        @Override
        public Payload setMethodsReferences(List<String> list) {
            return (Payload)super.setMethodsReferences(list);
        }

        @Override
        public Payload setNonce(String string) {
            return (Payload)super.setNonce(string);
        }

        @Override
        public Payload setNotBeforeTimeSeconds(Long l2) {
            return (Payload)super.setNotBeforeTimeSeconds(l2);
        }

        @Override
        public Payload setSubject(String string) {
            return (Payload)super.setSubject(string);
        }

        @Override
        public Payload setType(String string) {
            return (Payload)super.setType(string);
        }

        @Deprecated
        public Payload setUserId(String string) {
            return this.setSubject(string);
        }
    }

}


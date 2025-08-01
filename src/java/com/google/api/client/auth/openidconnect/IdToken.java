/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.json.JsonFactory
 *  com.google.api.client.json.webtoken.JsonWebSignature
 *  com.google.api.client.json.webtoken.JsonWebSignature$Header
 *  com.google.api.client.json.webtoken.JsonWebSignature$Parser
 *  java.io.IOException
 *  java.lang.Class
 *  java.lang.CloneNotSupportedException
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.List
 */
package com.google.api.client.auth.openidconnect;

import com.google.api.client.json.GenericJson;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.webtoken.JsonWebSignature;
import com.google.api.client.json.webtoken.JsonWebToken;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class IdToken
extends JsonWebSignature {
    public IdToken(JsonWebSignature.Header header, Payload payload, byte[] arrby, byte[] arrby2) {
        super(header, (JsonWebToken.Payload)payload, arrby, arrby2);
    }

    public static IdToken parse(JsonFactory jsonFactory, String string) throws IOException {
        JsonWebSignature jsonWebSignature = JsonWebSignature.parser((JsonFactory)jsonFactory).setPayloadClass(Payload.class).parse(string);
        return new IdToken(jsonWebSignature.getHeader(), (Payload)jsonWebSignature.getPayload(), jsonWebSignature.getSignatureBytes(), jsonWebSignature.getSignedContentBytes());
    }

    public Payload getPayload() {
        return (Payload)super.getPayload();
    }

    public final boolean verifyAudience(Collection<String> collection) {
        List<String> list = this.getPayload().getAudienceAsList();
        if (list.isEmpty()) {
            return false;
        }
        return collection.containsAll(list);
    }

    public final boolean verifyExpirationTime(long l2, long l3) {
        return l2 <= 1000L * (l3 + this.getPayload().getExpirationTimeSeconds());
    }

    public final boolean verifyIssuedAtTime(long l2, long l3) {
        return l2 >= 1000L * (this.getPayload().getIssuedAtTimeSeconds() - l3);
    }

    public final boolean verifyIssuer(String string) {
        return this.verifyIssuer((Collection<String>)Collections.singleton((Object)string));
    }

    public final boolean verifyIssuer(Collection<String> collection) {
        return collection.contains((Object)this.getPayload().getIssuer());
    }

    public final boolean verifyTime(long l2, long l3) {
        return this.verifyExpirationTime(l2, l3) && this.verifyIssuedAtTime(l2, l3);
    }

    public static class Payload
    extends JsonWebToken.Payload {
        @Key(value="at_hash")
        private String accessTokenHash;
        @Key(value="auth_time")
        private Long authorizationTimeSeconds;
        @Key(value="azp")
        private String authorizedParty;
        @Key(value="acr")
        private String classReference;
        @Key(value="amr")
        private List<String> methodsReferences;
        @Key
        private String nonce;

        @Override
        public Payload clone() {
            return (Payload)super.clone();
        }

        public final String getAccessTokenHash() {
            return this.accessTokenHash;
        }

        public final Long getAuthorizationTimeSeconds() {
            return this.authorizationTimeSeconds;
        }

        public final String getAuthorizedParty() {
            return this.authorizedParty;
        }

        public final String getClassReference() {
            return this.classReference;
        }

        public final List<String> getMethodsReferences() {
            return this.methodsReferences;
        }

        public final String getNonce() {
            return this.nonce;
        }

        @Override
        public Payload set(String string, Object object) {
            return (Payload)super.set(string, object);
        }

        public Payload setAccessTokenHash(String string) {
            this.accessTokenHash = string;
            return this;
        }

        @Override
        public Payload setAudience(Object object) {
            return (Payload)super.setAudience(object);
        }

        public Payload setAuthorizationTimeSeconds(Long l2) {
            this.authorizationTimeSeconds = l2;
            return this;
        }

        public Payload setAuthorizedParty(String string) {
            this.authorizedParty = string;
            return this;
        }

        public Payload setClassReference(String string) {
            this.classReference = string;
            return this;
        }

        @Override
        public Payload setExpirationTimeSeconds(Long l2) {
            return (Payload)super.setExpirationTimeSeconds(l2);
        }

        @Override
        public Payload setIssuedAtTimeSeconds(Long l2) {
            return (Payload)super.setIssuedAtTimeSeconds(l2);
        }

        @Override
        public Payload setIssuer(String string) {
            return (Payload)super.setIssuer(string);
        }

        @Override
        public Payload setJwtId(String string) {
            return (Payload)super.setJwtId(string);
        }

        public Payload setMethodsReferences(List<String> list) {
            this.methodsReferences = list;
            return this;
        }

        public Payload setNonce(String string) {
            this.nonce = string;
            return this;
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
    }

}


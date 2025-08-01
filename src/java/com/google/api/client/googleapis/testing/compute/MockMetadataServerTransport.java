/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.IOException
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.google.api.client.googleapis.testing.compute;

import com.google.api.client.googleapis.auth.oauth2.OAuth2Utils;
import com.google.api.client.http.LowLevelHttpRequest;
import com.google.api.client.http.LowLevelHttpResponse;
import com.google.api.client.json.GenericJson;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.jackson2.JacksonFactory;
import com.google.api.client.testing.http.MockHttpTransport;
import com.google.api.client.testing.http.MockLowLevelHttpRequest;
import com.google.api.client.testing.http.MockLowLevelHttpResponse;
import java.io.IOException;

public class MockMetadataServerTransport
extends MockHttpTransport {
    static final JsonFactory JSON_FACTORY;
    private static final String METADATA_SERVER_URL;
    private static final String METADATA_TOKEN_SERVER_URL;
    String accessToken;
    Integer tokenRequestStatusCode;

    static {
        String string2;
        METADATA_SERVER_URL = string2 = OAuth2Utils.getMetadataServerUrl();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append("/computeMetadata/v1/instance/service-accounts/default/token");
        METADATA_TOKEN_SERVER_URL = stringBuilder.toString();
        JSON_FACTORY = new JacksonFactory();
    }

    public MockMetadataServerTransport(String string2) {
        this.accessToken = string2;
    }

    @Override
    public LowLevelHttpRequest buildRequest(String string2, String string3) throws IOException {
        if (string3.equals((Object)METADATA_TOKEN_SERVER_URL)) {
            return new MockLowLevelHttpRequest(string3){

                @Override
                public LowLevelHttpResponse execute() throws IOException {
                    if (MockMetadataServerTransport.this.tokenRequestStatusCode != null) {
                        return new MockLowLevelHttpResponse().setStatusCode(MockMetadataServerTransport.this.tokenRequestStatusCode).setContent("Token Fetch Error");
                    }
                    if ("Google".equals((Object)this.getFirstHeaderValue("Metadata-Flavor"))) {
                        GenericJson genericJson = new GenericJson();
                        genericJson.setFactory(MockMetadataServerTransport.JSON_FACTORY);
                        genericJson.put("access_token", (Object)MockMetadataServerTransport.this.accessToken);
                        genericJson.put("expires_in", (Object)3600000);
                        genericJson.put("token_type", (Object)"Bearer");
                        String string2 = genericJson.toPrettyString();
                        return new MockLowLevelHttpResponse().setContentType("application/json; charset=UTF-8").setContent(string2);
                    }
                    throw new IOException("Metadata request header not found.");
                }
            };
        }
        if (string3.equals((Object)METADATA_SERVER_URL)) {
            return new MockLowLevelHttpRequest(string3){

                @Override
                public LowLevelHttpResponse execute() {
                    MockLowLevelHttpResponse mockLowLevelHttpResponse = new MockLowLevelHttpResponse();
                    mockLowLevelHttpResponse.addHeader("Metadata-Flavor", "Google");
                    return mockLowLevelHttpResponse;
                }
            };
        }
        return super.buildRequest(string2, string3);
    }

    public void setTokenRequestStatusCode(Integer n2) {
        this.tokenRequestStatusCode = n2;
    }

}


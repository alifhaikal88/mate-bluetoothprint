/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.http.LowLevelHttpRequest
 *  com.google.api.client.testing.http.MockLowLevelHttpRequest
 *  com.google.api.client.testing.http.MockLowLevelHttpResponse
 *  com.google.api.client.util.Preconditions
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collections
 *  java.util.Set
 */
package com.google.api.client.testing.http;

import com.google.api.client.http.HttpTransport;
import com.google.api.client.http.LowLevelHttpRequest;
import com.google.api.client.testing.http.MockLowLevelHttpRequest;
import com.google.api.client.testing.http.MockLowLevelHttpResponse;
import com.google.api.client.util.Preconditions;
import java.io.IOException;
import java.util.Collections;
import java.util.Set;

public class MockHttpTransport
extends HttpTransport {
    private MockLowLevelHttpRequest lowLevelHttpRequest;
    private MockLowLevelHttpResponse lowLevelHttpResponse;
    private Set<String> supportedMethods;

    public MockHttpTransport() {
    }

    protected MockHttpTransport(Builder builder) {
        this.supportedMethods = builder.supportedMethods;
        this.lowLevelHttpRequest = builder.lowLevelHttpRequest;
        this.lowLevelHttpResponse = builder.lowLevelHttpResponse;
    }

    @Override
    public LowLevelHttpRequest buildRequest(String string, String string2) throws IOException {
        MockLowLevelHttpRequest mockLowLevelHttpRequest;
        Preconditions.checkArgument((boolean)this.supportsMethod(string), (String)"HTTP method %s not supported", (Object[])new Object[]{string});
        MockLowLevelHttpRequest mockLowLevelHttpRequest2 = this.lowLevelHttpRequest;
        if (mockLowLevelHttpRequest2 != null) {
            return mockLowLevelHttpRequest2;
        }
        this.lowLevelHttpRequest = mockLowLevelHttpRequest = new MockLowLevelHttpRequest(string2);
        MockLowLevelHttpResponse mockLowLevelHttpResponse = this.lowLevelHttpResponse;
        if (mockLowLevelHttpResponse != null) {
            mockLowLevelHttpRequest.setResponse(mockLowLevelHttpResponse);
        }
        return this.lowLevelHttpRequest;
    }

    public final MockLowLevelHttpRequest getLowLevelHttpRequest() {
        return this.lowLevelHttpRequest;
    }

    public final Set<String> getSupportedMethods() {
        Set<String> set = this.supportedMethods;
        if (set == null) {
            return null;
        }
        return Collections.unmodifiableSet(set);
    }

    @Override
    public boolean supportsMethod(String string) throws IOException {
        Set<String> set = this.supportedMethods;
        return set == null || set.contains((Object)string);
        {
        }
    }

    public static class Builder {
        MockLowLevelHttpRequest lowLevelHttpRequest;
        MockLowLevelHttpResponse lowLevelHttpResponse;
        Set<String> supportedMethods;

        public MockHttpTransport build() {
            return new MockHttpTransport(this);
        }

        public final MockLowLevelHttpRequest getLowLevelHttpRequest() {
            return this.lowLevelHttpRequest;
        }

        MockLowLevelHttpResponse getLowLevelHttpResponse() {
            return this.lowLevelHttpResponse;
        }

        public final Set<String> getSupportedMethods() {
            return this.supportedMethods;
        }

        public final Builder setLowLevelHttpRequest(MockLowLevelHttpRequest mockLowLevelHttpRequest) {
            boolean bl = this.lowLevelHttpResponse == null;
            Preconditions.checkState((boolean)bl, (Object)"Cannnot set a low level HTTP request when a low level HTTP response has been set.");
            this.lowLevelHttpRequest = mockLowLevelHttpRequest;
            return this;
        }

        public final Builder setLowLevelHttpResponse(MockLowLevelHttpResponse mockLowLevelHttpResponse) {
            boolean bl = this.lowLevelHttpRequest == null;
            Preconditions.checkState((boolean)bl, (Object)"Cannot set a low level HTTP response when a low level HTTP request has been set.");
            this.lowLevelHttpResponse = mockLowLevelHttpResponse;
            return this;
        }

        public final Builder setSupportedMethods(Set<String> set) {
            this.supportedMethods = set;
            return this;
        }
    }

}


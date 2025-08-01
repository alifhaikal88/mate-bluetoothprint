/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.http.HttpRequest
 *  com.google.api.client.http.HttpResponse
 *  com.google.api.client.json.JsonFactory
 *  com.google.api.client.testing.http.HttpTesting
 *  com.google.api.client.testing.http.MockHttpTransport
 *  com.google.api.client.testing.http.MockHttpTransport$Builder
 *  com.google.api.client.testing.http.MockLowLevelHttpResponse
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 */
package com.google.api.client.googleapis.testing.json;

import com.google.api.client.googleapis.json.GoogleJsonResponseException;
import com.google.api.client.http.GenericUrl;
import com.google.api.client.http.HttpRequest;
import com.google.api.client.http.HttpRequestFactory;
import com.google.api.client.http.HttpResponse;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.testing.http.HttpTesting;
import com.google.api.client.testing.http.MockHttpTransport;
import com.google.api.client.testing.http.MockLowLevelHttpResponse;
import java.io.IOException;

public final class GoogleJsonResponseExceptionFactoryTesting {
    public static GoogleJsonResponseException newMock(JsonFactory jsonFactory, int n2, String string) throws IOException {
        MockLowLevelHttpResponse mockLowLevelHttpResponse = new MockLowLevelHttpResponse().setStatusCode(n2).setReasonPhrase(string);
        HttpRequest httpRequest = new MockHttpTransport.Builder().setLowLevelHttpResponse(mockLowLevelHttpResponse).build().createRequestFactory().buildGetRequest(HttpTesting.SIMPLE_GENERIC_URL);
        httpRequest.setThrowExceptionOnExecuteError(false);
        return GoogleJsonResponseException.from(jsonFactory, httpRequest.execute());
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.ByteArrayInputStream
 *  java.io.ByteArrayOutputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.nio.charset.Charset
 *  java.nio.charset.StandardCharsets
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Locale
 *  java.util.Map
 *  java.util.zip.GZIPInputStream
 */
package com.google.api.client.testing.http;

import com.google.api.client.http.HttpMediaType;
import com.google.api.client.http.LowLevelHttpRequest;
import com.google.api.client.http.LowLevelHttpResponse;
import com.google.api.client.testing.http.MockLowLevelHttpResponse;
import com.google.api.client.util.IOUtils;
import com.google.api.client.util.StreamingContent;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.zip.GZIPInputStream;

public class MockLowLevelHttpRequest
extends LowLevelHttpRequest {
    private final Map<String, List<String>> headersMap = new HashMap();
    private MockLowLevelHttpResponse response = new MockLowLevelHttpResponse();
    private String url;

    public MockLowLevelHttpRequest() {
    }

    public MockLowLevelHttpRequest(String string2) {
        this.url = string2;
    }

    @Override
    public void addHeader(String string2, String string3) throws IOException {
        String string4 = string2.toLowerCase(Locale.US);
        List list = (List)this.headersMap.get((Object)string4);
        if (list == null) {
            list = new ArrayList();
            this.headersMap.put((Object)string4, (Object)list);
        }
        list.add((Object)string3);
    }

    @Override
    public LowLevelHttpResponse execute() throws IOException {
        return this.response;
    }

    public String getContentAsString() throws IOException {
        String string2;
        HttpMediaType httpMediaType;
        if (this.getStreamingContent() == null) {
            return "";
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.getStreamingContent().writeTo((OutputStream)byteArrayOutputStream);
        String string3 = this.getContentEncoding();
        if (string3 != null && string3.contains((CharSequence)"gzip")) {
            GZIPInputStream gZIPInputStream = new GZIPInputStream((InputStream)new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
            byteArrayOutputStream = new ByteArrayOutputStream();
            IOUtils.copy((InputStream)gZIPInputStream, (OutputStream)byteArrayOutputStream);
        }
        Charset charset = (httpMediaType = (string2 = this.getContentType()) != null ? new HttpMediaType(string2) : null) != null && httpMediaType.getCharsetParameter() != null ? httpMediaType.getCharsetParameter() : StandardCharsets.ISO_8859_1;
        return byteArrayOutputStream.toString(charset.name());
    }

    public String getFirstHeaderValue(String string2) {
        List list = (List)this.headersMap.get((Object)string2.toLowerCase(Locale.US));
        if (list == null) {
            return null;
        }
        return (String)list.get(0);
    }

    public List<String> getHeaderValues(String string2) {
        List list = (List)this.headersMap.get((Object)string2.toLowerCase(Locale.US));
        if (list == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList((List)list);
    }

    public Map<String, List<String>> getHeaders() {
        return Collections.unmodifiableMap(this.headersMap);
    }

    public MockLowLevelHttpResponse getResponse() {
        return this.response;
    }

    public String getUrl() {
        return this.url;
    }

    public MockLowLevelHttpRequest setResponse(MockLowLevelHttpResponse mockLowLevelHttpResponse) {
        this.response = mockLowLevelHttpResponse;
        return this;
    }

    public MockLowLevelHttpRequest setUrl(String string2) {
        this.url = string2;
        return this;
    }
}


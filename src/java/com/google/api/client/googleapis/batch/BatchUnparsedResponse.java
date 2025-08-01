/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.ByteArrayInputStream
 *  java.io.ByteArrayOutputStream
 *  java.io.FilterInputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.Class
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Void
 *  java.nio.charset.Charset
 *  java.util.ArrayList
 *  java.util.List
 */
package com.google.api.client.googleapis.batch;

import com.google.api.client.googleapis.batch.BatchCallback;
import com.google.api.client.googleapis.batch.BatchRequest;
import com.google.api.client.http.BackOffPolicy;
import com.google.api.client.http.GenericUrl;
import com.google.api.client.http.HttpContent;
import com.google.api.client.http.HttpHeaders;
import com.google.api.client.http.HttpRequest;
import com.google.api.client.http.HttpRequestFactory;
import com.google.api.client.http.HttpResponse;
import com.google.api.client.http.HttpStatusCodes;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.http.HttpUnsuccessfulResponseHandler;
import com.google.api.client.http.LowLevelHttpRequest;
import com.google.api.client.http.LowLevelHttpResponse;
import com.google.api.client.util.ByteStreams;
import com.google.api.client.util.ObjectParser;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

final class BatchUnparsedResponse {
    boolean backOffRequired;
    private final String boundary;
    private int contentId = 0;
    boolean hasNext = true;
    private final InputStream inputStream;
    private final List<BatchRequest.RequestInfo<?, ?>> requestInfos;
    private final boolean retryAllowed;
    List<BatchRequest.RequestInfo<?, ?>> unsuccessfulRequestInfos = new ArrayList();

    BatchUnparsedResponse(InputStream inputStream, String string2, List<BatchRequest.RequestInfo<?, ?>> list, boolean bl) throws IOException {
        this.boundary = string2;
        this.requestInfos = list;
        this.retryAllowed = bl;
        this.inputStream = inputStream;
        this.checkForFinalBoundary(this.readLine());
    }

    private void checkForFinalBoundary(String string2) throws IOException {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.boundary);
        stringBuilder.append("--");
        if (string2.equals((Object)stringBuilder.toString())) {
            this.hasNext = false;
            this.inputStream.close();
        }
    }

    private HttpResponse getFakeResponse(int n2, InputStream inputStream, List<String> list, List<String> list2) throws IOException {
        HttpRequest httpRequest = new FakeResponseHttpTransport(n2, inputStream, list, list2).createRequestFactory().buildPostRequest(new GenericUrl("http://google.com/"), null);
        httpRequest.setLoggingEnabled(false);
        httpRequest.setThrowExceptionOnExecuteError(false);
        return httpRequest.execute();
    }

    private <A, T, E> A getParsedDataClass(Class<A> class_, HttpResponse httpResponse, BatchRequest.RequestInfo<T, E> requestInfo) throws IOException {
        if (class_ == Void.class) {
            return null;
        }
        return requestInfo.request.getParser().parseAndClose(httpResponse.getContent(), httpResponse.getContentCharset(), class_);
    }

    private <T, E> void parseAndCallback(BatchRequest.RequestInfo<T, E> requestInfo, int n2, HttpResponse httpResponse) throws IOException {
        BatchCallback batchCallback = requestInfo.callback;
        HttpHeaders httpHeaders = httpResponse.getHeaders();
        HttpUnsuccessfulResponseHandler httpUnsuccessfulResponseHandler = requestInfo.request.getUnsuccessfulResponseHandler();
        BackOffPolicy backOffPolicy = requestInfo.request.getBackOffPolicy();
        this.backOffRequired = false;
        if (HttpStatusCodes.isSuccess(n2)) {
            if (batchCallback == null) {
                return;
            }
            batchCallback.onSuccess(this.getParsedDataClass(requestInfo.dataClass, httpResponse, requestInfo), httpHeaders);
            return;
        }
        HttpContent httpContent = requestInfo.request.getContent();
        boolean bl = this.retryAllowed && (httpContent == null || httpContent.retrySupported());
        boolean bl2 = httpUnsuccessfulResponseHandler != null ? httpUnsuccessfulResponseHandler.handleResponse(requestInfo.request, httpResponse, bl) : false;
        boolean bl3 = false;
        if (!bl2) {
            if (requestInfo.request.handleRedirect(httpResponse.getStatusCode(), httpResponse.getHeaders())) {
                bl3 = true;
            } else {
                bl3 = false;
                if (bl) {
                    bl3 = false;
                    if (backOffPolicy != null) {
                        boolean bl4 = backOffPolicy.isBackOffRequired(httpResponse.getStatusCode());
                        bl3 = false;
                        if (bl4) {
                            this.backOffRequired = true;
                        }
                    }
                }
            }
        }
        if (bl && (bl2 || this.backOffRequired || bl3)) {
            this.unsuccessfulRequestInfos.add(requestInfo);
            return;
        }
        if (batchCallback == null) {
            return;
        }
        batchCallback.onFailure(this.getParsedDataClass(requestInfo.errorClass, httpResponse, requestInfo), httpHeaders);
    }

    private String readLine() throws IOException {
        return BatchUnparsedResponse.trimCrlf(this.readRawLine());
    }

    private String readRawLine() throws IOException {
        int n2 = this.inputStream.read();
        if (n2 == -1) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        while (n2 != -1) {
            stringBuilder.append((char)n2);
            if (n2 == 10) break;
            n2 = this.inputStream.read();
        }
        return stringBuilder.toString();
    }

    private static InputStream trimCrlf(byte[] arrby) {
        int n2 = arrby.length;
        if (n2 > 0 && arrby[n2 - 1] == 10) {
            --n2;
        }
        if (n2 > 0 && arrby[n2 - 1] == 13) {
            --n2;
        }
        return new ByteArrayInputStream(arrby, 0, n2);
    }

    private static String trimCrlf(String string2) {
        if (string2.endsWith("\r\n")) {
            return string2.substring(0, -2 + string2.length());
        }
        if (string2.endsWith("\n")) {
            string2 = string2.substring(0, -1 + string2.length());
        }
        return string2;
    }

    void parseNextResponse() throws IOException {
        String string2;
        String string3;
        FilterInputStream filterInputStream;
        this.contentId = 1 + this.contentId;
        while ((string2 = this.readLine()) != null && !string2.equals((Object)"")) {
        }
        int n2 = Integer.parseInt((String)this.readLine().split(" ")[1]);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long l2 = -1L;
        while ((string3 = this.readLine()) != null && !string3.equals((Object)"")) {
            String[] arrstring = string3.split(": ", 2);
            String string4 = arrstring[0];
            String string5 = arrstring[1];
            arrayList.add((Object)string4);
            arrayList2.add((Object)string5);
            if (!"Content-Length".equalsIgnoreCase(string4.trim())) continue;
            l2 = Long.parseLong((String)string5);
        }
        if (l2 == -1L) {
            String string6;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while ((string6 = this.readRawLine()) != null && !string6.startsWith(this.boundary)) {
                byteArrayOutputStream.write(string6.getBytes("ISO-8859-1"));
            }
            filterInputStream = BatchUnparsedResponse.trimCrlf(byteArrayOutputStream.toByteArray());
            string3 = BatchUnparsedResponse.trimCrlf(string6);
        } else {
            filterInputStream = new FilterInputStream(ByteStreams.limit(this.inputStream, l2)){

                public void close() {
                }
            };
        }
        HttpResponse httpResponse = this.getFakeResponse(n2, (InputStream)filterInputStream, (List<String>)arrayList, (List<String>)arrayList2);
        this.parseAndCallback((BatchRequest.RequestInfo)this.requestInfos.get(this.contentId - 1), n2, httpResponse);
        while (filterInputStream.skip(l2) > 0L || filterInputStream.read() != -1) {
        }
        if (l2 != -1L) {
            string3 = this.readLine();
        }
        while (string3 != null && string3.length() == 0) {
            string3 = this.readLine();
        }
        this.checkForFinalBoundary(string3);
    }

    private static class FakeLowLevelHttpRequest
    extends LowLevelHttpRequest {
        private List<String> headerNames;
        private List<String> headerValues;
        private InputStream partContent;
        private int statusCode;

        FakeLowLevelHttpRequest(InputStream inputStream, int n2, List<String> list, List<String> list2) {
            this.partContent = inputStream;
            this.statusCode = n2;
            this.headerNames = list;
            this.headerValues = list2;
        }

        @Override
        public void addHeader(String string2, String string3) {
        }

        @Override
        public LowLevelHttpResponse execute() {
            return new FakeLowLevelHttpResponse(this.partContent, this.statusCode, this.headerNames, this.headerValues);
        }
    }

    private static class FakeLowLevelHttpResponse
    extends LowLevelHttpResponse {
        private List<String> headerNames = new ArrayList();
        private List<String> headerValues = new ArrayList();
        private InputStream partContent;
        private int statusCode;

        FakeLowLevelHttpResponse(InputStream inputStream, int n2, List<String> list, List<String> list2) {
            this.partContent = inputStream;
            this.statusCode = n2;
            this.headerNames = list;
            this.headerValues = list2;
        }

        @Override
        public InputStream getContent() {
            return this.partContent;
        }

        @Override
        public String getContentEncoding() {
            return null;
        }

        @Override
        public long getContentLength() {
            return 0L;
        }

        @Override
        public String getContentType() {
            return null;
        }

        @Override
        public int getHeaderCount() {
            return this.headerNames.size();
        }

        @Override
        public String getHeaderName(int n2) {
            return (String)this.headerNames.get(n2);
        }

        @Override
        public String getHeaderValue(int n2) {
            return (String)this.headerValues.get(n2);
        }

        @Override
        public String getReasonPhrase() {
            return null;
        }

        @Override
        public int getStatusCode() {
            return this.statusCode;
        }

        @Override
        public String getStatusLine() {
            return null;
        }
    }

    private static class FakeResponseHttpTransport
    extends HttpTransport {
        private List<String> headerNames;
        private List<String> headerValues;
        private InputStream partContent;
        private int statusCode;

        FakeResponseHttpTransport(int n2, InputStream inputStream, List<String> list, List<String> list2) {
            this.statusCode = n2;
            this.partContent = inputStream;
            this.headerNames = list;
            this.headerValues = list2;
        }

        @Override
        protected LowLevelHttpRequest buildRequest(String string2, String string3) {
            return new FakeLowLevelHttpRequest(this.partContent, this.statusCode, this.headerNames, this.headerValues);
        }
    }

}


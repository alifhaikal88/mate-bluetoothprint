/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.http.HttpRequest
 *  com.google.api.client.http.HttpResponse
 *  com.google.api.client.util.Preconditions
 *  java.io.IOException
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.google.api.client.http;

import com.google.api.client.http.GenericUrl;
import com.google.api.client.http.HttpHeaders;
import com.google.api.client.http.HttpRequest;
import com.google.api.client.http.HttpResponse;
import com.google.api.client.http.HttpStatusCodes;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.StringUtils;
import java.io.IOException;

public class HttpResponseException
extends IOException {
    private static final long serialVersionUID = -1875819453475890043L;
    private final int attemptCount;
    private final String content;
    private final transient HttpHeaders headers;
    private final int statusCode;
    private final String statusMessage;

    public HttpResponseException(HttpResponse httpResponse) {
        this(new Builder(httpResponse));
    }

    protected HttpResponseException(Builder builder) {
        super(builder.message);
        this.statusCode = builder.statusCode;
        this.statusMessage = builder.statusMessage;
        this.headers = builder.headers;
        this.content = builder.content;
        this.attemptCount = builder.attemptCount;
    }

    public static StringBuilder computeMessageBuffer(HttpResponse httpResponse) {
        HttpRequest httpRequest;
        String string;
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = httpResponse.getStatusCode();
        if (n2 != 0) {
            stringBuilder.append(n2);
        }
        if ((string = httpResponse.getStatusMessage()) != null) {
            if (n2 != 0) {
                stringBuilder.append(' ');
            }
            stringBuilder.append(string);
        }
        if ((httpRequest = httpResponse.getRequest()) != null) {
            String string2;
            if (stringBuilder.length() > 0) {
                stringBuilder.append('\n');
            }
            if ((string2 = httpRequest.getRequestMethod()) != null) {
                stringBuilder.append(string2);
                stringBuilder.append(' ');
            }
            stringBuilder.append((Object)httpRequest.getUrl());
        }
        return stringBuilder;
    }

    public final int getAttemptCount() {
        return this.attemptCount;
    }

    public final String getContent() {
        return this.content;
    }

    public HttpHeaders getHeaders() {
        return this.headers;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMessage() {
        return this.statusMessage;
    }

    public final boolean isSuccessStatusCode() {
        return HttpStatusCodes.isSuccess(this.statusCode);
    }

    public static class Builder {
        int attemptCount;
        String content;
        HttpHeaders headers;
        String message;
        int statusCode;
        String statusMessage;

        public Builder(int n2, String string, HttpHeaders httpHeaders) {
            this.setStatusCode(n2);
            this.setStatusMessage(string);
            this.setHeaders(httpHeaders);
        }

        public Builder(HttpResponse httpResponse) {
            this(httpResponse.getStatusCode(), httpResponse.getStatusMessage(), httpResponse.getHeaders());
            try {
                String string;
                this.content = string = httpResponse.parseAsString();
                if (string.length() == 0) {
                    this.content = null;
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {
                illegalArgumentException.printStackTrace();
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
            }
            StringBuilder stringBuilder = HttpResponseException.computeMessageBuffer(httpResponse);
            if (this.content != null) {
                stringBuilder.append(StringUtils.LINE_SEPARATOR);
                stringBuilder.append(this.content);
            }
            this.message = stringBuilder.toString();
        }

        public HttpResponseException build() {
            return new HttpResponseException(this);
        }

        public final int getAttemptCount() {
            return this.attemptCount;
        }

        public final String getContent() {
            return this.content;
        }

        public HttpHeaders getHeaders() {
            return this.headers;
        }

        public final String getMessage() {
            return this.message;
        }

        public final int getStatusCode() {
            return this.statusCode;
        }

        public final String getStatusMessage() {
            return this.statusMessage;
        }

        public Builder setAttemptCount(int n2) {
            boolean bl = n2 >= 0;
            Preconditions.checkArgument((boolean)bl);
            this.attemptCount = n2;
            return this;
        }

        public Builder setContent(String string) {
            this.content = string;
            return this;
        }

        public Builder setHeaders(HttpHeaders httpHeaders) {
            this.headers = (HttpHeaders)((Object)Preconditions.checkNotNull((Object)((Object)httpHeaders)));
            return this;
        }

        public Builder setMessage(String string) {
            this.message = string;
            return this;
        }

        public Builder setStatusCode(int n2) {
            boolean bl = n2 >= 0;
            Preconditions.checkArgument((boolean)bl);
            this.statusCode = n2;
            return this;
        }

        public Builder setStatusMessage(String string) {
            this.statusMessage = string;
            return this;
        }
    }

}


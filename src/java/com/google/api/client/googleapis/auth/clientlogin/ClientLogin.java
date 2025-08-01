/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.googleapis.auth.clientlogin.AuthKeyValueParser
 *  com.google.api.client.http.HttpExecuteInterceptor
 *  com.google.api.client.http.HttpRequest
 *  com.google.api.client.http.HttpRequestInitializer
 *  com.google.api.client.http.HttpResponse
 *  com.google.api.client.http.HttpResponseException
 *  com.google.api.client.http.HttpResponseException$Builder
 *  com.google.api.client.http.UrlEncodedContent
 *  com.google.api.client.util.ObjectParser
 *  com.google.api.client.util.StringUtils
 *  java.io.IOException
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.google.api.client.googleapis.auth.clientlogin;

import com.google.api.client.googleapis.auth.clientlogin.AuthKeyValueParser;
import com.google.api.client.googleapis.auth.clientlogin.ClientLoginResponseException;
import com.google.api.client.http.GenericUrl;
import com.google.api.client.http.HttpContent;
import com.google.api.client.http.HttpExecuteInterceptor;
import com.google.api.client.http.HttpHeaders;
import com.google.api.client.http.HttpRequest;
import com.google.api.client.http.HttpRequestFactory;
import com.google.api.client.http.HttpRequestInitializer;
import com.google.api.client.http.HttpResponse;
import com.google.api.client.http.HttpResponseException;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.http.UrlEncodedContent;
import com.google.api.client.util.Key;
import com.google.api.client.util.ObjectParser;
import com.google.api.client.util.StringUtils;
import com.google.api.client.util.Strings;
import java.io.IOException;

public final class ClientLogin {
    @Key
    public String accountType;
    @Key(value="source")
    public String applicationName;
    @Key(value="service")
    public String authTokenType;
    @Key(value="logincaptcha")
    public String captchaAnswer;
    @Key(value="logintoken")
    public String captchaToken;
    @Key(value="Passwd")
    public String password;
    public GenericUrl serverUrl = new GenericUrl("https://www.google.com");
    public HttpTransport transport;
    @Key(value="Email")
    public String username;

    public static String getAuthorizationHeaderValue(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GoogleLogin auth=");
        stringBuilder.append(string);
        return stringBuilder.toString();
    }

    public Response authenticate() throws IOException {
        GenericUrl genericUrl = this.serverUrl.clone();
        genericUrl.appendRawPath("/accounts/ClientLogin");
        HttpRequest httpRequest = this.transport.createRequestFactory().buildPostRequest(genericUrl, (HttpContent)new UrlEncodedContent((Object)this));
        httpRequest.setParser((ObjectParser)AuthKeyValueParser.INSTANCE);
        httpRequest.setContentLoggingLimit(0);
        httpRequest.setThrowExceptionOnExecuteError(false);
        HttpResponse httpResponse = httpRequest.execute();
        if (httpResponse.isSuccessStatusCode()) {
            return (Response)httpResponse.parseAs(Response.class);
        }
        HttpResponseException.Builder builder = new HttpResponseException.Builder(httpResponse.getStatusCode(), httpResponse.getStatusMessage(), httpResponse.getHeaders());
        ErrorInfo errorInfo = (ErrorInfo)httpResponse.parseAs(ErrorInfo.class);
        String string = errorInfo.toString();
        StringBuilder stringBuilder = HttpResponseException.computeMessageBuffer((HttpResponse)httpResponse);
        if (!Strings.isNullOrEmpty(string)) {
            stringBuilder.append(StringUtils.LINE_SEPARATOR);
            stringBuilder.append(string);
            builder.setContent(string);
        }
        builder.setMessage(stringBuilder.toString());
        throw new ClientLoginResponseException(builder, errorInfo);
    }

    public static final class ErrorInfo {
        @Key(value="CaptchaToken")
        public String captchaToken;
        @Key(value="CaptchaUrl")
        public String captchaUrl;
        @Key(value="Error")
        public String error;
        @Key(value="Url")
        public String url;
    }

    public static final class Response
    implements HttpExecuteInterceptor,
    HttpRequestInitializer {
        @Key(value="Auth")
        public String auth;

        public String getAuthorizationHeaderValue() {
            return ClientLogin.getAuthorizationHeaderValue(this.auth);
        }

        public void initialize(HttpRequest httpRequest) {
            httpRequest.setInterceptor((HttpExecuteInterceptor)this);
        }

        public void intercept(HttpRequest httpRequest) {
            httpRequest.getHeaders().setAuthorization(this.getAuthorizationHeaderValue());
        }
    }

}


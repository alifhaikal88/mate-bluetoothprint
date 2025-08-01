/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.auth.oauth2.Credential
 *  com.google.api.client.auth.oauth2.Credential$AccessMethod
 *  com.google.api.client.http.HttpRequest
 *  com.google.api.client.http.UrlEncodedContent
 *  com.google.api.client.util.Preconditions
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 *  java.util.Map
 *  java.util.regex.Pattern
 */
package com.google.api.client.auth.oauth2;

import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.http.GenericUrl;
import com.google.api.client.http.HttpHeaders;
import com.google.api.client.http.HttpRequest;
import com.google.api.client.http.UrlEncodedContent;
import com.google.api.client.util.Data;
import com.google.api.client.util.Preconditions;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

public class BearerToken {
    static final Pattern INVALID_TOKEN_ERROR = Pattern.compile((String)"\\s*error\\s*=\\s*\"?invalid_token\"?");
    static final String PARAM_NAME = "access_token";

    public static Credential.AccessMethod authorizationHeaderAccessMethod() {
        return new AuthorizationHeaderAccessMethod();
    }

    public static Credential.AccessMethod formEncodedBodyAccessMethod() {
        return new FormEncodedBodyAccessMethod();
    }

    public static Credential.AccessMethod queryParameterAccessMethod() {
        return new QueryParameterAccessMethod();
    }

    static final class AuthorizationHeaderAccessMethod
    implements Credential.AccessMethod {
        static final String HEADER_PREFIX = "Bearer ";

        AuthorizationHeaderAccessMethod() {
        }

        public String getAccessTokenFromRequest(HttpRequest httpRequest) {
            List<String> list = httpRequest.getHeaders().getAuthorizationAsList();
            if (list != null) {
                for (String string : list) {
                    if (!string.startsWith(HEADER_PREFIX)) continue;
                    return string.substring(7);
                }
            }
            return null;
        }

        public void intercept(HttpRequest httpRequest, String string) throws IOException {
            HttpHeaders httpHeaders = httpRequest.getHeaders();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(HEADER_PREFIX);
            stringBuilder.append(string);
            httpHeaders.setAuthorization(stringBuilder.toString());
        }
    }

    static final class FormEncodedBodyAccessMethod
    implements Credential.AccessMethod {
        FormEncodedBodyAccessMethod() {
        }

        private static Map<String, Object> getData(HttpRequest httpRequest) {
            return Data.mapOf(UrlEncodedContent.getContent((HttpRequest)httpRequest).getData());
        }

        public String getAccessTokenFromRequest(HttpRequest httpRequest) {
            Object object = FormEncodedBodyAccessMethod.getData(httpRequest).get((Object)BearerToken.PARAM_NAME);
            if (object == null) {
                return null;
            }
            return object.toString();
        }

        public void intercept(HttpRequest httpRequest, String string) throws IOException {
            Preconditions.checkArgument((boolean)(true ^ "GET".equals((Object)httpRequest.getRequestMethod())), (Object)"HTTP GET method is not supported");
            FormEncodedBodyAccessMethod.getData(httpRequest).put((Object)BearerToken.PARAM_NAME, (Object)string);
        }
    }

    static final class QueryParameterAccessMethod
    implements Credential.AccessMethod {
        QueryParameterAccessMethod() {
        }

        public String getAccessTokenFromRequest(HttpRequest httpRequest) {
            Object object = httpRequest.getUrl().get(BearerToken.PARAM_NAME);
            if (object == null) {
                return null;
            }
            return object.toString();
        }

        public void intercept(HttpRequest httpRequest, String string) throws IOException {
            httpRequest.getUrl().set(BearerToken.PARAM_NAME, string);
        }
    }

}


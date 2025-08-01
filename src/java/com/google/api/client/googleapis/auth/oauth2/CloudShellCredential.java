/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.auth.oauth2.TokenResponse
 *  com.google.api.client.googleapis.auth.oauth2.GoogleCredential
 *  com.google.api.client.json.JsonFactory
 *  com.google.api.client.json.JsonParser
 *  java.io.BufferedReader
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.InputStreamReader
 *  java.io.OutputStream
 *  java.io.PrintWriter
 *  java.io.Reader
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.net.Socket
 *  java.util.Collection
 *  java.util.LinkedList
 *  java.util.List
 */
package com.google.api.client.googleapis.auth.oauth2;

import com.google.api.client.auth.oauth2.TokenResponse;
import com.google.api.client.googleapis.auth.oauth2.GoogleCredential;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.JsonParser;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.Reader;
import java.net.Socket;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;

public class CloudShellCredential
extends GoogleCredential {
    private static final int ACCESS_TOKEN_INDEX = 2;
    protected static final String GET_AUTH_TOKEN_REQUEST = "2\n[]";
    private static final int READ_TIMEOUT_MS = 5000;
    private final int authPort;
    private final JsonFactory jsonFactory;

    public CloudShellCredential(int n2, JsonFactory jsonFactory) {
        this.authPort = n2;
        this.jsonFactory = jsonFactory;
    }

    protected TokenResponse executeRefreshToken() throws IOException {
        Socket socket = new Socket("localhost", this.getAuthPort());
        socket.setSoTimeout(5000);
        TokenResponse tokenResponse = new TokenResponse();
        try {
            new PrintWriter(socket.getOutputStream(), true).println(GET_AUTH_TOKEN_REQUEST);
            BufferedReader bufferedReader = new BufferedReader((Reader)new InputStreamReader(socket.getInputStream()));
            bufferedReader.readLine();
            tokenResponse.setAccessToken(((List)this.jsonFactory.createJsonParser((Reader)bufferedReader).parseArray(LinkedList.class, Object.class)).get(2).toString());
            return tokenResponse;
        }
        finally {
            socket.close();
        }
    }

    protected int getAuthPort() {
        return this.authPort;
    }
}


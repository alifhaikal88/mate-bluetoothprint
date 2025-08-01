/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.json.JsonFactory
 *  com.google.api.client.json.JsonParser
 *  com.google.api.client.testing.json.MockJsonGenerator
 *  com.google.api.client.testing.json.MockJsonParser
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.io.Reader
 *  java.io.Writer
 *  java.lang.String
 *  java.nio.charset.Charset
 */
package com.google.api.client.testing.json;

import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.JsonGenerator;
import com.google.api.client.json.JsonParser;
import com.google.api.client.testing.json.MockJsonGenerator;
import com.google.api.client.testing.json.MockJsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.Charset;

public class MockJsonFactory
extends JsonFactory {
    public JsonGenerator createJsonGenerator(OutputStream outputStream, Charset charset) throws IOException {
        return new MockJsonGenerator((JsonFactory)this);
    }

    public JsonGenerator createJsonGenerator(Writer writer) throws IOException {
        return new MockJsonGenerator((JsonFactory)this);
    }

    public JsonParser createJsonParser(InputStream inputStream) throws IOException {
        return new MockJsonParser((JsonFactory)this);
    }

    public JsonParser createJsonParser(InputStream inputStream, Charset charset) throws IOException {
        return new MockJsonParser((JsonFactory)this);
    }

    public JsonParser createJsonParser(Reader reader) throws IOException {
        return new MockJsonParser((JsonFactory)this);
    }

    public JsonParser createJsonParser(String string) throws IOException {
        return new MockJsonParser((JsonFactory)this);
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.json.JsonParser
 *  java.io.ByteArrayOutputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.io.Reader
 *  java.io.Writer
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.nio.charset.Charset
 *  java.nio.charset.StandardCharsets
 */
package com.google.api.client.json;

import com.google.api.client.json.JsonGenerator;
import com.google.api.client.json.JsonObjectParser;
import com.google.api.client.json.JsonParser;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public abstract class JsonFactory {
    private ByteArrayOutputStream toByteStream(Object object, boolean bl) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        JsonGenerator jsonGenerator = this.createJsonGenerator((OutputStream)byteArrayOutputStream, StandardCharsets.UTF_8);
        if (bl) {
            jsonGenerator.enablePrettyPrint();
        }
        jsonGenerator.serialize(object);
        jsonGenerator.flush();
        return byteArrayOutputStream;
    }

    private String toString(Object object, boolean bl) throws IOException {
        return this.toByteStream(object, bl).toString("UTF-8");
    }

    public abstract JsonGenerator createJsonGenerator(OutputStream var1, Charset var2) throws IOException;

    public abstract JsonGenerator createJsonGenerator(Writer var1) throws IOException;

    public final JsonObjectParser createJsonObjectParser() {
        return new JsonObjectParser(this);
    }

    public abstract JsonParser createJsonParser(InputStream var1) throws IOException;

    public abstract JsonParser createJsonParser(InputStream var1, Charset var2) throws IOException;

    public abstract JsonParser createJsonParser(Reader var1) throws IOException;

    public abstract JsonParser createJsonParser(String var1) throws IOException;

    public final <T> T fromInputStream(InputStream inputStream, Class<T> class_) throws IOException {
        return (T)this.createJsonParser(inputStream).parseAndClose(class_);
    }

    public final <T> T fromInputStream(InputStream inputStream, Charset charset, Class<T> class_) throws IOException {
        return (T)this.createJsonParser(inputStream, charset).parseAndClose(class_);
    }

    public final <T> T fromReader(Reader reader, Class<T> class_) throws IOException {
        return (T)this.createJsonParser(reader).parseAndClose(class_);
    }

    public final <T> T fromString(String string, Class<T> class_) throws IOException {
        return (T)this.createJsonParser(string).parse(class_);
    }

    public final byte[] toByteArray(Object object) throws IOException {
        return this.toByteStream(object, false).toByteArray();
    }

    public final String toPrettyString(Object object) throws IOException {
        return this.toString(object, true);
    }

    public final String toString(Object object) throws IOException {
        return this.toString(object, false);
    }
}


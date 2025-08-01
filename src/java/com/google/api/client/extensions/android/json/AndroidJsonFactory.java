/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.JsonReader
 *  android.util.JsonWriter
 *  com.google.api.client.extensions.android.AndroidUtils
 *  com.google.api.client.extensions.android.json.AndroidJsonGenerator
 *  com.google.api.client.json.JsonFactory
 *  com.google.api.client.json.JsonParser
 *  java.io.InputStream
 *  java.io.InputStreamReader
 *  java.io.OutputStream
 *  java.io.OutputStreamWriter
 *  java.io.Reader
 *  java.io.StringReader
 *  java.io.Writer
 *  java.lang.Object
 *  java.lang.String
 *  java.nio.charset.Charset
 */
package com.google.api.client.extensions.android.json;

import android.util.JsonReader;
import android.util.JsonWriter;
import com.google.api.client.extensions.android.AndroidUtils;
import com.google.api.client.extensions.android.json.AndroidJsonGenerator;
import com.google.api.client.extensions.android.json.AndroidJsonParser;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.JsonGenerator;
import com.google.api.client.json.JsonParser;
import com.google.api.client.util.Charsets;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.StringReader;
import java.io.Writer;
import java.nio.charset.Charset;

public class AndroidJsonFactory
extends JsonFactory {
    public AndroidJsonFactory() {
        AndroidUtils.checkMinimumSdkLevel((int)11);
    }

    public static AndroidJsonFactory getDefaultInstance() {
        return InstanceHolder.INSTANCE;
    }

    public JsonGenerator createJsonGenerator(OutputStream outputStream, Charset charset) {
        return this.createJsonGenerator((Writer)new OutputStreamWriter(outputStream, charset));
    }

    public JsonGenerator createJsonGenerator(Writer writer) {
        return new AndroidJsonGenerator(this, new JsonWriter(writer));
    }

    public JsonParser createJsonParser(InputStream inputStream) {
        return this.createJsonParser((Reader)new InputStreamReader(inputStream, Charsets.UTF_8));
    }

    public JsonParser createJsonParser(InputStream inputStream, Charset charset) {
        if (charset == null) {
            return this.createJsonParser(inputStream);
        }
        return this.createJsonParser((Reader)new InputStreamReader(inputStream, charset));
    }

    public JsonParser createJsonParser(Reader reader) {
        return new AndroidJsonParser(this, new JsonReader(reader));
    }

    public JsonParser createJsonParser(String string) {
        return this.createJsonParser((Reader)new StringReader(string));
    }

    static class InstanceHolder {
        static final AndroidJsonFactory INSTANCE = new AndroidJsonFactory();

        InstanceHolder() {
        }
    }

}


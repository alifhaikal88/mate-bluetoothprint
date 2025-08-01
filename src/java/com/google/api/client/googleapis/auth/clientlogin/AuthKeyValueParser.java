/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.http.HttpResponse
 *  com.google.api.client.util.ClassInfo
 *  com.google.api.client.util.ObjectParser
 *  java.io.BufferedReader
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.InputStreamReader
 *  java.io.Reader
 *  java.lang.Boolean
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.UnsupportedOperationException
 *  java.lang.reflect.Field
 *  java.lang.reflect.Type
 *  java.nio.charset.Charset
 *  java.util.Map
 */
package com.google.api.client.googleapis.auth.clientlogin;

import com.google.api.client.http.HttpResponse;
import com.google.api.client.util.ClassInfo;
import com.google.api.client.util.FieldInfo;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.ObjectParser;
import com.google.api.client.util.Types;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.util.Map;

final class AuthKeyValueParser
implements ObjectParser {
    public static final AuthKeyValueParser INSTANCE = new AuthKeyValueParser();

    private AuthKeyValueParser() {
    }

    public String getContentType() {
        return "text/plain";
    }

    public <T> T parse(HttpResponse httpResponse, Class<T> class_) throws IOException {
        httpResponse.setContentLoggingLimit(0);
        InputStream inputStream = httpResponse.getContent();
        try {
            T t2 = this.parse(inputStream, class_);
            return t2;
        }
        finally {
            inputStream.close();
        }
    }

    public <T> T parse(InputStream inputStream, Class<T> class_) throws IOException {
        ClassInfo classInfo = ClassInfo.of(class_);
        T t2 = Types.newInstance(class_);
        BufferedReader bufferedReader = new BufferedReader((Reader)new InputStreamReader(inputStream));
        String string;
        while ((string = bufferedReader.readLine()) != null) {
            int n2 = string.indexOf(61);
            String string2 = string.substring(0, n2);
            String string3 = string.substring(n2 + 1);
            Field field = classInfo.getField(string2);
            if (field != null) {
                Class class_2 = field.getType();
                if (class_2 == Boolean.TYPE || class_2 == Boolean.class) {
                    string3 = Boolean.valueOf((String)string3);
                }
                FieldInfo.setFieldValue(field, t2, string3);
                continue;
            }
            if (GenericData.class.isAssignableFrom(class_)) {
                ((GenericData)((Object)t2)).set(string2, string3);
                continue;
            }
            if (!Map.class.isAssignableFrom(class_)) continue;
            ((Map)t2).put((Object)string2, (Object)string3);
        }
        return t2;
    }

    public <T> T parseAndClose(InputStream inputStream, Charset charset, Class<T> class_) throws IOException {
        return this.parseAndClose((Reader)new InputStreamReader(inputStream, charset), class_);
    }

    public Object parseAndClose(InputStream inputStream, Charset charset, Type type) {
        throw new UnsupportedOperationException("Type-based parsing is not yet supported -- use Class<T> instead");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public <T> T parseAndClose(Reader reader, Class<T> class_) throws IOException {
        try {
            ClassInfo classInfo = ClassInfo.of(class_);
            T t2 = Types.newInstance(class_);
            BufferedReader bufferedReader = new BufferedReader(reader);
            do {
                String string;
                if ((string = bufferedReader.readLine()) == null) {
                    return t2;
                }
                int n2 = string.indexOf(61);
                String string2 = string.substring(0, n2);
                String string3 = string.substring(n2 + 1);
                Field field = classInfo.getField(string2);
                if (field != null) {
                    Class class_2 = field.getType();
                    if (class_2 == Boolean.TYPE || class_2 == Boolean.class) {
                        string3 = Boolean.valueOf((String)string3);
                    }
                    FieldInfo.setFieldValue(field, t2, string3);
                    continue;
                }
                if (GenericData.class.isAssignableFrom(class_)) {
                    ((GenericData)((Object)t2)).set(string2, string3);
                    continue;
                }
                if (!Map.class.isAssignableFrom(class_)) continue;
                ((Map)t2).put((Object)string2, (Object)string3);
            } while (true);
        }
        finally {
            reader.close();
        }
    }

    public Object parseAndClose(Reader reader, Type type) {
        throw new UnsupportedOperationException("Type-based parsing is not yet supported -- use Class<T> instead");
    }
}


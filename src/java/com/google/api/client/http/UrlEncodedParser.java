/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.http.HttpMediaType
 *  com.google.api.client.util.ArrayValueMap
 *  com.google.api.client.util.ClassInfo
 *  com.google.api.client.util.Data
 *  com.google.api.client.util.FieldInfo
 *  com.google.api.client.util.GenericData
 *  com.google.api.client.util.ObjectParser
 *  com.google.api.client.util.Preconditions
 *  com.google.api.client.util.Throwables
 *  com.google.api.client.util.Types
 *  com.google.api.client.util.escape.CharEscapers
 *  java.io.BufferedReader
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.InputStreamReader
 *  java.io.Reader
 *  java.io.StringReader
 *  java.io.StringWriter
 *  java.lang.Class
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.reflect.Field
 *  java.lang.reflect.Type
 *  java.nio.charset.Charset
 *  java.nio.charset.StandardCharsets
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.List
 *  java.util.Map
 */
package com.google.api.client.http;

import com.google.api.client.http.HttpMediaType;
import com.google.api.client.util.ArrayValueMap;
import com.google.api.client.util.ClassInfo;
import com.google.api.client.util.Data;
import com.google.api.client.util.FieldInfo;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.ObjectParser;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.Throwables;
import com.google.api.client.util.Types;
import com.google.api.client.util.escape.CharEscapers;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public class UrlEncodedParser
implements ObjectParser {
    public static final String CONTENT_TYPE = "application/x-www-form-urlencoded";
    public static final String MEDIA_TYPE = new HttpMediaType("application/x-www-form-urlencoded").setCharsetParameter(StandardCharsets.UTF_8).build();

    public static void parse(Reader reader, Object object) throws IOException {
        UrlEncodedParser.parse(reader, object, true);
    }

    public static void parse(Reader reader, Object object, boolean bl) throws IOException {
        int n2;
        Class class_ = object.getClass();
        ClassInfo classInfo = ClassInfo.of((Class)class_);
        List list = Arrays.asList((Object[])new Type[]{class_});
        GenericData genericData = GenericData.class.isAssignableFrom(class_) ? (GenericData)object : null;
        Map map = Map.class.isAssignableFrom(class_) ? (Map)object : null;
        ArrayValueMap arrayValueMap = new ArrayValueMap(object);
        StringWriter stringWriter = new StringWriter();
        StringWriter stringWriter2 = new StringWriter();
        do {
            boolean bl2 = true;
            while ((n2 = reader.read()) != -1 && n2 != 38) {
                if (n2 != 61) {
                    if (bl2) {
                        stringWriter.write(n2);
                        continue;
                    }
                    stringWriter2.write(n2);
                    continue;
                }
                if (bl2) {
                    bl2 = false;
                    continue;
                }
                stringWriter2.write(n2);
            }
            String string2 = bl ? CharEscapers.decodeUri((String)stringWriter.toString()) : stringWriter.toString();
            if (string2.length() != 0) {
                String string3 = bl ? CharEscapers.decodeUri((String)stringWriter2.toString()) : stringWriter2.toString();
                FieldInfo fieldInfo = classInfo.getFieldInfo(string2);
                if (fieldInfo != null) {
                    Type type = Data.resolveWildcardTypeOrTypeVariable((List)list, (Type)fieldInfo.getGenericType());
                    if (Types.isArray((Type)type)) {
                        Class class_2 = Types.getRawArrayComponentType((List)list, (Type)Types.getArrayComponentType((Type)type));
                        arrayValueMap.put(fieldInfo.getField(), class_2, UrlEncodedParser.parseValue((Type)class_2, (List<Type>)list, string3));
                    } else if (Types.isAssignableToOrFrom((Class)Types.getRawArrayComponentType((List)list, (Type)type), Iterable.class)) {
                        Collection collection = (Collection)fieldInfo.getValue(object);
                        if (collection == null) {
                            collection = Data.newCollectionInstance((Type)type);
                            fieldInfo.setValue(object, (Object)collection);
                        }
                        Type type2 = type == Object.class ? null : Types.getIterableParameter((Type)type);
                        collection.add(UrlEncodedParser.parseValue(type2, (List<Type>)list, string3));
                    } else {
                        fieldInfo.setValue(object, UrlEncodedParser.parseValue(type, (List<Type>)list, string3));
                    }
                } else if (map != null) {
                    ArrayList arrayList = (ArrayList)map.get((Object)string2);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        if (genericData != null) {
                            genericData.set(string2, (Object)arrayList);
                        } else {
                            map.put((Object)string2, (Object)arrayList);
                        }
                    }
                    arrayList.add((Object)string3);
                }
            }
            stringWriter = new StringWriter();
            stringWriter2 = new StringWriter();
        } while (n2 != -1);
        arrayValueMap.setValues();
    }

    public static void parse(String string2, Object object) {
        UrlEncodedParser.parse(string2, object, true);
    }

    public static void parse(String string2, Object object, boolean bl) {
        if (string2 == null) {
            return;
        }
        try {
            UrlEncodedParser.parse((Reader)new StringReader(string2), object, bl);
            return;
        }
        catch (IOException iOException) {
            throw Throwables.propagate((Throwable)iOException);
        }
    }

    private static Object parseValue(Type type, List<Type> list, String string2) {
        return Data.parsePrimitiveValue((Type)Data.resolveWildcardTypeOrTypeVariable(list, (Type)type), (String)string2);
    }

    public <T> T parseAndClose(InputStream inputStream, Charset charset, Class<T> class_) throws IOException {
        return this.parseAndClose((Reader)new InputStreamReader(inputStream, charset), class_);
    }

    public Object parseAndClose(InputStream inputStream, Charset charset, Type type) throws IOException {
        return this.parseAndClose((Reader)new InputStreamReader(inputStream, charset), type);
    }

    public <T> T parseAndClose(Reader reader, Class<T> class_) throws IOException {
        return (T)this.parseAndClose(reader, (Type)class_);
    }

    public Object parseAndClose(Reader reader, Type type) throws IOException {
        Preconditions.checkArgument((boolean)(type instanceof Class), (Object)"dataType has to be of type Class<?>");
        Object object = Types.newInstance((Class)((Class)type));
        UrlEncodedParser.parse((Reader)new BufferedReader(reader), object);
        return object;
    }
}


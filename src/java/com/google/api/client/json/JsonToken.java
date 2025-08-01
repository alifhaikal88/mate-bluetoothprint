/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.google.api.client.json;

public final class JsonToken
extends Enum<JsonToken> {
    private static final /* synthetic */ JsonToken[] $VALUES;
    public static final /* enum */ JsonToken END_ARRAY;
    public static final /* enum */ JsonToken END_OBJECT;
    public static final /* enum */ JsonToken FIELD_NAME;
    public static final /* enum */ JsonToken NOT_AVAILABLE;
    public static final /* enum */ JsonToken START_ARRAY;
    public static final /* enum */ JsonToken START_OBJECT;
    public static final /* enum */ JsonToken VALUE_FALSE;
    public static final /* enum */ JsonToken VALUE_NULL;
    public static final /* enum */ JsonToken VALUE_NUMBER_FLOAT;
    public static final /* enum */ JsonToken VALUE_NUMBER_INT;
    public static final /* enum */ JsonToken VALUE_STRING;
    public static final /* enum */ JsonToken VALUE_TRUE;

    static {
        JsonToken jsonToken;
        JsonToken jsonToken2;
        JsonToken jsonToken3;
        JsonToken jsonToken4;
        JsonToken jsonToken5;
        JsonToken jsonToken6;
        JsonToken jsonToken7;
        JsonToken jsonToken8;
        JsonToken jsonToken9;
        JsonToken jsonToken10;
        JsonToken jsonToken11;
        JsonToken jsonToken12;
        START_ARRAY = jsonToken4 = new JsonToken();
        END_ARRAY = jsonToken10 = new JsonToken();
        START_OBJECT = jsonToken3 = new JsonToken();
        END_OBJECT = jsonToken6 = new JsonToken();
        FIELD_NAME = jsonToken7 = new JsonToken();
        VALUE_STRING = jsonToken5 = new JsonToken();
        VALUE_NUMBER_INT = jsonToken2 = new JsonToken();
        VALUE_NUMBER_FLOAT = jsonToken9 = new JsonToken();
        VALUE_TRUE = jsonToken8 = new JsonToken();
        VALUE_FALSE = jsonToken11 = new JsonToken();
        VALUE_NULL = jsonToken12 = new JsonToken();
        NOT_AVAILABLE = jsonToken = new JsonToken();
        $VALUES = new JsonToken[]{jsonToken4, jsonToken10, jsonToken3, jsonToken6, jsonToken7, jsonToken5, jsonToken2, jsonToken9, jsonToken8, jsonToken11, jsonToken12, jsonToken};
    }

    public static JsonToken valueOf(String string) {
        return (JsonToken)Enum.valueOf(JsonToken.class, (String)string);
    }

    public static JsonToken[] values() {
        return (JsonToken[])$VALUES.clone();
    }
}


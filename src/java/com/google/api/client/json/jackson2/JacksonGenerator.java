/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.core.JsonGenerator
 *  com.google.api.client.json.JsonFactory
 *  java.io.IOException
 *  java.lang.String
 *  java.math.BigDecimal
 *  java.math.BigInteger
 */
package com.google.api.client.json.jackson2;

import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.JsonGenerator;
import com.google.api.client.json.jackson2.JacksonFactory;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

final class JacksonGenerator
extends JsonGenerator {
    private final JacksonFactory factory;
    private final com.fasterxml.jackson.core.JsonGenerator generator;

    JacksonGenerator(JacksonFactory jacksonFactory, com.fasterxml.jackson.core.JsonGenerator jsonGenerator) {
        this.factory = jacksonFactory;
        this.generator = jsonGenerator;
    }

    @Override
    public void close() throws IOException {
        this.generator.close();
    }

    @Override
    public void enablePrettyPrint() throws IOException {
        this.generator.useDefaultPrettyPrinter();
    }

    @Override
    public void flush() throws IOException {
        this.generator.flush();
    }

    @Override
    public JacksonFactory getFactory() {
        return this.factory;
    }

    @Override
    public void writeBoolean(boolean bl) throws IOException {
        this.generator.writeBoolean(bl);
    }

    @Override
    public void writeEndArray() throws IOException {
        this.generator.writeEndArray();
    }

    @Override
    public void writeEndObject() throws IOException {
        this.generator.writeEndObject();
    }

    @Override
    public void writeFieldName(String string) throws IOException {
        this.generator.writeFieldName(string);
    }

    @Override
    public void writeNull() throws IOException {
        this.generator.writeNull();
    }

    @Override
    public void writeNumber(double d2) throws IOException {
        this.generator.writeNumber(d2);
    }

    @Override
    public void writeNumber(float f2) throws IOException {
        this.generator.writeNumber(f2);
    }

    @Override
    public void writeNumber(int n2) throws IOException {
        this.generator.writeNumber(n2);
    }

    @Override
    public void writeNumber(long l2) throws IOException {
        this.generator.writeNumber(l2);
    }

    @Override
    public void writeNumber(String string) throws IOException {
        this.generator.writeNumber(string);
    }

    @Override
    public void writeNumber(BigDecimal bigDecimal) throws IOException {
        this.generator.writeNumber(bigDecimal);
    }

    @Override
    public void writeNumber(BigInteger bigInteger) throws IOException {
        this.generator.writeNumber(bigInteger);
    }

    @Override
    public void writeStartArray() throws IOException {
        this.generator.writeStartArray();
    }

    @Override
    public void writeStartObject() throws IOException {
        this.generator.writeStartObject();
    }

    @Override
    public void writeString(String string) throws IOException {
        this.generator.writeString(string);
    }
}


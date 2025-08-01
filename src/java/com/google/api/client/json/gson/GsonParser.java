/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.json.JsonParser
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonToken
 *  java.io.IOException
 *  java.lang.Byte
 *  java.lang.Double
 *  java.lang.Float
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.Short
 *  java.lang.String
 *  java.math.BigDecimal
 *  java.math.BigInteger
 *  java.util.ArrayList
 *  java.util.List
 */
package com.google.api.client.json.gson;

import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.JsonParser;
import com.google.api.client.json.JsonToken;
import com.google.api.client.json.gson.GsonFactory;
import com.google.gson.stream.JsonReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

class GsonParser
extends JsonParser {
    private List<String> currentNameStack = new ArrayList();
    private String currentText;
    private JsonToken currentToken;
    private final GsonFactory factory;
    private final JsonReader reader;

    GsonParser(GsonFactory gsonFactory, JsonReader jsonReader) {
        this.factory = gsonFactory;
        this.reader = jsonReader;
        jsonReader.setLenient(false);
    }

    private void checkNumber() throws IOException {
        if (this.currentToken != JsonToken.VALUE_NUMBER_INT) {
            if (this.currentToken == JsonToken.VALUE_NUMBER_FLOAT) {
                return;
            }
            throw new IOException("Token is not a number");
        }
    }

    public void close() throws IOException {
        this.reader.close();
    }

    public BigInteger getBigIntegerValue() throws IOException {
        this.checkNumber();
        return new BigInteger(this.currentText);
    }

    public byte getByteValue() throws IOException {
        this.checkNumber();
        return Byte.parseByte((String)this.currentText);
    }

    public String getCurrentName() {
        if (this.currentNameStack.isEmpty()) {
            return null;
        }
        List<String> list = this.currentNameStack;
        return (String)list.get(-1 + list.size());
    }

    public JsonToken getCurrentToken() {
        return this.currentToken;
    }

    public BigDecimal getDecimalValue() throws IOException {
        this.checkNumber();
        return new BigDecimal(this.currentText);
    }

    public double getDoubleValue() throws IOException {
        this.checkNumber();
        return Double.parseDouble((String)this.currentText);
    }

    public JsonFactory getFactory() {
        return this.factory;
    }

    public float getFloatValue() throws IOException {
        this.checkNumber();
        return Float.parseFloat((String)this.currentText);
    }

    public int getIntValue() throws IOException {
        this.checkNumber();
        return Integer.parseInt((String)this.currentText);
    }

    public long getLongValue() throws IOException {
        this.checkNumber();
        return Long.parseLong((String)this.currentText);
    }

    public short getShortValue() throws IOException {
        this.checkNumber();
        return Short.parseShort((String)this.currentText);
    }

    public String getText() {
        return this.currentText;
    }

    /*
     * Exception decompiling
     */
    public JsonToken nextToken() throws IOException {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl41 : GETSTATIC : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    public JsonParser skipChildren() throws IOException {
        if (this.currentToken != null) {
            int n = 1.$SwitchMap$com$google$api$client$json$JsonToken[this.currentToken.ordinal()];
            if (n != 1) {
                if (n != 2) {
                    return this;
                }
                this.reader.skipValue();
                this.currentText = "}";
                this.currentToken = JsonToken.END_OBJECT;
                return this;
            }
            this.reader.skipValue();
            this.currentText = "]";
            this.currentToken = JsonToken.END_ARRAY;
        }
        return this;
    }

}


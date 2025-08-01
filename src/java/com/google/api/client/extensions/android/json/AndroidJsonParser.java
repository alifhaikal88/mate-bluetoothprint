/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.JsonReader
 *  android.util.JsonToken
 *  com.google.api.client.extensions.android.json.AndroidJsonFactory
 *  com.google.api.client.json.JsonFactory
 *  com.google.api.client.json.JsonParser
 *  com.google.api.client.json.JsonToken
 *  com.google.api.client.util.Preconditions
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
package com.google.api.client.extensions.android.json;

import android.util.JsonReader;
import android.util.JsonToken;
import com.google.api.client.extensions.android.json.AndroidJsonFactory;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.JsonParser;
import com.google.api.client.util.Preconditions;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

class AndroidJsonParser
extends JsonParser {
    private List<String> currentNameStack = new ArrayList();
    private String currentText;
    private com.google.api.client.json.JsonToken currentToken;
    private final AndroidJsonFactory factory;
    private final JsonReader reader;

    AndroidJsonParser(AndroidJsonFactory androidJsonFactory, JsonReader jsonReader) {
        this.factory = androidJsonFactory;
        this.reader = jsonReader;
        jsonReader.setLenient(true);
    }

    private void checkNumber() {
        boolean bl = this.currentToken == com.google.api.client.json.JsonToken.VALUE_NUMBER_INT || this.currentToken == com.google.api.client.json.JsonToken.VALUE_NUMBER_FLOAT;
        Preconditions.checkArgument((boolean)bl);
    }

    public void close() throws IOException {
        this.reader.close();
    }

    public BigInteger getBigIntegerValue() {
        this.checkNumber();
        return new BigInteger(this.currentText);
    }

    public byte getByteValue() {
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

    public com.google.api.client.json.JsonToken getCurrentToken() {
        return this.currentToken;
    }

    public BigDecimal getDecimalValue() {
        this.checkNumber();
        return new BigDecimal(this.currentText);
    }

    public double getDoubleValue() {
        this.checkNumber();
        return Double.parseDouble((String)this.currentText);
    }

    public JsonFactory getFactory() {
        return this.factory;
    }

    public float getFloatValue() {
        this.checkNumber();
        return Float.parseFloat((String)this.currentText);
    }

    public int getIntValue() {
        this.checkNumber();
        return Integer.parseInt((String)this.currentText);
    }

    public long getLongValue() {
        this.checkNumber();
        return Long.parseLong((String)this.currentText);
    }

    public short getShortValue() {
        this.checkNumber();
        return Short.parseShort((String)this.currentText);
    }

    public String getText() {
        return this.currentText;
    }

    /*
     * Exception decompiling
     */
    public com.google.api.client.json.JsonToken nextToken() throws IOException {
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
            int n2 = 1.$SwitchMap$com$google$api$client$json$JsonToken[this.currentToken.ordinal()];
            if (n2 != 1) {
                if (n2 != 2) {
                    return this;
                }
                this.reader.skipValue();
                this.currentText = "}";
                this.currentToken = com.google.api.client.json.JsonToken.END_OBJECT;
                return this;
            }
            this.reader.skipValue();
            this.currentText = "]";
            this.currentToken = com.google.api.client.json.JsonToken.END_ARRAY;
        }
        return this;
    }

}


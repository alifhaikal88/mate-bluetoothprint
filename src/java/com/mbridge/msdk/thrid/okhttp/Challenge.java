/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.nio.charset.Charset
 *  java.util.Collections
 *  java.util.LinkedHashMap
 *  java.util.Locale
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Objects
 *  java.util.Set
 *  javax.annotation.Nullable
 */
package com.mbridge.msdk.thrid.okhttp;

import java.nio.charset.Charset;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.annotation.Nullable;

public final class Challenge {
    private final Map<String, String> authParams;
    private final String scheme;

    public Challenge(String string, String string2) {
        Objects.requireNonNull((Object)string, (String)"scheme == null");
        Objects.requireNonNull((Object)string2, (String)"realm == null");
        this.scheme = string;
        this.authParams = Collections.singletonMap((Object)"realm", (Object)string2);
    }

    public Challenge(String string, Map<String, String> map) {
        Objects.requireNonNull((Object)string, (String)"scheme == null");
        Objects.requireNonNull(map, (String)"authParams == null");
        this.scheme = string;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String string2 = entry.getKey() == null ? null : ((String)entry.getKey()).toLowerCase(Locale.US);
            linkedHashMap.put((Object)string2, entry.getValue());
        }
        this.authParams = Collections.unmodifiableMap((Map)linkedHashMap);
    }

    public Map<String, String> authParams() {
        return this.authParams;
    }

    /*
     * Exception decompiling
     */
    public Charset charset() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl14.1 : GETSTATIC : trying to set 0 previously set to 1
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

    public boolean equals(@Nullable Object object) {
        if (object instanceof Challenge) {
            Challenge challenge = (Challenge)object;
            if (challenge.scheme.equals((Object)this.scheme) && challenge.authParams.equals(this.authParams)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return 31 * (899 + this.scheme.hashCode()) + this.authParams.hashCode();
    }

    public String realm() {
        return (String)this.authParams.get((Object)"realm");
    }

    public String scheme() {
        return this.scheme;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.scheme);
        stringBuilder.append(" authParams=");
        stringBuilder.append(this.authParams);
        return stringBuilder.toString();
    }

    public Challenge withCharset(Charset charset) {
        Objects.requireNonNull((Object)charset, (String)"charset == null");
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.authParams);
        linkedHashMap.put((Object)"charset", (Object)charset.name());
        return new Challenge(this.scheme, (Map<String, String>)linkedHashMap);
    }
}


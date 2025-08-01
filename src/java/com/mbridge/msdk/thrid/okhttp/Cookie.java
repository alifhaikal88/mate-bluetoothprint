/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.thrid.okhttp.Headers
 *  com.mbridge.msdk.thrid.okhttp.HttpUrl
 *  com.mbridge.msdk.thrid.okhttp.internal.Util
 *  com.mbridge.msdk.thrid.okhttp.internal.http.HttpDate
 *  java.lang.CharSequence
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.NumberFormatException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.Date
 *  java.util.GregorianCalendar
 *  java.util.List
 *  java.util.Locale
 *  java.util.Objects
 *  java.util.TimeZone
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 *  javax.annotation.Nullable
 */
package com.mbridge.msdk.thrid.okhttp;

import com.mbridge.msdk.thrid.okhttp.Headers;
import com.mbridge.msdk.thrid.okhttp.HttpUrl;
import com.mbridge.msdk.thrid.okhttp.internal.Util;
import com.mbridge.msdk.thrid.okhttp.internal.http.HttpDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

public final class Cookie {
    private static final Pattern DAY_OF_MONTH_PATTERN;
    private static final Pattern MONTH_PATTERN;
    private static final Pattern TIME_PATTERN;
    private static final Pattern YEAR_PATTERN;
    private final String domain;
    private final long expiresAt;
    private final boolean hostOnly;
    private final boolean httpOnly;
    private final String name;
    private final String path;
    private final boolean persistent;
    private final boolean secure;
    private final String value;

    static {
        YEAR_PATTERN = Pattern.compile((String)"(\\d{2,4})[^\\d]*");
        MONTH_PATTERN = Pattern.compile((String)"(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
        DAY_OF_MONTH_PATTERN = Pattern.compile((String)"(\\d{1,2})[^\\d]*");
        TIME_PATTERN = Pattern.compile((String)"(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");
    }

    Cookie(Builder builder) {
        Objects.requireNonNull((Object)builder.name, (String)"builder.name == null");
        Objects.requireNonNull((Object)builder.value, (String)"builder.value == null");
        Objects.requireNonNull((Object)builder.domain, (String)"builder.domain == null");
        this.name = builder.name;
        this.value = builder.value;
        this.expiresAt = builder.expiresAt;
        this.domain = builder.domain;
        this.path = builder.path;
        this.secure = builder.secure;
        this.httpOnly = builder.httpOnly;
        this.persistent = builder.persistent;
        this.hostOnly = builder.hostOnly;
    }

    private Cookie(String string2, String string3, long l2, String string4, String string5, boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        this.name = string2;
        this.value = string3;
        this.expiresAt = l2;
        this.domain = string4;
        this.path = string5;
        this.secure = bl;
        this.httpOnly = bl2;
        this.hostOnly = bl3;
        this.persistent = bl4;
    }

    private static int dateCharacterOffset(String string2, int n2, int n3, boolean bl) {
        while (n2 < n3) {
            char c2 = string2.charAt(n2);
            boolean bl2 = c2 < ' ' && c2 != '\t' || c2 >= '' || c2 >= '0' && c2 <= '9' || c2 >= 'a' && c2 <= 'z' || c2 >= 'A' && c2 <= 'Z' || c2 == ':';
            if (bl2 == (bl ^ true)) {
                return n2;
            }
            ++n2;
        }
        return n3;
    }

    private static boolean domainMatch(String string2, String string3) {
        if (string2.equals((Object)string3)) {
            return true;
        }
        return string2.endsWith(string3) && string2.charAt(string2.length() - string3.length() - 1) == '.' && !Util.verifyAsIpAddress((String)string2);
    }

    /*
     * Exception decompiling
     */
    @Nullable
    static Cookie parse(long var0, HttpUrl var2, String var3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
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

    @Nullable
    public static Cookie parse(HttpUrl httpUrl, String string2) {
        return Cookie.parse(System.currentTimeMillis(), httpUrl, string2);
    }

    public static List<Cookie> parseAll(HttpUrl httpUrl, Headers headers) {
        List list = headers.values("Set-Cookie");
        int n2 = list.size();
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < n2; ++i2) {
            Cookie cookie = Cookie.parse(httpUrl, (String)list.get(i2));
            if (cookie == null) continue;
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add((Object)cookie);
        }
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        return Collections.emptyList();
    }

    private static String parseDomain(String string2) {
        if (!string2.endsWith(".")) {
            String string3;
            if (string2.startsWith(".")) {
                string2 = string2.substring(1);
            }
            if ((string3 = Util.canonicalizeHost((String)string2)) != null) {
                return string3;
            }
            throw new IllegalArgumentException();
        }
        throw new IllegalArgumentException();
    }

    private static long parseExpires(String string2, int n2, int n3) {
        IllegalArgumentException illegalArgumentException;
        int n4 = Cookie.dateCharacterOffset(string2, n2, n3, false);
        Matcher matcher = TIME_PATTERN.matcher((CharSequence)string2);
        int n5 = -1;
        int n6 = -1;
        int n7 = -1;
        int n8 = -1;
        int n9 = -1;
        int n10 = -1;
        while (n4 < n3) {
            Pattern pattern;
            int n11 = Cookie.dateCharacterOffset(string2, n4 + 1, n3, true);
            matcher.region(n4, n11);
            if (n6 == -1 && matcher.usePattern(TIME_PATTERN).matches()) {
                n6 = Integer.parseInt((String)matcher.group(1));
                n9 = Integer.parseInt((String)matcher.group(2));
                n10 = Integer.parseInt((String)matcher.group(3));
            } else if (n7 == -1 && matcher.usePattern(DAY_OF_MONTH_PATTERN).matches()) {
                n7 = Integer.parseInt((String)matcher.group(1));
            } else if (n8 == -1 && matcher.usePattern(pattern = MONTH_PATTERN).matches()) {
                String string3 = matcher.group(1).toLowerCase(Locale.US);
                n8 = pattern.pattern().indexOf(string3) / 4;
            } else if (n5 == -1 && matcher.usePattern(YEAR_PATTERN).matches()) {
                n5 = Integer.parseInt((String)matcher.group(1));
            }
            n4 = Cookie.dateCharacterOffset(string2, n11 + 1, n3, false);
        }
        if (n5 >= 70 && n5 <= 99) {
            n5 += 1900;
        }
        if (n5 >= 0 && n5 <= 69) {
            n5 += 2000;
        }
        if (n5 >= 1601) {
            if (n8 != -1) {
                if (n7 >= 1 && n7 <= 31) {
                    if (n6 >= 0 && n6 <= 23) {
                        if (n9 >= 0 && n9 <= 59) {
                            if (n10 >= 0 && n10 <= 59) {
                                GregorianCalendar gregorianCalendar = new GregorianCalendar(Util.UTC);
                                gregorianCalendar.setLenient(false);
                                gregorianCalendar.set(1, n5);
                                gregorianCalendar.set(2, n8 - 1);
                                gregorianCalendar.set(5, n7);
                                gregorianCalendar.set(11, n6);
                                gregorianCalendar.set(12, n9);
                                gregorianCalendar.set(13, n10);
                                gregorianCalendar.set(14, 0);
                                return gregorianCalendar.getTimeInMillis();
                            }
                            throw new IllegalArgumentException();
                        }
                        throw new IllegalArgumentException();
                    }
                    throw new IllegalArgumentException();
                }
                throw new IllegalArgumentException();
            }
            throw new IllegalArgumentException();
        }
        illegalArgumentException = new IllegalArgumentException();
        throw illegalArgumentException;
    }

    private static long parseMaxAge(String string2) {
        try {
            long l2 = Long.parseLong((String)string2);
            if (l2 <= 0L) {
                return Long.MIN_VALUE;
            }
            return l2;
        }
        catch (NumberFormatException numberFormatException) {
            if (string2.matches("-?\\d+")) {
                if (string2.startsWith("-")) {
                    return Long.MIN_VALUE;
                }
                return Long.MAX_VALUE;
            }
            throw numberFormatException;
        }
    }

    private static boolean pathMatch(HttpUrl httpUrl, String string2) {
        String string3 = httpUrl.encodedPath();
        if (string3.equals((Object)string2)) {
            return true;
        }
        if (string3.startsWith(string2)) {
            if (string2.endsWith("/")) {
                return true;
            }
            if (string3.charAt(string2.length()) == '/') {
                return true;
            }
        }
        return false;
    }

    public String domain() {
        return this.domain;
    }

    public boolean equals(@Nullable Object object) {
        if (!(object instanceof Cookie)) {
            return false;
        }
        Cookie cookie = (Cookie)object;
        boolean bl = cookie.name.equals((Object)this.name);
        boolean bl2 = false;
        if (bl) {
            boolean bl3 = cookie.value.equals((Object)this.value);
            bl2 = false;
            if (bl3) {
                boolean bl4 = cookie.domain.equals((Object)this.domain);
                bl2 = false;
                if (bl4) {
                    boolean bl5 = cookie.path.equals((Object)this.path);
                    bl2 = false;
                    if (bl5) {
                        long l2 = cookie.expiresAt LCMP this.expiresAt;
                        bl2 = false;
                        if (l2 == false) {
                            boolean bl6 = cookie.secure;
                            boolean bl7 = this.secure;
                            bl2 = false;
                            if (bl6 == bl7) {
                                boolean bl8 = cookie.httpOnly;
                                boolean bl9 = this.httpOnly;
                                bl2 = false;
                                if (bl8 == bl9) {
                                    boolean bl10 = cookie.persistent;
                                    boolean bl11 = this.persistent;
                                    bl2 = false;
                                    if (bl10 == bl11) {
                                        boolean bl12 = cookie.hostOnly;
                                        boolean bl13 = this.hostOnly;
                                        bl2 = false;
                                        if (bl12 == bl13) {
                                            bl2 = true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return bl2;
    }

    public long expiresAt() {
        return this.expiresAt;
    }

    public int hashCode() {
        int n2 = 31 * (31 * (31 * (31 * (527 + this.name.hashCode()) + this.value.hashCode()) + this.domain.hashCode()) + this.path.hashCode());
        long l2 = this.expiresAt;
        return 31 * (31 * (31 * (31 * (n2 + (int)(l2 ^ l2 >>> 32)) + (true ^ this.secure)) + (true ^ this.httpOnly)) + (true ^ this.persistent)) + (true ^ this.hostOnly);
    }

    public boolean hostOnly() {
        return this.hostOnly;
    }

    public boolean httpOnly() {
        return this.httpOnly;
    }

    public boolean matches(HttpUrl httpUrl) {
        boolean bl = this.hostOnly ? httpUrl.host().equals((Object)this.domain) : Cookie.domainMatch(httpUrl.host(), this.domain);
        if (!bl) {
            return false;
        }
        if (!Cookie.pathMatch(httpUrl, this.path)) {
            return false;
        }
        return !this.secure || httpUrl.isHttps();
    }

    public String name() {
        return this.name;
    }

    public String path() {
        return this.path;
    }

    public boolean persistent() {
        return this.persistent;
    }

    public boolean secure() {
        return this.secure;
    }

    public String toString() {
        return this.toString(false);
    }

    String toString(boolean bl) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.name);
        stringBuilder.append('=');
        stringBuilder.append(this.value);
        if (this.persistent) {
            if (this.expiresAt == Long.MIN_VALUE) {
                stringBuilder.append("; max-age=0");
            } else {
                stringBuilder.append("; expires=");
                stringBuilder.append(HttpDate.format((Date)new Date(this.expiresAt)));
            }
        }
        if (!this.hostOnly) {
            stringBuilder.append("; domain=");
            if (bl) {
                stringBuilder.append(".");
            }
            stringBuilder.append(this.domain);
        }
        stringBuilder.append("; path=");
        stringBuilder.append(this.path);
        if (this.secure) {
            stringBuilder.append("; secure");
        }
        if (this.httpOnly) {
            stringBuilder.append("; httponly");
        }
        return stringBuilder.toString();
    }

    public String value() {
        return this.value;
    }

    public static final class Builder {
        @Nullable
        String domain;
        long expiresAt = 253402300799999L;
        boolean hostOnly;
        boolean httpOnly;
        @Nullable
        String name;
        String path = "/";
        boolean persistent;
        boolean secure;
        @Nullable
        String value;

        private Builder domain(String string2, boolean bl) {
            Objects.requireNonNull((Object)string2, (String)"domain == null");
            String string3 = Util.canonicalizeHost((String)string2);
            if (string3 != null) {
                this.domain = string3;
                this.hostOnly = bl;
                return this;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unexpected domain: ");
            stringBuilder.append(string2);
            throw new IllegalArgumentException(stringBuilder.toString());
        }

        public Cookie build() {
            return new Cookie(this);
        }

        public Builder domain(String string2) {
            return this.domain(string2, false);
        }

        public Builder expiresAt(long l2) {
            if (l2 <= 0L) {
                l2 = Long.MIN_VALUE;
            }
            if (l2 > 253402300799999L) {
                l2 = 253402300799999L;
            }
            this.expiresAt = l2;
            this.persistent = true;
            return this;
        }

        public Builder hostOnlyDomain(String string2) {
            return this.domain(string2, true);
        }

        public Builder httpOnly() {
            this.httpOnly = true;
            return this;
        }

        public Builder name(String string2) {
            Objects.requireNonNull((Object)string2, (String)"name == null");
            if (string2.trim().equals((Object)string2)) {
                this.name = string2;
                return this;
            }
            throw new IllegalArgumentException("name is not trimmed");
        }

        public Builder path(String string2) {
            if (string2.startsWith("/")) {
                this.path = string2;
                return this;
            }
            throw new IllegalArgumentException("path must start with '/'");
        }

        public Builder secure() {
            this.secure = true;
            return this;
        }

        public Builder value(String string2) {
            Objects.requireNonNull((Object)string2, (String)"value == null");
            if (string2.trim().equals((Object)string2)) {
                this.value = string2;
                return this;
            }
            throw new IllegalArgumentException("value is not trimmed");
        }
    }

}


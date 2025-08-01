/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.common.base.Preconditions
 *  com.applovin.exoplayer2.common.base.Predicate
 *  java.lang.CharSequence
 *  java.lang.Character
 *  java.lang.Deprecated
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Arrays
 *  java.util.BitSet
 */
package com.applovin.exoplayer2.common.base;

import com.applovin.exoplayer2.common.base.Preconditions;
import com.applovin.exoplayer2.common.base.Predicate;
import java.util.Arrays;
import java.util.BitSet;

public abstract class CharMatcher
implements Predicate<Character> {
    protected CharMatcher() {
    }

    public static CharMatcher any() {
        return b.a;
    }

    public static CharMatcher anyOf(CharSequence charSequence) {
        int n2 = charSequence.length();
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 != 2) {
                    return new c(charSequence);
                }
                return CharMatcher.isEither(charSequence.charAt(0), charSequence.charAt(1));
            }
            return CharMatcher.is(charSequence.charAt(0));
        }
        return CharMatcher.none();
    }

    public static CharMatcher ascii() {
        return d.a;
    }

    public static CharMatcher breakingWhitespace() {
        return e.a;
    }

    @Deprecated
    public static CharMatcher digit() {
        return f.a;
    }

    private String finishCollapseFrom(CharSequence charSequence, int n2, int n3, char c2, StringBuilder stringBuilder, boolean bl) {
        while (n2 < n3) {
            char c3 = charSequence.charAt(n2);
            if (this.matches(c3)) {
                if (!bl) {
                    stringBuilder.append(c2);
                    bl = true;
                }
            } else {
                stringBuilder.append(c3);
                bl = false;
            }
            ++n2;
        }
        return stringBuilder.toString();
    }

    public static CharMatcher forPredicate(Predicate<? super Character> predicate) {
        if (predicate instanceof CharMatcher) {
            return (CharMatcher)predicate;
        }
        return new h(predicate);
    }

    public static CharMatcher inRange(char c2, char c3) {
        return new i(c2, c3);
    }

    @Deprecated
    public static CharMatcher invisible() {
        return j.a;
    }

    public static CharMatcher is(char c2) {
        return new k(c2);
    }

    private static l isEither(char c2, char c3) {
        return new l(c2, c3);
    }

    public static CharMatcher isNot(char c2) {
        return new m(c2);
    }

    @Deprecated
    public static CharMatcher javaDigit() {
        return n.a;
    }

    public static CharMatcher javaIsoControl() {
        return o.a;
    }

    @Deprecated
    public static CharMatcher javaLetter() {
        return p.a;
    }

    @Deprecated
    public static CharMatcher javaLetterOrDigit() {
        return q.a;
    }

    @Deprecated
    public static CharMatcher javaLowerCase() {
        return r.a;
    }

    @Deprecated
    public static CharMatcher javaUpperCase() {
        return s.a;
    }

    public static CharMatcher none() {
        return w.a;
    }

    public static CharMatcher noneOf(CharSequence charSequence) {
        return CharMatcher.anyOf(charSequence).negate();
    }

    private static String showCharacter(char c2) {
        char[] arrc = new char[]{'\\', 'u', '\u0000', '\u0000', '\u0000', '\u0000'};
        for (int i2 = 0; i2 < 4; ++i2) {
            arrc[5 - i2] = "0123456789ABCDEF".charAt(c2 & 15);
            c2 = (char)(c2 >> 4);
        }
        return String.copyValueOf((char[])arrc);
    }

    @Deprecated
    public static CharMatcher singleWidth() {
        return z.a;
    }

    public static CharMatcher whitespace() {
        return aa.b;
    }

    public CharMatcher and(CharMatcher charMatcher) {
        return new a(this, charMatcher);
    }

    @Deprecated
    public boolean apply(Character c2) {
        return this.matches(c2.charValue());
    }

    public String collapseFrom(CharSequence charSequence, char c2) {
        int n2 = charSequence.length();
        for (int i2 = 0; i2 < n2; ++i2) {
            char c3 = charSequence.charAt(i2);
            if (!this.matches(c3)) continue;
            if (!(c3 != c2 || i2 != n2 - 1 && this.matches(charSequence.charAt(i2 + 1)))) {
                ++i2;
                continue;
            }
            StringBuilder stringBuilder = new StringBuilder(n2);
            stringBuilder.append(charSequence, 0, i2);
            stringBuilder.append(c2);
            return this.finishCollapseFrom(charSequence, i2 + 1, n2, c2, stringBuilder, true);
        }
        return charSequence.toString();
    }

    public int countIn(CharSequence charSequence) {
        int n2 = 0;
        for (int i2 = 0; i2 < charSequence.length(); ++i2) {
            if (!this.matches(charSequence.charAt(i2))) continue;
            ++n2;
        }
        return n2;
    }

    public int indexIn(CharSequence charSequence) {
        return this.indexIn(charSequence, 0);
    }

    public int indexIn(CharSequence charSequence, int n2) {
        int n3 = charSequence.length();
        Preconditions.checkPositionIndex((int)n2, (int)n3);
        while (n2 < n3) {
            if (this.matches(charSequence.charAt(n2))) {
                return n2;
            }
            ++n2;
        }
        return -1;
    }

    public int lastIndexIn(CharSequence charSequence) {
        for (int i2 = -1 + charSequence.length(); i2 >= 0; --i2) {
            if (!this.matches(charSequence.charAt(i2))) continue;
            return i2;
        }
        return -1;
    }

    public abstract boolean matches(char var1);

    public boolean matchesAllOf(CharSequence charSequence) {
        for (int i2 = charSequence.length() - 1; i2 >= 0; --i2) {
            if (this.matches(charSequence.charAt(i2))) continue;
            return false;
        }
        return true;
    }

    public boolean matchesAnyOf(CharSequence charSequence) {
        return true ^ this.matchesNoneOf(charSequence);
    }

    public boolean matchesNoneOf(CharSequence charSequence) {
        return this.indexIn(charSequence) == -1;
    }

    public CharMatcher negate() {
        return new u(this);
    }

    public CharMatcher or(CharMatcher charMatcher) {
        return new x(this, charMatcher);
    }

    public String removeFrom(CharSequence charSequence) {
        String string = charSequence.toString();
        int n2 = this.indexIn(string);
        if (n2 == -1) {
            return string;
        }
        char[] arrc = string.toCharArray();
        int n3 = 1;
        block0 : do {
            ++n2;
            do {
                if (n2 == arrc.length) {
                    return new String(arrc, 0, n2 - n3);
                }
                if (this.matches(arrc[n2])) {
                    ++n3;
                    continue block0;
                }
                arrc[n2 - n3] = arrc[n2];
                ++n2;
            } while (true);
            break;
        } while (true);
    }

    public String replaceFrom(CharSequence charSequence, char c2) {
        String string = charSequence.toString();
        int n2 = this.indexIn(string);
        if (n2 == -1) {
            return string;
        }
        char[] arrc = string.toCharArray();
        arrc[n2] = c2;
        while (++n2 < arrc.length) {
            if (!this.matches(arrc[n2])) continue;
            arrc[n2] = c2;
        }
        return new String(arrc);
    }

    public String replaceFrom(CharSequence charSequence, CharSequence charSequence2) {
        int n2 = charSequence2.length();
        if (n2 == 0) {
            return this.removeFrom(charSequence);
        }
        int n3 = 0;
        if (n2 == 1) {
            return this.replaceFrom(charSequence, charSequence2.charAt(0));
        }
        String string = charSequence.toString();
        int n4 = this.indexIn(string);
        if (n4 == -1) {
            return string;
        }
        int n5 = string.length();
        StringBuilder stringBuilder = new StringBuilder(16 + n5 * 3 / 2);
        do {
            stringBuilder.append((CharSequence)string, n3, n4);
            stringBuilder.append(charSequence2);
            n3 = n4 + 1;
        } while ((n4 = this.indexIn(string, n3)) != -1);
        stringBuilder.append((CharSequence)string, n3, n5);
        return stringBuilder.toString();
    }

    public String retainFrom(CharSequence charSequence) {
        return this.negate().removeFrom(charSequence);
    }

    void setBits(BitSet bitSet) {
        for (int i2 = 65535; i2 >= 0; --i2) {
            if (!this.matches((char)i2)) continue;
            bitSet.set(i2);
        }
    }

    public String toString() {
        return super.toString();
    }

    public String trimAndCollapseFrom(CharSequence charSequence, char c2) {
        int n2;
        int n3;
        int n4 = charSequence.length();
        int n5 = n4 - 1;
        for (n2 = 0; n2 < n4 && this.matches(charSequence.charAt(n2)); ++n2) {
        }
        for (n3 = n5; n3 > n2 && this.matches(charSequence.charAt(n3)); --n3) {
        }
        if (n2 == 0 && n3 == n5) {
            return this.collapseFrom(charSequence, c2);
        }
        int n6 = n3 + 1;
        return this.finishCollapseFrom(charSequence, n2, n6, c2, new StringBuilder(n6 - n2), false);
    }

    public String trimFrom(CharSequence charSequence) {
        int n2;
        int n3;
        int n4 = charSequence.length();
        for (n3 = 0; n3 < n4 && this.matches(charSequence.charAt(n3)); ++n3) {
        }
        for (n2 = n4 - 1; n2 > n3 && this.matches(charSequence.charAt(n2)); --n2) {
        }
        return charSequence.subSequence(n3, n2 + 1).toString();
    }

    public String trimLeadingFrom(CharSequence charSequence) {
        int n2 = charSequence.length();
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.matches(charSequence.charAt(i2))) continue;
            return charSequence.subSequence(i2, n2).toString();
        }
        return "";
    }

    public String trimTrailingFrom(CharSequence charSequence) {
        for (int i2 = -1 + charSequence.length(); i2 >= 0; --i2) {
            if (this.matches(charSequence.charAt(i2))) continue;
            return charSequence.subSequence(0, i2 + 1).toString();
        }
        return "";
    }

    private static final class a
    extends CharMatcher {
        final CharMatcher a;
        final CharMatcher b;

        a(CharMatcher charMatcher, CharMatcher charMatcher2) {
            this.a = (CharMatcher)Preconditions.checkNotNull((Object)charMatcher);
            this.b = (CharMatcher)Preconditions.checkNotNull((Object)charMatcher2);
        }

        @Override
        public boolean matches(char c2) {
            return this.a.matches(c2) && this.b.matches(c2);
        }

        @Override
        void setBits(BitSet bitSet) {
            BitSet bitSet2 = new BitSet();
            this.a.setBits(bitSet2);
            BitSet bitSet3 = new BitSet();
            this.b.setBits(bitSet3);
            bitSet2.and(bitSet3);
            bitSet.or(bitSet2);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("CharMatcher.and(");
            stringBuilder.append((Object)this.a);
            stringBuilder.append(", ");
            stringBuilder.append((Object)this.b);
            stringBuilder.append(")");
            return stringBuilder.toString();
        }
    }

    static final class aa
    extends t {
        static final int a = Integer.numberOfLeadingZeros((int)31);
        static final aa b = new aa();

        aa() {
            super("CharMatcher.whitespace()");
        }

        @Override
        public boolean matches(char c2) {
            return "\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001\u202f\u00a0\f\u2009\u3000\u2004\u3000\u3000\u2028\n\u2007\u3000".charAt(1682554634 * c2 >>> a) == c2;
        }

        @Override
        void setBits(BitSet bitSet) {
            for (int i2 = 0; i2 < 32; ++i2) {
                bitSet.set((int)"\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001\u202f\u00a0\f\u2009\u3000\u2004\u3000\u3000\u2028\n\u2007\u3000".charAt(i2));
            }
        }
    }

    private static final class b
    extends t {
        static final b a = new b();

        private b() {
            super("CharMatcher.any()");
        }

        @Override
        public CharMatcher and(CharMatcher charMatcher) {
            return (CharMatcher)Preconditions.checkNotNull((Object)charMatcher);
        }

        @Override
        public String collapseFrom(CharSequence charSequence, char c2) {
            if (charSequence.length() == 0) {
                return "";
            }
            return String.valueOf((char)c2);
        }

        @Override
        public int countIn(CharSequence charSequence) {
            return charSequence.length();
        }

        @Override
        public int indexIn(CharSequence charSequence) {
            if (charSequence.length() == 0) {
                return -1;
            }
            return 0;
        }

        @Override
        public int indexIn(CharSequence charSequence, int n2) {
            int n3 = charSequence.length();
            Preconditions.checkPositionIndex((int)n2, (int)n3);
            if (n2 == n3) {
                n2 = -1;
            }
            return n2;
        }

        @Override
        public int lastIndexIn(CharSequence charSequence) {
            return -1 + charSequence.length();
        }

        @Override
        public boolean matches(char c2) {
            return true;
        }

        @Override
        public boolean matchesAllOf(CharSequence charSequence) {
            Preconditions.checkNotNull((Object)charSequence);
            return true;
        }

        @Override
        public boolean matchesNoneOf(CharSequence charSequence) {
            return charSequence.length() == 0;
        }

        @Override
        public CharMatcher negate() {
            return b.none();
        }

        @Override
        public CharMatcher or(CharMatcher charMatcher) {
            Preconditions.checkNotNull((Object)charMatcher);
            return this;
        }

        @Override
        public String removeFrom(CharSequence charSequence) {
            Preconditions.checkNotNull((Object)charSequence);
            return "";
        }

        @Override
        public String replaceFrom(CharSequence charSequence, char c2) {
            char[] arrc = new char[charSequence.length()];
            Arrays.fill((char[])arrc, (char)c2);
            return new String(arrc);
        }

        @Override
        public String replaceFrom(CharSequence charSequence, CharSequence charSequence2) {
            StringBuilder stringBuilder = new StringBuilder(charSequence.length() * charSequence2.length());
            for (int i2 = 0; i2 < charSequence.length(); ++i2) {
                stringBuilder.append(charSequence2);
            }
            return stringBuilder.toString();
        }

        @Override
        public String trimFrom(CharSequence charSequence) {
            Preconditions.checkNotNull((Object)charSequence);
            return "";
        }
    }

    private static final class c
    extends CharMatcher {
        private final char[] a;

        public c(CharSequence charSequence) {
            char[] arrc = charSequence.toString().toCharArray();
            this.a = arrc;
            Arrays.sort((char[])arrc);
        }

        @Override
        public boolean matches(char c2) {
            return Arrays.binarySearch((char[])this.a, (char)c2) >= 0;
        }

        @Override
        void setBits(BitSet bitSet) {
            char[] arrc = this.a;
            int n2 = arrc.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                bitSet.set((int)arrc[i2]);
            }
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder = new StringBuilder("CharMatcher.anyOf(\"");
            char[] arrc = this.a;
            int n2 = arrc.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                stringBuilder.append(CharMatcher.showCharacter(arrc[i2]));
            }
            stringBuilder.append("\")");
            return stringBuilder.toString();
        }
    }

    private static final class d
    extends t {
        static final d a = new d();

        d() {
            super("CharMatcher.ascii()");
        }

        @Override
        public boolean matches(char c2) {
            return c2 <= '';
        }
    }

    private static final class e
    extends CharMatcher {
        static final CharMatcher a = new e();

        private e() {
        }

        /*
         * Exception decompiling
         */
        @Override
        public boolean matches(char var1_1) {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous
            // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:478)
            // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:61)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:372)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
            // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
            // org.benf.cfr.reader.entities.g.p(Method.java:396)
            // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
            // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
            // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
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

        @Override
        public String toString() {
            return "CharMatcher.breakingWhitespace()";
        }
    }

    private static final class f
    extends y {
        static final f a = new f();

        private f() {
            super("CharMatcher.digit()", f.a(), f.b());
        }

        private static char[] a() {
            return "0\u0660\u06f0\u07c0\u0966\u09e6\u0a66\u0ae6\u0b66\u0be6\u0c66\u0ce6\u0d66\u0de6\u0e50\u0ed0\u0f20\u1040\u1090\u17e0\u1810\u1946\u19d0\u1a80\u1a90\u1b50\u1bb0\u1c40\u1c50\ua620\ua8d0\ua900\ua9d0\ua9f0\uaa50\uabf0\uff10".toCharArray();
        }

        private static char[] b() {
            char[] arrc = new char[37];
            for (int i2 = 0; i2 < 37; ++i2) {
                arrc[i2] = (char)(9 + "0\u0660\u06f0\u07c0\u0966\u09e6\u0a66\u0ae6\u0b66\u0be6\u0c66\u0ce6\u0d66\u0de6\u0e50\u0ed0\u0f20\u1040\u1090\u17e0\u1810\u1946\u19d0\u1a80\u1a90\u1b50\u1bb0\u1c40\u1c50\ua620\ua8d0\ua900\ua9d0\ua9f0\uaa50\uabf0\uff10".charAt(i2));
            }
            return arrc;
        }
    }

    static abstract class g
    extends CharMatcher {
        g() {
        }

        @Override
        public CharMatcher negate() {
            return new v(this);
        }
    }

    private static final class h
    extends CharMatcher {
        private final Predicate<? super Character> a;

        h(Predicate<? super Character> predicate) {
            this.a = (Predicate)Preconditions.checkNotNull(predicate);
        }

        @Override
        public boolean apply(Character c2) {
            return this.a.apply(Preconditions.checkNotNull((Object)c2));
        }

        @Override
        public boolean matches(char c2) {
            return this.a.apply((Object)Character.valueOf((char)c2));
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("CharMatcher.forPredicate(");
            stringBuilder.append(this.a);
            stringBuilder.append(")");
            return stringBuilder.toString();
        }
    }

    private static final class i
    extends g {
        private final char a;
        private final char b;

        i(char c2, char c3) {
            boolean bl = c3 >= c2;
            Preconditions.checkArgument((boolean)bl);
            this.a = c2;
            this.b = c3;
        }

        @Override
        public boolean matches(char c2) {
            return this.a <= c2 && c2 <= this.b;
        }

        @Override
        void setBits(BitSet bitSet) {
            bitSet.set((int)this.a, '\u0001' + this.b);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("CharMatcher.inRange('");
            stringBuilder.append(CharMatcher.showCharacter(this.a));
            stringBuilder.append("', '");
            stringBuilder.append(CharMatcher.showCharacter(this.b));
            stringBuilder.append("')");
            return stringBuilder.toString();
        }
    }

    private static final class j
    extends y {
        static final j a = new j();

        private j() {
            super("CharMatcher.invisible()", "\u0000\u00ad\u0600\u061c\u06dd\u070f\u08e2\u1680\u180e\u2000\u2028\u205f\u2066\u3000\ud800\ufeff\ufff9".toCharArray(), " \u00a0\u00ad\u0605\u061c\u06dd\u070f\u08e2\u1680\u180e\u200f\u202f\u2064\u206f\u3000\uf8ff\ufeff\ufffb".toCharArray());
        }
    }

    private static final class k
    extends g {
        private final char a;

        k(char c2) {
            this.a = c2;
        }

        @Override
        public CharMatcher and(CharMatcher charMatcher) {
            if (charMatcher.matches(this.a)) {
                return this;
            }
            return k.none();
        }

        @Override
        public boolean matches(char c2) {
            return c2 == this.a;
        }

        @Override
        public CharMatcher negate() {
            return k.isNot(this.a);
        }

        @Override
        public CharMatcher or(CharMatcher charMatcher) {
            if (charMatcher.matches(this.a)) {
                return charMatcher;
            }
            return super.or(charMatcher);
        }

        @Override
        public String replaceFrom(CharSequence charSequence, char c2) {
            return charSequence.toString().replace(this.a, c2);
        }

        @Override
        void setBits(BitSet bitSet) {
            bitSet.set((int)this.a);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("CharMatcher.is('");
            stringBuilder.append(CharMatcher.showCharacter(this.a));
            stringBuilder.append("')");
            return stringBuilder.toString();
        }
    }

    private static final class l
    extends g {
        private final char a;
        private final char b;

        l(char c2, char c3) {
            this.a = c2;
            this.b = c3;
        }

        @Override
        public boolean matches(char c2) {
            return c2 == this.a || c2 == this.b;
            {
            }
        }

        @Override
        void setBits(BitSet bitSet) {
            bitSet.set((int)this.a);
            bitSet.set((int)this.b);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("CharMatcher.anyOf(\"");
            stringBuilder.append(CharMatcher.showCharacter(this.a));
            stringBuilder.append(CharMatcher.showCharacter(this.b));
            stringBuilder.append("\")");
            return stringBuilder.toString();
        }
    }

    private static final class m
    extends g {
        private final char a;

        m(char c2) {
            this.a = c2;
        }

        @Override
        public CharMatcher and(CharMatcher charMatcher) {
            if (charMatcher.matches(this.a)) {
                charMatcher = super.and(charMatcher);
            }
            return charMatcher;
        }

        @Override
        public boolean matches(char c2) {
            return c2 != this.a;
        }

        @Override
        public CharMatcher negate() {
            return m.is(this.a);
        }

        @Override
        public CharMatcher or(CharMatcher charMatcher) {
            if (charMatcher.matches(this.a)) {
                return m.any();
            }
            return this;
        }

        @Override
        void setBits(BitSet bitSet) {
            bitSet.set(0, (int)this.a);
            bitSet.set('\u0001' + this.a, 65536);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("CharMatcher.isNot('");
            stringBuilder.append(CharMatcher.showCharacter(this.a));
            stringBuilder.append("')");
            return stringBuilder.toString();
        }
    }

    private static final class n
    extends CharMatcher {
        static final n a = new n();

        private n() {
        }

        @Override
        public boolean matches(char c2) {
            return Character.isDigit((char)c2);
        }

        @Override
        public String toString() {
            return "CharMatcher.javaDigit()";
        }
    }

    private static final class o
    extends t {
        static final o a = new o();

        private o() {
            super("CharMatcher.javaIsoControl()");
        }

        @Override
        public boolean matches(char c2) {
            return c2 <= '\u001f' || c2 >= '' && c2 <= '\u009f';
            {
            }
        }
    }

    private static final class p
    extends CharMatcher {
        static final p a = new p();

        private p() {
        }

        @Override
        public boolean matches(char c2) {
            return Character.isLetter((char)c2);
        }

        @Override
        public String toString() {
            return "CharMatcher.javaLetter()";
        }
    }

    private static final class q
    extends CharMatcher {
        static final q a = new q();

        private q() {
        }

        @Override
        public boolean matches(char c2) {
            return Character.isLetterOrDigit((char)c2);
        }

        @Override
        public String toString() {
            return "CharMatcher.javaLetterOrDigit()";
        }
    }

    private static final class r
    extends CharMatcher {
        static final r a = new r();

        private r() {
        }

        @Override
        public boolean matches(char c2) {
            return Character.isLowerCase((char)c2);
        }

        @Override
        public String toString() {
            return "CharMatcher.javaLowerCase()";
        }
    }

    private static final class s
    extends CharMatcher {
        static final s a = new s();

        private s() {
        }

        @Override
        public boolean matches(char c2) {
            return Character.isUpperCase((char)c2);
        }

        @Override
        public String toString() {
            return "CharMatcher.javaUpperCase()";
        }
    }

    static abstract class t
    extends g {
        private final String a;

        t(String string) {
            this.a = (String)Preconditions.checkNotNull((Object)string);
        }

        @Override
        public final String toString() {
            return this.a;
        }
    }

    private static class u
    extends CharMatcher {
        final CharMatcher a;

        u(CharMatcher charMatcher) {
            this.a = (CharMatcher)Preconditions.checkNotNull((Object)charMatcher);
        }

        @Override
        public int countIn(CharSequence charSequence) {
            return charSequence.length() - this.a.countIn(charSequence);
        }

        @Override
        public boolean matches(char c2) {
            return true ^ this.a.matches(c2);
        }

        @Override
        public boolean matchesAllOf(CharSequence charSequence) {
            return this.a.matchesNoneOf(charSequence);
        }

        @Override
        public boolean matchesNoneOf(CharSequence charSequence) {
            return this.a.matchesAllOf(charSequence);
        }

        @Override
        public CharMatcher negate() {
            return this.a;
        }

        @Override
        void setBits(BitSet bitSet) {
            BitSet bitSet2 = new BitSet();
            this.a.setBits(bitSet2);
            bitSet2.flip(0, 65536);
            bitSet.or(bitSet2);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((Object)this.a);
            stringBuilder.append(".negate()");
            return stringBuilder.toString();
        }
    }

    static class v
    extends u {
        v(CharMatcher charMatcher) {
            super(charMatcher);
        }
    }

    private static final class w
    extends t {
        static final w a = new w();

        private w() {
            super("CharMatcher.none()");
        }

        @Override
        public CharMatcher and(CharMatcher charMatcher) {
            Preconditions.checkNotNull((Object)charMatcher);
            return this;
        }

        @Override
        public String collapseFrom(CharSequence charSequence, char c2) {
            return charSequence.toString();
        }

        @Override
        public int countIn(CharSequence charSequence) {
            Preconditions.checkNotNull((Object)charSequence);
            return 0;
        }

        @Override
        public int indexIn(CharSequence charSequence) {
            Preconditions.checkNotNull((Object)charSequence);
            return -1;
        }

        @Override
        public int indexIn(CharSequence charSequence, int n2) {
            Preconditions.checkPositionIndex((int)n2, (int)charSequence.length());
            return -1;
        }

        @Override
        public int lastIndexIn(CharSequence charSequence) {
            Preconditions.checkNotNull((Object)charSequence);
            return -1;
        }

        @Override
        public boolean matches(char c2) {
            return false;
        }

        @Override
        public boolean matchesAllOf(CharSequence charSequence) {
            return charSequence.length() == 0;
        }

        @Override
        public boolean matchesNoneOf(CharSequence charSequence) {
            Preconditions.checkNotNull((Object)charSequence);
            return true;
        }

        @Override
        public CharMatcher negate() {
            return w.any();
        }

        @Override
        public CharMatcher or(CharMatcher charMatcher) {
            return (CharMatcher)Preconditions.checkNotNull((Object)charMatcher);
        }

        @Override
        public String removeFrom(CharSequence charSequence) {
            return charSequence.toString();
        }

        @Override
        public String replaceFrom(CharSequence charSequence, char c2) {
            return charSequence.toString();
        }

        @Override
        public String replaceFrom(CharSequence charSequence, CharSequence charSequence2) {
            Preconditions.checkNotNull((Object)charSequence2);
            return charSequence.toString();
        }

        @Override
        public String trimFrom(CharSequence charSequence) {
            return charSequence.toString();
        }

        @Override
        public String trimLeadingFrom(CharSequence charSequence) {
            return charSequence.toString();
        }

        @Override
        public String trimTrailingFrom(CharSequence charSequence) {
            return charSequence.toString();
        }
    }

    private static final class x
    extends CharMatcher {
        final CharMatcher a;
        final CharMatcher b;

        x(CharMatcher charMatcher, CharMatcher charMatcher2) {
            this.a = (CharMatcher)Preconditions.checkNotNull((Object)charMatcher);
            this.b = (CharMatcher)Preconditions.checkNotNull((Object)charMatcher2);
        }

        @Override
        public boolean matches(char c2) {
            return this.a.matches(c2) || this.b.matches(c2);
            {
            }
        }

        @Override
        void setBits(BitSet bitSet) {
            this.a.setBits(bitSet);
            this.b.setBits(bitSet);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("CharMatcher.or(");
            stringBuilder.append((Object)this.a);
            stringBuilder.append(", ");
            stringBuilder.append((Object)this.b);
            stringBuilder.append(")");
            return stringBuilder.toString();
        }
    }

    private static class y
    extends CharMatcher {
        private final String a;
        private final char[] b;
        private final char[] c;

        y(String string, char[] arrc, char[] arrc2) {
            this.a = string;
            this.b = arrc;
            this.c = arrc2;
            boolean bl = arrc.length == arrc2.length;
            Preconditions.checkArgument((boolean)bl);
            int n2 = 0;
            while (n2 < arrc.length) {
                boolean bl2 = arrc[n2] <= arrc2[n2];
                Preconditions.checkArgument((boolean)bl2);
                int n3 = n2 + 1;
                if (n3 < arrc.length) {
                    boolean bl3 = arrc2[n2] < arrc[n3];
                    Preconditions.checkArgument((boolean)bl3);
                }
                n2 = n3;
            }
        }

        @Override
        public boolean matches(char c2) {
            int n2 = Arrays.binarySearch((char[])this.b, (char)c2);
            if (n2 >= 0) {
                return true;
            }
            int n3 = ~n2 - 1;
            return n3 >= 0 && c2 <= this.c[n3];
        }

        @Override
        public String toString() {
            return this.a;
        }
    }

    private static final class z
    extends y {
        static final z a = new z();

        private z() {
            super("CharMatcher.singleWidth()", "\u0000\u05be\u05d0\u05f3\u0600\u0750\u0e00\u1e00\u2100\ufb50\ufe70\uff61".toCharArray(), "\u04f9\u05be\u05ea\u05f4\u06ff\u077f\u0e7f\u20af\u213a\ufdff\ufeff\uffdc".toCharArray());
        }
    }

}


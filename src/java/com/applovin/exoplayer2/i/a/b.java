/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Color
 *  android.text.Layout
 *  android.text.Layout$Alignment
 *  android.text.SpannableString
 *  android.text.SpannableStringBuilder
 *  android.text.style.BackgroundColorSpan
 *  android.text.style.ForegroundColorSpan
 *  android.text.style.StyleSpan
 *  android.text.style.UnderlineSpan
 *  com.applovin.exoplayer2.l.q
 *  com.applovin.exoplayer2.l.x
 *  java.lang.CharSequence
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.nio.ByteBuffer
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.Comparator
 *  java.util.List
 */
package com.applovin.exoplayer2.i.a;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.applovin.exoplayer2.i.a;
import com.applovin.exoplayer2.i.a.b$a$$ExternalSyntheticLambda0;
import com.applovin.exoplayer2.i.a.d;
import com.applovin.exoplayer2.i.f;
import com.applovin.exoplayer2.i.h;
import com.applovin.exoplayer2.i.j;
import com.applovin.exoplayer2.i.k;
import com.applovin.exoplayer2.l.e;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.x;
import com.applovin.exoplayer2.l.y;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public final class b
extends com.applovin.exoplayer2.i.a.c {
    private final y a = new y();
    private final x b = new x();
    private int c = -1;
    private final boolean d;
    private final int e;
    private final b[] f;
    private b g;
    private List<com.applovin.exoplayer2.i.a> h;
    private List<com.applovin.exoplayer2.i.a> i;
    private c j;
    private int k;

    public b(int n2, List<byte[]> list) {
        boolean bl = true;
        if (n2 == -1) {
            n2 = 1;
        }
        this.e = n2;
        if (list == null || !e.a(list)) {
            bl = false;
        }
        this.d = bl;
        this.f = new b[8];
        for (int i2 = 0; i2 < 8; ++i2) {
            this.f[i2] = new b();
        }
        this.g = this.f[0];
    }

    /*
     * Exception decompiling
     */
    private void a(int var1_1) {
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

    private void b(int n2) {
        switch (n2) {
            int n3;
            default: {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Invalid C1 command: ");
                stringBuilder.append(n2);
                q.c((String)"Cea708Decoder", (String)stringBuilder.toString());
                return;
            }
            case 152: 
            case 153: 
            case 154: 
            case 155: 
            case 156: 
            case 157: 
            case 158: 
            case 159: {
                int n4 = n2 - 152;
                this.i(n4);
                if (this.k == n4) break;
                this.k = n4;
                this.g = this.f[n4];
                return;
            }
            case 151: {
                if (!this.g.d()) {
                    this.b.b(32);
                    return;
                }
                this.p();
                return;
            }
            case 146: {
                if (!this.g.d()) {
                    this.b.b(16);
                    return;
                }
                this.o();
                return;
            }
            case 145: {
                if (!this.g.d()) {
                    this.b.b(24);
                    return;
                }
                this.n();
                return;
            }
            case 144: {
                if (!this.g.d()) {
                    this.b.b(16);
                    return;
                }
                this.m();
                return;
            }
            case 143: {
                this.r();
                return;
            }
            case 141: {
                this.b.b(8);
                return;
            }
            case 140: {
                for (n3 = 1; n3 <= 8; n3 += 1) {
                    if (!this.b.e()) continue;
                    this.f[8 - n3].b();
                }
                break;
            }
            case 139: {
                for (int i2 = 1; i2 <= 8; ++i2) {
                    if (!this.b.e()) continue;
                    b b2 = this.f[8 - i2];
                    b2.a(n3 ^ b2.e());
                }
                break;
            }
            case 138: {
                while (n3 <= 8) {
                    if (this.b.e()) {
                        this.f[8 - n3].a(false);
                    }
                    n3 += 1;
                }
                break;
            }
            case 137: {
                for (int i3 = 1; i3 <= 8; ++i3) {
                    if (!this.b.e()) continue;
                    this.f[8 - i3].a((boolean)n3);
                }
                break;
            }
            case 136: {
                while (n3 <= 8) {
                    if (this.b.e()) {
                        this.f[8 - n3].c();
                    }
                    n3 += 1;
                }
                break;
            }
            case 128: 
            case 129: 
            case 130: 
            case 131: 
            case 132: 
            case 133: 
            case 134: 
            case 135: {
                int n5 = n2 - 128;
                if (this.k == n5) break;
                this.k = n5;
                this.g = this.f[n5];
            }
            case 142: 
        }
    }

    private void c(int n2) {
        if (n2 <= 7) {
            return;
        }
        if (n2 <= 15) {
            this.b.b(8);
            return;
        }
        if (n2 <= 23) {
            this.b.b(16);
            return;
        }
        if (n2 <= 31) {
            this.b.b(24);
        }
    }

    private void d(int n2) {
        if (n2 <= 135) {
            this.b.b(32);
            return;
        }
        if (n2 <= 143) {
            this.b.b(40);
            return;
        }
        if (n2 <= 159) {
            this.b.b(2);
            int n3 = this.b.c(6);
            this.b.b(n3 * 8);
        }
    }

    private void e(int n2) {
        if (n2 == 127) {
            this.g.a('\u266b');
            return;
        }
        this.g.a((char)(n2 & 255));
    }

    private void f(int n2) {
        this.g.a((char)(n2 & 255));
    }

    private void g(int n2) {
        if (n2 != 32) {
            if (n2 != 33) {
                if (n2 != 37) {
                    if (n2 != 42) {
                        if (n2 != 44) {
                            if (n2 != 63) {
                                if (n2 != 57) {
                                    if (n2 != 58) {
                                        if (n2 != 60) {
                                            if (n2 != 61) {
                                                switch (n2) {
                                                    default: {
                                                        switch (n2) {
                                                            default: {
                                                                StringBuilder stringBuilder = new StringBuilder();
                                                                stringBuilder.append("Invalid G2 character: ");
                                                                stringBuilder.append(n2);
                                                                q.c((String)"Cea708Decoder", (String)stringBuilder.toString());
                                                                return;
                                                            }
                                                            case 127: {
                                                                this.g.a('\u250c');
                                                                return;
                                                            }
                                                            case 126: {
                                                                this.g.a('\u2518');
                                                                return;
                                                            }
                                                            case 125: {
                                                                this.g.a('\u2500');
                                                                return;
                                                            }
                                                            case 124: {
                                                                this.g.a('\u2514');
                                                                return;
                                                            }
                                                            case 123: {
                                                                this.g.a('\u2510');
                                                                return;
                                                            }
                                                            case 122: {
                                                                this.g.a('\u2502');
                                                                return;
                                                            }
                                                            case 121: {
                                                                this.g.a('\u215e');
                                                                return;
                                                            }
                                                            case 120: {
                                                                this.g.a('\u215d');
                                                                return;
                                                            }
                                                            case 119: {
                                                                this.g.a('\u215c');
                                                                return;
                                                            }
                                                            case 118: 
                                                        }
                                                        this.g.a('\u215b');
                                                        return;
                                                    }
                                                    case 53: {
                                                        this.g.a('\u2022');
                                                        return;
                                                    }
                                                    case 52: {
                                                        this.g.a('\u201d');
                                                        return;
                                                    }
                                                    case 51: {
                                                        this.g.a('\u201c');
                                                        return;
                                                    }
                                                    case 50: {
                                                        this.g.a('\u2019');
                                                        return;
                                                    }
                                                    case 49: {
                                                        this.g.a('\u2018');
                                                        return;
                                                    }
                                                    case 48: 
                                                }
                                                this.g.a('\u2588');
                                                return;
                                            }
                                            this.g.a('\u2120');
                                            return;
                                        }
                                        this.g.a('\u0153');
                                        return;
                                    }
                                    this.g.a('\u0161');
                                    return;
                                }
                                this.g.a('\u2122');
                                return;
                            }
                            this.g.a('\u0178');
                            return;
                        }
                        this.g.a('\u0152');
                        return;
                    }
                    this.g.a('\u0160');
                    return;
                }
                this.g.a('\u2026');
                return;
            }
            this.g.a('\u00a0');
            return;
        }
        this.g.a(' ');
    }

    private void h(int n2) {
        if (n2 == 160) {
            this.g.a('\u33c4');
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid G3 character: ");
        stringBuilder.append(n2);
        q.c((String)"Cea708Decoder", (String)stringBuilder.toString());
        this.g.a('_');
    }

    private void i() {
        if (this.j == null) {
            return;
        }
        this.l();
        this.j = null;
    }

    private void i(int n2) {
        b b2 = this.f[n2];
        this.b.b(2);
        boolean bl = this.b.e();
        boolean bl2 = this.b.e();
        boolean bl3 = this.b.e();
        int n3 = this.b.c(3);
        boolean bl4 = this.b.e();
        int n4 = this.b.c(7);
        int n5 = this.b.c(8);
        int n6 = this.b.c(4);
        int n7 = this.b.c(4);
        this.b.b(2);
        int n8 = this.b.c(6);
        this.b.b(2);
        b2.a(bl, bl2, bl3, n3, bl4, n4, n5, n7, n8, n6, this.b.c(3), this.b.c(3));
    }

    /*
     * Enabled aggressive block sorting
     */
    private void l() {
        if (this.j.d != 2 * this.j.b - 1) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("DtvCcPacket ended prematurely; size is ");
            stringBuilder.append(2 * this.j.b - 1);
            stringBuilder.append(", but current index is ");
            stringBuilder.append(this.j.d);
            stringBuilder.append(" (sequence number ");
            stringBuilder.append(this.j.a);
            stringBuilder.append(");");
            q.a((String)"Cea708Decoder", (String)stringBuilder.toString());
        }
        this.b.a(this.j.c, this.j.d);
        int n2 = this.b.c(3);
        int n3 = this.b.c(5);
        if (n2 == 7) {
            this.b.b(2);
            n2 = this.b.c(6);
            if (n2 < 7) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Invalid extended service number: ");
                stringBuilder.append(n2);
                q.c((String)"Cea708Decoder", (String)stringBuilder.toString());
            }
        }
        if (n3 == 0) {
            if (n2 != 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("serviceNumber is non-zero (");
                stringBuilder.append(n2);
                stringBuilder.append(") when blockSize is 0");
                q.c((String)"Cea708Decoder", (String)stringBuilder.toString());
            }
            return;
        }
        if (n2 != this.e) {
            return;
        }
        boolean bl = false;
        while (this.b.a() > 0) {
            int n4;
            block20 : {
                block16 : {
                    block19 : {
                        block14 : {
                            int n5;
                            block18 : {
                                block17 : {
                                    block15 : {
                                        n5 = this.b.c(8);
                                        if (n5 == 16) break block14;
                                        if (n5 <= 31) {
                                            this.a(n5);
                                            continue;
                                        }
                                        if (n5 > 127) break block15;
                                        this.e(n5);
                                        break block16;
                                    }
                                    if (n5 > 159) break block17;
                                    this.b(n5);
                                    break block16;
                                }
                                if (n5 > 255) break block18;
                                this.f(n5);
                                break block16;
                            }
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Invalid base command: ");
                            stringBuilder.append(n5);
                            q.c((String)"Cea708Decoder", (String)stringBuilder.toString());
                            continue;
                        }
                        n4 = this.b.c(8);
                        if (n4 <= 31) {
                            this.c(n4);
                            continue;
                        }
                        if (n4 > 127) break block19;
                        this.g(n4);
                        break block16;
                    }
                    if (n4 <= 159) {
                        this.d(n4);
                        continue;
                    }
                    if (n4 > 255) break block20;
                    this.h(n4);
                }
                bl = true;
                continue;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid extended command: ");
            stringBuilder.append(n4);
            q.c((String)"Cea708Decoder", (String)stringBuilder.toString());
        }
        if (bl) {
            this.h = this.q();
        }
    }

    private void m() {
        int n2 = this.b.c(4);
        int n3 = this.b.c(2);
        int n4 = this.b.c(2);
        boolean bl = this.b.e();
        boolean bl2 = this.b.e();
        int n5 = this.b.c(3);
        int n6 = this.b.c(3);
        this.g.a(n2, n3, n4, bl, bl2, n5, n6);
    }

    private void n() {
        int n2 = this.b.c(2);
        int n3 = b.a(this.b.c(2), this.b.c(2), this.b.c(2), n2);
        int n4 = this.b.c(2);
        int n5 = b.a(this.b.c(2), this.b.c(2), this.b.c(2), n4);
        this.b.b(2);
        int n6 = b.b(this.b.c(2), this.b.c(2), this.b.c(2));
        this.g.a(n3, n5, n6);
    }

    private void o() {
        this.b.b(4);
        int n2 = this.b.c(4);
        this.b.b(2);
        int n3 = this.b.c(6);
        this.g.a(n2, n3);
    }

    private void p() {
        int n2 = this.b.c(2);
        int n3 = b.a(this.b.c(2), this.b.c(2), this.b.c(2), n2);
        int n4 = this.b.c(2);
        int n5 = b.b(this.b.c(2), this.b.c(2), this.b.c(2));
        if (this.b.e()) {
            n4 |= 4;
        }
        int n6 = n4;
        boolean bl = this.b.e();
        int n7 = this.b.c(2);
        int n8 = this.b.c(2);
        int n9 = this.b.c(2);
        this.b.b(8);
        this.g.a(n3, n5, bl, n6, n7, n8, n9);
    }

    private List<com.applovin.exoplayer2.i.a> q() {
        ArrayList arrayList = new ArrayList();
        int n2 = 0;
        for (int i2 = 0; i2 < 8; ++i2) {
            a a2;
            if (this.f[i2].a() || !this.f[i2].e() || (a2 = this.f[i2].h()) == null) continue;
            arrayList.add((Object)a2);
        }
        Collections.sort((List)arrayList, (Comparator)a.c);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        while (n2 < arrayList.size()) {
            arrayList2.add((Object)((a)arrayList.get((int)n2)).a);
            ++n2;
        }
        return Collections.unmodifiableList((List)arrayList2);
    }

    private void r() {
        for (int i2 = 0; i2 < 8; ++i2) {
            this.f[i2].b();
        }
    }

    @Override
    protected void a(j j2) {
        ByteBuffer byteBuffer = com.applovin.exoplayer2.l.a.b(j2.b);
        byte[] arrby = byteBuffer.array();
        this.a.a(arrby, byteBuffer.limit());
        while (this.a.a() >= 3) {
            int n2 = 7 & this.a.h();
            int n3 = n2 & 3;
            boolean bl = (n2 & 4) == 4;
            byte by = (byte)this.a.h();
            byte by2 = (byte)this.a.h();
            if (n3 != 2 && n3 != 3 || !bl) continue;
            if (n3 == 3) {
                c c2;
                this.i();
                int n4 = (by & 192) >> 6;
                int n5 = this.c;
                if (n5 != -1 && n4 != (n5 + 1) % 4) {
                    this.r();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Sequence number discontinuity. previous=");
                    stringBuilder.append(this.c);
                    stringBuilder.append(" current=");
                    stringBuilder.append(n4);
                    q.c((String)"Cea708Decoder", (String)stringBuilder.toString());
                }
                this.c = n4;
                int n6 = by & 63;
                if (n6 == 0) {
                    n6 = 64;
                }
                this.j = c2 = new c(n4, n6);
                byte[] arrby2 = c2.c;
                c c3 = this.j;
                int n7 = c3.d;
                c3.d = n7 + 1;
                arrby2[n7] = by2;
            } else {
                boolean bl2 = false;
                if (n3 == 2) {
                    bl2 = true;
                }
                com.applovin.exoplayer2.l.a.a(bl2);
                c c4 = this.j;
                if (c4 == null) {
                    q.d((String)"Cea708Decoder", (String)"Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                    continue;
                }
                byte[] arrby3 = c4.c;
                c c5 = this.j;
                int n8 = c5.d;
                c5.d = n8 + 1;
                arrby3[n8] = by;
                byte[] arrby4 = this.j.c;
                c c6 = this.j;
                int n9 = c6.d;
                c6.d = n9 + 1;
                arrby4[n9] = by2;
            }
            if (this.j.d != 2 * this.j.b - 1) continue;
            this.i();
        }
    }

    @Override
    public void c() {
        super.c();
        this.h = null;
        this.i = null;
        this.k = 0;
        this.g = this.f[0];
        this.r();
        this.j = null;
    }

    @Override
    protected boolean f() {
        return this.h != this.i;
    }

    @Override
    protected f g() {
        List<com.applovin.exoplayer2.i.a> list = this.h;
        this.i = list;
        return new d(com.applovin.exoplayer2.l.a.b(list));
    }

    /*
     * Illegal identifiers - consider using --renameillegalidents true
     */
    private static final class a {
        private static final Comparator<a> c = b$a$$ExternalSyntheticLambda0.INSTANCE;
        public final com.applovin.exoplayer2.i.a a;
        public final int b;

        public static /* synthetic */ int $r8$lambda$AMSFAxtSN_BIE-SricgLH0Wv2Lk(a a2, a a3) {
            return a.a(a2, a3);
        }

        public a(CharSequence charSequence, Layout.Alignment alignment, float f2, int n2, int n3, float f3, int n4, float f4, boolean bl, int n5, int n6) {
            a.a a2 = new a.a().a(charSequence).a(alignment).a(f2, n2).a(n3).a(f3).b(n4).b(f4);
            if (bl) {
                a2.c(n5);
            }
            this.a = a2.e();
            this.b = n6;
        }

        private static /* synthetic */ int a(a a2, a a3) {
            return Integer.compare((int)a3.b, (int)a2.b);
        }
    }

    private static final class b {
        public static final int a;
        public static final int b;
        public static final int c;
        private static final int[] d;
        private static final int[] e;
        private static final int[] f;
        private static final boolean[] g;
        private static final int[] h;
        private static final int[] i;
        private static final int[] j;
        private static final int[] k;
        private int A;
        private int B;
        private int C;
        private int D;
        private int E;
        private int F;
        private int G;
        private final List<SpannableString> l = new ArrayList();
        private final SpannableStringBuilder m = new SpannableStringBuilder();
        private boolean n;
        private boolean o;
        private int p;
        private boolean q;
        private int r;
        private int s;
        private int t;
        private int u;
        private boolean v;
        private int w;
        private int x;
        private int y;
        private int z;

        static {
            int n2;
            int n3;
            a = b.a(2, 2, 2, 0);
            b = n3 = b.a(0, 0, 0, 0);
            c = n2 = b.a(0, 0, 0, 3);
            d = new int[]{0, 0, 0, 0, 0, 2, 0};
            e = new int[]{0, 0, 0, 0, 0, 0, 2};
            f = new int[]{3, 3, 3, 3, 3, 3, 1};
            g = new boolean[]{false, false, false, true, true, true, false};
            h = new int[]{n3, n2, n3, n3, n2, n3, n3};
            i = new int[]{0, 1, 2, 3, 4, 3, 4};
            j = new int[]{0, 0, 0, 0, 0, 3, 3};
            k = new int[]{n3, n3, n3, n3, n3, n2, n2};
        }

        public b() {
            this.b();
        }

        public static int a(int n2, int n3, int n4, int n5) {
            int n6;
            block3 : {
                block1 : {
                    block2 : {
                        com.applovin.exoplayer2.l.a.a(n2, 0, 4);
                        com.applovin.exoplayer2.l.a.a(n3, 0, 4);
                        com.applovin.exoplayer2.l.a.a(n4, 0, 4);
                        com.applovin.exoplayer2.l.a.a(n5, 0, 4);
                        if (n5 == 0 || n5 == 1) break block1;
                        if (n5 == 2) break block2;
                        if (n5 != 3) break block1;
                        n6 = 0;
                        break block3;
                    }
                    n6 = 127;
                    break block3;
                }
                n6 = 255;
            }
            int n7 = n2 > 1 ? 255 : 0;
            int n8 = n3 > 1 ? 255 : 0;
            int n9 = 0;
            if (n4 > 1) {
                n9 = 255;
            }
            return Color.argb((int)n6, (int)n7, (int)n8, (int)n9);
        }

        public static int b(int n2, int n3, int n4) {
            return b.a(n2, n3, n4, 0);
        }

        public void a(char c2) {
            if (c2 == '\n') {
                this.l.add((Object)this.g());
                this.m.clear();
                if (this.A != -1) {
                    this.A = 0;
                }
                if (this.B != -1) {
                    this.B = 0;
                }
                if (this.C != -1) {
                    this.C = 0;
                }
                if (this.E != -1) {
                    this.E = 0;
                }
                while (this.v && this.l.size() >= this.u || this.l.size() >= 15) {
                    this.l.remove(0);
                }
            } else {
                this.m.append(c2);
            }
        }

        public void a(int n2, int n3) {
            if (this.G != n2) {
                this.a('\n');
            }
            this.G = n2;
        }

        public void a(int n2, int n3, int n4) {
            if (this.C != -1 && this.D != n2) {
                this.m.setSpan((Object)new ForegroundColorSpan(this.D), this.C, this.m.length(), 33);
            }
            if (n2 != a) {
                this.C = this.m.length();
                this.D = n2;
            }
            if (this.E != -1 && this.F != n3) {
                this.m.setSpan((Object)new BackgroundColorSpan(this.F), this.E, this.m.length(), 33);
            }
            if (n3 != b) {
                this.E = this.m.length();
                this.F = n3;
            }
        }

        public void a(int n2, int n3, int n4, boolean bl, boolean bl2, int n5, int n6) {
            if (this.A != -1) {
                if (!bl) {
                    this.m.setSpan((Object)new StyleSpan(2), this.A, this.m.length(), 33);
                    this.A = -1;
                }
            } else if (bl) {
                this.A = this.m.length();
            }
            if (this.B != -1) {
                if (!bl2) {
                    this.m.setSpan((Object)new UnderlineSpan(), this.B, this.m.length(), 33);
                    this.B = -1;
                    return;
                }
            } else if (bl2) {
                this.B = this.m.length();
            }
        }

        public void a(int n2, int n3, boolean bl, int n4, int n5, int n6, int n7) {
            this.z = n2;
            this.w = n7;
        }

        public void a(boolean bl) {
            this.o = bl;
        }

        public void a(boolean bl, boolean bl2, boolean bl3, int n2, boolean bl4, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
            this.n = true;
            this.o = bl;
            this.v = bl2;
            this.p = n2;
            this.q = bl4;
            this.r = n3;
            this.s = n4;
            this.t = n7;
            int n10 = this.u;
            int n11 = n5 + 1;
            if (n10 != n11) {
                this.u = n11;
                while (bl2 && this.l.size() >= this.u || this.l.size() >= 15) {
                    this.l.remove(0);
                }
            }
            if (n8 != 0 && this.x != n8) {
                this.x = n8;
                int n12 = n8 - 1;
                this.a(h[n12], c, g[n12], 0, e[n12], f[n12], d[n12]);
            }
            if (n9 != 0 && this.y != n9) {
                this.y = n9;
                int n13 = n9 - 1;
                this.a(0, 1, 1, false, false, j[n13], i[n13]);
                this.a(a, k[n13], b);
            }
        }

        public boolean a() {
            return !this.d() || this.l.isEmpty() && this.m.length() == 0;
            {
            }
        }

        public void b() {
            int n2;
            this.c();
            this.n = false;
            this.o = false;
            this.p = 4;
            this.q = false;
            this.r = 0;
            this.s = 0;
            this.t = 0;
            this.u = 15;
            this.v = true;
            this.w = 0;
            this.x = 0;
            this.y = 0;
            this.z = n2 = b;
            this.D = a;
            this.F = n2;
        }

        public void c() {
            this.l.clear();
            this.m.clear();
            this.A = -1;
            this.B = -1;
            this.C = -1;
            this.E = -1;
            this.G = 0;
        }

        public boolean d() {
            return this.n;
        }

        public boolean e() {
            return this.o;
        }

        public void f() {
            int n2 = this.m.length();
            if (n2 > 0) {
                this.m.delete(n2 - 1, n2);
            }
        }

        public SpannableString g() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder((CharSequence)this.m);
            int n2 = spannableStringBuilder.length();
            if (n2 > 0) {
                if (this.A != -1) {
                    spannableStringBuilder.setSpan((Object)new StyleSpan(2), this.A, n2, 33);
                }
                if (this.B != -1) {
                    spannableStringBuilder.setSpan((Object)new UnderlineSpan(), this.B, n2, 33);
                }
                if (this.C != -1) {
                    spannableStringBuilder.setSpan((Object)new ForegroundColorSpan(this.D), this.C, n2, 33);
                }
                if (this.E != -1) {
                    spannableStringBuilder.setSpan((Object)new BackgroundColorSpan(this.F), this.E, n2, 33);
                }
            }
            return new SpannableString((CharSequence)spannableStringBuilder);
        }

        public a h() {
            SpannableStringBuilder spannableStringBuilder;
            float f2;
            Layout.Alignment alignment;
            float f3;
            block9 : {
                block6 : {
                    block7 : {
                        block8 : {
                            if (this.a()) {
                                return null;
                            }
                            spannableStringBuilder = new SpannableStringBuilder();
                            for (int i2 = 0; i2 < this.l.size(); ++i2) {
                                spannableStringBuilder.append((CharSequence)this.l.get(i2));
                                spannableStringBuilder.append('\n');
                            }
                            spannableStringBuilder.append((CharSequence)this.g());
                            int n2 = this.w;
                            if (n2 == 0) break block6;
                            if (n2 == 1) break block7;
                            if (n2 == 2) break block8;
                            if (n2 != 3) {
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("Unexpected justification value: ");
                                stringBuilder.append(this.w);
                                throw new IllegalArgumentException(stringBuilder.toString());
                            }
                            break block6;
                        }
                        alignment = Layout.Alignment.ALIGN_CENTER;
                        break block9;
                    }
                    alignment = Layout.Alignment.ALIGN_OPPOSITE;
                    break block9;
                }
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            Layout.Alignment alignment2 = alignment;
            if (this.q) {
                f2 = (float)this.s / 99.0f;
                f3 = (float)this.r / 99.0f;
            } else {
                f2 = (float)this.s / 209.0f;
                f3 = (float)this.r / 74.0f;
            }
            float f4 = 0.05f + f2 * 0.9f;
            float f5 = 0.05f + f3 * 0.9f;
            int n3 = this.t;
            int n4 = n3 / 3 == 0 ? 0 : (n3 / 3 == 1 ? 1 : 2);
            int n5 = n3 % 3 == 0 ? 0 : (n3 % 3 == 1 ? 1 : 2);
            int n6 = this.z;
            int n7 = b;
            boolean bl = false;
            if (n6 != n7) {
                bl = true;
            }
            int n8 = this.z;
            int n9 = this.p;
            a a2 = new a((CharSequence)spannableStringBuilder, alignment2, f5, 0, n4, f4, n5, -3.4028235E38f, bl, n8, n9);
            return a2;
        }
    }

    private static final class c {
        public final int a;
        public final int b;
        public final byte[] c;
        int d;

        public c(int n2, int n3) {
            this.a = n2;
            this.b = n3;
            this.c = new byte[-1 + n3 * 2];
            this.d = 0;
        }
    }

}


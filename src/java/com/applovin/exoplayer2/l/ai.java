/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.UiModeManager
 *  android.content.Context
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.graphics.Point
 *  android.hardware.display.DisplayManager
 *  android.media.AudioManager
 *  android.net.Uri
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Handler
 *  android.os.Handler$Callback
 *  android.os.LocaleList
 *  android.os.Looper
 *  android.os.Parcel
 *  android.os.SystemClock
 *  android.telephony.TelephonyManager
 *  android.text.TextUtils
 *  android.view.Display
 *  android.view.Display$Mode
 *  android.view.WindowManager
 *  com.applovin.exoplayer2.common.base.Charsets
 *  com.applovin.exoplayer2.k.i
 *  com.applovin.exoplayer2.l.q
 *  com.applovin.exoplayer2.l.r
 *  java.io.ByteArrayOutputStream
 *  java.io.Closeable
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Comparable
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.IllegalArgumentException
 *  java.lang.IllegalStateException
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.lang.reflect.Method
 *  java.nio.ByteBuffer
 *  java.nio.ByteOrder
 *  java.nio.charset.Charset
 *  java.util.ArrayDeque
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.Formatter
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Locale
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Executors
 *  java.util.concurrent.ThreadFactory
 *  java.util.regex.Pattern
 *  java.util.zip.DataFormatException
 *  java.util.zip.Inflater
 */
package com.applovin.exoplayer2.l;

import android.app.UiModeManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.LocaleList;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import com.applovin.exoplayer2.common.base.Ascii;
import com.applovin.exoplayer2.common.base.Charsets;
import com.applovin.exoplayer2.k.i;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.ai$$ExternalSyntheticLambda0;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.r;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.v;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Formatter;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class ai {
    public static final int a;
    public static final String b;
    public static final String c;
    public static final String d;
    public static final String e;
    public static final byte[] f;
    private static final Pattern g;
    private static final Pattern h;
    private static final Pattern i;
    private static final Pattern j;
    private static HashMap<String, String> k;
    private static final String[] l;
    private static final String[] m;
    private static final int[] n;
    private static final int[] o;

    public static /* synthetic */ Thread $r8$lambda$O-NtmUHNl-cSM6pX1klnzcNJD5I(String string, Runnable runnable) {
        return ai.a(string, runnable);
    }

    static {
        String string;
        String string2;
        String string3;
        int n2;
        a = n2 = Build.VERSION.SDK_INT;
        b = string3 = Build.DEVICE;
        c = string2 = Build.MANUFACTURER;
        d = string = Build.MODEL;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append(", ");
        stringBuilder.append(string);
        stringBuilder.append(", ");
        stringBuilder.append(string2);
        stringBuilder.append(", ");
        stringBuilder.append(n2);
        e = stringBuilder.toString();
        f = new byte[0];
        g = Pattern.compile((String)"(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        h = Pattern.compile((String)"^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        i = Pattern.compile((String)"%([A-Fa-f0-9]{2})");
        j = Pattern.compile((String)".*\\.isml?(?:/(manifest(.*))?)?");
        l = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        m = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        n = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        o = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, 119, 126, 121, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, 242, 245, 216, 223, 214, 209, 196, 195, 202, 205, 144, 151, 158, 153, 140, 139, 130, 133, 168, 175, 166, 161, 180, 179, 186, 189, 199, 192, 201, 206, 219, 220, 213, 210, 255, 248, 241, 246, 227, 228, 237, 234, 183, 176, 185, 190, 171, 172, 165, 162, 143, 136, 129, 134, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, 115, 116, 125, 122, 137, 142, 135, 128, 149, 146, 155, 156, 177, 182, 191, 184, 173, 170, 163, 164, 249, 254, 247, 240, 229, 226, 235, 236, 193, 198, 207, 200, 221, 218, 211, 212, 105, 110, 103, 96, 117, 114, 123, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, 120, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, 167, 178, 181, 188, 187, 150, 145, 152, 159, 138, 141, 132, 131, 222, 217, 208, 215, 194, 197, 204, 203, 230, 225, 232, 239, 250, 253, 244, 243};
    }

    public static float a(float f2, float f3, float f4) {
        return Math.max((float)f3, (float)Math.min((float)f2, (float)f4));
    }

    public static int a(int n2, int n3) {
        return (-1 + (n2 + n3)) / n3;
    }

    public static int a(int n2, int n3, int n4) {
        return Math.max((int)n3, (int)Math.min((int)n2, (int)n4));
    }

    public static int a(long l2, long l3) {
        if (l2 < l3) {
            return -1;
        }
        return l2 != l3;
    }

    public static int a(Context context) {
        AudioManager audioManager = (AudioManager)context.getSystemService("audio");
        if (audioManager == null) {
            return -1;
        }
        return audioManager.generateAudioSessionId();
    }

    public static int a(r r2, long l2, boolean bl, boolean bl2) {
        int n2;
        int n3 = -1 + r2.a();
        int n4 = 0;
        while (n4 <= n3) {
            int n5 = n4 + n3 >>> 1;
            if (r2.a(n5) < l2) {
                n4 = n5 + 1;
                continue;
            }
            n3 = n5 - 1;
        }
        if (bl && (n2 = n3 + 1) < r2.a() && r2.a(n2) == l2) {
            return n2;
        }
        if (bl2 && n3 == -1) {
            return 0;
        }
        return n3;
    }

    public static int a(ByteBuffer byteBuffer, int n2) {
        int n3 = byteBuffer.getInt(n2);
        if (byteBuffer.order() == ByteOrder.BIG_ENDIAN) {
            return n3;
        }
        return Integer.reverseBytes((int)n3);
    }

    public static <T extends Comparable<? super T>> int a(List<? extends Comparable<? super T>> list, T t2, boolean bl, boolean bl2) {
        int n2;
        int n3 = Collections.binarySearch(list, t2);
        if (n3 < 0) {
            n2 = -(n3 + 2);
        } else {
            while (--n3 >= 0 && ((Comparable)list.get(n3)).compareTo(t2) == 0) {
            }
            n2 = bl ? n3 + 1 : n3;
        }
        if (bl2) {
            n2 = Math.max((int)0, (int)n2);
        }
        return n2;
    }

    public static int a(byte[] arrby, int n2, int n3, int n4) {
        while (n2 < n3) {
            n4 = n4 << 8 ^ n[255 & (n4 >>> 24 ^ 255 & arrby[n2])];
            ++n2;
        }
        return n4;
    }

    public static int a(int[] arrn, int n2) {
        for (int i2 = 0; i2 < arrn.length; ++i2) {
            if (arrn[i2] != n2) continue;
            return i2;
        }
        return -1;
    }

    public static int a(int[] arrn, int n2, boolean bl, boolean bl2) {
        int n3;
        int n4 = Arrays.binarySearch((int[])arrn, (int)n2);
        if (n4 < 0) {
            n3 = -(n4 + 2);
        } else {
            while (--n4 >= 0 && arrn[n4] == n2) {
            }
            n3 = bl ? n4 + 1 : n4;
        }
        if (bl2) {
            n3 = Math.max((int)0, (int)n3);
        }
        return n3;
    }

    public static int a(long[] arrl, long l2, boolean bl, boolean bl2) {
        int n2;
        int n3 = Arrays.binarySearch((long[])arrl, (long)l2);
        if (n3 < 0) {
            n2 = -(n3 + 2);
        } else {
            while (--n3 >= 0 && arrl[n3] == l2) {
            }
            n2 = bl ? n3 + 1 : n3;
        }
        if (bl2) {
            n2 = Math.max((int)0, (int)n2);
        }
        return n2;
    }

    public static long a(long l2) {
        if (l2 != -9223372036854775807L) {
            if (l2 == Long.MIN_VALUE) {
                return l2;
            }
            l2 /= 1000L;
        }
        return l2;
    }

    public static long a(long l2, float f2) {
        if (f2 == 1.0f) {
            return l2;
        }
        double d2 = l2;
        double d3 = f2;
        Double.isNaN((double)d2);
        Double.isNaN((double)d3);
        return Math.round((double)(d2 * d3));
    }

    public static long a(long l2, long l3, long l4) {
        return Math.max((long)l3, (long)Math.min((long)l2, (long)l4));
    }

    /*
     * Exception decompiling
     */
    public static Point a(Context var0, Display var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl51.1 : NEW : trying to set 1 previously set to 0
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

    public static Handler a() {
        return ai.a(null);
    }

    public static Handler a(Handler.Callback callback) {
        return ai.a(a.a(Looper.myLooper()), callback);
    }

    public static Handler a(Looper looper, Handler.Callback callback) {
        return new Handler(looper, callback);
    }

    public static CharSequence a(CharSequence charSequence, int n2) {
        if (charSequence.length() <= n2) {
            return charSequence;
        }
        return charSequence.subSequence(0, n2);
    }

    public static <T> T a(T t2) {
        return t2;
    }

    /*
     * Exception decompiling
     */
    public static String a(Context var0, String var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl14 : NEW : trying to set 1 previously set to 0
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

    public static /* varargs */ String a(String string, Object ... arrobject) {
        return String.format((Locale)Locale.US, (String)string, (Object[])arrobject);
    }

    public static String a(StringBuilder stringBuilder, Formatter formatter, long l2) {
        if (l2 == -9223372036854775807L) {
            l2 = 0L;
        }
        String string = l2 < 0L ? "-" : "";
        long l3 = (500L + Math.abs((long)l2)) / 1000L;
        long l4 = l3 % 60L;
        long l5 = l3 / 60L % 60L;
        long l6 = l3 / 3600L;
        stringBuilder.setLength(0);
        if (l6 > 0L) {
            Object[] arrobject = new Object[]{string, l6, l5, l4};
            return formatter.format("%s%d:%02d:%02d", arrobject).toString();
        }
        Object[] arrobject = new Object[]{string, l5, l4};
        return formatter.format("%s%02d:%02d", arrobject).toString();
    }

    public static String a(Locale locale) {
        if (a >= 21) {
            return ai.b(locale);
        }
        return locale.toString();
    }

    public static String a(byte[] arrby) {
        return new String(arrby, Charsets.UTF_8);
    }

    public static String a(byte[] arrby, int n2, int n3) {
        return new String(arrby, n2, n3, Charsets.UTF_8);
    }

    private static /* synthetic */ Thread a(String string, Runnable runnable) {
        return new Thread(runnable, string);
    }

    public static ExecutorService a(String string) {
        return Executors.newSingleThreadExecutor((ThreadFactory)new ai$$ExternalSyntheticLambda0(string));
    }

    public static void a(Parcel parcel, boolean bl) {
        parcel.writeInt((int)bl);
    }

    private static void a(Display display, Point point) {
        Display.Mode mode = display.getMode();
        point.x = mode.getPhysicalWidth();
        point.y = mode.getPhysicalHeight();
    }

    /*
     * Exception decompiling
     */
    public static void a(i var0) {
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

    /*
     * Exception decompiling
     */
    public static void a(Closeable var0) {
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

    public static <T> void a(List<T> list, int n2, int n3, int n4) {
        ArrayDeque arrayDeque = new ArrayDeque();
        for (int i2 = -1 + (n3 - n2); i2 >= 0; --i2) {
            arrayDeque.addFirst(list.remove(n2 + i2));
        }
        list.addAll(Math.min((int)n4, (int)list.size()), (Collection)arrayDeque);
    }

    public static void a(long[] arrl, long l2, long l3) {
        int n2;
        if (l3 >= l2 && l3 % l2 == 0L) {
            long l4 = l3 / l2;
            for (n2 = 0; n2 < arrl.length; ++n2) {
                arrl[n2] = arrl[n2] / l4;
            }
        } else if (l3 < l2 && l2 % l3 == 0L) {
            long l5 = l2 / l3;
            while (n2 < arrl.length) {
                arrl[n2] = l5 * arrl[n2];
                ++n2;
            }
        } else {
            double d2 = l2;
            double d3 = l3;
            Double.isNaN((double)d2);
            Double.isNaN((double)d3);
            double d4 = d2 / d3;
            while (n2 < arrl.length) {
                double d5 = arrl[n2];
                Double.isNaN((double)d5);
                arrl[n2] = (long)(d5 * d4);
                ++n2;
            }
        }
    }

    public static boolean a(int n2) {
        return n2 == 10 || n2 == 13;
        {
        }
    }

    public static boolean a(Uri uri) {
        String string = uri.getScheme();
        return TextUtils.isEmpty((CharSequence)string) || "file".equals((Object)string);
        {
        }
    }

    public static boolean a(Handler handler, Runnable runnable) {
        if (!handler.getLooper().getThread().isAlive()) {
            return false;
        }
        if (handler.getLooper() == Looper.myLooper()) {
            runnable.run();
            return true;
        }
        return handler.post(runnable);
    }

    public static boolean a(Parcel parcel) {
        return parcel.readInt() != 0;
    }

    public static boolean a(y y2, y y3, Inflater inflater) {
        if (y2.a() <= 0) {
            return false;
        }
        if (y3.e() < y2.a()) {
            y3.b(2 * y2.a());
        }
        if (inflater == null) {
            inflater = new Inflater();
        }
        inflater.setInput(y2.d(), y2.c(), y2.a());
        int n2 = 0;
        try {
            do {
                n2 += inflater.inflate(y3.d(), n2, y3.e() - n2);
                if (inflater.finished()) {
                    y3.c(n2);
                    return true;
                }
                if (inflater.needsDictionary()) break;
                if (inflater.needsInput()) {
                    break;
                }
                if (n2 != y3.e()) continue;
                y3.b(2 * y3.e());
            } while (true);
            return false;
        }
        catch (DataFormatException dataFormatException) {
            return false;
        }
        finally {
            inflater.reset();
        }
    }

    public static boolean a(Object object, Object object2) {
        if (object == null) {
            return object2 == null;
        }
        return object.equals(object2);
    }

    public static byte[] a(InputStream inputStream) throws IOException {
        int n2;
        byte[] arrby = new byte[4096];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while ((n2 = inputStream.read(arrby)) != -1) {
            byteArrayOutputStream.write(arrby, 0, n2);
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static <T> T[] a(T[] arrT) {
        return arrT;
    }

    public static <T> T[] a(T[] arrT, int n2) {
        boolean bl = n2 <= arrT.length;
        a.a(bl);
        return Arrays.copyOf((Object[])arrT, (int)n2);
    }

    public static <T> T[] a(T[] arrT, int n2, int n3) {
        boolean bl = true;
        boolean bl2 = n2 >= 0;
        a.a(bl2);
        if (n3 > arrT.length) {
            bl = false;
        }
        a.a(bl);
        return Arrays.copyOfRange((Object[])arrT, (int)n2, (int)n3);
    }

    public static <T> T[] a(T[] arrT, T[] arrT2) {
        Object[] arrobject = Arrays.copyOf((Object[])arrT, (int)(arrT.length + arrT2.length));
        System.arraycopy(arrT2, (int)0, (Object)arrobject, (int)arrT.length, (int)arrT2.length);
        return arrobject;
    }

    private static String[] a(Configuration configuration) {
        return ai.a(configuration.getLocales().toLanguageTags(), ",");
    }

    public static String[] a(String string, String string2) {
        return string.split(string2, -1);
    }

    public static <T extends Comparable<? super T>> int b(List<? extends Comparable<? super T>> list, T t2, boolean bl, boolean bl2) {
        int n2;
        int n3 = Collections.binarySearch(list, t2);
        if (n3 < 0) {
            n2 = ~n3;
        } else {
            int n4 = list.size();
            while (++n3 < n4 && ((Comparable)list.get(n3)).compareTo(t2) == 0) {
            }
            n2 = bl ? n3 - 1 : n3;
        }
        if (bl2) {
            n2 = Math.min((int)(-1 + list.size()), (int)n2);
        }
        return n2;
    }

    public static int b(byte[] arrby, int n2, int n3, int n4) {
        while (n2 < n3) {
            n4 = o[n4 ^ 255 & arrby[n2]];
            ++n2;
        }
        return n4;
    }

    public static int b(long[] arrl, long l2, boolean bl, boolean bl2) {
        int n2;
        int n3 = Arrays.binarySearch((long[])arrl, (long)l2);
        if (n3 < 0) {
            n2 = ~n3;
        } else {
            while (++n3 < arrl.length && arrl[n3] == l2) {
            }
            n2 = bl ? n3 - 1 : n3;
        }
        if (bl2) {
            n2 = Math.min((int)(-1 + arrl.length), (int)n2);
        }
        return n2;
    }

    public static long b(int n2) {
        return 0xFFFFFFFFL & (long)n2;
    }

    public static long b(int n2, int n3) {
        return ai.b(n2) << 32 | ai.b(n3);
    }

    public static long b(long l2) {
        if (l2 != -9223372036854775807L) {
            if (l2 == Long.MIN_VALUE) {
                return l2;
            }
            l2 *= 1000L;
        }
        return l2;
    }

    public static long b(long l2, float f2) {
        if (f2 == 1.0f) {
            return l2;
        }
        double d2 = l2;
        double d3 = f2;
        Double.isNaN((double)d2);
        Double.isNaN((double)d3);
        return Math.round((double)(d2 / d3));
    }

    public static long b(long l2, long l3, long l4) {
        long l5 = l2 + l3;
        if (((l2 ^ l5) & (l3 ^ l5)) < 0L) {
            return l4;
        }
        return l5;
    }

    public static Handler b() {
        return ai.b(null);
    }

    public static Handler b(Handler.Callback callback) {
        return ai.a(ai.c(), callback);
    }

    public static v b(int n2, int n3, int n4) {
        return new v.a().f("audio/raw").k(n3).l(n4).m(n2).a();
    }

    public static String b(Context context) {
        String string;
        TelephonyManager telephonyManager;
        if (context != null && (telephonyManager = (TelephonyManager)context.getSystemService("phone")) != null && !TextUtils.isEmpty((CharSequence)(string = telephonyManager.getNetworkCountryIso()))) {
            return Ascii.toUpperCase(string);
        }
        return Ascii.toUpperCase(Locale.getDefault().getCountry());
    }

    public static String b(String string) {
        String string2;
        if (string == null) {
            return null;
        }
        String string3 = string.replace('_', '-');
        if (!string3.isEmpty() && !string3.equals((Object)"und")) {
            string = string3;
        }
        String string4 = Ascii.toLowerCase(string);
        String string5 = ai.b(string4, "-")[0];
        if (k == null) {
            k = ai.f();
        }
        if ((string2 = (String)k.get((Object)string5)) != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(string4.substring(string5.length()));
            string4 = stringBuilder.toString();
            string5 = string2;
        }
        if ("no".equals((Object)string5) || "i".equals((Object)string5) || "zh".equals((Object)string5)) {
            string4 = ai.f(string4);
        }
        return string4;
    }

    private static String b(Locale locale) {
        return locale.toLanguageTag();
    }

    public static String b(Object[] arrobject) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i2 = 0; i2 < arrobject.length; ++i2) {
            stringBuilder.append(arrobject[i2].getClass().getSimpleName());
            if (i2 >= -1 + arrobject.length) continue;
            stringBuilder.append(", ");
        }
        return stringBuilder.toString();
    }

    private static void b(Display display, Point point) {
        display.getRealSize(point);
    }

    public static String[] b(String string, String string2) {
        return string.split(string2, 2);
    }

    public static int c(int n2) {
        if (n2 != 8) {
            if (n2 != 16) {
                if (n2 != 24) {
                    if (n2 != 32) {
                        return 0;
                    }
                    return 805306368;
                }
                return 536870912;
            }
            return 2;
        }
        return 3;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int c(int n2, int n3) {
        if (n2 == 2) return n3 * 2;
        if (n2 == 3) return n3;
        if (n2 != 4) {
            if (n2 == 268435456) return n3 * 2;
            if (n2 == 536870912) return n3 * 3;
            if (n2 != 805306368) {
                throw new IllegalArgumentException();
            }
        }
        n3 *= 4;
        return n3;
    }

    public static long c(long l2) {
        if (l2 == -9223372036854775807L) {
            return System.currentTimeMillis();
        }
        return l2 + SystemClock.elapsedRealtime();
    }

    public static long c(long l2, long l3, long l4) {
        long l5 = l2 - l3;
        if (((l3 ^ l2) & (l2 ^ l5)) < 0L) {
            return l4;
        }
        return l5;
    }

    public static Looper c() {
        Looper looper = Looper.myLooper();
        if (looper != null) {
            return looper;
        }
        return Looper.getMainLooper();
    }

    private static void c(Display display, Point point) {
        display.getSize(point);
    }

    public static boolean c(Context context) {
        UiModeManager uiModeManager = (UiModeManager)context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    public static byte[] c(String string) {
        return string.getBytes(Charsets.UTF_8);
    }

    /*
     * Exception decompiling
     */
    public static int d(String var0) {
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

    public static long d(long l2, long l3, long l4) {
        if (l4 >= l3 && l4 % l3 == 0L) {
            return l2 / (l4 / l3);
        }
        if (l4 < l3 && l3 % l4 == 0L) {
            return l2 * (l3 / l4);
        }
        double d2 = l3;
        double d3 = l4;
        Double.isNaN((double)d2);
        Double.isNaN((double)d3);
        double d4 = d2 / d3;
        double d5 = l2;
        Double.isNaN((double)d5);
        return (long)(d5 * d4);
    }

    public static Point d(Context context) {
        DisplayManager displayManager;
        Display display = a >= 17 && (displayManager = (DisplayManager)context.getSystemService("display")) != null ? displayManager.getDisplay(0) : null;
        if (display == null) {
            display = a.b((WindowManager)context.getSystemService("window")).getDefaultDisplay();
        }
        return ai.a(context, display);
    }

    public static boolean d(int n2) {
        return n2 == 3 || n2 == 2 || n2 == 268435456 || n2 == 536870912 || n2 == 805306368 || n2 == 4;
        {
        }
    }

    public static String[] d() {
        String[] arrstring = ai.e();
        for (int i2 = 0; i2 < arrstring.length; ++i2) {
            arrstring[i2] = ai.b(arrstring[i2]);
        }
        return arrstring;
    }

    private static String e(String string) {
        try {
            Class class_ = Class.forName((String)"android.os.SystemProperties");
            String string2 = (String)class_.getMethod("get", new Class[]{String.class}).invoke((Object)class_, new Object[]{string});
            return string2;
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to read system property ");
            stringBuilder.append(string);
            q.c((String)"Util", (String)stringBuilder.toString(), (Throwable)exception);
            return null;
        }
    }

    public static boolean e(int n2) {
        return n2 == 536870912 || n2 == 805306368 || n2 == 4;
        {
        }
    }

    private static String[] e() {
        Configuration configuration = Resources.getSystem().getConfiguration();
        if (a >= 24) {
            return ai.a(configuration);
        }
        String[] arrstring = new String[]{ai.a(configuration.locale)};
        return arrstring;
    }

    public static int f(int n2) {
        switch (n2) {
            default: {
                return 0;
            }
            case 8: {
                int n3 = a;
                if (n3 >= 23) {
                    return 6396;
                }
                if (n3 >= 21) {
                    return 6396;
                }
                return 0;
            }
            case 7: {
                return 1276;
            }
            case 6: {
                return 252;
            }
            case 5: {
                return 220;
            }
            case 4: {
                return 204;
            }
            case 3: {
                return 28;
            }
            case 2: {
                return 12;
            }
            case 1: 
        }
        return 4;
    }

    private static String f(String string) {
        String[] arrstring;
        for (int i2 = 0; i2 < (arrstring = m).length; i2 += 2) {
            if (!string.startsWith(arrstring[i2])) continue;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(arrstring[i2 + 1]);
            stringBuilder.append(string.substring(arrstring[i2].length()));
            return stringBuilder.toString();
        }
        return string;
    }

    /*
     * Exception decompiling
     */
    private static HashMap<String, String> f() {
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

    public static int g(int n2) {
        if (n2 != 13) {
            switch (n2) {
                default: {
                    return 3;
                }
                case 6: {
                    return 2;
                }
                case 5: 
                case 7: 
                case 8: 
                case 9: 
                case 10: {
                    return 5;
                }
                case 4: {
                    return 4;
                }
                case 3: {
                    return 8;
                }
                case 2: 
            }
            return 0;
        }
        return 1;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int h(int n2) {
        if (n2 == 2 || n2 == 4) return 6005;
        if (n2 == 10) return 6004;
        if (n2 == 7) return 6005;
        if (n2 == 8) return 6003;
        switch (n2) {
            default: {
                switch (n2) {
                    default: {
                        return 6006;
                    }
                    case 24: 
                    case 25: 
                    case 26: 
                    case 27: 
                    case 28: 
                }
                return 6002;
            }
            case 15: {
                return 6003;
            }
            case 17: 
            case 19: 
            case 20: 
            case 21: 
            case 22: {
                return 6004;
            }
            case 16: 
            case 18: 
        }
        return 6005;
    }

    public static String i(int n2) {
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 != 2) {
                    if (n2 != 3) {
                        if (n2 == 4) {
                            return "YES";
                        }
                        throw new IllegalStateException();
                    }
                    return "NO_EXCEEDS_CAPABILITIES";
                }
                return "NO_UNSUPPORTED_DRM";
            }
            return "NO_UNSUPPORTED_TYPE";
        }
        return "NO";
    }
}


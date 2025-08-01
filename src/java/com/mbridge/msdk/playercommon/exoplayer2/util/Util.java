/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.ComponentName
 *  android.content.Context
 *  android.content.Intent
 *  android.graphics.Point
 *  android.net.Uri
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Parcel
 *  android.text.TextUtils
 *  android.view.Display
 *  android.view.Display$Mode
 *  android.view.WindowManager
 *  com.mbridge.msdk.playercommon.exoplayer2.C
 *  com.mbridge.msdk.playercommon.exoplayer2.ParserException
 *  com.mbridge.msdk.playercommon.exoplayer2.SeekParameters
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.io.ByteArrayOutputStream
 *  java.io.Closeable
 *  java.io.File
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.CharSequence
 *  java.lang.Character
 *  java.lang.Class
 *  java.lang.Comparable
 *  java.lang.Double
 *  java.lang.IllegalArgumentException
 *  java.lang.IllegalStateException
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.math.BigDecimal
 *  java.nio.charset.Charset
 *  java.util.Arrays
 *  java.util.Collections
 *  java.util.Formatter
 *  java.util.GregorianCalendar
 *  java.util.List
 *  java.util.Locale
 *  java.util.MissingResourceException
 *  java.util.TimeZone
 *  java.util.UUID
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Executors
 *  java.util.concurrent.ThreadFactory
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 */
package com.mbridge.msdk.playercommon.exoplayer2.util;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.SeekParameters;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class Util {
    private static final int[] CRC32_BYTES_MSBF;
    public static final String DEVICE;
    public static final String DEVICE_DEBUG_INFO;
    private static final Pattern ESCAPED_CHARACTER_PATTERN;
    public static final String MANUFACTURER;
    public static final String MODEL;
    public static final int SDK_INT = 0;
    private static final String TAG = "Util";
    private static final Pattern XS_DATE_TIME_PATTERN;
    private static final Pattern XS_DURATION_PATTERN;

    static {
        String string2;
        String string3;
        String string4;
        int n2 = Build.VERSION.SDK_INT == 25 && Build.VERSION.CODENAME.charAt(0) == 'O' ? 26 : Build.VERSION.SDK_INT;
        SDK_INT = n2;
        DEVICE = string4 = Build.DEVICE;
        MANUFACTURER = string3 = Build.MANUFACTURER;
        MODEL = string2 = Build.MODEL;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string4);
        stringBuilder.append(", ");
        stringBuilder.append(string2);
        stringBuilder.append(", ");
        stringBuilder.append(string3);
        stringBuilder.append(", ");
        stringBuilder.append(n2);
        DEVICE_DEBUG_INFO = stringBuilder.toString();
        XS_DATE_TIME_PATTERN = Pattern.compile((String)"(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        XS_DURATION_PATTERN = Pattern.compile((String)"^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        ESCAPED_CHARACTER_PATTERN = Pattern.compile((String)"%([A-Fa-f0-9]{2})");
        CRC32_BYTES_MSBF = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
    }

    private Util() {
    }

    public static long addWithOverflowDefault(long l2, long l3, long l4) {
        long l5 = l2 + l3;
        if (((l2 ^ l5) & (l3 ^ l5)) < 0L) {
            return l4;
        }
        return l5;
    }

    public static boolean areEqual(Object object, Object object2) {
        if (object == null) {
            return object2 == null;
        }
        return object.equals(object2);
    }

    public static <T> int binarySearchCeil(List<? extends Comparable<? super T>> list, T t2, boolean bl, boolean bl2) {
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

    public static int binarySearchCeil(long[] arrl, long l2, boolean bl, boolean bl2) {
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

    public static <T> int binarySearchFloor(List<? extends Comparable<? super T>> list, T t2, boolean bl, boolean bl2) {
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

    public static int binarySearchFloor(int[] arrn, int n2, boolean bl, boolean bl2) {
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

    public static int binarySearchFloor(long[] arrl, long l2, boolean bl, boolean bl2) {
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

    public static int ceilDivide(int n2, int n3) {
        return (-1 + (n2 + n3)) / n3;
    }

    public static long ceilDivide(long l2, long l3) {
        return (l2 + l3 - 1L) / l3;
    }

    /*
     * Exception decompiling
     */
    public static void closeQuietly(DataSource var0) {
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
    public static void closeQuietly(Closeable var0) {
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

    public static int compareLong(long l2, long l3) {
        if (l2 < l3) {
            return -1;
        }
        return l2 != l3;
    }

    public static float constrainValue(float f2, float f3, float f4) {
        return Math.max((float)f3, (float)Math.min((float)f2, (float)f4));
    }

    public static int constrainValue(int n2, int n3, int n4) {
        return Math.max((int)n3, (int)Math.min((int)n2, (int)n4));
    }

    public static long constrainValue(long l2, long l3, long l4) {
        return Math.max((long)l3, (long)Math.min((long)l2, (long)l4));
    }

    public static boolean contains(Object[] arrobject, Object object) {
        int n2 = arrobject.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!Util.areEqual(arrobject[i2], object)) continue;
            return true;
        }
        return false;
    }

    public static int crc(byte[] arrby, int n2, int n3, int n4) {
        while (n2 < n3) {
            n4 = n4 << 8 ^ CRC32_BYTES_MSBF[255 & (n4 >>> 24 ^ 255 & arrby[n2])];
            ++n2;
        }
        return n4;
    }

    public static File createTempDirectory(Context context, String string2) throws IOException {
        File file = Util.createTempFile(context, string2);
        file.delete();
        file.mkdir();
        return file;
    }

    public static File createTempFile(Context context, String string2) throws IOException {
        return File.createTempFile((String)string2, null, (File)context.getCacheDir());
    }

    public static String escapeFileName(String string2) {
        int n2 = string2.length();
        int n3 = 0;
        int n4 = 0;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!Util.shouldEscapeCharacter(string2.charAt(i2))) continue;
            ++n4;
        }
        if (n4 == 0) {
            return string2;
        }
        StringBuilder stringBuilder = new StringBuilder(n2 + n4 * 2);
        while (n4 > 0) {
            int n5 = n3 + 1;
            char c2 = string2.charAt(n3);
            if (Util.shouldEscapeCharacter(c2)) {
                stringBuilder.append('%');
                stringBuilder.append(Integer.toHexString((int)c2));
                --n4;
            } else {
                stringBuilder.append(c2);
            }
            n3 = n5;
        }
        if (n3 < n2) {
            stringBuilder.append((CharSequence)string2, n3, n2);
        }
        return stringBuilder.toString();
    }

    public static /* varargs */ String formatInvariant(String string2, Object ... arrobject) {
        return String.format((Locale)Locale.US, (String)string2, (Object[])arrobject);
    }

    public static String fromUtf8Bytes(byte[] arrby) {
        return new String(arrby, Charset.forName((String)"UTF-8"));
    }

    public static String fromUtf8Bytes(byte[] arrby, int n2, int n3) {
        return new String(arrby, n2, n3, Charset.forName((String)"UTF-8"));
    }

    public static int getAudioContentTypeForStreamType(int n2) {
        if (n2 != 0) {
            if (n2 != 1 && n2 != 2 && n2 != 4 && n2 != 5 && n2 != 8) {
                return 2;
            }
            return 4;
        }
        return 1;
    }

    public static int getAudioUsageForStreamType(int n2) {
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 != 2) {
                    int n3 = 4;
                    if (n2 != n3 && n2 != (n3 = 5)) {
                        if (n2 != 8) {
                            return 1;
                        }
                        return 3;
                    }
                    return n3;
                }
                return 6;
            }
            return 13;
        }
        return 2;
    }

    public static byte[] getBytesFromHexString(String string2) {
        int n2 = string2.length() / 2;
        byte[] arrby = new byte[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3 = i2 * 2;
            arrby[i2] = (byte)((Character.digit((char)string2.charAt(n3), (int)16) << 4) + Character.digit((char)string2.charAt(n3 + 1), (int)16));
        }
        return arrby;
    }

    public static String getCodecsOfType(String string2, int n2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return null;
        }
        String[] arrstring = Util.split(string2.trim(), "(\\s*,\\s*)");
        StringBuilder stringBuilder = new StringBuilder();
        for (String string3 : arrstring) {
            if (n2 != MimeTypes.getTrackTypeOfCodec(string3)) continue;
            if (stringBuilder.length() > 0) {
                stringBuilder.append(",");
            }
            stringBuilder.append(string3);
        }
        int n3 = stringBuilder.length();
        String string4 = null;
        if (n3 > 0) {
            string4 = stringBuilder.toString();
        }
        return string4;
    }

    public static String getCommaDelimitedSimpleClassNames(Object[] arrobject) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i2 = 0; i2 < arrobject.length; ++i2) {
            stringBuilder.append(arrobject[i2].getClass().getSimpleName());
            if (i2 >= -1 + arrobject.length) continue;
            stringBuilder.append(", ");
        }
        return stringBuilder.toString();
    }

    public static int getDefaultBufferSize(int n2) {
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 != 2) {
                    if (n2 != 3) {
                        if (n2 == 4) {
                            return 131072;
                        }
                        throw new IllegalStateException();
                    }
                    return 131072;
                }
                return 13107200;
            }
            return 3538944;
        }
        return 16777216;
    }

    private static void getDisplaySizeV16(Display display, Point point) {
        display.getSize(point);
    }

    private static void getDisplaySizeV17(Display display, Point point) {
        display.getRealSize(point);
    }

    private static void getDisplaySizeV23(Display display, Point point) {
        Display.Mode mode = display.getMode();
        point.x = mode.getPhysicalWidth();
        point.y = mode.getPhysicalHeight();
    }

    private static void getDisplaySizeV9(Display display, Point point) {
        point.x = display.getWidth();
        point.y = display.getHeight();
    }

    public static UUID getDrmUuid(String string2) {
        String string3 = Util.toLowerInvariant(string2);
        string3.hashCode();
        int n2 = string3.hashCode();
        int n3 = -1;
        switch (n2) {
            default: {
                break;
            }
            case 790309106: {
                if (!string3.equals((Object)"clearkey")) break;
                n3 = 2;
                break;
            }
            case -1400551171: {
                if (!string3.equals((Object)"widevine")) break;
                n3 = 1;
                break;
            }
            case -1860423953: {
                if (!string3.equals((Object)"playready")) break;
                n3 = 0;
            }
        }
        switch (n3) {
            default: {
                try {
                    UUID uUID = UUID.fromString((String)string2);
                    return uUID;
                }
                catch (RuntimeException runtimeException) {
                    return null;
                }
            }
            case 2: {
                return C.CLEARKEY_UUID;
            }
            case 1: {
                return C.WIDEVINE_UUID;
            }
            case 0: 
        }
        return C.PLAYREADY_UUID;
    }

    public static int getIntegerCodeForString(String string2) {
        int n2 = string2.length();
        boolean bl = n2 <= 4;
        Assertions.checkArgument((boolean)bl);
        int n3 = 0;
        for (int i2 = 0; i2 < n2; ++i2) {
            n3 = n3 << 8 | string2.charAt(i2);
        }
        return n3;
    }

    public static long getMediaDurationForPlayoutDuration(long l2, float f2) {
        if (f2 == 1.0f) {
            return l2;
        }
        double d2 = l2;
        double d3 = f2;
        Double.isNaN((double)d2);
        Double.isNaN((double)d3);
        return Math.round((double)(d2 * d3));
    }

    public static int getPcmEncoding(int n2) {
        if (n2 != 8) {
            if (n2 != 16) {
                if (n2 != 24) {
                    if (n2 != 32) {
                        return 0;
                    }
                    return 1073741824;
                }
                return Integer.MIN_VALUE;
            }
            return 2;
        }
        return 3;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int getPcmFrameSize(int n2, int n3) {
        if (n2 == Integer.MIN_VALUE) return n3 * 3;
        if (n2 == 1073741824) return n3 * 4;
        if (n2 == 2) return n3 * 2;
        if (n2 == 3) return n3;
        if (n2 == 4) return n3 * 4;
        throw new IllegalArgumentException();
    }

    public static Point getPhysicalDisplaySize(Context context) {
        return Util.getPhysicalDisplaySize(context, ((WindowManager)context.getSystemService("window")).getDefaultDisplay());
    }

    /*
     * Exception decompiling
     */
    public static Point getPhysicalDisplaySize(Context var0, Display var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl122.1 : NEW : trying to set 1 previously set to 0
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

    public static long getPlayoutDurationForMediaDuration(long l2, float f2) {
        if (f2 == 1.0f) {
            return l2;
        }
        double d2 = l2;
        double d3 = f2;
        Double.isNaN((double)d2);
        Double.isNaN((double)d3);
        return Math.round((double)(d2 / d3));
    }

    public static int getStreamTypeForAudioUsage(int n2) {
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

    public static String getStringForTime(StringBuilder stringBuilder, Formatter formatter, long l2) {
        if (l2 == -9223372036854775807L) {
            l2 = 0L;
        }
        long l3 = (l2 + 500L) / 1000L;
        long l4 = l3 % 60L;
        long l5 = l3 / 60L % 60L;
        long l6 = l3 / 3600L;
        stringBuilder.setLength(0);
        if (l6 > 0L) {
            Object[] arrobject = new Object[]{l6, l5, l4};
            return formatter.format("%d:%02d:%02d", arrobject).toString();
        }
        Object[] arrobject = new Object[]{l5, l4};
        return formatter.format("%02d:%02d", arrobject).toString();
    }

    /*
     * Exception decompiling
     */
    public static String getUserAgent(Context var0, String var1) {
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

    public static byte[] getUtf8Bytes(String string2) {
        return string2.getBytes(Charset.forName((String)"UTF-8"));
    }

    public static int inferContentType(Uri uri) {
        String string2 = uri.getPath();
        if (string2 == null) {
            return 3;
        }
        return Util.inferContentType(string2);
    }

    public static int inferContentType(Uri uri, String string2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return Util.inferContentType(uri);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(".");
        stringBuilder.append(string2);
        return Util.inferContentType(stringBuilder.toString());
    }

    public static int inferContentType(String string2) {
        String string3 = Util.toLowerInvariant(string2);
        if (string3.endsWith(".mpd")) {
            return 0;
        }
        if (string3.endsWith(".m3u8")) {
            return 2;
        }
        if (string3.matches(".*\\.ism(l)?(/manifest(\\(.+\\))?)?")) {
            return 1;
        }
        return 3;
    }

    public static boolean isEncodingHighResolutionIntegerPcm(int n2) {
        return n2 == Integer.MIN_VALUE || n2 == 1073741824;
        {
        }
    }

    public static boolean isEncodingPcm(int n2) {
        return n2 == 3 || n2 == 2 || n2 == Integer.MIN_VALUE || n2 == 1073741824 || n2 == 4;
        {
        }
    }

    public static boolean isLinebreak(int n2) {
        return n2 == 10 || n2 == 13;
        {
        }
    }

    public static boolean isLocalFileUri(Uri uri) {
        String string2 = uri.getScheme();
        return TextUtils.isEmpty((CharSequence)string2) || "file".equals((Object)string2);
        {
        }
    }

    public static /* varargs */ boolean maybeRequestReadExternalStoragePermission(Activity activity, Uri ... arruri) {
        return false;
    }

    public static ExecutorService newSingleThreadExecutor(final String string2) {
        return Executors.newSingleThreadExecutor((ThreadFactory)new ThreadFactory(){

            public final Thread newThread(Runnable runnable) {
                return new Thread(runnable, string2);
            }
        });
    }

    public static String normalizeLanguageCode(String string2) {
        if (string2 == null) {
            return null;
        }
        try {
            String string3 = new Locale(string2).getISO3Language();
            return string3;
        }
        catch (MissingResourceException missingResourceException) {
            return Util.toLowerInvariant(string2);
        }
    }

    public static <T> T[] nullSafeArrayCopy(T[] arrT, int n2) {
        boolean bl = n2 <= arrT.length;
        Assertions.checkArgument((boolean)bl);
        return Arrays.copyOf((Object[])arrT, (int)n2);
    }

    public static long parseXsDateTime(String string2) throws ParserException {
        Matcher matcher = XS_DATE_TIME_PATTERN.matcher((CharSequence)string2);
        if (matcher.matches()) {
            int n2;
            if (matcher.group(9) == null) {
                n2 = 0;
            } else if (matcher.group(9).equalsIgnoreCase("Z")) {
                n2 = 0;
            } else {
                n2 = 60 * Integer.parseInt((String)matcher.group(12)) + Integer.parseInt((String)matcher.group(13));
                if ("-".equals((Object)matcher.group(11))) {
                    n2 *= -1;
                }
            }
            GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone((String)"GMT"));
            gregorianCalendar.clear();
            gregorianCalendar.set(Integer.parseInt((String)matcher.group(1)), -1 + Integer.parseInt((String)matcher.group(2)), Integer.parseInt((String)matcher.group(3)), Integer.parseInt((String)matcher.group(4)), Integer.parseInt((String)matcher.group(5)), Integer.parseInt((String)matcher.group(6)));
            if (!TextUtils.isEmpty((CharSequence)matcher.group(8))) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("0.");
                stringBuilder.append(matcher.group(8));
                gregorianCalendar.set(14, new BigDecimal(stringBuilder.toString()).movePointRight(3).intValue());
            }
            long l2 = gregorianCalendar.getTimeInMillis();
            if (n2 != 0) {
                l2 -= (long)(n2 * 60000);
            }
            return l2;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid date/time format: ");
        stringBuilder.append(string2);
        throw new ParserException(stringBuilder.toString());
    }

    public static long parseXsDuration(String string2) {
        Matcher matcher = XS_DURATION_PATTERN.matcher((CharSequence)string2);
        if (matcher.matches()) {
            boolean bl = true ^ TextUtils.isEmpty((CharSequence)matcher.group(1));
            String string3 = matcher.group(3);
            double d2 = 0.0;
            double d3 = string3 != null ? 3.1556908E7 * Double.parseDouble((String)string3) : d2;
            String string4 = matcher.group(5);
            double d4 = string4 != null ? 2629739.0 * Double.parseDouble((String)string4) : d2;
            double d5 = d3 + d4;
            String string5 = matcher.group(7);
            double d6 = string5 != null ? 86400.0 * Double.parseDouble((String)string5) : d2;
            double d7 = d5 + d6;
            String string6 = matcher.group(10);
            double d8 = string6 != null ? 3600.0 * Double.parseDouble((String)string6) : d2;
            double d9 = d7 + d8;
            String string7 = matcher.group(12);
            double d10 = string7 != null ? 60.0 * Double.parseDouble((String)string7) : d2;
            double d11 = d9 + d10;
            String string8 = matcher.group(14);
            if (string8 != null) {
                d2 = Double.parseDouble((String)string8);
            }
            long l2 = (long)(1000.0 * (d11 + d2));
            if (bl) {
                l2 = -l2;
            }
            return l2;
        }
        return (long)(1000.0 * (3600.0 * Double.parseDouble((String)string2)));
    }

    public static boolean readBoolean(Parcel parcel) {
        return parcel.readInt() != 0;
    }

    public static void recursiveDelete(File file) {
        if (file.isDirectory()) {
            File[] arrfile = file.listFiles();
            int n2 = arrfile.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                Util.recursiveDelete(arrfile[i2]);
            }
        }
        file.delete();
    }

    public static <T> void removeRange(List<T> list, int n2, int n3) {
        list.subList(n2, n3).clear();
    }

    public static long resolveSeekPositionUs(long l2, SeekParameters seekParameters, long l3, long l4) {
        if (SeekParameters.EXACT.equals((Object)seekParameters)) {
            return l2;
        }
        long l5 = Util.subtractWithOverflowDefault(l2, seekParameters.toleranceBeforeUs, Long.MIN_VALUE);
        long l6 = Util.addWithOverflowDefault(l2, seekParameters.toleranceAfterUs, Long.MAX_VALUE);
        boolean bl = true;
        boolean bl2 = l5 <= l3 && l3 <= l6;
        if (l5 > l4 || l4 > l6) {
            bl = false;
        }
        if (bl2 && bl) {
            if (Math.abs((long)(l3 - l2)) <= Math.abs((long)(l4 - l2))) {
                return l3;
            }
            return l4;
        }
        if (bl2) {
            return l3;
        }
        if (bl) {
            return l4;
        }
        return l5;
    }

    public static long scaleLargeTimestamp(long l2, long l3, long l4) {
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

    public static long[] scaleLargeTimestamps(List<Long> list, long l2, long l3) {
        long[] arrl;
        int n2;
        int n3 = list.size();
        arrl = new long[n3];
        if (l3 >= l2 && l3 % l2 == 0L) {
            long l4 = l3 / l2;
            for (n2 = 0; n2 < n3; ++n2) {
                arrl[n2] = (Long)list.get(n2) / l4;
            }
        } else if (l3 < l2 && l2 % l3 == 0L) {
            long l5 = l2 / l3;
            while (n2 < n3) {
                arrl[n2] = l5 * (Long)list.get(n2);
                ++n2;
            }
        } else {
            double d2 = l2;
            double d3 = l3;
            Double.isNaN((double)d2);
            Double.isNaN((double)d3);
            double d4 = d2 / d3;
            while (n2 < n3) {
                double d5 = ((Long)list.get(n2)).longValue();
                Double.isNaN((double)d5);
                arrl[n2] = (long)(d5 * d4);
                ++n2;
            }
        }
        return arrl;
    }

    public static void scaleLargeTimestampsInPlace(long[] arrl, long l2, long l3) {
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

    private static boolean shouldEscapeCharacter(char c2) {
        return c2 == '\"' || c2 == '%' || c2 == '*' || c2 == '/' || c2 == ':' || c2 == '<' || c2 == '\\' || c2 == '|' || c2 == '>' || c2 == '?';
    }

    public static void sneakyThrow(Throwable throwable) {
        Util.sneakyThrowInternal(throwable);
    }

    private static <T extends Throwable> void sneakyThrowInternal(Throwable throwable) throws Throwable {
        throw throwable;
    }

    public static String[] split(String string2, String string3) {
        return string2.split(string3, -1);
    }

    public static String[] splitAtFirst(String string2, String string3) {
        return string2.split(string3, 2);
    }

    public static ComponentName startForegroundService(Context context, Intent intent) {
        if (SDK_INT >= 26) {
            return context.startForegroundService(intent);
        }
        return context.startService(intent);
    }

    public static long subtractWithOverflowDefault(long l2, long l3, long l4) {
        long l5 = l2 - l3;
        if (((l3 ^ l2) & (l2 ^ l5)) < 0L) {
            return l4;
        }
        return l5;
    }

    public static int[] toArray(List<Integer> list) {
        if (list == null) {
            return null;
        }
        int n2 = list.size();
        int[] arrn = new int[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            arrn[i2] = (Integer)list.get(i2);
        }
        return arrn;
    }

    public static byte[] toByteArray(InputStream inputStream) throws IOException {
        int n2;
        byte[] arrby = new byte[4096];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while ((n2 = inputStream.read(arrby)) != -1) {
            byteArrayOutputStream.write(arrby, 0, n2);
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static String toLowerInvariant(String string2) {
        if (string2 == null) {
            return null;
        }
        return string2.toLowerCase(Locale.US);
    }

    public static String toUpperInvariant(String string2) {
        if (string2 == null) {
            return null;
        }
        return string2.toUpperCase(Locale.US);
    }

    public static String unescapeFileName(String string2) {
        int n2 = string2.length();
        int n3 = 0;
        int n4 = 0;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (string2.charAt(i2) != '%') continue;
            ++n4;
        }
        if (n4 == 0) {
            return string2;
        }
        int n5 = n2 - n4 * 2;
        StringBuilder stringBuilder = new StringBuilder(n5);
        Matcher matcher = ESCAPED_CHARACTER_PATTERN.matcher((CharSequence)string2);
        while (n4 > 0 && matcher.find()) {
            char c2 = (char)Integer.parseInt((String)matcher.group(1), (int)16);
            stringBuilder.append((CharSequence)string2, n3, matcher.start());
            stringBuilder.append(c2);
            n3 = matcher.end();
            --n4;
        }
        if (n3 < n2) {
            stringBuilder.append((CharSequence)string2, n3, n2);
        }
        if (stringBuilder.length() != n5) {
            return null;
        }
        return stringBuilder.toString();
    }

    public static void writeBoolean(Parcel parcel, boolean bl) {
        parcel.writeInt((int)bl);
    }

}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.ArrayIndexOutOfBoundsException
 *  java.lang.AssertionError
 *  java.lang.CharSequence
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.net.IDN
 *  java.net.InetAddress
 *  java.net.UnknownHostException
 *  java.nio.charset.Charset
 *  java.util.Arrays
 *  java.util.Locale
 */
package com.bytedance.sdk.component.b.a.b;

import com.bytedance.sdk.component.b.a.b.a;
import java.net.IDN;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Locale;

public final class i {
    public static final Charset a = Charset.forName((String)"UTF-8");

    /*
     * Enabled aggressive block sorting
     */
    public static int a(char n2) {
        if (n2 >= 48 && n2 <= 57) {
            return n2 - 48;
        }
        int n3 = 97;
        if (n2 >= n3 && n2 <= 102) {
            return 10 + (n2 - n3);
        }
        n3 = 65;
        if (n2 < n3) return -1;
        if (n2 > 70) return -1;
        return 10 + (n2 - n3);
    }

    public static int a(String string, int n2, int n3) {
        while (n2 < n3) {
            char c2 = string.charAt(n2);
            if (c2 != '\t' && c2 != '\n' && c2 != '\f' && c2 != '\r' && c2 != ' ') {
                return n2;
            }
            ++n2;
        }
        return n3;
    }

    public static int a(String string, int n2, int n3, char c2) {
        while (n2 < n3) {
            if (string.charAt(n2) == c2) {
                return n2;
            }
            ++n2;
        }
        return n3;
    }

    public static int a(String string, int n2, int n3, String string2) {
        while (n2 < n3) {
            if (string2.indexOf((int)string.charAt(n2)) != -1) {
                return n2;
            }
            ++n2;
        }
        return n3;
    }

    public static String a(String string) {
        String string2;
        block7 : {
            if (string.contains((CharSequence)":")) {
                InetAddress inetAddress = string.startsWith("[") && string.endsWith("]") ? i.c(string, 1, string.length() - 1) : i.c(string, 0, string.length());
                if (inetAddress == null) {
                    return null;
                }
                byte[] arrby = inetAddress.getAddress();
                if (arrby.length == 16) {
                    return i.a(arrby);
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Invalid IPv6 address: '");
                stringBuilder.append(string);
                stringBuilder.append("'");
                throw new AssertionError((Object)stringBuilder.toString());
            }
            try {
                string2 = IDN.toASCII((String)string).toLowerCase(Locale.US);
                if (!string2.isEmpty()) break block7;
                return null;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                return null;
            }
        }
        boolean bl = i.b(string2);
        if (bl) {
            return null;
        }
        return string2;
    }

    private static String a(byte[] arrby) {
        int n2 = 0;
        int n3 = -1;
        int n4 = 0;
        int n5 = 0;
        while (n4 < arrby.length) {
            int n6;
            for (n6 = n4; n6 < 16 && arrby[n6] == 0 && arrby[n6 + 1] == 0; n6 += 2) {
            }
            int n7 = n6 - n4;
            if (n7 > n5 && n7 >= 4) {
                n3 = n4;
                n5 = n7;
            }
            n4 = n6 + 2;
        }
        a a2 = new a();
        while (n2 < arrby.length) {
            if (n2 == n3) {
                a2.b(58);
                if ((n2 += n5) != 16) continue;
                a2.b(58);
                continue;
            }
            if (n2 > 0) {
                a2.b(58);
            }
            a2.b((long)((255 & arrby[n2]) << 8 | 255 & arrby[n2 + 1]));
            n2 += 2;
        }
        return a2.c();
    }

    public static void a(long l2, long l3, long l4) {
        if ((l3 | l4) >= 0L && l3 <= l2 && l2 - l3 >= l4) {
            return;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    private static boolean a(String string, int n2, int n3, byte[] arrby, int n4) {
        int n5 = n4;
        while (n2 < n3) {
            char c2;
            int n6;
            if (n5 == arrby.length) {
                return false;
            }
            if (n5 != n4 && string.charAt(n2) != '.') {
                return false;
            }
            int n7 = 0;
            for (n6 = ++n2; n6 < n3 && (c2 = string.charAt(n6)) >= '0' && c2 <= '9'; ++n6) {
                if (n7 == 0 && n2 != n6) {
                    return false;
                }
                if ((n7 = c2 + n7 * 10 - 48) <= 255) continue;
                return false;
            }
            if (n6 - n2 == 0) {
                return false;
            }
            int n8 = n5 + 1;
            arrby[n5] = (byte)n7;
            n5 = n8;
            n2 = n6;
        }
        return n5 == n4 + 4;
    }

    public static boolean a(byte[] arrby, int n2, byte[] arrby2, int n3, int n4) {
        for (int i2 = 0; i2 < n4; ++i2) {
            if (arrby[i2 + n2] == arrby2[i2 + n3]) continue;
            return false;
        }
        return true;
    }

    public static int b(String string, int n2, int n3) {
        for (int i2 = n3 - 1; i2 >= n2; --i2) {
            char c2 = string.charAt(i2);
            if (c2 == '\t' || c2 == '\n' || c2 == '\f' || c2 == '\r' || c2 == ' ') continue;
            return i2 + 1;
        }
        return n2;
    }

    private static boolean b(String string) {
        for (int i2 = 0; i2 < string.length(); ++i2) {
            char c2 = string.charAt(i2);
            if (c2 > '\u001f') {
                if (c2 >= '') {
                    return true;
                }
                if (" #%/:?@[\\]".indexOf((int)c2) == -1) continue;
                return true;
            }
            return true;
        }
        return false;
    }

    private static InetAddress c(String string, int n2, int n3) {
        byte[] arrby = new byte[16];
        int n4 = 0;
        int n5 = -1;
        int n6 = -1;
        while (n2 < n3) {
            int n7;
            if (n4 == 16) {
                return null;
            }
            int n8 = n2 + 2;
            if (n8 <= n3 && string.regionMatches(n2, "::", 0, 2)) {
                if (n5 != -1) {
                    return null;
                }
                n5 = n4 += 2;
                if (n8 == n3) break;
                n6 = n8;
            } else {
                if (n4 != 0 && !string.regionMatches(n2, ":", 0, 1)) {
                    if (string.regionMatches(n2, ".", 0, 1)) {
                        if (!i.a(string, n6, n3, arrby, n4 - 2)) {
                            return null;
                        }
                        n4 += 2;
                        break;
                    }
                    return null;
                }
                n6 = ++n2;
            }
            int n9 = 0;
            for (n2 = n6; n2 < n3 && (n7 = i.a(string.charAt(n2))) != -1; ++n2) {
                n9 = n7 + (n9 << 4);
            }
            int n10 = n2 - n6;
            if (n10 != 0) {
                if (n10 > 4) {
                    return null;
                }
                int n11 = n4 + 1;
                arrby[n4] = (byte)(255 & n9 >>> 8);
                n4 = n11 + 1;
                arrby[n11] = (byte)(n9 & 255);
                continue;
            }
            return null;
        }
        if (n4 != 16) {
            if (n5 == -1) {
                return null;
            }
            int n12 = n4 - n5;
            System.arraycopy((Object)arrby, (int)n5, (Object)arrby, (int)(16 - n12), (int)n12);
            Arrays.fill((byte[])arrby, (int)n5, (int)(n5 + (16 - n4)), (byte)0);
        }
        try {
            InetAddress inetAddress = InetAddress.getByAddress((byte[])arrby);
            return inetAddress;
        }
        catch (UnknownHostException unknownHostException) {
            AssertionError assertionError;
            assertionError = new AssertionError();
            throw assertionError;
        }
    }
}


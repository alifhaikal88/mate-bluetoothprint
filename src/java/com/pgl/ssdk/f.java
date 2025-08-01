/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.net.ConnectivityManager
 *  android.net.LinkAddress
 *  android.net.LinkProperties
 *  android.net.Network
 *  android.net.NetworkInfo
 *  android.net.NetworkInfo$State
 *  android.net.RouteInfo
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  java.io.BufferedInputStream
 *  java.io.BufferedOutputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Process
 *  java.lang.Runtime
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.net.Inet6Address
 *  java.net.InetAddress
 *  java.net.NetworkInterface
 *  java.net.SocketException
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.Enumeration
 *  java.util.List
 *  org.json.JSONArray
 */
package com.pgl.ssdk;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.RouteInfo;
import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import org.json.JSONArray;

public class f {
    /*
     * Exception decompiling
     */
    public static String a(Context var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl184 : ALOAD_2 : trying to set 1 previously set to 0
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

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String a(BufferedInputStream bufferedInputStream) {
        byte[] arrby = new byte[4096];
        StringBuilder stringBuilder = new StringBuilder();
        try {
            int n2;
            do {
                if ((n2 = bufferedInputStream.read(arrby)) <= 0) continue;
                stringBuilder.append(new String(arrby, 0, n2));
            } while (n2 >= 4096);
            return stringBuilder.toString();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return stringBuilder.toString();
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private static String a(String string) {
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream;
        Process process;
        void var5_16;
        block34 : {
            Process process2;
            BufferedInputStream bufferedInputStream2;
            BufferedOutputStream bufferedOutputStream2;
            block29 : {
                String string2;
                BufferedInputStream bufferedInputStream3;
                block33 : {
                    block32 : {
                        void var1_12;
                        block28 : {
                            block31 : {
                                block30 : {
                                    process2 = Runtime.getRuntime().exec("sh");
                                    bufferedOutputStream2 = new BufferedOutputStream(process2.getOutputStream());
                                    bufferedInputStream3 = new BufferedInputStream(process2.getInputStream());
                                    bufferedOutputStream2.write(string.getBytes());
                                    bufferedOutputStream2.write(10);
                                    bufferedOutputStream2.flush();
                                    bufferedOutputStream2.close();
                                    process2.waitFor();
                                    String string3 = f.a(bufferedInputStream3);
                                    try {
                                        bufferedOutputStream2.close();
                                    }
                                    catch (IOException iOException) {
                                        iOException.printStackTrace();
                                    }
                                    try {
                                        bufferedInputStream3.close();
                                    }
                                    catch (IOException iOException) {
                                        iOException.printStackTrace();
                                    }
                                    string2 = string3;
                                    break block33;
                                    catch (Exception exception) {
                                        break block28;
                                    }
                                    catch (Throwable throwable) {
                                        bufferedInputStream2 = null;
                                        break block29;
                                    }
                                    catch (Exception exception) {
                                        bufferedInputStream3 = null;
                                        break block28;
                                    }
                                    catch (Throwable throwable) {
                                        break block30;
                                    }
                                    catch (Exception exception) {
                                        break block31;
                                    }
                                    catch (Throwable throwable) {
                                        process2 = null;
                                    }
                                }
                                process = process2;
                                bufferedOutputStream = null;
                                bufferedInputStream = null;
                                break block34;
                                catch (Exception exception) {
                                    process2 = null;
                                }
                            }
                            bufferedOutputStream2 = null;
                            bufferedInputStream3 = null;
                        }
                        var1_12.printStackTrace();
                        if (bufferedOutputStream2 == null) break block32;
                        try {
                            bufferedOutputStream2.close();
                        }
                        catch (IOException iOException) {
                            iOException.printStackTrace();
                        }
                    }
                    if (bufferedInputStream3 != null) {
                        try {
                            bufferedInputStream3.close();
                        }
                        catch (IOException iOException) {
                            iOException.printStackTrace();
                        }
                    }
                    string2 = null;
                    if (process2 == null) return string2;
                }
                process2.destroy();
                return string2;
                catch (Throwable throwable) {
                    bufferedInputStream2 = bufferedInputStream3;
                }
            }
            Process process3 = process2;
            bufferedInputStream = bufferedInputStream2;
            bufferedOutputStream = bufferedOutputStream2;
            process = process3;
        }
        if (bufferedOutputStream != null) {
            try {
                bufferedOutputStream.close();
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
            }
        }
        if (bufferedInputStream != null) {
            try {
                bufferedInputStream.close();
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
            }
        }
        if (process == null) throw var5_16;
        process.destroy();
        throw var5_16;
    }

    private static void a(LinkProperties linkProperties, JSONArray jSONArray) {
        if (Build.VERSION.SDK_INT >= 21) {
            for (RouteInfo routeInfo : linkProperties.getRoutes()) {
                InetAddress inetAddress;
                if (routeInfo == null || !routeInfo.isDefaultRoute() || (inetAddress = routeInfo.getGateway()) == null || inetAddress instanceof Inet6Address && "::".equals((Object)inetAddress.getHostAddress())) continue;
                jSONArray.put((Object)inetAddress.getHostAddress());
            }
        }
    }

    private static void b(LinkProperties linkProperties, JSONArray jSONArray) {
        if (Build.VERSION.SDK_INT >= 21) {
            for (LinkAddress linkAddress : linkProperties.getLinkAddresses()) {
                if (linkAddress == null || linkAddress.getAddress() == null || linkAddress.getAddress().isLoopbackAddress()) continue;
                jSONArray.put((Object)linkAddress.getAddress().getHostAddress());
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String[] b(Context context) {
        String[] arrstring;
        block14 : {
            Network[] arrnetwork;
            ConnectivityManager connectivityManager;
            arrstring = new String[5];
            if (Build.VERSION.SDK_INT >= 21) {
                connectivityManager = (ConnectivityManager)context.getSystemService("connectivity");
                if (connectivityManager == null || (arrnetwork = connectivityManager.getAllNetworks()) == null) return arrstring;
            } else {
                try {
                    for (NetworkInterface networkInterface : Collections.list((Enumeration)NetworkInterface.getNetworkInterfaces())) {
                        String string;
                        if (networkInterface == null || TextUtils.isEmpty((CharSequence)(string = networkInterface.getName())) || !string.contains((CharSequence)"wlan")) continue;
                        ArrayList arrayList = Collections.list((Enumeration)networkInterface.getInetAddresses());
                        JSONArray jSONArray = new JSONArray();
                        for (InetAddress inetAddress : arrayList) {
                            if (inetAddress.isLoopbackAddress()) continue;
                            jSONArray.put((Object)inetAddress.getHostAddress());
                        }
                        arrstring[0] = jSONArray.toString();
                    }
                    break block14;
                }
                catch (SocketException socketException) {
                    socketException.printStackTrace();
                    return arrstring;
                }
            }
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            JSONArray jSONArray3 = new JSONArray();
            JSONArray jSONArray4 = new JSONArray();
            JSONArray jSONArray5 = new JSONArray();
            int n2 = arrnetwork.length;
            int n3 = 0;
            do {
                int n4;
                LinkProperties linkProperties;
                NetworkInfo networkInfo;
                if (n3 >= n2) {
                    arrstring[0] = jSONArray3.toString();
                    arrstring[1] = jSONArray4.toString();
                    arrstring[2] = jSONArray.toString();
                    arrstring[3] = jSONArray2.toString();
                    arrstring[4] = jSONArray5.toString();
                    return arrstring;
                }
                Network network = arrnetwork[n3];
                if (network != null && (networkInfo = connectivityManager.getNetworkInfo(network)) != null && networkInfo.getState() == NetworkInfo.State.CONNECTED && (linkProperties = connectivityManager.getLinkProperties(network)) != null && ((n4 = networkInfo.getType()) == 0 || n4 == 1)) {
                    if (Build.VERSION.SDK_INT >= 21) {
                        for (InetAddress inetAddress : linkProperties.getDnsServers()) {
                            if (inetAddress == null) continue;
                            jSONArray5.put((Object)inetAddress.getHostAddress());
                        }
                    }
                    if (n4 == 0) {
                        f.b(linkProperties, jSONArray);
                        f.a(linkProperties, jSONArray2);
                    } else {
                        f.b(linkProperties, jSONArray3);
                        f.a(linkProperties, jSONArray4);
                    }
                }
                ++n3;
            } while (true);
        }
        for (int i2 = 0; i2 < 5; ++i2) {
            if (arrstring[i2] != null) continue;
            arrstring[i2] = "";
        }
        return arrstring;
    }
}


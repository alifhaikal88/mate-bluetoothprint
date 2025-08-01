/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.splunk.mint.ActionNetwork
 *  com.splunk.mint.network.Counter
 *  java.io.PrintWriter
 *  java.io.StringWriter
 *  java.io.Writer
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.lang.reflect.Constructor
 *  java.net.URLConnection
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 */
package com.splunk.mint.network;

import com.splunk.mint.ActionNetwork;
import com.splunk.mint.ExcludedUrls;
import com.splunk.mint.Logger;
import com.splunk.mint.Properties;
import com.splunk.mint.network.Counter;
import com.splunk.mint.network.Metric;
import com.splunk.mint.network.MonitorRegistry;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Constructor;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class NetLogManager {
    private static final long CONNECTION_TIMEOUT = 60000L;
    private static volatile HashMap<String, StartConnectionInfo> connectionsMap = new HashMap();
    private static NetLogManager mNetLogManager = null;

    private boolean checkIfURLisExcluded(String string2) {
        if (string2 == null) {
            return true;
        }
        if (Properties.excludedUrls != null) {
            String string3 = this.cleanUrl(string2);
            Iterator iterator = Properties.excludedUrls.iterator();
            while (iterator.hasNext()) {
                if (!string3.contains((CharSequence)((String)iterator.next()))) continue;
                return true;
            }
        }
        return false;
    }

    private String cleanUrl(String string2) {
        if (string2 != null) {
            string2 = string2.toLowerCase().replaceAll("https://", "").replaceAll("http://", "").replaceAll("www.", "");
        }
        return string2;
    }

    public static boolean deviceSupporsNetworkMonitoring() {
        Constructor constructor;
        block6 : {
            Class class_;
            block5 : {
                class_ = Class.forName((String)"java.net.PlainSocketImpl");
                if (class_ != null) break block5;
                return false;
            }
            constructor = class_.getDeclaredConstructor(new Class[0]);
            if (constructor != null) break block6;
            return false;
        }
        try {
            constructor.newInstance(new Object[0]);
            Logger.logInfo("Device supports Network Monitoring");
            return true;
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("deviceSupporsNetworkMonitoring: ");
            stringBuilder.append(exception.getMessage());
            Logger.logInfo(stringBuilder.toString());
            return false;
        }
        catch (RuntimeException runtimeException) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("deviceSupporsNetworkMonitoring: ");
            stringBuilder.append(runtimeException.getMessage());
            Logger.logInfo(stringBuilder.toString());
            return false;
        }
    }

    public static String exceptionToString(Throwable throwable) {
        Class<NetLogManager> class_ = NetLogManager.class;
        synchronized (NetLogManager.class) {
            if (throwable == null) {
                // ** MonitorExit[var4_1] (shouldn't be in output)
                return "NA";
            }
            StringWriter stringWriter = new StringWriter();
            throwable.printStackTrace(new PrintWriter((Writer)stringWriter));
            String string2 = stringWriter.toString();
            // ** MonitorExit[var4_1] (shouldn't be in output)
            return string2;
        }
    }

    public static NetLogManager getInstance() {
        Class<NetLogManager> class_ = NetLogManager.class;
        synchronized (NetLogManager.class) {
            if (mNetLogManager == null) {
                mNetLogManager = new NetLogManager();
            }
            NetLogManager netLogManager = mNetLogManager;
            // ** MonitorExit[var2] (shouldn't be in output)
            return netLogManager;
        }
    }

    /*
     * Exception decompiling
     */
    public static final int getStatusCodeFromURLConnection(URLConnection var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl21.1 : ICONST_0 : trying to set 0 previously set to 1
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

    private void removeOldEntries() {
        NetLogManager netLogManager = this;
        synchronized (netLogManager) {
            try {
                Iterator iterator = connectionsMap.entrySet().iterator();
                while (iterator.hasNext()) {
                    long l = ((StartConnectionInfo)((Map.Entry)iterator.next()).getValue()).startTime;
                    if (System.currentTimeMillis() - l <= 60000L) continue;
                    iterator.remove();
                }
                return;
            }
            catch (Throwable throwable) {
                throw throwable;
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void cancelNetworkCall(MonitorRegistry monitorRegistry, String string2, long l, String string3, String string4) {
        NetLogManager netLogManager = this;
        synchronized (netLogManager) {
            StartConnectionInfo startConnectionInfo;
            if (string2 == null) return;
            String string5 = this.cleanUrl(string2);
            if (connectionsMap == null || !connectionsMap.containsKey((Object)string5) || (startConnectionInfo = (StartConnectionInfo)connectionsMap.get((Object)string5)) == null) return;
            connectionsMap.remove((Object)string5);
            ActionNetwork.logNetwork((String)startConnectionInfo.url, (long)startConnectionInfo.startTime, (long)l, (String)string3, (int)0, (String)"NA", (String)"NA", (String)string4, null);
            return;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void endNetworkCall(MonitorRegistry monitorRegistry, String string2, long l, int n) {
        NetLogManager netLogManager = this;
        synchronized (netLogManager) {
            StartConnectionInfo startConnectionInfo;
            if (string2 == null) return;
            String string3 = this.cleanUrl(string2);
            if (connectionsMap == null || !connectionsMap.containsKey((Object)string3) || (startConnectionInfo = (StartConnectionInfo)connectionsMap.get((Object)string3)) == null) return;
            try {
                connectionsMap.remove((Object)string3);
                long l2 = 0L;
                Long l3 = l2;
                for (Metric metric : monitorRegistry.getMetricsForName(string3)) {
                    if (!(metric instanceof Counter)) continue;
                    if (((Counter)metric).getName().endsWith("-bytes-out")) {
                        l3 = (Long)metric.getValue();
                        continue;
                    }
                    if (!((Counter)metric).getName().endsWith("-bytes-in")) continue;
                    l2 = (Long)metric.getValue();
                }
                ActionNetwork.logNetwork((String)startConnectionInfo.url, (long)startConnectionInfo.startTime, (long)l, (String)startConnectionInfo.protocol, (int)n, (String)String.valueOf((Object)l3), (String)String.valueOf((long)l2), null, null);
                return;
            }
            catch (Throwable throwable) {
                throw throwable;
            }
            finally {
            }
        }
    }

    public void logNetworkRequest(String string2, String string3, long l, long l2, int n, long l3, long l4, String string4, HashMap<String, Object> hashMap) {
        NetLogManager netLogManager = this;
        synchronized (netLogManager) {
            if (!this.checkIfURLisExcluded(string2)) {
                ActionNetwork.logNetwork((String)string2, (long)l, (long)l2, (String)string3, (int)n, (String)String.valueOf((long)l3), (String)String.valueOf((long)l4), (String)string4, hashMap);
            }
            return;
        }
    }

    public void startNetworkCall(String string2, String string3, long l, String string4) {
        NetLogManager netLogManager = this;
        synchronized (netLogManager) {
            if (string2 != null) {
                String string5 = this.cleanUrl(string2);
                if (!this.checkIfURLisExcluded(string3)) {
                    StartConnectionInfo startConnectionInfo = new StartConnectionInfo();
                    startConnectionInfo.startTime = l;
                    startConnectionInfo.url = string3;
                    startConnectionInfo.protocol = string4;
                    connectionsMap.put((Object)string5, (Object)startConnectionInfo);
                    this.removeOldEntries();
                }
            }
            return;
        }
    }

    class StartConnectionInfo {
        public String protocol;
        public Long startTime;
        public int statusCode;
        public String url;

        StartConnectionInfo() {
        }
    }

}


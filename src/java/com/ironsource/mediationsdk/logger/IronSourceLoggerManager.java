/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.logger.IronSourceLogger
 *  com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Iterator
 */
package com.ironsource.mediationsdk.logger;

import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.LogListener;
import com.ironsource.mediationsdk.logger.a;
import java.util.ArrayList;
import java.util.Iterator;

public class IronSourceLoggerManager
extends IronSourceLogger
implements LogListener {
    private static IronSourceLoggerManager c;
    private ArrayList<IronSourceLogger> d;

    private IronSourceLoggerManager(String string) {
        ArrayList arrayList;
        super(string);
        this.d = arrayList = new ArrayList();
        arrayList.add((Object)new a(0));
    }

    public static IronSourceLoggerManager getLogger() {
        Class<IronSourceLoggerManager> class_ = IronSourceLoggerManager.class;
        synchronized (IronSourceLoggerManager.class) {
            if (c == null) {
                c = new IronSourceLoggerManager("IronSourceLoggerManager");
            }
            IronSourceLoggerManager ironSourceLoggerManager = c;
            // ** MonitorExit[var2] (shouldn't be in output)
            return ironSourceLoggerManager;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static IronSourceLoggerManager getLogger(int n2) {
        Class<IronSourceLoggerManager> class_ = IronSourceLoggerManager.class;
        synchronized (IronSourceLoggerManager.class) {
            IronSourceLoggerManager ironSourceLoggerManager = c;
            if (ironSourceLoggerManager == null) {
                c = new IronSourceLoggerManager("IronSourceLoggerManager");
                return c;
            } else {
                ironSourceLoggerManager.a = n2;
            }
            return c;
        }
    }

    public void addLogger(IronSourceLogger ironSourceLogger) {
        this.d.add((Object)ironSourceLogger);
    }

    public void log(IronSourceLogger.IronSourceTag ironSourceTag, String string, int n2) {
        IronSourceLoggerManager ironSourceLoggerManager = this;
        synchronized (ironSourceLoggerManager) {
            block5 : {
                int n3 = this.a;
                if (n2 >= n3) break block5;
                return;
            }
            try {
                for (IronSourceLogger ironSourceLogger : this.d) {
                    if (ironSourceLogger.a > n2) continue;
                    ironSourceLogger.log(ironSourceTag, string, n2);
                }
                return;
            }
            catch (Throwable throwable) {
                throw throwable;
            }
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public void logException(IronSourceLogger.IronSourceTag var1_1, String var2_2, Throwable var3_3) {
        var7_4 = this;
        // MONITORENTER : var7_4
        if (var3_3 != null) ** GOTO lbl12
        var6_5 = this.d.iterator();
        do {
            if (!var6_5.hasNext()) {
                // MONITOREXIT : var7_4
                return;
            }
            ((IronSourceLogger)var6_5.next()).log(var1_1, var2_2, 3);
        } while (true);
lbl12: // 1 sources:
        var5_6 = this.d.iterator();
        do {
            if (!var5_6.hasNext()) {
                // MONITOREXIT : var7_4
                return;
            }
            ((IronSourceLogger)var5_6.next()).logException(var1_1, var2_2, var3_3);
        } while (true);
    }

    @Override
    public void onLog(IronSourceLogger.IronSourceTag ironSourceTag, String string, int n2) {
        IronSourceLoggerManager ironSourceLoggerManager = this;
        synchronized (ironSourceLoggerManager) {
            this.log(ironSourceTag, string, n2);
            return;
        }
    }

    public void setLoggerDebugLevel(String string, int n2) {
        IronSourceLogger ironSourceLogger;
        block4 : {
            IronSourceLogger ironSourceLogger2;
            if (string == null) {
                return;
            }
            Iterator iterator = this.d.iterator();
            do {
                boolean bl = iterator.hasNext();
                ironSourceLogger = null;
                if (!bl) break block4;
                ironSourceLogger2 = (IronSourceLogger)iterator.next();
            } while (!ironSourceLogger2.b.equals((Object)string));
            ironSourceLogger = ironSourceLogger2;
        }
        if (ironSourceLogger != null) {
            if (n2 >= 0 && n2 <= 3) {
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.NATIVE;
                StringBuilder stringBuilder = new StringBuilder("setLoggerDebugLevel(loggerName:");
                stringBuilder.append(string);
                stringBuilder.append(" ,debugLevel:");
                stringBuilder.append(n2);
                stringBuilder.append(")");
                this.log(ironSourceTag, stringBuilder.toString(), 0);
                ironSourceLogger.setDebugLevel(n2);
                return;
            }
            this.d.remove(ironSourceLogger);
            return;
        }
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.NATIVE;
        StringBuilder stringBuilder = new StringBuilder("Failed to find logger:setLoggerDebugLevel(loggerName:");
        stringBuilder.append(string);
        stringBuilder.append(" ,debugLevel:");
        stringBuilder.append(n2);
        stringBuilder.append(")");
        this.log(ironSourceTag, stringBuilder.toString(), 0);
    }
}


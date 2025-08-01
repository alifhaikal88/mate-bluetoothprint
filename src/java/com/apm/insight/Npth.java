/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Application
 *  android.content.Context
 *  com.apm.insight.AttachUserData
 *  com.apm.insight.ICommonParams
 *  com.apm.insight.ICrashCallback
 *  com.apm.insight.ICrashFilter
 *  com.apm.insight.IOOMCallback
 *  com.apm.insight.MonitorCrash
 *  com.apm.insight.MonitorCrash$Config
 *  com.apm.insight.a.b
 *  com.apm.insight.a.c
 *  com.apm.insight.e
 *  com.apm.insight.f
 *  com.apm.insight.g
 *  com.apm.insight.i
 *  com.apm.insight.k.h
 *  com.apm.insight.l.a
 *  com.apm.insight.l.r
 *  com.apm.insight.runtime.ConfigManager
 *  com.apm.insight.runtime.j
 *  com.apm.insight.runtime.o
 *  java.lang.Class
 *  java.lang.Deprecated
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.Map
 */
package com.apm.insight;

import android.app.Application;
import android.content.Context;
import com.apm.insight.AttachUserData;
import com.apm.insight.CrashType;
import com.apm.insight.ICommonParams;
import com.apm.insight.ICrashCallback;
import com.apm.insight.ICrashFilter;
import com.apm.insight.IOOMCallback;
import com.apm.insight.MonitorCrash;
import com.apm.insight.a.b;
import com.apm.insight.a.c;
import com.apm.insight.e;
import com.apm.insight.f;
import com.apm.insight.g;
import com.apm.insight.i;
import com.apm.insight.k.h;
import com.apm.insight.l.a;
import com.apm.insight.l.r;
import com.apm.insight.runtime.ConfigManager;
import com.apm.insight.runtime.j;
import com.apm.insight.runtime.o;
import java.util.Map;

public final class Npth {
    private static boolean sInit;

    public static void addAttachLongUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            i.b().b(attachUserData, crashType);
        }
    }

    public static void addAttachUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            i.b().a(attachUserData, crashType);
        }
    }

    public static void addTags(Map<? extends String, ? extends String> map) {
        if (map != null && !map.isEmpty()) {
            i.b().a(map);
        }
    }

    public static void checkInnerNpth(boolean bl) {
        o.c((boolean)bl);
    }

    public static void dumpHprof(String string) {
        o.c((String)string);
    }

    public static void enableALogCollector(String string, b b2, c c2) {
        o.a((String)string, (b)b2, (c)c2);
    }

    public static void enableAnrInfo(boolean bl) {
        o.b((boolean)bl);
    }

    public static void enableLoopMonitor(boolean bl) {
        o.a((boolean)bl);
    }

    public static void enableNativeDump(boolean bl) {
        o.d((boolean)bl);
    }

    public static void enableThreadsBoost() {
        i.a((int)1);
    }

    public static ConfigManager getConfigManager() {
        return i.i();
    }

    public static boolean hasCrash() {
        return o.k();
    }

    public static boolean hasCrashWhenJavaCrash() {
        return o.l();
    }

    public static boolean hasCrashWhenNativeCrash() {
        return o.m();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void init(Application application, Context context, ICommonParams iCommonParams, boolean bl, boolean bl2, boolean bl3, boolean bl4, long l2) {
        Class<Npth> class_ = Npth.class;
        synchronized (Npth.class) {
            boolean bl5 = sInit;
            if (bl5) {
                // ** MonitorExit[var17_8] (shouldn't be in output)
                return;
            }
            sInit = true;
            o.a((Application)application, (Context)context, (boolean)true, (boolean)true, (boolean)true, (boolean)true, (long)l2);
            i.a((Application)application, (Context)context, (ICommonParams)iCommonParams);
            Map map = i.a().a();
            int n2 = r.a((Object)map.get((Object)"update_version_code"), (int)0);
            int n3 = r.a((Object)map.get((Object)"aid"), (int)4444);
            String string = String.valueOf((Object)map.get((Object)"app_version"));
            MonitorCrash monitorCrash = MonitorCrash.init((Context)context, (String)String.valueOf((int)n3), (long)n2, (String)string);
            if (monitorCrash != null) {
                monitorCrash.config().setDeviceId(i.a().d()).setChannel(String.valueOf((Object)map.get((Object)"channel")));
            }
            // ** MonitorExit[var17_8] (shouldn't be in output)
            return;
        }
    }

    public static void init(Context context, ICommonParams iCommonParams) {
        Class<Npth> class_ = Npth.class;
        synchronized (Npth.class) {
            Npth.init(context, iCommonParams, true, false, false);
            // ** MonitorExit[var3_2] (shouldn't be in output)
            return;
        }
    }

    public static void init(Context context, ICommonParams iCommonParams, boolean bl, boolean bl2, boolean bl3) {
        Class<Npth> class_ = Npth.class;
        synchronized (Npth.class) {
            Npth.init(context, iCommonParams, bl, bl, bl2, bl3);
            // ** MonitorExit[var6_5] (shouldn't be in output)
            return;
        }
    }

    public static void init(Context context, ICommonParams iCommonParams, boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        Class<Npth> class_ = Npth.class;
        synchronized (Npth.class) {
            Npth.init(context, iCommonParams, bl, bl2, bl3, bl4, 0L);
            // ** MonitorExit[var7_6] (shouldn't be in output)
            return;
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public static void init(Context context, ICommonParams iCommonParams, boolean bl, boolean bl2, boolean bl3, boolean bl4, long l2) {
        Application application;
        Context context2;
        block8 : {
            block9 : {
                context2 = context;
                Class<Npth> class_ = Npth.class;
                // MONITORENTER : com.apm.insight.Npth.class
                if (i.h() != null) {
                    application = i.h();
                    break block8;
                }
                if (!(context2 instanceof Application)) break block9;
                application = (Application)context2;
                if (application.getBaseContext() == null) throw new IllegalArgumentException("The Application passed in when init has not been attached, please pass a attachBaseContext as param and call Npth.setApplication(Application) before init.");
            }
            application = (Application)context.getApplicationContext();
            if (application == null) throw new IllegalArgumentException("Can not get the Application instance since a baseContext was passed in when init, please call Npth.setApplication(Application) before init.");
            {
                catch (Throwable throwable) {
                    throw new IllegalArgumentException("Can not get the Application instance since a baseContext was passed in when init, please call Npth.setApplication(Application) before init.");
                }
            }
            if (application.getBaseContext() != null) {
                context2 = application.getBaseContext();
            }
        }
        Context context3 = context2;
        Application application2 = application;
        Npth.init(application2, context3, iCommonParams, bl, bl2, bl3, bl4, l2);
        // MONITOREXIT : class_
    }

    public static void initMiniApp(Context context, ICommonParams iCommonParams) {
        Class<Npth> class_ = Npth.class;
        synchronized (Npth.class) {
            i.a((boolean)true);
            Npth.init(context, iCommonParams, true, false, true, true);
            // ** MonitorExit[var3_2] (shouldn't be in output)
            return;
        }
    }

    public static void initMiniApp(Context context, ICommonParams iCommonParams, int n2, String string) {
        Class<Npth> class_ = Npth.class;
        synchronized (Npth.class) {
            i.a((boolean)true);
            i.b((int)n2, (String)string);
            Npth.init(context, iCommonParams, true, true, true, true);
            // ** MonitorExit[var5_4] (shouldn't be in output)
            return;
        }
    }

    public static boolean isANREnable() {
        return o.c();
    }

    public static boolean isInit() {
        return sInit;
    }

    public static boolean isJavaCrashEnable() {
        return o.b();
    }

    public static boolean isNativeCrashEnable() {
        return o.d();
    }

    public static boolean isRunning() {
        return o.i();
    }

    public static boolean isStopUpload() {
        return o.n();
    }

    public static void openANRMonitor() {
        o.g();
    }

    public static void openJavaCrashMonitor() {
        o.f();
    }

    public static boolean openNativeCrashMonitor() {
        return o.h();
    }

    public static void registerCrashCallback(ICrashCallback iCrashCallback, CrashType crashType) {
        o.a((ICrashCallback)iCrashCallback, (CrashType)crashType);
    }

    public static void registerOOMCallback(IOOMCallback iOOMCallback) {
        o.a((IOOMCallback)iOOMCallback);
    }

    public static void registerSdk(int n2, String string) {
        i.a((int)n2, (String)string);
    }

    public static void removeAttachLongUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            i.b().b(crashType, attachUserData);
        }
    }

    public static void removeAttachUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            i.b().a(crashType, attachUserData);
        }
    }

    public static void reportDartError(String string) {
        o.a((String)string);
    }

    public static void reportDartError(String string, Map<? extends String, ? extends String> map, Map<String, String> map2, g g2) {
        o.a((String)string, map, map2, (g)g2);
    }

    public static void reportDartError(String string, Map<? extends String, ? extends String> map, Map<String, String> map2, Map<String, String> map3, g g2) {
        o.a((String)string, map, map2, map3, (g)g2);
    }

    @Deprecated
    public static void reportError(String string) {
        o.b((String)string);
    }

    @Deprecated
    public static void reportError(Throwable throwable) {
        o.a((Throwable)throwable);
    }

    public static void setAlogFlushAddr(long l2) {
        o.a((long)l2);
    }

    public static void setAlogFlushV2Addr(long l2) {
        o.b((long)l2);
    }

    public static void setAlogLogDirAddr(long l2) {
        o.c((long)l2);
    }

    public static void setAlogWriteAddr(long l2) {
    }

    public static void setAnrInfoFileObserver(String string, f f2) {
        o.a((String)string, (f)f2);
    }

    public static void setApplication(Application application) {
        i.a((Application)application);
    }

    @Deprecated
    public static void setAttachUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            i.b().a(attachUserData, crashType);
        }
    }

    public static void setBusiness(String string) {
        if (string != null) {
            i.a((String)string);
        }
    }

    public static void setCrashFilter(ICrashFilter iCrashFilter) {
        i.b().a(iCrashFilter);
    }

    public static void setCurProcessName(String string) {
        a.a((String)string);
    }

    public static void setEncryptImpl(e e2) {
        o.a((e)e2);
    }

    public static void setLogcatImpl(j j2) {
        o.a((j)j2);
    }

    public static void setRequestIntercept(h h2) {
        o.a((h)h2);
    }

    public static void stopAnr() {
        o.j();
    }

    public static void stopUpload() {
        o.o();
    }

    public static void unregisterCrashCallback(ICrashCallback iCrashCallback, CrashType crashType) {
        o.b((ICrashCallback)iCrashCallback, (CrashType)crashType);
    }

    public static void unregisterOOMCallback(IOOMCallback iOOMCallback, CrashType crashType) {
        o.a((IOOMCallback)iOOMCallback, (CrashType)crashType);
    }
}


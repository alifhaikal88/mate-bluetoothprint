/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.pm.PackageManager
 *  android.util.Log
 *  java.lang.Class
 *  java.lang.ClassNotFoundException
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.lang.reflect.Method
 */
package com.ironsource.mediationsdk.integration;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import com.ironsource.environment.StringUtils;
import com.ironsource.mediationsdk.IntegrationData;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.lang.reflect.Method;

public class IntegrationHelper {
    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private static boolean a(Context context, String string) {
        String string2;
        block20 : {
            String string3;
            String string4 = StringUtils.toLowerCase(string);
            int n2 = -1;
            int n3 = string4.hashCode();
            if (n3 != -1875652737) {
                if (n3 != 92668925) {
                    if (n3 == 497130182 && string4.equals((Object)"facebook")) {
                        n2 = 1;
                    }
                } else if (string4.equals((Object)"admob")) {
                    n2 = 2;
                }
            } else if (string4.equals((Object)"supersonicads")) {
                n2 = 0;
            }
            if (n2 != 0) {
                if (n2 != 1) {
                    if (n2 != 2) {
                        StringBuilder stringBuilder = new StringBuilder("--------------- ");
                        stringBuilder.append(string);
                        stringBuilder.append(" --------------");
                        string3 = stringBuilder.toString();
                    } else {
                        string3 = "--------------- Google (AdMob and Ad Manager) --------------";
                    }
                } else {
                    string3 = "--------------- Meta --------------";
                }
            } else {
                string3 = "--------------- IronSource --------------";
            }
            Log.i((String)"IntegrationHelper", (String)string3);
            StringBuilder stringBuilder = new StringBuilder("com.ironsource.adapters.");
            stringBuilder.append(StringUtils.toLowerCase(string));
            stringBuilder.append(".");
            stringBuilder.append(string);
            stringBuilder.append("Adapter");
            string2 = stringBuilder.toString();
            IntegrationData integrationData = IntegrationHelper.b(context, string2);
            if (integrationData == null) {
                return false;
            }
            if (string.equalsIgnoreCase("SupersonicAds")) break block20;
            if (!integrationData.version.startsWith("4.1") && !integrationData.version.startsWith("4.3")) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(integrationData.name);
                stringBuilder2.append(" adapter ");
                stringBuilder2.append(integrationData.version);
                stringBuilder2.append(" is incompatible with SDK version ");
                stringBuilder2.append(IronSourceUtils.getSDKVersion());
                stringBuilder2.append(", please update your adapter to version 4.1");
                stringBuilder2.append(".*");
                Log.e((String)"IntegrationHelper", (String)stringBuilder2.toString());
                return false;
            }
            Log.i((String)"IntegrationHelper", (String)"Adapter - VERIFIED");
            boolean bl = true;
            if (bl) break block20;
            return false;
            {
                catch (Exception exception) {
                    StringBuilder stringBuilder3 = new StringBuilder("isAdapterValid ");
                    stringBuilder3.append(string);
                    Log.e((String)"IntegrationHelper", (String)stringBuilder3.toString(), (Throwable)exception);
                    return false;
                }
            }
        }
        try {
            String string5 = (String)Class.forName((String)string2).getMethod("getAdapterSDKVersion", new Class[0]).invoke(null, new Object[0]);
            StringBuilder stringBuilder = new StringBuilder("SDK Version - ");
            stringBuilder.append(string5);
            Log.i((String)"IntegrationHelper", (String)stringBuilder.toString());
            return true;
        }
        catch (Exception exception) {
            Log.w((String)"validateSDKVersion", (String)"Unable to get SDK version");
            return true;
        }
    }

    private static IntegrationData b(Context context, String string) {
        String string2;
        try {
            IntegrationData integrationData = (IntegrationData)Class.forName((String)string).getMethod("getIntegrationData", new Class[]{Context.class}).invoke(null, new Object[]{context});
            StringBuilder stringBuilder = new StringBuilder("Adapter ");
            stringBuilder.append(integrationData.version);
            stringBuilder.append(" - VERIFIED");
            Log.i((String)"IntegrationHelper", (String)stringBuilder.toString());
            return integrationData;
        }
        catch (Exception throwable) {
            string2 = "Adapter version - NOT VERIFIED";
        }
        catch (ClassNotFoundException throwable) {
            string2 = "Adapter - MISSING";
        }
        Log.e((String)"IntegrationHelper", (String)string2);
        return null;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public static void validateIntegration(Context var0) {
        Log.i((String)"IntegrationHelper", (String)"Verifying Integration:");
        Log.i((String)"IntegrationHelper", (String)"*** Permissions ***");
        var3_1 = var0.getPackageManager();
        if (var3_1.checkPermission("android.permission.INTERNET", var0.getPackageName()) == 0) {
            Log.i((String)"IntegrationHelper", (String)"android.permission.INTERNET - VERIFIED");
        } else {
            Log.e((String)"IntegrationHelper", (String)"android.permission.INTERNET - MISSING");
        }
        if (var3_1.checkPermission("android.permission.ACCESS_NETWORK_STATE", var0.getPackageName()) == 0) {
            Log.i((String)"IntegrationHelper", (String)"android.permission.ACCESS_NETWORK_STATE - VERIFIED");
        } else {
            Log.e((String)"IntegrationHelper", (String)"android.permission.ACCESS_NETWORK_STATE - MISSING");
        }
        var6_2 = new String[]{"AdColony", "AppLovin", "APS", "BidMachine", "Chartboost", "Fyber", "AdMob", "HyprMX", "InMobi", "SupersonicAds", "Maio", "Facebook", "Mintegral", "MyTarget", "Pangle", "Smaato", "SuperAwesome", "Tapjoy", "UnityAds", "Vungle"};
        var7_3 = 0;
        do {
            block33 : {
                block31 : {
                    block32 : {
                        block28 : {
                            block29 : {
                                block30 : {
                                    if (var7_3 >= 20) {
                                        new Thread(var0){
                                            private /* synthetic */ Context a;
                                            {
                                                this.a = context;
                                            }

                                            /*
                                             * Exception decompiling
                                             */
                                            public final void run() {
                                                // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                                                // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl58 : RETURN : trying to set 1 previously set to 0
                                                // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
                                                // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
                                                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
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
                                        }.start();
                                        return;
                                    }
                                    var8_4 = var6_2[var7_3];
                                    var9_5 = IntegrationHelper.a(var0, var8_4);
                                    var10_6 = 2;
                                    if (!var9_5) break block28;
                                    var20_11 = StringUtils.toLowerCase(var8_4);
                                    var20_11.hashCode();
                                    switch (var20_11.hashCode()) {
                                        case 497130182: {
                                            if (!var20_11.equals((Object)"facebook")) {
                                                break;
                                            }
                                            break block29;
                                        }
                                        case 92668925: {
                                            if (!var20_11.equals((Object)"admob")) break;
                                            var10_6 = 1;
                                            ** break;
                                        }
                                        case -1875652737: {
                                            if (var20_11.equals((Object)"supersonicads")) break block30;
                                        }
                                    }
                                    var10_6 = -1;
                                    ** break;
                                }
                                var10_6 = 0;
                            }
                            switch (var10_6) {
                                default: {
                                    var22_12 = new StringBuilder(">>>> ");
                                    var22_12.append(var8_4);
                                    var22_12.append(" - VERIFIED");
                                    var15_9 = var22_12.toString();
                                    ** break;
                                }
                                case 2: {
                                    var15_9 = ">>>> Meta - VERIFIED";
                                    ** break;
                                }
                                case 1: {
                                    var15_9 = ">>>> Google (AdMob and Ad Manager) - VERIFIED";
                                    ** break;
                                }
                                case 0: 
                            }
                            var15_9 = ">>>> IronSource - VERIFIED";
                            ** break;
lbl56: // 4 sources:
                            ** GOTO lbl88
                        }
                        var11_7 = StringUtils.toLowerCase(var8_4);
                        var11_7.hashCode();
                        switch (var11_7.hashCode()) {
                            case 497130182: {
                                if (!var11_7.equals((Object)"facebook")) {
                                    break;
                                }
                                break block31;
                            }
                            case 92668925: {
                                if (!var11_7.equals((Object)"admob")) break;
                                var10_6 = 1;
                                ** break;
                            }
                            case -1875652737: {
                                if (var11_7.equals((Object)"supersonicads")) break block32;
                            }
                        }
                        var10_6 = -1;
                        ** break;
                    }
                    var10_6 = 0;
                }
                switch (var10_6) {
                    default: {
                        var17_10 = new StringBuilder(">>>> ");
                        var17_10.append(var8_4);
                        var17_10.append(" - NOT VERIFIED");
                        var13_8 = var17_10.toString();
                        ** break;
                    }
                    case 2: {
                        var15_9 = ">>>> Meta - NOT VERIFIED";
                        ** GOTO lbl88
                    }
                    case 1: {
                        var15_9 = ">>>> Google (AdMob and Ad Manager) - NOT VERIFIED";
lbl88: // 3 sources:
                        Log.i((String)"IntegrationHelper", (String)var15_9);
                        break block33;
                    }
                    case 0: 
                }
                var13_8 = ">>>> IronSource - NOT VERIFIED";
lbl92: // 2 sources:
                Log.e((String)"IntegrationHelper", (String)var13_8);
            }
            ++var7_3;
        } while (true);
    }

}


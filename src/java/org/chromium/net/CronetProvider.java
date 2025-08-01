/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.util.Log
 *  java.lang.Class
 *  java.lang.ClassLoader
 *  java.lang.ClassNotFoundException
 *  java.lang.Exception
 *  java.lang.IllegalAccessException
 *  java.lang.IllegalArgumentException
 *  java.lang.InstantiationException
 *  java.lang.NoSuchMethodException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.reflect.Constructor
 *  java.lang.reflect.InvocationTargetException
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.LinkedHashSet
 *  java.util.List
 *  java.util.Set
 *  org.chromium.net.CronetEngine
 *  org.chromium.net.CronetEngine$Builder
 */
package org.chromium.net;

import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.chromium.net.CronetEngine;

public abstract class CronetProvider {
    private static final String GMS_CORE_CRONET_PROVIDER_CLASS = "com.google.android.gms.net.GmsCoreCronetProvider";
    private static final String JAVA_CRONET_PROVIDER_CLASS = "org.chromium.net.impl.JavaCronetProvider";
    private static final String NATIVE_CRONET_PROVIDER_CLASS = "org.chromium.net.impl.NativeCronetProvider";
    private static final String PLAY_SERVICES_CRONET_PROVIDER_CLASS = "com.google.android.gms.net.PlayServicesCronetProvider";
    public static final String PROVIDER_NAME_APP_PACKAGED = "App-Packaged-Cronet-Provider";
    public static final String PROVIDER_NAME_FALLBACK = "Fallback-Cronet-Provider";
    private static final String RES_KEY_CRONET_IMPL_CLASS = "CronetProviderClassName";
    private static final String TAG = "CronetProvider";
    protected final Context mContext;

    protected CronetProvider(Context context) {
        if (context != null) {
            this.mContext = context;
            return;
        }
        throw new IllegalArgumentException("Context must not be null");
    }

    private static boolean addCronetProviderFromResourceFile(Context context, Set<CronetProvider> set) {
        int n2 = context.getResources().getIdentifier(RES_KEY_CRONET_IMPL_CLASS, "string", context.getPackageName());
        if (n2 == 0) {
            return false;
        }
        String string = context.getResources().getString(n2);
        boolean bl = false;
        if (string != null) {
            boolean bl2 = string.equals((Object)PLAY_SERVICES_CRONET_PROVIDER_CLASS);
            bl = false;
            if (!bl2) {
                boolean bl3 = string.equals((Object)GMS_CORE_CRONET_PROVIDER_CLASS);
                bl = false;
                if (!bl3) {
                    boolean bl4 = string.equals((Object)JAVA_CRONET_PROVIDER_CLASS);
                    bl = false;
                    if (!bl4) {
                        if (string.equals((Object)NATIVE_CRONET_PROVIDER_CLASS)) {
                            return false;
                        }
                        bl = true;
                        if (!CronetProvider.addCronetProviderImplByClassName(context, string, set, bl)) {
                            String string2 = TAG;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Unable to instantiate Cronet implementation class ");
                            stringBuilder.append(string);
                            stringBuilder.append(" that is listed as in the app string resource file under ");
                            stringBuilder.append(RES_KEY_CRONET_IMPL_CLASS);
                            stringBuilder.append(" key");
                            Log.e((String)string2, (String)stringBuilder.toString());
                        }
                    }
                }
            }
        }
        return bl;
    }

    private static boolean addCronetProviderImplByClassName(Context context, String string, Set<CronetProvider> set, boolean bl) {
        ClassLoader classLoader = context.getClassLoader();
        try {
            set.add(classLoader.loadClass(string).asSubclass(CronetProvider.class).getConstructor(new Class[]{Context.class}).newInstance(new Object[]{context}));
            return true;
        }
        catch (ClassNotFoundException classNotFoundException) {
            CronetProvider.logReflectiveOperationException(string, bl, (Exception)((Object)classNotFoundException));
            return false;
        }
        catch (IllegalAccessException illegalAccessException) {
            CronetProvider.logReflectiveOperationException(string, bl, (Exception)((Object)illegalAccessException));
            return false;
        }
        catch (NoSuchMethodException noSuchMethodException) {
            CronetProvider.logReflectiveOperationException(string, bl, (Exception)((Object)noSuchMethodException));
            return false;
        }
        catch (InvocationTargetException invocationTargetException) {
            CronetProvider.logReflectiveOperationException(string, bl, (Exception)((Object)invocationTargetException));
            return false;
        }
        catch (InstantiationException instantiationException) {
            CronetProvider.logReflectiveOperationException(string, bl, (Exception)((Object)instantiationException));
            return false;
        }
    }

    public static List<CronetProvider> getAllProviders(Context context) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        CronetProvider.addCronetProviderFromResourceFile(context, (Set<CronetProvider>)linkedHashSet);
        CronetProvider.addCronetProviderImplByClassName(context, PLAY_SERVICES_CRONET_PROVIDER_CLASS, (Set<CronetProvider>)linkedHashSet, false);
        CronetProvider.addCronetProviderImplByClassName(context, GMS_CORE_CRONET_PROVIDER_CLASS, (Set<CronetProvider>)linkedHashSet, false);
        CronetProvider.addCronetProviderImplByClassName(context, NATIVE_CRONET_PROVIDER_CLASS, (Set<CronetProvider>)linkedHashSet, false);
        CronetProvider.addCronetProviderImplByClassName(context, JAVA_CRONET_PROVIDER_CLASS, (Set<CronetProvider>)linkedHashSet, false);
        return Collections.unmodifiableList((List)new ArrayList((Collection)linkedHashSet));
    }

    private static void logReflectiveOperationException(String string, boolean bl, Exception exception) {
        if (bl) {
            String string2 = TAG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to load provider class: ");
            stringBuilder.append(string);
            Log.e((String)string2, (String)stringBuilder.toString(), (Throwable)exception);
            return;
        }
        String string3 = TAG;
        if (Log.isLoggable((String)string3, (int)3)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Tried to load ");
            stringBuilder.append(string);
            stringBuilder.append(" provider class but it wasn't");
            stringBuilder.append(" included in the app classpath");
            Log.d((String)string3, (String)stringBuilder.toString());
        }
    }

    public abstract CronetEngine.Builder createBuilder();

    public abstract String getName();

    public abstract String getVersion();

    public abstract boolean isEnabled();

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[class=");
        stringBuilder.append(this.getClass().getName());
        stringBuilder.append(", ");
        stringBuilder.append("name=");
        stringBuilder.append(this.getName());
        stringBuilder.append(", ");
        stringBuilder.append("version=");
        stringBuilder.append(this.getVersion());
        stringBuilder.append(", ");
        stringBuilder.append("enabled=");
        stringBuilder.append(this.isEnabled());
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.IOException
 *  java.lang.Class
 *  java.lang.ClassNotFoundException
 *  java.lang.IllegalAccessException
 *  java.lang.IllegalArgumentException
 *  java.lang.InstantiationException
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.reflect.Constructor
 *  java.lang.reflect.InvocationTargetException
 *  java.net.Proxy
 *  java.net.URL
 *  java.net.URLConnection
 *  java.net.URLStreamHandler
 */
package com.splunk.mint.network.http;

import com.splunk.mint.Logger;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;

public abstract class URLStreamHandlerBase
extends URLStreamHandler {
    static final Class<?>[] PROXY_FIELD_TYPES;
    static final Class<?>[] SIMPLE_FIELD_TYPES;
    private Constructor<?> proxyConstructor;
    private Constructor<?> simpleConstructor;

    static {
        Class[] arrclass = new Class[]{URL.class, Integer.TYPE};
        SIMPLE_FIELD_TYPES = arrclass;
        Class[] arrclass2 = new Class[]{URL.class, Integer.TYPE, Proxy.class};
        PROXY_FIELD_TYPES = arrclass2;
    }

    public URLStreamHandlerBase(String[] arrstring) throws ClassNotFoundException {
        this.initConstructors(arrstring);
        if (this.proxyConstructor != null && this.simpleConstructor != null) {
            return;
        }
        throw new ClassNotFoundException("No implementation detected");
    }

    /*
     * Exception decompiling
     */
    private void initConstructors(String[] var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl6 : ILOAD_3 : trying to set 1 previously set to 0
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

    public abstract int getDefaultPort();

    public abstract String getProtocol();

    protected URLConnection openConnection(URL uRL) throws IOException {
        try {
            Constructor<?> constructor = this.simpleConstructor;
            Object[] arrobject = new Object[]{uRL, this.getDefaultPort()};
            URLConnection uRLConnection = (URLConnection)constructor.newInstance(arrobject);
            return uRLConnection;
        }
        catch (InvocationTargetException invocationTargetException) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Error initializing connection - can't invoke target: ");
            stringBuilder.append(invocationTargetException.getMessage());
            Logger.logError(stringBuilder.toString());
            throw new IOException();
        }
        catch (IllegalArgumentException illegalArgumentException) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Error initializing connection - invalid argument: ");
            stringBuilder.append(illegalArgumentException.getMessage());
            Logger.logError(stringBuilder.toString());
            throw new IOException();
        }
        catch (IllegalAccessException illegalAccessException) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Error initializing connection - can't access constructor: ");
            stringBuilder.append(illegalAccessException.getMessage());
            Logger.logError(stringBuilder.toString());
            throw new IOException();
        }
        catch (InstantiationException instantiationException) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Error initializing connection - can't instantiate object: ");
            stringBuilder.append(instantiationException.getMessage());
            Logger.logError(stringBuilder.toString());
            throw new IOException();
        }
    }

    protected URLConnection openConnection(URL uRL, Proxy proxy) throws IOException {
        if (proxy == null) {
            return this.openConnection(uRL);
        }
        try {
            Constructor<?> constructor = this.proxyConstructor;
            Object[] arrobject = new Object[]{uRL, this.getDefaultPort(), proxy};
            URLConnection uRLConnection = (URLConnection)constructor.newInstance(arrobject);
            return uRLConnection;
        }
        catch (InvocationTargetException invocationTargetException) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Error initializing connection - can't invoke target: ");
            stringBuilder.append(invocationTargetException.getMessage());
            Logger.logError(stringBuilder.toString());
            throw new IOException();
        }
        catch (IllegalArgumentException illegalArgumentException) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Error initializing connection - invalid argument: ");
            stringBuilder.append(illegalArgumentException.getMessage());
            Logger.logError(stringBuilder.toString());
            throw new IOException();
        }
        catch (IllegalAccessException illegalAccessException) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Error initializing connection - can't access constructor: ");
            stringBuilder.append(illegalAccessException.getMessage());
            Logger.logError(stringBuilder.toString());
            throw new IOException();
        }
        catch (InstantiationException instantiationException) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Error initializing connection - can't instantiate object: ");
            stringBuilder.append(instantiationException.getMessage());
            Logger.logError(stringBuilder.toString());
            throw new IOException();
        }
    }
}


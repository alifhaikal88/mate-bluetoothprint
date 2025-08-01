/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.ConditionVariable
 *  com.unity3d.services.core.request.CancelableThreadPoolExecutor
 *  com.unity3d.services.core.request.IResolveHostListener
 *  com.unity3d.services.core.request.IWebRequestListener
 *  com.unity3d.services.core.request.ResolveHostError
 *  com.unity3d.services.core.request.WebRequestRunnable
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Thread
 *  java.net.InetAddress
 *  java.net.UnknownHostException
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.LinkedBlockingQueue
 *  java.util.concurrent.TimeUnit
 */
package com.unity3d.services.core.request;

import android.os.ConditionVariable;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.request.CancelableThreadPoolExecutor;
import com.unity3d.services.core.request.IResolveHostListener;
import com.unity3d.services.core.request.IWebRequestListener;
import com.unity3d.services.core.request.ResolveHostError;
import com.unity3d.services.core.request.WebRequest;
import com.unity3d.services.core.request.WebRequestRunnable;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

public class WebRequestThread {
    private static int _corePoolSize = 1;
    private static long _keepAliveTime = 1000L;
    private static int _maximumPoolSize = 1;
    private static CancelableThreadPoolExecutor _pool;
    private static LinkedBlockingQueue<Runnable> _queue;
    private static boolean _ready;
    private static final Object _readyLock;

    static {
        _readyLock = new Object();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void cancel() {
        Class<WebRequestThread> class_ = WebRequestThread.class;
        synchronized (WebRequestThread.class) {
            CancelableThreadPoolExecutor cancelableThreadPoolExecutor = _pool;
            if (cancelableThreadPoolExecutor == null) return;
            cancelableThreadPoolExecutor.cancel();
            for (Runnable runnable : _queue) {
                if (!(runnable instanceof WebRequestRunnable)) continue;
                ((WebRequestRunnable)runnable).setCancelStatus(true);
            }
            _queue.clear();
            _pool.purge();
            // ** MonitorExit[var4] (shouldn't be in output)
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private static void init() {
        boolean bl;
        CancelableThreadPoolExecutor cancelableThreadPoolExecutor;
        Class<WebRequestThread> class_ = WebRequestThread.class;
        // MONITORENTER : com.unity3d.services.core.request.WebRequestThread.class
        _queue = new LinkedBlockingQueue();
        _pool = cancelableThreadPoolExecutor = new CancelableThreadPoolExecutor(_corePoolSize, _maximumPoolSize, _keepAliveTime, TimeUnit.MILLISECONDS, _queue);
        cancelableThreadPoolExecutor.prestartAllCoreThreads();
        _queue.add((Object)new Runnable(){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public void run() {
                Object object;
                _ready = true;
                Object object2 = object = _readyLock;
                synchronized (object2) {
                    _readyLock.notifyAll();
                    return;
                }
            }
        });
        while (!(bl = _ready)) {
            Object object;
            try {
                Object object2 = object = _readyLock;
                // MONITORENTER : object2
            }
            catch (InterruptedException interruptedException) {
                DeviceLog.debug("Couldn't synchronize thread");
                Thread.currentThread().interrupt();
                // MONITOREXIT : class_
                return;
            }
            object.wait();
            // MONITOREXIT : object2
        }
        // MONITOREXIT : class_
    }

    public static void request(String string, WebRequest.RequestType requestType, Map<String, List<String>> map, Integer n, Integer n2, IWebRequestListener iWebRequestListener) {
        Class<WebRequestThread> class_ = WebRequestThread.class;
        synchronized (WebRequestThread.class) {
            WebRequestThread.request(string, requestType, map, null, n, n2, iWebRequestListener);
            // ** MonitorExit[var7_6] (shouldn't be in output)
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void request(String string, WebRequest.RequestType requestType, Map<String, List<String>> map, String string2, Integer n, Integer n2, IWebRequestListener iWebRequestListener) {
        Class<WebRequestThread> class_ = WebRequestThread.class;
        synchronized (WebRequestThread.class) {
            if (!_ready) {
                WebRequestThread.init();
            }
            if (string != null && string.length() >= 3) {
                LinkedBlockingQueue<Runnable> linkedBlockingQueue = _queue;
                WebRequestRunnable webRequestRunnable = new WebRequestRunnable(string, requestType.name(), string2, n.intValue(), n2.intValue(), map, iWebRequestListener);
                linkedBlockingQueue.add((Object)webRequestRunnable);
                // ** MonitorExit[var11_7] (shouldn't be in output)
                return;
            }
            iWebRequestListener.onFailed(string, "Request is NULL or too short");
            // ** MonitorExit[var11_7] (shouldn't be in output)
            return;
        }
    }

    /*
     * Exception decompiling
     */
    public static void reset() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl20 : GETSTATIC : trying to set 1 previously set to 0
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

    public static boolean resolve(String string, final IResolveHostListener iResolveHostListener) {
        Class<WebRequestThread> class_ = WebRequestThread.class;
        synchronized (WebRequestThread.class) {
            block5 : {
                if (string != null) {
                    if (string.length() < 3) break block5;
                    new Thread(new Runnable(){

                        /*
                         * Loose catch block
                         * Enabled aggressive block sorting
                         * Enabled unnecessary exception pruning
                         * Enabled aggressive exception aggregation
                         * Lifted jumps to return sites
                         */
                        public void run() {
                            Thread thread;
                            ConditionVariable conditionVariable;
                            block4 : {
                                Exception exception;
                                block5 : {
                                    conditionVariable = new ConditionVariable();
                                    thread = new Thread(new Runnable(){

                                        public void run() {
                                            try {
                                                String string = InetAddress.getByName((String)String.this).getHostAddress();
                                                iResolveHostListener.onResolve(String.this, string);
                                            }
                                            catch (UnknownHostException unknownHostException) {
                                                DeviceLog.exception("Unknown host", (Exception)((Object)unknownHostException));
                                                iResolveHostListener.onFailed(String.this, ResolveHostError.UNKNOWN_HOST, unknownHostException.getMessage());
                                            }
                                            conditionVariable.open();
                                        }
                                    });
                                    try {
                                        thread.start();
                                        break block4;
                                    }
                                    catch (Exception exception2) {
                                        break block5;
                                    }
                                    catch (Exception exception3) {
                                        thread = null;
                                        exception = exception3;
                                    }
                                }
                                DeviceLog.exception("Exception while resolving host", exception);
                                iResolveHostListener.onFailed(String.this, ResolveHostError.UNEXPECTED_EXCEPTION, exception.getMessage());
                            }
                            if (conditionVariable.block(20000L)) return;
                            if (thread == null) return;
                            thread.interrupt();
                            iResolveHostListener.onFailed(String.this, ResolveHostError.TIMEOUT, "Timeout");
                        }

                    }).start();
                    // ** MonitorExit[var3_2] (shouldn't be in output)
                    return true;
                }
            }
            iResolveHostListener.onFailed(string, ResolveHostError.INVALID_HOST, "Host is NULL");
            // ** MonitorExit[var3_2] (shouldn't be in output)
            return false;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void setConcurrentRequestCount(int n) {
        Class<WebRequestThread> class_ = WebRequestThread.class;
        synchronized (WebRequestThread.class) {
            _corePoolSize = n;
            _maximumPoolSize = n;
            CancelableThreadPoolExecutor cancelableThreadPoolExecutor = _pool;
            if (cancelableThreadPoolExecutor != null) {
                cancelableThreadPoolExecutor.setCorePoolSize(n);
                _pool.setMaximumPoolSize(_maximumPoolSize);
            }
            // ** MonitorExit[var3_1] (shouldn't be in output)
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void setKeepAliveTime(long l) {
        Class<WebRequestThread> class_ = WebRequestThread.class;
        synchronized (WebRequestThread.class) {
            _keepAliveTime = l;
            CancelableThreadPoolExecutor cancelableThreadPoolExecutor = _pool;
            if (cancelableThreadPoolExecutor != null) {
                cancelableThreadPoolExecutor.setKeepAliveTime(l, TimeUnit.MILLISECONDS);
            }
            // ** MonitorExit[var4_1] (shouldn't be in output)
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void setMaximumPoolSize(int n) {
        Class<WebRequestThread> class_ = WebRequestThread.class;
        synchronized (WebRequestThread.class) {
            _maximumPoolSize = n;
            CancelableThreadPoolExecutor cancelableThreadPoolExecutor = _pool;
            if (cancelableThreadPoolExecutor != null) {
                cancelableThreadPoolExecutor.setMaximumPoolSize(n);
            }
            // ** MonitorExit[var3_1] (shouldn't be in output)
            return;
        }
    }

}


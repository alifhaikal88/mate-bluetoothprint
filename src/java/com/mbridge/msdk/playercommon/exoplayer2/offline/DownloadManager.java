/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.ConditionVariable
 *  android.os.Handler
 *  android.os.HandlerThread
 *  android.os.Looper
 *  android.util.Log
 *  com.mbridge.msdk.playercommon.exoplayer2.offline.ActionFile
 *  com.mbridge.msdk.playercommon.exoplayer2.offline.DownloaderConstructorHelper
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.io.ByteArrayInputStream
 *  java.io.File
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.IllegalStateException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.lang.annotation.Annotation
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Iterator
 *  java.util.concurrent.CopyOnWriteArraySet
 */
package com.mbridge.msdk.playercommon.exoplayer2.offline;

import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.offline.ActionFile;
import com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadAction;
import com.mbridge.msdk.playercommon.exoplayer2.offline.Downloader;
import com.mbridge.msdk.playercommon.exoplayer2.offline.DownloaderConstructorHelper;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.Cache;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

public final class DownloadManager {
    private static final boolean DEBUG = false;
    public static final int DEFAULT_MAX_SIMULTANEOUS_DOWNLOADS = 1;
    public static final int DEFAULT_MIN_RETRY_COUNT = 5;
    private static final String TAG = "DownloadManager";
    private final ActionFile actionFile;
    private final ArrayList<Task> activeDownloadTasks;
    private final DownloadAction.Deserializer[] deserializers;
    private final DownloaderConstructorHelper downloaderConstructorHelper;
    private boolean downloadsStopped;
    private final Handler fileIOHandler;
    private final HandlerThread fileIOThread;
    private final Handler handler;
    private boolean initialized;
    private final CopyOnWriteArraySet<Listener> listeners;
    private final int maxActiveDownloadTasks;
    private final int minRetryCount;
    private int nextTaskId;
    private boolean released;
    private final ArrayList<Task> tasks;

    public /* varargs */ DownloadManager(DownloaderConstructorHelper downloaderConstructorHelper, int n2, int n3, File file, DownloadAction.Deserializer ... arrdeserializer) {
        HandlerThread handlerThread;
        boolean bl = arrdeserializer.length > 0;
        Assertions.checkArgument((boolean)bl, (Object)"At least one Deserializer is required.");
        this.downloaderConstructorHelper = downloaderConstructorHelper;
        this.maxActiveDownloadTasks = n2;
        this.minRetryCount = n3;
        this.actionFile = new ActionFile(file);
        this.deserializers = arrdeserializer;
        this.downloadsStopped = true;
        this.tasks = new ArrayList();
        this.activeDownloadTasks = new ArrayList();
        Looper looper = Looper.myLooper();
        if (looper == null) {
            looper = Looper.getMainLooper();
        }
        this.handler = new Handler(looper);
        this.fileIOThread = handlerThread = new HandlerThread("DownloadManager file i/o");
        handlerThread.start();
        this.fileIOHandler = new Handler(handlerThread.getLooper());
        this.listeners = new CopyOnWriteArraySet();
        this.loadActions();
        DownloadManager.logd("Created");
    }

    public /* varargs */ DownloadManager(DownloaderConstructorHelper downloaderConstructorHelper, File file, DownloadAction.Deserializer ... arrdeserializer) {
        this(downloaderConstructorHelper, 1, 5, file, arrdeserializer);
    }

    public /* varargs */ DownloadManager(Cache cache, DataSource.Factory factory, File file, DownloadAction.Deserializer ... arrdeserializer) {
        this(new DownloaderConstructorHelper(cache, factory), file, arrdeserializer);
    }

    static /* synthetic */ DownloaderConstructorHelper access$2400(DownloadManager downloadManager) {
        return downloadManager.downloaderConstructorHelper;
    }

    private Task addTaskForAction(DownloadAction downloadAction) {
        int n2 = this.nextTaskId;
        this.nextTaskId = n2 + 1;
        Task task = new Task(n2, this, downloadAction, this.minRetryCount);
        this.tasks.add((Object)task);
        DownloadManager.logd("Task is added", task);
        return task;
    }

    private void loadActions() {
        this.fileIOHandler.post(new Runnable(){

            public void run() {
                DownloadAction[] arrdownloadAction;
                try {
                    arrdownloadAction = DownloadManager.this.actionFile.load(DownloadManager.this.deserializers);
                    DownloadManager.logd("Action file is loaded.");
                }
                catch (Throwable throwable) {
                    Log.e((String)DownloadManager.TAG, (String)"Action file loading failed.", (Throwable)throwable);
                    arrdownloadAction = new DownloadAction[]{};
                }
                DownloadManager.this.handler.post(new Runnable(){

                    public void run() {
                        if (DownloadManager.this.released) {
                            return;
                        }
                        ArrayList arrayList = new ArrayList((Collection)DownloadManager.this.tasks);
                        DownloadManager.this.tasks.clear();
                        DownloadAction[] arrdownloadAction2 = arrdownloadAction;
                        int n2 = arrdownloadAction2.length;
                        int n3 = 0;
                        for (int i2 = 0; i2 < n2; ++i2) {
                            DownloadAction downloadAction = arrdownloadAction2[i2];
                            DownloadManager.this.addTaskForAction(downloadAction);
                        }
                        DownloadManager.logd("Tasks are created.");
                        DownloadManager.this.initialized = true;
                        Iterator iterator = DownloadManager.this.listeners.iterator();
                        while (iterator.hasNext()) {
                            ((Listener)iterator.next()).onInitialized(DownloadManager.this);
                        }
                        if (!arrayList.isEmpty()) {
                            DownloadManager.this.tasks.addAll((Collection)arrayList);
                            DownloadManager.this.saveActions();
                        }
                        DownloadManager.this.maybeStartTasks();
                        while (n3 < DownloadManager.this.tasks.size()) {
                            Task task = (Task)DownloadManager.this.tasks.get(n3);
                            if (task.currentState == 0) {
                                DownloadManager.this.notifyListenersTaskStateChange(task);
                            }
                            ++n3;
                        }
                    }
                });
            }

        });
    }

    private static void logd(String string2) {
    }

    private static void logd(String string2, Task task) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(": ");
        stringBuilder.append((Object)task);
        DownloadManager.logd(stringBuilder.toString());
    }

    private void maybeNotifyListenersIdle() {
        if (!this.isIdle()) {
            return;
        }
        DownloadManager.logd("Notify idle state");
        Iterator iterator = this.listeners.iterator();
        while (iterator.hasNext()) {
            ((Listener)iterator.next()).onIdle(this);
        }
    }

    private void maybeStartTasks() {
        if (this.initialized) {
            if (this.released) {
                return;
            }
            boolean bl = this.downloadsStopped || this.activeDownloadTasks.size() == this.maxActiveDownloadTasks;
            for (int i2 = 0; i2 < this.tasks.size(); ++i2) {
                Task task = (Task)this.tasks.get(i2);
                if (!task.canStart()) continue;
                DownloadAction downloadAction = task.action;
                boolean bl2 = downloadAction.isRemoveAction;
                if (!bl2 && bl) continue;
                boolean bl3 = true;
                for (int i3 = 0; i3 < i2; ++i3) {
                    Task task2 = (Task)this.tasks.get(i3);
                    if (!task2.action.isSameMedia(downloadAction)) continue;
                    if (bl2) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append((Object)task);
                        stringBuilder.append(" clashes with ");
                        stringBuilder.append((Object)task2);
                        DownloadManager.logd(stringBuilder.toString());
                        task2.cancel();
                        bl3 = false;
                        continue;
                    }
                    if (!Task.access$300((Task)task2).isRemoveAction) continue;
                    bl = true;
                    bl3 = false;
                    break;
                }
                if (!bl3) continue;
                task.start();
                if (bl2) continue;
                this.activeDownloadTasks.add((Object)task);
                bl = this.activeDownloadTasks.size() == this.maxActiveDownloadTasks;
            }
        }
    }

    private void notifyListenersTaskStateChange(Task task) {
        DownloadManager.logd("Task state is changed", task);
        TaskState taskState = task.getDownloadState();
        Iterator iterator = this.listeners.iterator();
        while (iterator.hasNext()) {
            ((Listener)iterator.next()).onTaskStateChanged(this, taskState);
        }
    }

    private void onTaskStateChange(Task task) {
        if (this.released) {
            return;
        }
        boolean bl = true ^ task.isActive();
        if (bl) {
            this.activeDownloadTasks.remove((Object)task);
        }
        this.notifyListenersTaskStateChange(task);
        if (task.isFinished()) {
            this.tasks.remove((Object)task);
            this.saveActions();
        }
        if (bl) {
            this.maybeStartTasks();
            this.maybeNotifyListenersIdle();
        }
    }

    private void saveActions() {
        if (this.released) {
            return;
        }
        final DownloadAction[] arrdownloadAction = new DownloadAction[this.tasks.size()];
        for (int i2 = 0; i2 < this.tasks.size(); ++i2) {
            arrdownloadAction[i2] = ((Task)this.tasks.get(i2)).action;
        }
        this.fileIOHandler.post(new Runnable(){

            public void run() {
                try {
                    DownloadManager.this.actionFile.store(arrdownloadAction);
                    DownloadManager.logd("Actions persisted.");
                    return;
                }
                catch (IOException iOException) {
                    Log.e((String)DownloadManager.TAG, (String)"Persisting actions failed.", (Throwable)iOException);
                    return;
                }
            }
        });
    }

    public final void addListener(Listener listener) {
        this.listeners.add((Object)listener);
    }

    public final TaskState[] getAllTaskStates() {
        Assertions.checkState((boolean)(true ^ this.released));
        int n2 = this.tasks.size();
        TaskState[] arrtaskState = new TaskState[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            arrtaskState[i2] = ((Task)this.tasks.get(i2)).getDownloadState();
        }
        return arrtaskState;
    }

    public final int getDownloadCount() {
        int n2 = 0;
        for (int i2 = 0; i2 < this.tasks.size(); ++i2) {
            if (Task.access$300((Task)((Task)this.tasks.get((int)i2))).isRemoveAction) continue;
            ++n2;
        }
        return n2;
    }

    public final int getTaskCount() {
        Assertions.checkState((boolean)(true ^ this.released));
        return this.tasks.size();
    }

    public final TaskState getTaskState(int n2) {
        Assertions.checkState((boolean)(true ^ this.released));
        for (int i2 = 0; i2 < this.tasks.size(); ++i2) {
            Task task = (Task)this.tasks.get(i2);
            if (task.id != n2) continue;
            return task.getDownloadState();
        }
        return null;
    }

    public final int handleAction(DownloadAction downloadAction) {
        Assertions.checkState((boolean)(true ^ this.released));
        Task task = this.addTaskForAction(downloadAction);
        if (this.initialized) {
            this.saveActions();
            this.maybeStartTasks();
            if (task.currentState == 0) {
                this.notifyListenersTaskStateChange(task);
            }
        }
        return task.id;
    }

    public final int handleAction(byte[] arrby) throws IOException {
        Assertions.checkState((boolean)(true ^ this.released));
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(arrby);
        return this.handleAction(DownloadAction.deserializeFromStream(this.deserializers, (InputStream)byteArrayInputStream));
    }

    public final boolean isIdle() {
        Assertions.checkState((boolean)(true ^ this.released));
        if (!this.initialized) {
            return false;
        }
        for (int i2 = 0; i2 < this.tasks.size(); ++i2) {
            if (!((Task)this.tasks.get(i2)).isActive()) continue;
            return false;
        }
        return true;
    }

    public final boolean isInitialized() {
        Assertions.checkState((boolean)(true ^ this.released));
        return this.initialized;
    }

    public final void release() {
        if (this.released) {
            return;
        }
        this.released = true;
        for (int i2 = 0; i2 < this.tasks.size(); ++i2) {
            ((Task)this.tasks.get(i2)).stop();
        }
        final ConditionVariable conditionVariable = new ConditionVariable();
        this.fileIOHandler.post(new Runnable(){

            public void run() {
                conditionVariable.open();
            }
        });
        conditionVariable.block();
        this.fileIOThread.quit();
        DownloadManager.logd("Released");
    }

    public final void removeListener(Listener listener) {
        this.listeners.remove((Object)listener);
    }

    public final void startDownloads() {
        Assertions.checkState((boolean)(true ^ this.released));
        if (this.downloadsStopped) {
            this.downloadsStopped = false;
            this.maybeStartTasks();
            DownloadManager.logd("Downloads are started");
        }
    }

    public final void stopDownloads() {
        Assertions.checkState((boolean)(true ^ this.released));
        if (!this.downloadsStopped) {
            this.downloadsStopped = true;
            for (int i2 = 0; i2 < this.activeDownloadTasks.size(); ++i2) {
                ((Task)this.activeDownloadTasks.get(i2)).stop();
            }
            DownloadManager.logd("Downloads are stopping");
        }
    }

    public static interface Listener {
        public void onIdle(DownloadManager var1);

        public void onInitialized(DownloadManager var1);

        public void onTaskStateChanged(DownloadManager var1, TaskState var2);
    }

    private static final class Task
    implements Runnable {
        public static final int STATE_QUEUED_CANCELING = 5;
        public static final int STATE_STARTED_CANCELING = 6;
        public static final int STATE_STARTED_STOPPING = 7;
        private final DownloadAction action;
        private volatile int currentState;
        private final DownloadManager downloadManager;
        private volatile Downloader downloader;
        private Throwable error;
        private final int id;
        private final int minRetryCount;
        private Thread thread;

        private Task(int n2, DownloadManager downloadManager, DownloadAction downloadAction, int n3) {
            this.id = n2;
            this.downloadManager = downloadManager;
            this.action = downloadAction;
            this.currentState = 0;
            this.minRetryCount = n3;
        }

        private boolean canStart() {
            return this.currentState == 0;
        }

        private void cancel() {
            if (this.changeStateAndNotify(0, 5)) {
                this.downloadManager.handler.post(new Runnable(){

                    public void run() {
                        Task.this.changeStateAndNotify(5, 3);
                    }
                });
                return;
            }
            if (this.changeStateAndNotify(1, 6)) {
                this.cancelDownload();
            }
        }

        private void cancelDownload() {
            if (this.downloader != null) {
                this.downloader.cancel();
            }
            this.thread.interrupt();
        }

        private boolean changeStateAndNotify(int n2, int n3) {
            return this.changeStateAndNotify(n2, n3, null);
        }

        private boolean changeStateAndNotify(int n2, int n3, Throwable throwable) {
            if (this.currentState != n2) {
                return false;
            }
            this.currentState = n3;
            this.error = throwable;
            int n4 = this.currentState;
            int n5 = this.getExternalState();
            boolean bl = false;
            if (n4 != n5) {
                bl = true;
            }
            if (!bl) {
                this.downloadManager.onTaskStateChange(this);
            }
            return true;
        }

        private int getExternalState() {
            int n2 = this.currentState;
            if (n2 != 5) {
                if (n2 != 6 && n2 != 7) {
                    return this.currentState;
                }
                return 1;
            }
            return 0;
        }

        private int getRetryDelayMillis(int n2) {
            return Math.min((int)(1000 * (n2 - 1)), (int)5000);
        }

        private String getStateString() {
            int n2 = this.currentState;
            if (n2 != 5 && n2 != 6) {
                if (n2 != 7) {
                    return TaskState.getStateString(this.currentState);
                }
                return "STOPPING";
            }
            return "CANCELING";
        }

        private void start() {
            if (this.changeStateAndNotify(0, 1)) {
                Thread thread;
                this.thread = thread = new Thread((Runnable)this);
                thread.start();
            }
        }

        private void stop() {
            if (this.changeStateAndNotify(1, 7)) {
                DownloadManager.logd("Stopping", this);
                this.thread.interrupt();
            }
        }

        private static String toString(byte[] arrby) {
            if (arrby.length > 100) {
                return "<data is too long>";
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append('\'');
            stringBuilder.append(Util.fromUtf8Bytes(arrby));
            stringBuilder.append('\'');
            return stringBuilder.toString();
        }

        public final float getDownloadPercentage() {
            if (this.downloader != null) {
                return this.downloader.getDownloadPercentage();
            }
            return -1.0f;
        }

        public final TaskState getDownloadState() {
            int n2 = this.getExternalState();
            TaskState taskState = new TaskState(this.id, this.action, n2, this.getDownloadPercentage(), this.getDownloadedBytes(), this.error);
            return taskState;
        }

        public final long getDownloadedBytes() {
            if (this.downloader != null) {
                return this.downloader.getDownloadedBytes();
            }
            return 0L;
        }

        public final boolean isActive() {
            int n2 = this.currentState;
            int n3 = 1;
            if (n2 != 5 && this.currentState != n3 && this.currentState != 7) {
                if (this.currentState == 6) {
                    return n3;
                }
                n3 = 0;
            }
            return n3;
        }

        public final boolean isFinished() {
            return this.currentState == 4 || this.currentState == 2 || this.currentState == 3;
            {
            }
        }

        /*
         * Exception decompiling
         */
        public final void run() {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Nonsensical loop would be emitted - failure
            // org.benf.cfr.reader.b.a.a.b.ab.a(LoopIdentifier.java:401)
            // org.benf.cfr.reader.b.a.a.b.ab.a(LoopIdentifier.java:62)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:537)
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

        public final String toString() {
            return super.toString();
        }

        public static @interface InternalState {
        }

    }

    public static final class TaskState {
        public static final int STATE_CANCELED = 3;
        public static final int STATE_COMPLETED = 2;
        public static final int STATE_FAILED = 4;
        public static final int STATE_QUEUED = 0;
        public static final int STATE_STARTED = 1;
        public final DownloadAction action;
        public final float downloadPercentage;
        public final long downloadedBytes;
        public final Throwable error;
        public final int state;
        public final int taskId;

        private TaskState(int n2, DownloadAction downloadAction, int n3, float f2, long l2, Throwable throwable) {
            this.taskId = n2;
            this.action = downloadAction;
            this.state = n3;
            this.downloadPercentage = f2;
            this.downloadedBytes = l2;
            this.error = throwable;
        }

        public static String getStateString(int n2) {
            if (n2 != 0) {
                if (n2 != 1) {
                    if (n2 != 2) {
                        if (n2 != 3) {
                            if (n2 == 4) {
                                return "FAILED";
                            }
                            throw new IllegalStateException();
                        }
                        return "CANCELED";
                    }
                    return "COMPLETED";
                }
                return "STARTED";
            }
            return "QUEUED";
        }

        public static @interface State {
        }

    }

}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.device.StorageEventInfo
 *  com.unity3d.services.core.device.StorageManager
 *  com.unity3d.services.core.device.StorageManager$StorageType
 *  com.unity3d.services.core.misc.JsonStorage
 *  com.unity3d.services.core.misc.Utilities
 *  com.unity3d.services.core.webview.WebViewApp
 *  com.unity3d.services.core.webview.WebViewEventCategory
 *  dalvik.annotation.SourceDebugExtension
 *  java.io.File
 *  java.io.FileNotFoundException
 *  java.lang.Enum
 *  java.lang.Exception
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.lang.String
 *  java.nio.charset.Charset
 *  java.util.Collection
 *  java.util.Iterator
 *  java.util.List
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.Charsets
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 *  org.json.JSONObject
 */
package com.unity3d.services.core.device;

import com.unity3d.services.core.device.StorageEvent;
import com.unity3d.services.core.device.StorageEventInfo;
import com.unity3d.services.core.device.StorageManager;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.JsonStorage;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.webview.WebViewApp;
import com.unity3d.services.core.webview.WebViewEventCategory;
import dalvik.annotation.SourceDebugExtension;
import java.io.File;
import java.io.FileNotFoundException;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.json.JSONObject;

@SourceDebugExtension(value="SMAP\nStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Storage.kt\ncom/unity3d/services/core/device/Storage\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,100:1\n1855#2,2:101\n*S KotlinDebug\n*F\n+ 1 Storage.kt\ncom/unity3d/services/core/device/Storage\n*L\n78#1:101,2\n*E\n")
@Metadata(d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\f\u001a\u00020\nJ\u001a\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u0006\u0010\u0013\u001a\u00020\nJ\u0006\u0010\u0014\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\u0016"}, d2={"Lcom/unity3d/services/core/device/Storage;", "Lcom/unity3d/services/core/misc/JsonStorage;", "_targetFileName", "", "type", "Lcom/unity3d/services/core/device/StorageManager$StorageType;", "(Ljava/lang/String;Lcom/unity3d/services/core/device/StorageManager$StorageType;)V", "getType", "()Lcom/unity3d/services/core/device/StorageManager$StorageType;", "clearStorage", "", "initStorage", "readStorage", "sendEvent", "", "eventType", "Lcom/unity3d/services/core/device/StorageEvent;", "value", "", "storageFileExists", "writeStorage", "Companion", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class Storage
extends JsonStorage {
    public static final Companion Companion = new Companion(null);
    private static final MutableStateFlow<List<Function1<StorageEventInfo, Unit>>> onStorageEventCallbacks = StateFlowKt.MutableStateFlow((Object)CollectionsKt.emptyList());
    private final String _targetFileName;
    private final StorageManager.StorageType type;

    public Storage(String string, StorageManager.StorageType storageType) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"_targetFileName");
        Intrinsics.checkNotNullParameter((Object)storageType, (String)"type");
        this._targetFileName = string;
        this.type = storageType;
    }

    public final boolean clearStorage() {
        Storage storage = this;
        synchronized (storage) {
            this.clearData();
            boolean bl = new File(this._targetFileName).delete();
            return bl;
        }
    }

    public final StorageManager.StorageType getType() {
        return this.type;
    }

    public final boolean initStorage() {
        Storage storage = this;
        synchronized (storage) {
            this.readStorage();
            super.initData();
            return true;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean readStorage() {
        Storage storage = this;
        synchronized (storage) {
            boolean bl;
            block8 : {
                byte[] arrby;
                block7 : {
                    File file = new File(this._targetFileName);
                    bl = true;
                    arrby = Utilities.readFileBytes((File)file);
                    if (arrby != null) break block7;
                    return false;
                }
                try {
                    this.setData(new JSONObject(new String(arrby, Charsets.UTF_8)));
                    break block8;
                }
                catch (Exception exception) {
                    Object[] arrobject = new Object[bl];
                    arrobject[0] = exception;
                    DeviceLog.debug("Failed to read storage JSON file:", arrobject);
                    return false;
                }
                catch (FileNotFoundException fileNotFoundException) {
                    Object[] arrobject = new Object[bl];
                    arrobject[0] = fileNotFoundException;
                    DeviceLog.debug("Storage JSON file not found in local cache:", arrobject);
                }
                return false;
            }
            return bl;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void sendEvent(StorageEvent storageEvent, Object object) {
        Storage storage = this;
        synchronized (storage) {
            boolean bl;
            block7 : {
                List list = (List)onStorageEventCallbacks.getValue();
                if (true ^ ((Collection)list).isEmpty()) {
                    Intrinsics.checkNotNull((Object)((Object)storageEvent));
                    StorageEventInfo storageEventInfo = new StorageEventInfo(storageEvent, this.type, object);
                    Iterator iterator = ((Iterable)list).iterator();
                    while (iterator.hasNext()) {
                        ((Function1)iterator.next()).invoke((Object)storageEventInfo);
                    }
                    return;
                }
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                bl = false;
                if (webViewApp == null) break block7;
                WebViewApp webViewApp2 = WebViewApp.getCurrentApp();
                Enum enum_ = (Enum)WebViewEventCategory.STORAGE;
                Enum enum_2 = storageEvent;
                Object[] arrobject = new Object[]{this.type.name(), object};
                bl = webViewApp2.sendEvent(enum_, enum_2, arrobject);
            }
            if (bl) return;
            DeviceLog.debug("Couldn't send storage event to WebApp");
            return;
        }
    }

    public final boolean storageFileExists() {
        Storage storage = this;
        synchronized (storage) {
            boolean bl = new File(this._targetFileName).exists();
            return bl;
        }
    }

    public final boolean writeStorage() {
        Storage storage = this;
        synchronized (storage) {
            File file = new File(this._targetFileName);
            if (this.getData() != null) {
                boolean bl = Utilities.writeFile((File)file, (String)this.getData().toString());
                return bl;
            }
            return false;
        }
    }

    @SourceDebugExtension(value="SMAP\nStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Storage.kt\ncom/unity3d/services/core/device/Storage$Companion\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,100:1\n230#2,5:101\n230#2,5:106\n*S KotlinDebug\n*F\n+ 1 Storage.kt\ncom/unity3d/services/core/device/Storage$Companion\n*L\n96#1:101,5\n97#1:106,5\n*E\n")
    @Metadata(d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001a\u0010\t\u001a\u00020\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006J\u001a\u0010\u000b\u001a\u00020\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006R&\u0010\u0003\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/unity3d/services/core/device/Storage$Companion;", "", "()V", "onStorageEventCallbacks", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lkotlin/Function1;", "Lcom/unity3d/services/core/device/StorageEventInfo;", "", "addStorageEventCallback", "callback", "removeStorageEventCallback", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void addStorageEventCallback(Function1<? super StorageEventInfo, Unit> function1) {
            Object object;
            Intrinsics.checkNotNullParameter(function1, (String)"callback");
            MutableStateFlow mutableStateFlow = onStorageEventCallbacks;
            while (!mutableStateFlow.compareAndSet(object = mutableStateFlow.getValue(), (Object)CollectionsKt.plus((Collection)((Collection)((List)object)), function1))) {
            }
        }

        public final void removeStorageEventCallback(Function1<? super StorageEventInfo, Unit> function1) {
            Object object;
            Intrinsics.checkNotNullParameter(function1, (String)"callback");
            MutableStateFlow mutableStateFlow = onStorageEventCallbacks;
            while (!mutableStateFlow.compareAndSet(object = mutableStateFlow.getValue(), (Object)CollectionsKt.minus((Iterable)((Iterable)((List)object)), function1))) {
            }
        }
    }

}


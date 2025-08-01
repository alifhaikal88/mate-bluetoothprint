/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.unity3d.ads.core.data.manager.StorageManager
 *  com.unity3d.services.core.device.Storage
 *  com.unity3d.services.core.device.StorageManager
 *  com.unity3d.services.core.device.StorageManager$StorageType
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 */
package com.unity3d.ads.core.data.manager;

import android.content.Context;
import com.unity3d.ads.core.data.manager.StorageManager;
import com.unity3d.services.core.device.Storage;
import com.unity3d.services.core.device.StorageManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0005\u00a2\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\n\u0010\u0005\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0014\u0010\n\u001a\u00020\u000b2\n\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007H\u0016J\b\u0010\f\u001a\u00020\u0004H\u0016J\u0014\u0010\r\u001a\u00020\u000e2\n\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007H\u0016J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0014\u0010\u0012\u001a\u00020\u00042\n\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007H\u0016J\u0014\u0010\u0013\u001a\u00020\u00042\n\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007H\u0016\u00a8\u0006\u0015"}, d2={"Lcom/unity3d/ads/core/data/manager/AndroidStorageManager;", "Lcom/unity3d/ads/core/data/manager/StorageManager;", "()V", "addStorageLocation", "", "type", "Lcom/unity3d/services/core/device/StorageManager$StorageType;", "Lcom/unity3d/ads/core/data/manager/LegacyStorageType;", "fileName", "", "getStorage", "Lcom/unity3d/services/core/device/Storage;", "hasInitialized", "hasStorage", "", "init", "context", "Landroid/content/Context;", "initStorage", "removeStorage", "Companion", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class AndroidStorageManager
implements StorageManager {
    public static final Companion Companion = new Companion(null);
    private static final String KEY_INITIALIZED = "configuration.hasInitialized";

    public void addStorageLocation(StorageManager.StorageType storageType, String string) {
        Intrinsics.checkNotNullParameter((Object)storageType, (String)"type");
        Intrinsics.checkNotNullParameter((Object)string, (String)"fileName");
        com.unity3d.services.core.device.StorageManager.addStorageLocation((StorageManager.StorageType)storageType, (String)string);
    }

    public Storage getStorage(StorageManager.StorageType storageType) {
        Intrinsics.checkNotNullParameter((Object)storageType, (String)"type");
        Storage storage = com.unity3d.services.core.device.StorageManager.getStorage((StorageManager.StorageType)storageType);
        Intrinsics.checkNotNullExpressionValue((Object)storage, (String)"getStorage(type)");
        return storage;
    }

    public void hasInitialized() {
        Storage storage = this.getStorage(StorageManager.StorageType.PRIVATE);
        storage.set(KEY_INITIALIZED, (Object)true);
        storage.writeStorage();
    }

    public boolean hasStorage(StorageManager.StorageType storageType) {
        Intrinsics.checkNotNullParameter((Object)storageType, (String)"type");
        return com.unity3d.services.core.device.StorageManager.hasStorage((StorageManager.StorageType)storageType);
    }

    public boolean init(Context context) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        return com.unity3d.services.core.device.StorageManager.init((Context)context);
    }

    public void initStorage(StorageManager.StorageType storageType) {
        Intrinsics.checkNotNullParameter((Object)storageType, (String)"type");
        com.unity3d.services.core.device.StorageManager.initStorage((StorageManager.StorageType)storageType);
    }

    public void removeStorage(StorageManager.StorageType storageType) {
        Intrinsics.checkNotNullParameter((Object)storageType, (String)"type");
        com.unity3d.services.core.device.StorageManager.removeStorage((StorageManager.StorageType)storageType);
    }

    @Metadata(d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/unity3d/ads/core/data/manager/AndroidStorageManager$Companion;", "", "()V", "KEY_INITIALIZED", "", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

}


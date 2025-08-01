/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.unity3d.services.core.properties.SdkProperties
 *  java.io.File
 *  java.lang.Class
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 */
package com.unity3d.services.core.device;

import android.content.Context;
import com.unity3d.services.core.device.Storage;
import com.unity3d.services.core.properties.SdkProperties;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class StorageManager {
    private static final Map<StorageType, String> _storageFileMap = Collections.synchronizedMap((Map)new HashMap());
    private static final List<Storage> _storages = Collections.synchronizedList((List)new ArrayList());

    public static void addStorageLocation(StorageType storageType, String string2) {
        Class<StorageManager> class_ = StorageManager.class;
        synchronized (StorageManager.class) {
            Map<StorageType, String> map = _storageFileMap;
            if (!map.containsKey((Object)storageType)) {
                map.put((Object)storageType, (Object)string2);
            }
            // ** MonitorExit[var5_2] (shouldn't be in output)
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Storage getStorage(StorageType storageType) {
        List<Storage> list = _storages;
        if (list == null) return null;
        List<Storage> list2 = list;
        synchronized (list2) {
            Storage storage;
            Iterator iterator = list.iterator();
            do {
                if (!iterator.hasNext()) return null;
            } while (!(storage = (Storage)((Object)iterator.next())).getType().equals((Object)storageType));
            return storage;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean hasStorage(StorageType storageType) {
        List<Storage> list = _storages;
        if (list == null) return false;
        List<Storage> list2 = list;
        synchronized (list2) {
            Iterator iterator = list.iterator();
            do {
                if (!iterator.hasNext()) return false;
            } while (!((Storage)((Object)iterator.next())).getType().equals((Object)storageType));
            return true;
        }
    }

    public static boolean init(Context context) {
        if (context == null) {
            return false;
        }
        File file = context.getFilesDir();
        if (file == null) {
            return false;
        }
        StorageType storageType = StorageType.PUBLIC;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((Object)file);
        stringBuilder.append("/");
        stringBuilder.append(SdkProperties.getLocalStorageFilePrefix());
        stringBuilder.append("public-data.json");
        StorageManager.addStorageLocation(storageType, stringBuilder.toString());
        if (!StorageManager.setupStorage(StorageType.PUBLIC)) {
            return false;
        }
        StorageType storageType2 = StorageType.PRIVATE;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append((Object)file);
        stringBuilder2.append("/");
        stringBuilder2.append(SdkProperties.getLocalStorageFilePrefix());
        stringBuilder2.append("private-data.json");
        StorageManager.addStorageLocation(storageType2, stringBuilder2.toString());
        return StorageManager.setupStorage(StorageType.PRIVATE);
    }

    public static void initStorage(StorageType storageType) {
        if (StorageManager.hasStorage(storageType)) {
            Storage storage = StorageManager.getStorage(storageType);
            if (storage != null) {
                storage.initStorage();
                return;
            }
        } else {
            Map<StorageType, String> map = _storageFileMap;
            if (map.containsKey((Object)storageType)) {
                Storage storage = new Storage((String)map.get((Object)storageType), storageType);
                storage.initStorage();
                _storages.add((Object)storage);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void removeStorage(StorageType storageType) {
        Class<StorageManager> class_ = StorageManager.class;
        synchronized (StorageManager.class) {
            Map<StorageType, String> map;
            if (StorageManager.getStorage(storageType) != null) {
                _storages.remove((Object)StorageManager.getStorage(storageType));
            }
            if ((map = _storageFileMap) != null) {
                map.remove((Object)storageType);
            }
            // ** MonitorExit[var5_1] (shouldn't be in output)
            return;
        }
    }

    private static boolean setupStorage(StorageType storageType) {
        if (!StorageManager.hasStorage(storageType)) {
            StorageManager.initStorage(storageType);
            Storage storage = StorageManager.getStorage(storageType);
            if (storage != null && !storage.storageFileExists()) {
                storage.writeStorage();
            }
            if (storage == null) {
                return false;
            }
        }
        return true;
    }

    public static final class StorageType
    extends Enum<StorageType> {
        private static final /* synthetic */ StorageType[] $VALUES;
        public static final /* enum */ StorageType PRIVATE;
        public static final /* enum */ StorageType PUBLIC;

        static {
            StorageType storageType;
            StorageType storageType2;
            PRIVATE = storageType = new StorageType();
            PUBLIC = storageType2 = new StorageType();
            $VALUES = new StorageType[]{storageType, storageType2};
        }

        public static StorageType valueOf(String string2) {
            return (StorageType)Enum.valueOf(StorageType.class, (String)string2);
        }

        public static StorageType[] values() {
            return (StorageType[])$VALUES.clone();
        }
    }

}


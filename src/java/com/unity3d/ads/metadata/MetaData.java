/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.unity3d.services.core.misc.JsonStorage
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.util.Iterator
 *  org.json.JSONObject
 */
package com.unity3d.ads.metadata;

import android.content.Context;
import com.unity3d.services.core.device.Storage;
import com.unity3d.services.core.device.StorageEvent;
import com.unity3d.services.core.device.StorageManager;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.JsonStorage;
import com.unity3d.services.core.misc.Utilities;
import java.util.Iterator;
import org.json.JSONObject;

public class MetaData
extends JsonStorage {
    private String _category;
    protected Context _context;

    public MetaData(Context context) {
        this._context = context.getApplicationContext();
    }

    private String getActualKey(String string) {
        if (this.getCategory() != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.getCategory());
            stringBuilder.append(".");
            stringBuilder.append(string);
            string = stringBuilder.toString();
        }
        return string;
    }

    private boolean set(String string, int n2) {
        MetaData metaData = this;
        synchronized (metaData) {
            boolean bl = this.set(string, (Object)n2);
            return bl;
        }
    }

    private boolean set(String string, long l2) {
        MetaData metaData = this;
        synchronized (metaData) {
            boolean bl = this.set(string, (Object)l2);
            return bl;
        }
    }

    private boolean set(String string, boolean bl) {
        MetaData metaData = this;
        synchronized (metaData) {
            boolean bl2 = this.set(string, (Object)bl);
            return bl2;
        }
    }

    public void commit() {
        if (StorageManager.init(this._context)) {
            Storage storage = StorageManager.getStorage(StorageManager.StorageType.PUBLIC);
            if (this.getData() != null && storage != null) {
                Iterator iterator = this.getData().keys();
                while (iterator.hasNext()) {
                    String string = (String)iterator.next();
                    Object object = this.get(string);
                    if (storage.get(string) != null && storage.get(string) instanceof JSONObject && this.get(string) instanceof JSONObject) {
                        try {
                            object = Utilities.mergeJsonObjects((JSONObject)object, (JSONObject)storage.get(string));
                        }
                        catch (Exception exception) {
                            DeviceLog.exception("Exception merging JSONs", exception);
                        }
                    }
                    storage.set(string, object);
                }
                storage.writeStorage();
                storage.sendEvent(StorageEvent.SET, (Object)this.getData());
                return;
            }
        } else {
            DeviceLog.error("Unity Ads could not commit metadata due to storage error");
        }
    }

    public String getCategory() {
        return this._category;
    }

    public boolean set(String string, Object object) {
        MetaData metaData = this;
        synchronized (metaData) {
            boolean bl;
            block4 : {
                this.initData();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.getActualKey(string));
                stringBuilder.append(".value");
                boolean bl2 = super.set(stringBuilder.toString(), object);
                bl = false;
                if (!bl2) break block4;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(this.getActualKey(string));
                stringBuilder2.append(".ts");
                boolean bl3 = super.set(stringBuilder2.toString(), (Object)System.currentTimeMillis());
                bl = false;
                if (!bl3) break block4;
                bl = true;
            }
            return bl;
        }
    }

    public void setCategory(String string) {
        this._category = string;
    }

    protected boolean setRaw(String string, Object object) {
        MetaData metaData = this;
        synchronized (metaData) {
            this.initData();
            boolean bl = super.set(this.getActualKey(string), object);
            return bl;
        }
    }
}


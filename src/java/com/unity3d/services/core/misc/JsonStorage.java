/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Iterator
 *  java.util.List
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.unity3d.services.core.misc;

import android.text.TextUtils;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.IJsonStorageReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

public class JsonStorage
implements IJsonStorageReader {
    private JSONObject _data;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void createObjectTree(String string2) {
        JsonStorage jsonStorage = this;
        synchronized (jsonStorage) {
            String[] arrstring = string2.split("\\.");
            JSONObject jSONObject = this._data;
            int n2 = string2.length();
            if (n2 == 0) {
                return;
            }
            int n3 = 0;
            while (n3 < arrstring.length) {
                boolean bl = jSONObject.has(arrstring[n3]);
                if (!bl) {
                    try {
                        jSONObject = jSONObject.put(arrstring[n3], (Object)new JSONObject());
                        jSONObject = jSONObject.getJSONObject(arrstring[n3]);
                    }
                    catch (Exception exception) {
                        DeviceLog.exception("Couldn't create new JSONObject", exception);
                    }
                } else {
                    try {
                        jSONObject = jSONObject.getJSONObject(arrstring[n3]);
                    }
                    catch (Exception exception) {
                        DeviceLog.exception("Couldn't get existing JSONObject", exception);
                    }
                }
                ++n3;
            }
            return;
        }
    }

    /*
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private Object findObject(String string2) {
        JsonStorage jsonStorage = this;
        synchronized (jsonStorage) {
            JSONObject jSONObject;
            String[] arrstring;
            block8 : {
                arrstring = string2.split("\\.");
                jSONObject = this._data;
                int n2 = string2.length();
                if (n2 != 0) break block8;
                return jSONObject;
            }
            int n3 = 0;
            do {
                if (n3 >= arrstring.length) return jSONObject;
                boolean bl = jSONObject.has(arrstring[n3]);
                if (!bl) return null;
                jSONObject = jSONObject.getJSONObject(arrstring[n3]);
                ++n3;
            } while (true);
            catch (Exception exception) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Couldn't read JSONObject: ");
                stringBuilder.append(arrstring[n3]);
                DeviceLog.exception(stringBuilder.toString(), exception);
                return null;
            }
        }
    }

    private String getParentObjectTreeFor(String string2) {
        JsonStorage jsonStorage = this;
        synchronized (jsonStorage) {
            ArrayList arrayList = new ArrayList((Collection)Arrays.asList((Object[])string2.split("\\.")));
            arrayList.remove(-1 + arrayList.size());
            String string3 = TextUtils.join((CharSequence)".", (Object[])arrayList.toArray());
            return string3;
        }
    }

    public void clearData() {
        JsonStorage jsonStorage = this;
        synchronized (jsonStorage) {
            this._data = null;
            return;
        }
    }

    public boolean delete(String string2) {
        JsonStorage jsonStorage = this;
        synchronized (jsonStorage) {
            block6 : {
                JSONObject jSONObject;
                block5 : {
                    if (this._data != null) break block5;
                    DeviceLog.error("Data is NULL, readStorage probably not called");
                    return false;
                }
                String[] arrstring = string2.split("\\.");
                if (!(this.findObject(this.getParentObjectTreeFor(string2)) instanceof JSONObject) || (jSONObject = (JSONObject)this.findObject(this.getParentObjectTreeFor(string2))) == null) break block6;
                Object object = jSONObject.remove(arrstring[arrstring.length - 1]);
                if (object == null) break block6;
                return true;
            }
            return false;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public Object get(String string2) {
        JsonStorage jsonStorage = this;
        synchronized (jsonStorage) {
            JSONObject jSONObject = this._data;
            Object object = null;
            if (jSONObject == null) {
                DeviceLog.error("Data is NULL, readStorage probably not called");
                return null;
            }
            String[] arrstring = string2.split("\\.");
            if (!(this.findObject(this.getParentObjectTreeFor(string2)) instanceof JSONObject)) return null;
            JSONObject jSONObject2 = (JSONObject)this.findObject(this.getParentObjectTreeFor(string2));
            if (jSONObject2 == null) return null;
            try {
                boolean bl = jSONObject2.has(arrstring[-1 + arrstring.length]);
                object = null;
                if (!bl) return object;
                Object object2 = jSONObject2.get(arrstring[-1 + arrstring.length]);
                return object2;
            }
            catch (Exception exception) {
                DeviceLog.exception("Error getting data", exception);
            }
            return object;
        }
    }

    @Override
    public JSONObject getData() {
        JsonStorage jsonStorage = this;
        synchronized (jsonStorage) {
            JSONObject jSONObject = this._data;
            return jSONObject;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public List<String> getKeys(String string2, boolean bl) {
        JsonStorage jsonStorage = this;
        // MONITORENTER : jsonStorage
        if (!(this.get(string2) instanceof JSONObject)) return null;
        JSONObject jSONObject = (JSONObject)this.get(string2);
        ArrayList arrayList = new ArrayList();
        if (jSONObject != null) {
            Iterator iterator = jSONObject.keys();
            while (iterator.hasNext()) {
                List<String> list;
                String string3 = (String)iterator.next();
                if (bl) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string2);
                    stringBuilder.append(".");
                    stringBuilder.append(string3);
                    list = this.getKeys(stringBuilder.toString(), bl);
                } else {
                    list = null;
                }
                arrayList.add((Object)string3);
                if (list == null) continue;
                for (String string4 : list) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string3);
                    stringBuilder.append(".");
                    stringBuilder.append(string4);
                    arrayList.add((Object)stringBuilder.toString());
                }
            }
        }
        // MONITOREXIT : jsonStorage
        return arrayList;
    }

    public boolean hasData() {
        JsonStorage jsonStorage = this;
        synchronized (jsonStorage) {
            block4 : {
                JSONObject jSONObject = this._data;
                if (jSONObject == null) break block4;
                int n2 = jSONObject.length();
                if (n2 <= 0) break block4;
                return true;
            }
            return false;
        }
    }

    public boolean initData() {
        JsonStorage jsonStorage = this;
        synchronized (jsonStorage) {
            if (this._data == null) {
                this._data = new JSONObject();
                return true;
            }
            return false;
        }
    }

    public boolean set(String string2, Object object) {
        JsonStorage jsonStorage = this;
        synchronized (jsonStorage) {
            block11 : {
                block12 : {
                    block13 : {
                        if (this._data == null || string2 == null) break block11;
                        if (string2.length() == 0 || object == null) break block11;
                        this.createObjectTree(this.getParentObjectTreeFor(string2));
                        if (!(this.findObject(this.getParentObjectTreeFor(string2)) instanceof JSONObject)) break block12;
                        JSONObject jSONObject = (JSONObject)this.findObject(this.getParentObjectTreeFor(string2));
                        String[] arrstring = string2.split("\\.");
                        if (jSONObject == null) break block13;
                        try {
                            jSONObject.put(arrstring[arrstring.length - 1], object);
                        }
                        catch (JSONException jSONException) {
                            DeviceLog.exception("Couldn't set value", (Exception)((Object)jSONException));
                        }
                    }
                    return true;
                }
                DeviceLog.debug("Cannot set subvalue to an object that is not JSONObject");
                return false;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Storage not properly initialized or incorrect parameters:");
            stringBuilder.append((Object)this._data);
            stringBuilder.append(", ");
            stringBuilder.append(string2);
            stringBuilder.append(", ");
            stringBuilder.append(object);
            DeviceLog.error(stringBuilder.toString());
            return false;
        }
    }

    public void setData(JSONObject jSONObject) {
        JsonStorage jsonStorage = this;
        synchronized (jsonStorage) {
            this._data = jSONObject;
            return;
        }
    }
}


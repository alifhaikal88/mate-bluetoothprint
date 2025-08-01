/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Iterator
 *  java.util.List
 *  org.json.JSONObject
 */
package com.unity3d.services.core.device.reader;

import com.unity3d.services.core.misc.IJsonStorageReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

public class DeviceInfoReaderFilterProvider {
    private static final String FILTER_EXCLUDE_KEY = "exclude";
    private static final String UNIFIED_CONFIG_KEY = "unifiedconfig";
    private IJsonStorageReader _storage;

    public DeviceInfoReaderFilterProvider(IJsonStorageReader iJsonStorageReader) {
        this._storage = iJsonStorageReader;
    }

    private List<String> trimWhiteSpaces(List<String> list) {
        ArrayList arrayList = new ArrayList();
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            arrayList.add((Object)((String)iterator.next()).trim());
        }
        return arrayList;
    }

    public List<String> getFilterList() {
        Object object;
        Object object2;
        List<String> list = new List<String>();
        IJsonStorageReader iJsonStorageReader = this._storage;
        if (iJsonStorageReader != null && iJsonStorageReader.getData() != null && (object2 = this._storage.getData().opt(UNIFIED_CONFIG_KEY)) != null && object2 instanceof JSONObject && (object = ((JSONObject)object2).opt(FILTER_EXCLUDE_KEY)) instanceof String) {
            list = this.trimWhiteSpaces((List<String>)Arrays.asList((Object[])((String)object).split(",")));
        }
        return list;
    }
}


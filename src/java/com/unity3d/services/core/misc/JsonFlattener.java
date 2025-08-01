/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.misc.JsonFlattenerRules
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Iterator
 *  java.util.List
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.unity3d.services.core.misc;

import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.JsonFlattenerRules;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

public class JsonFlattener {
    private final JSONObject _jsonData;

    public JsonFlattener(JSONObject jSONObject) {
        this._jsonData = jSONObject;
    }

    private boolean shouldIncludeKey(String string, List<String> list, List<String> list2) {
        if (list2.contains((Object)string)) {
            return false;
        }
        if (list.size() <= 0) {
            return false;
        }
        return list.contains((Object)string);
    }

    public JSONObject flattenJson(String string, JsonFlattenerRules jsonFlattenerRules) {
        if (jsonFlattenerRules == null) {
            return new JSONObject();
        }
        return this.flattenJson(string, (List<String>)jsonFlattenerRules.getTopLevelToInclude(), (List<String>)jsonFlattenerRules.getReduceKeys(), (List<String>)jsonFlattenerRules.getSkipKeys());
    }

    public JSONObject flattenJson(String string, List<String> list, List<String> list2, List<String> list3) {
        JSONObject jSONObject = new JSONObject();
        try {
            Iterator iterator = this._jsonData.keys();
            while (iterator.hasNext()) {
                String string2 = (String)iterator.next();
                if (!this.shouldIncludeKey(string2, list, list3)) continue;
                Object object = this._jsonData.opt(string2);
                if (object instanceof JSONObject) {
                    new JsonFlattener((JSONObject)object).flattenJson(string, string2, jSONObject, list2, list3);
                    continue;
                }
                jSONObject.put(string2, object);
            }
        }
        catch (JSONException jSONException) {
            Object[] arrobject = new Object[]{jSONException.getMessage()};
            DeviceLog.error("Could not flatten JSON: %s", arrobject);
        }
        return jSONObject;
    }

    public void flattenJson(String string, String string2, JSONObject jSONObject, List<String> list, List<String> list2) throws JSONException {
        Iterator iterator = this._jsonData.keys();
        while (iterator.hasNext()) {
            String string3 = (String)iterator.next();
            if (list2.contains((Object)string3)) continue;
            Object object = this._jsonData.get(string3);
            String string4 = list.contains((Object)string3) ? string2 : String.format((String)"%s%s%s", (Object[])new Object[]{string2, string, string3});
            if (object instanceof JSONObject) {
                new JsonFlattener((JSONObject)object).flattenJson(string, string4, jSONObject, list, list2);
                continue;
            }
            jSONObject.put(string4, object);
        }
    }
}


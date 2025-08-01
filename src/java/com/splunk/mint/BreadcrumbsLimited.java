/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Iterator
 *  org.json.JSONArray
 */
package com.splunk.mint;

import com.splunk.mint.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;

class BreadcrumbsLimited
extends ArrayList<String> {
    protected static final int MAX_BREADCRUMBS = 16;
    private static final long serialVersionUID = -7130367487360671781L;

    BreadcrumbsLimited() {
    }

    public boolean addToList(String string2) {
        if (string2 == null) {
            string2 = "null";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Breadcrumb: ");
        stringBuilder.append(string2);
        stringBuilder.append(" was added to the breadcrumb list");
        Logger.logInfo(stringBuilder.toString());
        this.add((Object)string2);
        if (this.size() > 16) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Breadcrumbs list is bigger than ");
            stringBuilder2.append(String.valueOf((int)16));
            stringBuilder2.append(" items, removing the oldest one.");
            Logger.logInfo(stringBuilder2.toString());
            this.remove(0);
        }
        return true;
    }

    public JSONArray getList() {
        JSONArray jSONArray = new JSONArray();
        Iterator iterator = this.iterator();
        while (iterator.hasNext()) {
            jSONArray.put((Object)((String)iterator.next()));
        }
        return jSONArray;
    }
}


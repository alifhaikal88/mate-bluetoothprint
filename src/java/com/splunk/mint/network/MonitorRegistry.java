/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuffer
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.Set
 */
package com.splunk.mint.network;

import com.splunk.mint.network.Metric;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class MonitorRegistry {
    private Set<Metric<?>> metrics = Collections.synchronizedSet((Set)new HashSet());

    public void add(Metric<?> metric) {
        this.metrics.add(metric);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public ArrayList<Metric<?>> getMetricsForName(String string2) {
        Set<Metric<?>> set;
        MonitorRegistry monitorRegistry = this;
        // MONITORENTER : monitorRegistry
        ArrayList arrayList = new ArrayList();
        Set<Metric<?>> set2 = set = this.metrics;
        // MONITORENTER : set2
        Iterator iterator = this.metrics.iterator();
        do {
            String string3;
            if (!iterator.hasNext()) {
                // MONITOREXIT : set2
                // MONITOREXIT : monitorRegistry
                return arrayList;
            }
            Metric metric = (Metric)iterator.next();
            int n = metric.getName().indexOf("-");
            if (n >= 0 && (string3 = metric.getName().substring(0, n)) != null && string2.contains((CharSequence)string3)) {
                arrayList.add((Object)metric);
            }
            iterator.remove();
        } while (true);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        for (Metric metric : this.metrics) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(metric.getName());
            stringBuilder.append(" = ");
            stringBuilder.append(metric.getValue());
            stringBuilder.append("\n");
            stringBuffer.append(stringBuilder.toString());
        }
        return stringBuffer.toString();
    }
}


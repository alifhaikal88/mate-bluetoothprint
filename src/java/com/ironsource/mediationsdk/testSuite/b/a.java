/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 *  java.util.List
 *  java.util.concurrent.ConcurrentHashMap
 *  kotlin.Metadata
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk.testSuite.b;

import com.ironsource.mediationsdk.testSuite.d;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0002J-\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002\u00a2\u0006\u0002\u0010\fJ\u0006\u0010\r\u001a\u00020\u0006J\u000e\u0010\u000e\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bJ\u0006\u0010\u000f\u001a\u00020\u0006J\u000e\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\u0011\u001a\u00020\u0006\u00a8\u0006\u0012"}, d2={"Lcom/ironsource/mediationsdk/testSuite/events/TestSuiteEventsManager;", "", "()V", "getTestSuiteMetaDataValues", "Lorg/json/JSONArray;", "logEvent", "", "eventId", "", "errorCode", "errorReason", "", "(ILjava/lang/Integer;Ljava/lang/String;)V", "onTestSuiteLaunch", "onTestSuiteLaunchFailed", "onTestSuiteLaunchedSuccessfully", "onTestSuiteWebControllerFailedToLoad", "onTestSuiteWebControllerOpened", "mediationsdk_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class a {
    public static final a a = new a();

    private a() {
    }

    public static /* synthetic */ void a(a a2, int n2, Integer n3, String string2, int n4) {
        a2.a(n2, null, null);
    }

    private static JSONArray c() {
        ConcurrentHashMap<String, List<String>> concurrentHashMap = d.b();
        if (concurrentHashMap.containsKey((Object)"is_test_suite")) {
            return new JSONArray((Collection)concurrentHashMap.get((Object)"is_test_suite"));
        }
        return null;
    }

    public final void a() {
        this.a(70, null, null);
    }

    public final void a(int n2) {
        this.a(72, n2, null);
    }

    public final void a(int n2, Integer n3, String string2) {
        JSONObject jSONObject = d.a(false);
        if (n3 != null) {
            jSONObject.put("errorCode", n3.intValue());
            JSONArray jSONArray = a.c();
            if (jSONArray != null) {
                jSONObject.put("is_test_suite", (Object)jSONArray);
            }
        }
        if (string2 != null) {
            jSONObject.put("reason", (Object)string2);
        }
        d.a(n2, jSONObject);
    }

    public final void b() {
        this.a(71, null, null);
    }
}


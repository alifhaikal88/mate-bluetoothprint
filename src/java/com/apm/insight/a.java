/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.apm.insight.AttachUserData
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 */
package com.apm.insight;

import com.apm.insight.AttachUserData;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashFilter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class a {
    private Map<CrashType, List<AttachUserData>> a = new HashMap();
    private Map<CrashType, List<AttachUserData>> b = new HashMap();
    private Map<String, String> c = new HashMap();
    private ICrashFilter d = null;

    private void c(CrashType crashType, AttachUserData attachUserData) {
        ArrayList arrayList;
        if (this.a.get((Object)crashType) == null) {
            arrayList = new ArrayList();
            this.a.put((Object)crashType, (Object)arrayList);
        } else {
            arrayList = (List)this.a.get((Object)crashType);
        }
        arrayList.add((Object)attachUserData);
    }

    private void d(CrashType crashType, AttachUserData attachUserData) {
        ArrayList arrayList;
        if (this.b.get((Object)crashType) == null) {
            arrayList = new ArrayList();
            this.b.put((Object)crashType, (Object)arrayList);
        } else {
            arrayList = (List)this.b.get((Object)crashType);
        }
        arrayList.add((Object)attachUserData);
    }

    private void e(CrashType crashType, AttachUserData attachUserData) {
        List list = (List)this.a.get((Object)crashType);
        if (list != null) {
            list.remove((Object)attachUserData);
        }
    }

    private void f(CrashType crashType, AttachUserData attachUserData) {
        List list = (List)this.b.get((Object)crashType);
        if (list != null) {
            list.remove((Object)attachUserData);
        }
    }

    public List<AttachUserData> a(CrashType crashType) {
        return (List)this.a.get((Object)crashType);
    }

    public Map<String, String> a() {
        return this.c;
    }

    void a(AttachUserData attachUserData, CrashType crashType) {
        if (crashType == CrashType.ALL) {
            this.c(CrashType.LAUNCH, attachUserData);
            this.c(CrashType.JAVA, attachUserData);
            this.c(CrashType.CUSTOM_JAVA, attachUserData);
            this.c(CrashType.NATIVE, attachUserData);
            this.c(CrashType.ANR, attachUserData);
            crashType = CrashType.DART;
        }
        this.c(crashType, attachUserData);
    }

    void a(CrashType crashType, AttachUserData attachUserData) {
        if (crashType == CrashType.ALL) {
            this.e(CrashType.LAUNCH, attachUserData);
            this.e(CrashType.JAVA, attachUserData);
            this.e(CrashType.CUSTOM_JAVA, attachUserData);
            this.e(CrashType.NATIVE, attachUserData);
            this.e(CrashType.ANR, attachUserData);
            crashType = CrashType.DART;
        }
        this.e(crashType, attachUserData);
    }

    void a(ICrashFilter iCrashFilter) {
        this.d = iCrashFilter;
    }

    void a(Map<? extends String, ? extends String> map) {
        this.c.putAll(map);
    }

    public ICrashFilter b() {
        return this.d;
    }

    public List<AttachUserData> b(CrashType crashType) {
        return (List)this.b.get((Object)crashType);
    }

    void b(AttachUserData attachUserData, CrashType crashType) {
        if (crashType == CrashType.ALL) {
            this.d(CrashType.LAUNCH, attachUserData);
            this.d(CrashType.JAVA, attachUserData);
            this.d(CrashType.CUSTOM_JAVA, attachUserData);
            this.d(CrashType.NATIVE, attachUserData);
            this.d(CrashType.ANR, attachUserData);
            crashType = CrashType.DART;
        }
        this.d(crashType, attachUserData);
    }

    void b(CrashType crashType, AttachUserData attachUserData) {
        if (crashType == CrashType.ALL) {
            this.f(CrashType.LAUNCH, attachUserData);
            this.f(CrashType.JAVA, attachUserData);
            this.f(CrashType.CUSTOM_JAVA, attachUserData);
            this.f(CrashType.NATIVE, attachUserData);
            this.f(CrashType.ANR, attachUserData);
            crashType = CrashType.DART;
        }
        this.f(crashType, attachUserData);
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.apm.insight.ICrashCallback
 *  com.apm.insight.IOOMCallback
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.util.List
 *  java.util.concurrent.CopyOnWriteArrayList
 */
package com.apm.insight.runtime;

import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.IOOMCallback;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class c {
    private final List<ICrashCallback> a = new CopyOnWriteArrayList();
    private final List<ICrashCallback> b = new CopyOnWriteArrayList();
    private final List<ICrashCallback> c = new CopyOnWriteArrayList();
    private final List<ICrashCallback> d = new CopyOnWriteArrayList();
    private final List<IOOMCallback> e = new CopyOnWriteArrayList();

    public List<IOOMCallback> a() {
        return this.e;
    }

    void a(ICrashCallback iCrashCallback, CrashType crashType) {
        List<ICrashCallback> list;
        block7 : {
            block6 : {
                block5 : {
                    int n2 = 1.a[crashType.ordinal()];
                    if (n2 == 1) break block5;
                    if (n2 == 2) break block6;
                    if (n2 != 3) {
                        if (n2 != 4) {
                            if (n2 != 5) {
                                return;
                            }
                            list = this.c;
                        } else {
                            list = this.a;
                        }
                    } else {
                        list = this.b;
                    }
                    break block7;
                }
                this.a.add((Object)iCrashCallback);
                this.b.add((Object)iCrashCallback);
                this.c.add((Object)iCrashCallback);
            }
            list = this.d;
        }
        list.add((Object)iCrashCallback);
    }

    void a(IOOMCallback iOOMCallback) {
        this.e.add((Object)iOOMCallback);
    }

    public List<ICrashCallback> b() {
        return this.a;
    }

    void b(ICrashCallback iCrashCallback, CrashType crashType) {
        List<ICrashCallback> list;
        block7 : {
            block6 : {
                block5 : {
                    int n2 = 1.a[crashType.ordinal()];
                    if (n2 == 1) break block5;
                    if (n2 == 2) break block6;
                    if (n2 != 3) {
                        if (n2 != 4) {
                            if (n2 != 5) {
                                return;
                            }
                            list = this.c;
                        } else {
                            list = this.a;
                        }
                    } else {
                        list = this.b;
                    }
                    break block7;
                }
                this.a.remove((Object)iCrashCallback);
                this.b.remove((Object)iCrashCallback);
                this.c.remove((Object)iCrashCallback);
            }
            list = this.d;
        }
        list.remove((Object)iCrashCallback);
    }

    void b(IOOMCallback iOOMCallback) {
        this.e.remove((Object)iOOMCallback);
    }

    public List<ICrashCallback> c() {
        return this.b;
    }

    public List<ICrashCallback> d() {
        return this.c;
    }

    public List<ICrashCallback> e() {
        return this.d;
    }

}


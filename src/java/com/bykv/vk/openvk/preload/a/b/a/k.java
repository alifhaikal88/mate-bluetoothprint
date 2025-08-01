/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.a.d.a
 *  com.bykv.vk.openvk.preload.a.d.b
 *  com.bykv.vk.openvk.preload.a.d.c
 *  java.io.IOException
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.sql.Time
 *  java.text.DateFormat
 *  java.text.ParseException
 *  java.text.SimpleDateFormat
 *  java.util.Date
 */
package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.c.a;
import com.bykv.vk.openvk.preload.a.d.b;
import com.bykv.vk.openvk.preload.a.d.c;
import com.bykv.vk.openvk.preload.a.f;
import com.bykv.vk.openvk.preload.a.r;
import com.bykv.vk.openvk.preload.a.t;
import com.bykv.vk.openvk.preload.a.u;
import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public final class k
extends t<Time> {
    public static final u a = new u(){

        @Override
        public final <T> t<T> a(f f2, a<T> a2) {
            if (a2.b == Time.class) {
                return new k();
            }
            return null;
        }
    };
    private final DateFormat b = new SimpleDateFormat("hh:mm:ss a");

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    private void a(c c2, Time time) throws IOException {
        k k2 = this;
        synchronized (k2) {
            String string2 = time == null ? null : this.b.format((Date)time);
            c2.b(string2);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private Time b(com.bykv.vk.openvk.preload.a.d.a a2) throws IOException {
        k k2 = this;
        synchronized (k2) {
            if (a2.f() == b.i) {
                a2.k();
                return null;
            }
            try {
                return new Time(this.b.parse(a2.i()).getTime());
            }
            catch (ParseException parseException) {
                throw new r(parseException);
            }
        }
    }

    @Override
    public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a a2) throws IOException {
        return this.b(a2);
    }

}


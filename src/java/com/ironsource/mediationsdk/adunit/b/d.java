/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.events.b
 *  java.lang.Enum
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.HashMap
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk.adunit.b;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.b.c;
import com.ironsource.mediationsdk.adunit.b.e;
import com.ironsource.mediationsdk.adunit.b.g;
import com.ironsource.mediationsdk.adunit.b.h;
import com.ironsource.mediationsdk.adunit.b.i;
import com.ironsource.mediationsdk.adunit.b.j;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public final class d {
    public c a;
    public g b;
    public h c;
    public i d;
    public e e;
    public com.ironsource.mediationsdk.adunit.b.a f;
    public j g;
    private final int h = -1;
    private final IronSource.AD_UNIT i;
    private final b j;
    private com.ironsource.mediationsdk.events.b k;
    private Map<com.ironsource.mediationsdk.adunit.b.b, a> l;
    private Map<com.ironsource.mediationsdk.adunit.b.b, a> m;
    private Map<com.ironsource.mediationsdk.adunit.b.b, a> n;
    private Map<com.ironsource.mediationsdk.adunit.b.b, a> o;

    public d(IronSource.AD_UNIT aD_UNIT, b b2, c c2) {
        HashMap hashMap;
        HashMap hashMap2;
        HashMap hashMap3;
        HashMap hashMap4;
        this.i = aD_UNIT;
        this.j = b2;
        this.a = c2;
        com.ironsource.mediationsdk.events.b b3 = !aD_UNIT.equals((Object)IronSource.AD_UNIT.REWARDED_VIDEO) && !aD_UNIT.equals((Object)IronSource.AD_UNIT.OFFERWALL) ? com.ironsource.mediationsdk.events.e.d() : com.ironsource.mediationsdk.events.i.d();
        this.k = b3;
        this.l = hashMap2 = new HashMap();
        hashMap2.put((Object)com.ironsource.mediationsdk.adunit.b.b.a, (Object)new a(82312, -1));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.d, (Object)new a(82313, -1));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.Q, (Object)new a(-1, 2401));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.P, (Object)new a(2400, -1));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.K, (Object)new a(2000, -1));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.M, (Object)new a(2301, -1));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.L, (Object)new a(2300, -1));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.N, (Object)new a(2310, -1));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.O, (Object)new a(2311, -1));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.b, (Object)new a(-1, -1));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.c, (Object)new a(-1, -1));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.p, (Object)new a(-1, 2202));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.u, (Object)new a(-1, 2005));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.w, (Object)new a(-1, 2204));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.v, (Object)new a(-1, 2006));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.e, (Object)new a(2001, 2002));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.g, (Object)new a(2004, 2003));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.j, (Object)new a(2110, 2200));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.l, (Object)new a(-1, 2213));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.n, (Object)new a(2100, 2201));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.q, (Object)new a(2111, 2203));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.R, (Object)new a(2303, -1));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.D, (Object)new a(2320, -1));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.E, (Object)new a(2321, -1));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.F, (Object)new a(2322, -1));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.G, (Object)new a(2020, -1));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.H, (Object)new a(2021, -1));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.I, (Object)new a(2022, -1));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.J, (Object)new a(2023, -1));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.V, (Object)new a(82040, 82040));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.W, (Object)new a(82041, 82041));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.X, (Object)new a(82050, 82050));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.Y, (Object)new a(82051, 82051));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.Z, (Object)new a(82060, 82060));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.aa, (Object)new a(82061, 82061));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.ab, (Object)new a(82070, 82070));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.ad, (Object)new a(82071, 82071));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.af, (Object)new a(82074, 82074));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.ag, (Object)new a(82075, 82075));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.ah, (Object)new a(82073, 82073));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.ak, (Object)new a(82072, 82072));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.al, (Object)new a(88001, 88001));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.am, (Object)new a(88002, 88002));
        this.l.put((Object)com.ironsource.mediationsdk.adunit.b.b.U, (Object)new a(82317, -1));
        this.m = hashMap = new HashMap();
        hashMap.put((Object)com.ironsource.mediationsdk.adunit.b.b.a, (Object)new a(81312, -1));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.d, (Object)new a(81313, -1));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.Q, (Object)new a(-1, 1401));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.P, (Object)new a(1400, -1));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.K, (Object)new a(1300, -1));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.M, (Object)new a(1302, -1));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.L, (Object)new a(1301, -1));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.N, (Object)new a(1310, -1));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.O, (Object)new a(1311, -1));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.b, (Object)new a(-1, -1));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.c, (Object)new a(-1, -1));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.t, (Object)new a(-1, 1206));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.u, (Object)new a(-1, 1005));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.w, (Object)new a(-1, 1203));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.r, (Object)new a(-1, 1204));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.s, (Object)new a(-1, 1205));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.v, (Object)new a(-1, 1006));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.A, (Object)new a(-1, 1010));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.B, (Object)new a(1111, 1207));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.C, (Object)new a(1112, 1208));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.e, (Object)new a(1000, 1001));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.g, (Object)new a(1003, 1002));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.i, (Object)new a(-1, 1200));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.j, (Object)new a(1220, 1212));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.l, (Object)new a(-1, 1213));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.n, (Object)new a(1100, 1201));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.o, (Object)new a(-1, 1209));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.q, (Object)new a(1113, 1202));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.R, (Object)new a(1303, -1));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.D, (Object)new a(1320, -1));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.E, (Object)new a(1321, -1));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.F, (Object)new a(1322, -1));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.G, (Object)new a(1020, -1));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.H, (Object)new a(1021, 1021));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.I, (Object)new a(1022, 1022));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.J, (Object)new a(1023, 1023));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.V, (Object)new a(81040, 81040));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.W, (Object)new a(81041, 81041));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.X, (Object)new a(81050, 81050));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.Y, (Object)new a(81051, 81051));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.Z, (Object)new a(81060, 81060));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.aa, (Object)new a(81061, 81061));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.ab, (Object)new a(81070, 81070));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.ad, (Object)new a(81071, 81071));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.af, (Object)new a(81074, 81074));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.ah, (Object)new a(81073, 81073));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.ag, (Object)new a(81075, 81075));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.aj, (Object)new a(81001, 81001));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.ak, (Object)new a(81072, 81072));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.al, (Object)new a(88001, 88001));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.an, (Object)new a(81318, 81318));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.U, (Object)new a(81317, -1));
        this.m.put((Object)com.ironsource.mediationsdk.adunit.b.b.ao, (Object)new a(81323, 81323));
        this.n = hashMap4 = new HashMap();
        hashMap4.put((Object)com.ironsource.mediationsdk.adunit.b.b.a, (Object)new a(83312, -1));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.d, (Object)new a(83313, -1));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.P, (Object)new a(3400, -1));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.K, (Object)new a(3500, -1));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.M, (Object)new a(3502, -1));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.L, (Object)new a(3501, -1));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.N, (Object)new a(3510, -1));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.O, (Object)new a(3511, -1));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.b, (Object)new a(-1, -1));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.c, (Object)new a(-1, -1));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.u, (Object)new a(3119, 3009));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.v, (Object)new a(3112, 3008));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.e, (Object)new a(3001, 3002));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.f, (Object)new a(3011, 3012));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.g, (Object)new a(3110, 3005));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.h, (Object)new a(3116, 3015));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.j, (Object)new a(3111, 3300));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.k, (Object)new a(3201, 3301));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.l, (Object)new a(-1, 3306));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.m, (Object)new a(-1, 3307));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.R, (Object)new a(3506, -1));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.D, (Object)new a(3520, -1));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.E, (Object)new a(3521, -1));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.F, (Object)new a(3522, -1));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.G, (Object)new a(3020, -1));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.H, (Object)new a(3021, 3021));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.I, (Object)new a(3022, 3022));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.J, (Object)new a(3023, 3023));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.S, (Object)new a(3100, 3305));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.T, (Object)new a(3200, -1));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.x, (Object)new a(3115, 3304));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.y, (Object)new a(3113, 3302));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.z, (Object)new a(3114, 3303));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.V, (Object)new a(83040, 83040));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.W, (Object)new a(83041, 83041));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.X, (Object)new a(83050, 83050));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.Y, (Object)new a(83051, 83051));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.Z, (Object)new a(83060, 83060));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.aa, (Object)new a(83061, 83061));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.ab, (Object)new a(83070, 83070));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.ad, (Object)new a(83071, 83071));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.ac, (Object)new a(83074, 83074));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.ae, (Object)new a(83075, 83075));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.ah, (Object)new a(83073, 83073));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.ai, (Object)new a(83076, 83076));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.ak, (Object)new a(83072, 83072));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.al, (Object)new a(88001, 88001));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.am, (Object)new a(88002, 88002));
        this.n.put((Object)com.ironsource.mediationsdk.adunit.b.b.U, (Object)new a(83317, -1));
        this.o = hashMap3 = new HashMap();
        hashMap3.put((Object)com.ironsource.mediationsdk.adunit.b.b.a, (Object)new a(84312, -1));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.d, (Object)new a(84313, -1));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.P, (Object)new a(4400, -1));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.K, (Object)new a(4500, -1));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.M, (Object)new a(4502, -1));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.L, (Object)new a(4501, -1));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.N, (Object)new a(4510, -1));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.O, (Object)new a(4511, -1));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.b, (Object)new a(-1, -1));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.c, (Object)new a(-1, -1));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.u, (Object)new a(4119, 4009));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.v, (Object)new a(4112, 4008));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.e, (Object)new a(4001, 4002));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.g, (Object)new a(4110, 4005));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.j, (Object)new a(4111, 4300));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.l, (Object)new a(-1, 4306));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.R, (Object)new a(4506, -1));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.D, (Object)new a(4520, 4020));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.E, (Object)new a(4521, -1));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.F, (Object)new a(4522, -1));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.G, (Object)new a(4020, -1));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.H, (Object)new a(4021, 4021));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.I, (Object)new a(4022, 4022));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.J, (Object)new a(4023, 4023));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.S, (Object)new a(4100, 4305));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.V, (Object)new a(84040, 84040));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.W, (Object)new a(84041, 84041));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.X, (Object)new a(84050, 84050));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.Y, (Object)new a(84051, 84051));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.Z, (Object)new a(84060, 84060));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.aa, (Object)new a(84061, 84061));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.ab, (Object)new a(84070, 84070));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.ad, (Object)new a(84071, 84071));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.ah, (Object)new a(84073, 84073));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.ai, (Object)new a(84076, 84076));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.ak, (Object)new a(84072, 84072));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.al, (Object)new a(88001, 88001));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.am, (Object)new a(88002, 88002));
        this.o.put((Object)com.ironsource.mediationsdk.adunit.b.b.U, (Object)new a(84317, -1));
        this.b = new g(this);
        this.c = new h(this);
        this.d = new i(this);
        this.e = new e(this);
        this.f = new com.ironsource.mediationsdk.adunit.b.a(this);
        this.g = new j(this);
    }

    private int a(com.ironsource.mediationsdk.adunit.b.b b2) {
        try {
            if (IronSource.AD_UNIT.INTERSTITIAL.equals((Object)this.i) && this.l.containsKey((Object)b2)) {
                return ((a)this.l.get((Object)b2)).a(this.j);
            }
            if (IronSource.AD_UNIT.REWARDED_VIDEO.equals((Object)this.i) && this.m.containsKey((Object)b2)) {
                return ((a)this.m.get((Object)b2)).a(this.j);
            }
            if (IronSource.AD_UNIT.BANNER.equals((Object)this.i) && this.n.containsKey((Object)b2)) {
                return ((a)this.n.get((Object)b2)).a(this.j);
            }
            if (IronSource.AD_UNIT.NATIVE_AD.equals((Object)this.i) && this.o.containsKey((Object)b2)) {
                int n2 = ((a)this.o.get((Object)b2)).a(this.j);
                return n2;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return -1;
    }

    protected final void a(com.ironsource.mediationsdk.adunit.b.b b2, Map<String, Object> map) {
        this.a(b2, map, System.currentTimeMillis());
    }

    protected final void a(com.ironsource.mediationsdk.adunit.b.b b2, Map<String, Object> map, long l2) {
        int n2 = this.a(b2);
        if (-1 == n2) {
            return;
        }
        HashMap hashMap = new HashMap();
        c c2 = this.a;
        if (c2 != null) {
            hashMap.putAll(c2.a(b2));
        }
        if (map != null && !map.isEmpty()) {
            hashMap.putAll(map);
        }
        com.ironsource.environment.c.a a2 = new com.ironsource.environment.c.a(n2, l2, new JSONObject((Map)hashMap));
        this.k.a(a2);
    }

    static final class a {
        private final int a;
        private final int b;

        public a(int n2, int n3) {
            this.a = n2;
            this.b = n3;
        }

        final int a(b b2) {
            if (b.a.equals((Object)b2)) {
                return this.a;
            }
            return this.b;
        }
    }

    public static final class b
    extends Enum<b> {
        public static final /* enum */ b a;
        public static final /* enum */ b b;
        private static final /* synthetic */ b[] c;

        static {
            b b2;
            b b3;
            a = b2 = new b();
            b = b3 = new b();
            c = new b[]{b2, b3};
        }

        public static b valueOf(String string2) {
            return (b)Enum.valueOf(b.class, (String)string2);
        }

        public static b[] values() {
            return (b[])c.clone();
        }
    }

}


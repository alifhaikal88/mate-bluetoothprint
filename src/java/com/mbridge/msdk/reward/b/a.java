/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Bundle
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.Message
 *  android.text.TextUtils
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.entity.CampaignEx$c
 *  com.mbridge.msdk.foundation.entity.b
 *  com.mbridge.msdk.foundation.entity.e
 *  com.mbridge.msdk.foundation.entity.f
 *  com.mbridge.msdk.foundation.same.a.d
 *  com.mbridge.msdk.foundation.same.b.e
 *  com.mbridge.msdk.foundation.same.f.b
 *  com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView
 *  com.mbridge.msdk.reward.c.a
 *  com.mbridge.msdk.video.bt.module.b.h
 *  com.mbridge.msdk.videocommon.a
 *  com.mbridge.msdk.videocommon.a$a
 *  com.mbridge.msdk.videocommon.a.a
 *  com.mbridge.msdk.videocommon.b.b
 *  com.mbridge.msdk.videocommon.b.c
 *  com.mbridge.msdk.videocommon.c.c
 *  com.mbridge.msdk.videocommon.d.a
 *  com.mbridge.msdk.videocommon.d.b
 *  com.mbridge.msdk.videocommon.d.c
 *  com.mbridge.msdk.videocommon.download.c
 *  com.mbridge.msdk.videocommon.download.g
 *  com.mbridge.msdk.videocommon.download.n
 *  com.mbridge.msdk.videocommon.listener.InterVideoOutListener
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.LinkedHashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Queue
 *  java.util.Set
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.CopyOnWriteArrayList
 *  java.util.concurrent.atomic.AtomicInteger
 *  org.json.JSONObject
 */
package com.mbridge.msdk.reward.b;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.db.j;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.b.e;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ac;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.ai;
import com.mbridge.msdk.foundation.tools.ak;
import com.mbridge.msdk.foundation.tools.y;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;
import com.mbridge.msdk.reward.adapter.b;
import com.mbridge.msdk.videocommon.a;
import com.mbridge.msdk.videocommon.download.g;
import com.mbridge.msdk.videocommon.download.n;
import com.mbridge.msdk.videocommon.listener.InterVideoOutListener;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

public class a {
    private static ConcurrentHashMap<String, Integer> S = new ConcurrentHashMap();
    private static ConcurrentHashMap<String, String> T = new ConcurrentHashMap();
    public static String b = "";
    public static String c = "";
    public static String d = "";
    public static String f;
    public static String g = "";
    public static ConcurrentHashMap<String, d> h;
    private volatile String A;
    private String B;
    private int C = 0;
    private Handler D = new Handler(Looper.getMainLooper()){

        /*
         * Loose catch block
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Lifted jumps to return sites
         */
        public final void handleMessage(Message message) {
            String string2;
            block55 : {
                String string3;
                int n2 = message.what;
                switch (n2) {
                    default: {
                        return;
                    }
                    case 1001002: {
                        int n3 = a.this.q != null ? a.this.q.G() : 0;
                        if (a.this.p == null) {
                            if (a.this.t == null) return;
                            aa.a("RewardVideoController", "load timeout task called for onVideoLoadFail by mRewardMvVideoAdapter is null exception");
                            return;
                        }
                        if (a.this.p.b()) {
                            if (a.this.t == null) return;
                            aa.a("RewardVideoController", "load timeout task called for onVideoLoadSuccess by isReady exception");
                            try {
                                CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = a.this.p.d();
                                if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                                    CampaignEx campaignEx = (CampaignEx)copyOnWriteArrayList.get(0);
                                    Context context = com.mbridge.msdk.foundation.controller.b.d().g();
                                    StringBuilder stringBuilder = new StringBuilder();
                                    stringBuilder.append("load timeout task called onVideoLoadSuccess after ");
                                    stringBuilder.append(n3);
                                    stringBuilder.append("s exception");
                                    com.mbridge.msdk.reward.c.a.a((CampaignEx)campaignEx, (Context)context, (String)stringBuilder.toString(), (String)a.this.v, (boolean)a.this.J, (String)"", (String)"", (long)n3);
                                    a.this.a((List<CampaignEx>)copyOnWriteArrayList);
                                }
                            }
                            catch (Throwable throwable) {
                                aa.d("RewardVideoController", throwable.getMessage());
                            }
                            a.this.t.b(a.this.A, a.this.v);
                            return;
                        }
                        if (a.this.p.g(false)) {
                            if (a.this.p.b()) {
                                if (a.this.t == null) return;
                                aa.a("RewardVideoController", "load timeout task called for onVideoLoadSuccess by isReady but updateCampaignsLoadTimeoutState exception");
                                a.this.p.e(false);
                                try {
                                    CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = a.this.p.d();
                                    if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                                        CampaignEx campaignEx = (CampaignEx)copyOnWriteArrayList.get(0);
                                        Context context = com.mbridge.msdk.foundation.controller.b.d().g();
                                        StringBuilder stringBuilder = new StringBuilder();
                                        stringBuilder.append("load timeout task called onVideoLoadSuccess after ");
                                        stringBuilder.append(n3);
                                        stringBuilder.append("s exception");
                                        com.mbridge.msdk.reward.c.a.a((CampaignEx)campaignEx, (Context)context, (String)stringBuilder.toString(), (String)a.this.v, (boolean)a.this.J, (String)"", (String)"", (long)n3);
                                        a.this.a((List<CampaignEx>)copyOnWriteArrayList);
                                    }
                                }
                                catch (Throwable throwable) {
                                    aa.d("RewardVideoController", throwable.getMessage());
                                }
                                a.this.t.b(a.this.A, a.this.v);
                                return;
                            }
                            a.this.p.f(false);
                            if (!a.this.p.g(true)) {
                                if (a.this.t == null) return;
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("load timeout task called for onVideoLoadFail after ");
                                stringBuilder.append(n3);
                                stringBuilder.append("s exception");
                                aa.a("RewardVideoController", stringBuilder.toString());
                                return;
                            }
                            if (a.this.p.b()) {
                                if (a.this.t == null) return;
                                aa.a("RewardVideoController", "load timeout task called for onVideoLoadSuccess by isReady but updateCampaignsLoadTimeoutState exception");
                                a.this.p.e(true);
                                try {
                                    CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = a.this.p.d();
                                    if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                                        CampaignEx campaignEx = (CampaignEx)copyOnWriteArrayList.get(0);
                                        Context context = com.mbridge.msdk.foundation.controller.b.d().g();
                                        StringBuilder stringBuilder = new StringBuilder();
                                        stringBuilder.append("load timeout task called onVideoLoadSuccess after ");
                                        stringBuilder.append(n3);
                                        stringBuilder.append("s exception");
                                        com.mbridge.msdk.reward.c.a.a((CampaignEx)campaignEx, (Context)context, (String)stringBuilder.toString(), (String)a.this.v, (boolean)a.this.J, (String)"", (String)"", (long)n3);
                                        a.this.a((List<CampaignEx>)copyOnWriteArrayList);
                                    }
                                }
                                catch (Throwable throwable) {
                                    aa.d("RewardVideoController", throwable.getMessage());
                                }
                                a.this.t.b(a.this.A, a.this.v);
                                return;
                            }
                            if (a.this.t != null) {
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("load timeout task called for onVideoLoadFail after ");
                                stringBuilder.append(n3);
                                stringBuilder.append("s exception");
                                aa.a("RewardVideoController", stringBuilder.toString());
                            }
                            a.this.p.f(true);
                            return;
                        }
                        if (!a.this.p.g(true)) {
                            if (a.this.t == null) return;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("load timeout task called for onVideoLoadFail after ");
                            stringBuilder.append(n3);
                            stringBuilder.append(" s");
                            aa.a("RewardVideoController", stringBuilder.toString());
                            return;
                        }
                        if (a.this.p.b()) {
                            if (a.this.t == null) return;
                            aa.a("RewardVideoController", "load timeout task called for onVideoLoadSuccess by isReady but updateCampaignsLoadTimeoutState");
                            a.this.p.e(true);
                            try {
                                CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = a.this.p.d();
                                if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                                    CampaignEx campaignEx = (CampaignEx)copyOnWriteArrayList.get(0);
                                    Context context = com.mbridge.msdk.foundation.controller.b.d().g();
                                    StringBuilder stringBuilder = new StringBuilder();
                                    stringBuilder.append("load timeout task called onVideoLoadSuccess after ");
                                    stringBuilder.append(n3);
                                    stringBuilder.append("s exception");
                                    com.mbridge.msdk.reward.c.a.a((CampaignEx)campaignEx, (Context)context, (String)stringBuilder.toString(), (String)a.this.v, (boolean)a.this.J, (String)"", (String)"", (long)n3);
                                    a.this.a((List<CampaignEx>)copyOnWriteArrayList);
                                }
                            }
                            catch (Throwable throwable) {
                                aa.d("RewardVideoController", throwable.getMessage());
                            }
                            a.this.t.b(a.this.A, a.this.v);
                            return;
                        }
                        if (a.this.t != null) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("load timeout task called for onVideoLoadFail after ");
                            stringBuilder.append(n3);
                            stringBuilder.append(" s");
                            aa.a("RewardVideoController", stringBuilder.toString());
                        }
                        a.this.p.f(true);
                        return;
                    }
                    case 1001001: {
                        HashMap hashMap = new HashMap();
                        try {
                            String string4 = SameMD5.getMD5(af.c());
                            hashMap.put((Object)"local_rid", (Object)string4);
                            com.mbridge.msdk.reward.c.a.a((String)"2000123", (String)a.this.v, (String)string4, (String)"auto_load", (int)94, (boolean)false);
                        }
                        catch (Exception exception) {}
                        a.this.a(false, (Map<String, String>)hashMap);
                        return;
                    }
                    case 17: {
                        Bundle bundle;
                        if (a.this.s == null) return;
                        if (!a.this.M) return;
                        Object object = message.obj;
                        if (object instanceof String) {
                            object.toString();
                        }
                        if ((bundle = message.getData()) != null && bundle.containsKey(MBridgeConstans.PLACEMENT_ID)) {
                            TextUtils.isEmpty((CharSequence)bundle.getString(MBridgeConstans.PLACEMENT_ID));
                        }
                        boolean bl = false;
                        if (bundle != null) {
                            boolean bl2 = bundle.containsKey("is_cached_campaign");
                            bl = false;
                            if (bl2) {
                                bl = bundle.getBoolean("is_cached_campaign", false);
                            }
                        }
                        try {
                            if (a.this.J) {
                                a.j(a.this);
                            }
                            if (a.k(a.this) != null) {
                                a.k(a.this).setCache(bl);
                            }
                            a.h(a.this).onLoadSuccess(a.o(a.this), a.k(a.this));
                            return;
                        }
                        catch (Exception exception) {
                            if (!MBridgeConstans.DEBUG) return;
                            exception.printStackTrace();
                            return;
                        }
                    }
                    case 16: 
                    case 18: {
                        if (a.h(a.this) == null) return;
                        if (!a.e(a.this)) return;
                        Object object = message.obj;
                        string2 = object instanceof String ? object.toString() : "";
                        com.mbridge.msdk.videocommon.a.c((String)a.g(a.this));
                        com.mbridge.msdk.videocommon.a.a();
                        if (a.i(a.this)) {
                            a.j(a.this);
                        }
                        if (TextUtils.isEmpty((CharSequence)a.n(a.this))) {
                            a a2 = a.this;
                            a.a(a2, a.k(a2).getLocalRequestId());
                        }
                        if (ac.a().a("r_l_b_m_t_r_i", true)) {
                            String string5;
                            String string6 = a.n(a.this);
                            Bundle bundle = message.getData();
                            string3 = bundle != null && bundle.containsKey("local_id") && !TextUtils.isEmpty((CharSequence)(string5 = bundle.getString("local_id"))) ? string5 : string6;
                        }
                        break block55;
                    }
                    catch (Exception exception) {
                        if (!MBridgeConstans.DEBUG) return;
                        exception.printStackTrace();
                        return;
                    }
                    case 9: {
                        Bundle bundle;
                        if (a.h(a.this) == null) return;
                        if (!a.e(a.this)) return;
                        Object object = message.obj;
                        if (object instanceof String) {
                            object.toString();
                        }
                        if ((bundle = message.getData()) != null && bundle.containsKey(MBridgeConstans.PLACEMENT_ID)) {
                            TextUtils.isEmpty((CharSequence)bundle.getString(MBridgeConstans.PLACEMENT_ID));
                        }
                        try {
                            if (a.i(a.this)) {
                                a.j(a.this);
                            }
                            if (ac.a().a("r_l_b_m_t_r_i", true)) {
                                m.a().a("2000048", a.k(a.this).getLocalRequestId(), (List<CampaignEx>)a.l(a.this), a.g(a.this), "");
                            } else {
                                com.mbridge.msdk.reward.c.a.a((Context)a.m(a.this), (List)a.l(a.this), (String)a.g(a.this), (long)0L);
                            }
                            a.h(a.this).onVideoLoadSuccess(a.k(a.this));
                            return;
                        }
                        catch (Exception exception) {
                            if (!MBridgeConstans.DEBUG) return;
                            exception.printStackTrace();
                            return;
                        }
                    }
                    case 8: {
                        if (a.a(a.this) == null) return;
                        if (a.a(a.this).size() <= 0) return;
                        boolean bl = a.b(a.this) != null && a.b(a.this).size() > 0 ? true ^ TextUtils.isEmpty((CharSequence)((CampaignEx)a.b(a.this).get(0)).getCMPTEntryUrl()) : false;
                        int n4 = ((CampaignEx)a.a(a.this).get(0)).getNscpt();
                        if (a.c(a.this) != null && a.c(a.this).a((List<CampaignEx>)a.a(a.this), bl, n4)) {
                            if (a.d(a.this) == null) return;
                            if (!a.e(a.this)) return;
                            c.a(a.d(a.this), a.f(a.this), a.g(a.this));
                            return;
                        }
                        if (a.d(a.this) == null) return;
                        if (!a.e(a.this)) return;
                        com.mbridge.msdk.videocommon.a.c((String)a.g(a.this));
                        com.mbridge.msdk.videocommon.a.a();
                        c.a(a.d(a.this), "load timeout");
                        return;
                    }
                }
                if (n2 == 18) {
                    m.a().a("2000047", string3, null, a.g(a.this), string2);
                } else {
                    m.a().a("2000047", string3, (List<CampaignEx>)a.l(a.this), a.g(a.this), string2);
                }
            }
            a.h(a.this).onVideoLoadFail(a.k(a.this), string2);
        }
    };
    private int E = 2;
    private int F;
    private int G;
    private int H;
    private boolean I = false;
    private boolean J = false;
    private boolean K = false;
    private boolean L = false;
    private boolean M;
    private boolean N = false;
    private ArrayList<Integer> O = new ArrayList(7);
    private boolean P = false;
    private final Object Q = new Object();
    private List<CampaignEx> R = new ArrayList();
    private Queue<Integer> U;
    private String V;
    private h W = null;
    private volatile boolean X = true;
    private volatile boolean Y = false;
    private volatile boolean Z = false;
    b a;
    private volatile boolean aa = false;
    private volatile boolean ab = false;
    private volatile boolean ac = false;
    private volatile boolean ad = false;
    private CopyOnWriteArrayList<CampaignEx> ae;
    private List<CampaignEx> af;
    public boolean e = false;
    volatile boolean i = false;
    volatile boolean j = false;
    volatile boolean k = false;
    volatile boolean l = false;
    volatile boolean m = false;
    private Context n;
    private int o;
    private com.mbridge.msdk.reward.adapter.c p;
    private com.mbridge.msdk.videocommon.d.c q;
    private com.mbridge.msdk.videocommon.d.a r;
    private volatile InterVideoOutListener s;
    private volatile c t;
    private String u;
    private String v;
    private MBridgeIds w;
    private String x = "";
    private String y = "";
    private String z;

    static {
        h = new ConcurrentHashMap();
    }

    static /* synthetic */ h B(a a2) {
        return a2.W;
    }

    static /* synthetic */ int C(a a2) {
        return a2.o;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int a(String string2) {
        if (!ak.b(string2)) return 0;
        ConcurrentHashMap<String, Integer> concurrentHashMap = S;
        if (concurrentHashMap == null) return 0;
        if (!concurrentHashMap.containsKey((Object)string2)) return 0;
        Integer n2 = (Integer)S.get((Object)string2);
        if (n2 == null) return 0;
        try {
            return n2;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return 0;
    }

    static /* synthetic */ h a(a a2, h h2) {
        a2.W = h2;
        return h2;
    }

    static /* synthetic */ String a(a a2, String string2) {
        a2.x = string2;
        return string2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private CopyOnWriteArrayList<CampaignEx> a(String string2, List<CampaignEx> list) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (list == null) return copyOnWriteArrayList;
        {
            try {
                if (list.size() <= 0) return copyOnWriteArrayList;
                {
                    Iterator iterator = list.iterator();
                    int n2 = 1;
                    while (iterator.hasNext()) {
                        CampaignEx campaignEx = (CampaignEx)iterator.next();
                        if (campaignEx == null) continue;
                        if (campaignEx.getVcn() > n2) {
                            n2 = campaignEx.getVcn();
                        }
                        if (campaignEx.getTokenRule() == 1) {
                            String string3 = campaignEx.getRequestId();
                            if (TextUtils.isEmpty((CharSequence)string3)) continue;
                            if (linkedHashMap.containsKey((Object)string3)) {
                                ((List)linkedHashMap.get((Object)string3)).add((Object)campaignEx);
                                continue;
                            }
                            ArrayList arrayList = new ArrayList();
                            arrayList.add((Object)campaignEx);
                            linkedHashMap.put((Object)string3, (Object)arrayList);
                            continue;
                        }
                        String string4 = campaignEx.getRequestId();
                        if (TextUtils.isEmpty((CharSequence)string4)) continue;
                        if (linkedHashMap2.containsKey((Object)string4)) {
                            ((List)linkedHashMap2.get((Object)string4)).add((Object)campaignEx);
                            continue;
                        }
                        ArrayList arrayList = new ArrayList();
                        arrayList.add((Object)campaignEx);
                        linkedHashMap2.put((Object)string4, (Object)arrayList);
                    }
                    if (linkedHashMap2.size() + linkedHashMap.size() < n2 || linkedHashMap.size() <= 0 || linkedHashMap.entrySet() == null || linkedHashMap.entrySet().iterator() == null || linkedHashMap.entrySet().iterator().next() == null || ((Map.Entry)linkedHashMap.entrySet().iterator().next()).getValue() == null) return copyOnWriteArrayList;
                    {
                        copyOnWriteArrayList.addAll((Collection)((Map.Entry)linkedHashMap.entrySet().iterator().next()).getValue());
                        com.mbridge.msdk.foundation.same.a.d.a((String)this.v, (String)string2, (int)n2);
                        return copyOnWriteArrayList;
                    }
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        return copyOnWriteArrayList;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(int n2, int n3, boolean bl, String string2, Map<String, String> map) {
        try {
            b b2;
            com.mbridge.msdk.reward.adapter.c c2 = this.p;
            if (c2 == null || !this.v.equals((Object)c2.a())) {
                com.mbridge.msdk.reward.adapter.c c3;
                this.p = c3 = new com.mbridge.msdk.reward.adapter.c(this.n, this.A, this.v);
                c3.b(this.I);
                this.p.c(this.J);
            }
            if (this.I) {
                this.p.a(this.F, this.G, this.H);
            }
            this.p.a(this.E);
            this.p.a(this.q);
            a a2 = new a(this.p, n2, bl);
            a2.a((String)map.get((Object)"local_rid"));
            a2.a(n3);
            this.a = b2 = new b(this.p, bl);
            b2.a(a2);
            this.p.a(this.a);
            this.w.setLocalRequestId((String)map.get((Object)"local_rid"));
            this.y = (String)map.get((Object)"local_rid");
            this.p.a(n2, n3, bl, string2, this.N, map);
            this.D.postDelayed((Runnable)a2, (long)(n3 * 1000));
            return;
        }
        catch (Exception exception) {
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.ae;
            if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                com.mbridge.msdk.foundation.entity.e e2 = new com.mbridge.msdk.foundation.entity.e(0, exception.getMessage());
                com.mbridge.msdk.reward.c.a.a((CampaignEx)((CampaignEx)this.ae.get(0)), (Context)this.n, (com.mbridge.msdk.foundation.entity.e)e2, (String)this.v, (boolean)this.J, (String)"", (String)"");
            }
            this.b(exception.getMessage());
            return;
        }
    }

    static /* synthetic */ void a(a a2, String string2, List list) {
        if (list != null) {
            try {
                if (list.size() > 0 && !a2.aa) {
                    f.a(h.a(com.mbridge.msdk.foundation.controller.b.d().g())).a((List<CampaignEx>)list, string2);
                    return;
                }
            }
            catch (Throwable throwable) {
                aa.d("RewardVideoController", throwable.getMessage());
            }
        }
    }

    public static void a(String string2, int n2) {
        try {
            if (S != null && ak.b(string2)) {
                S.put((Object)string2, (Object)n2);
                return;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public static void a(String string2, String string3) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return;
        }
        if (TextUtils.isEmpty((CharSequence)string3)) {
            return;
        }
        ConcurrentHashMap<String, String> concurrentHashMap = T;
        if (concurrentHashMap != null && !concurrentHashMap.containsKey((Object)string2)) {
            T.put((Object)string2, (Object)string3);
        }
    }

    private void a(List<CampaignEx> list) {
        if (list != null && list.size() > 0) {
            this.R = list;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void a(Queue<Integer> var1_1, boolean var2_2, String var3_3, Map<String, String> var4_4) {
        if (var1_1 == null) ** GOTO lbl-1000
        if (var1_1.size() > 0) {
            var5_5 = (Integer)var1_1.poll();
        } else lbl-1000: // 2 sources:
        {
            var5_5 = 25;
        }
        this.w.setLocalRequestId((String)var4_4.get((Object)"local_rid"));
        {
            catch (Exception var6_11) {
                var7_12 = this.ae;
                if (var7_12 != null && var7_12.size() > 0) {
                    var8_13 = new com.mbridge.msdk.foundation.entity.e(0, "can't show because unknow error");
                    com.mbridge.msdk.reward.c.a.a((CampaignEx)((CampaignEx)this.ae.get(0)), (Context)this.n, (com.mbridge.msdk.foundation.entity.e)var8_13, (String)this.v, (boolean)this.J, (String)"", (String)"");
                }
                this.b("can't show because unknow error");
                if (MBridgeConstans.DEBUG == false) return;
                var6_11.printStackTrace();
                return;
            }
        }
        try {
            this.a(1, var5_5, var2_2, var3_3, var4_4);
            return;
        }
        catch (Exception var9_6) {
            var10_7 = this.ae;
            if (var10_7 != null && this.ae.size() > 0) {
                var14_8 = new StringBuilder();
                var14_8.append("load mv api error:");
                var14_8.append(var9_6.getMessage());
                var17_9 = new com.mbridge.msdk.foundation.entity.e(0, var14_8.toString());
                com.mbridge.msdk.reward.c.a.a((CampaignEx)((CampaignEx)this.ae.get(0)), (Context)this.n, (com.mbridge.msdk.foundation.entity.e)var17_9, (String)this.v, (boolean)this.J, (String)"", (String)"");
            }
            var11_10 = new StringBuilder();
            var11_10.append("load mv api error:");
            var11_10.append(var9_6.getMessage());
            this.b(var11_10.toString());
            return;
        }
    }

    private void a(final CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, final com.mbridge.msdk.reward.adapter.c c2) {
        final CampaignEx campaignEx = (CampaignEx)copyOnWriteArrayList.get(0);
        final boolean bl = true ^ TextUtils.isEmpty((CharSequence)campaignEx.getCMPTEntryUrl());
        final int n2 = campaignEx.getNscpt();
        this.i = false;
        this.j = false;
        this.k = false;
        this.l = false;
        this.m = false;
        com.mbridge.msdk.reward.adapter.b b2 = com.mbridge.msdk.reward.adapter.b.a();
        Context context = this.n;
        boolean bl2 = this.J;
        int n3 = this.I ? 287 : 94;
        String string2 = this.A;
        String string3 = this.v;
        String string4 = campaignEx.getRequestId();
        b.c c3 = new b.c(){

            @Override
            public final void a(final String string2, final String string3, final String string4, final CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
                a.this.i = true;
                if (!bl) {
                    for (final CampaignEx campaignEx2 : copyOnWriteArrayList) {
                        if (campaignEx2 != null && campaignEx2.getRewardTemplateMode() != null && !TextUtils.isEmpty((CharSequence)campaignEx2.getRewardTemplateMode().e()) && !campaignEx2.getRewardTemplateMode().e().contains((CharSequence)"cmpt=1") && a.this.D != null) {
                            Handler handler = a.this.D;
                            Runnable runnable = new Runnable(){

                                public final void run() {
                                    com.mbridge.msdk.reward.adapter.b.a().a(a.this.N, a.this.D, a.this.I, a.this.J, null, campaignEx2.getRewardTemplateMode().e(), a.this.E, campaignEx, (CopyOnWriteArrayList<CampaignEx>)copyOnWriteArrayList, g.a().b(campaignEx2.getRewardTemplateMode().e()), string2, string3, string4, campaignEx2.getRequestIdNotice(), a.this.q, new b.j(){

                                        @Override
                                        public final void a(String string2, String string3, String string4, String string5, String string6, a.a a2) {
                                            if (c2 != null && c2.a((List<CampaignEx>)copyOnWriteArrayList, bl, n2)) {
                                                if (a.this.t != null && !a.this.m) {
                                                    a.this.m = true;
                                                    a.this.a((List<CampaignEx>)((List)copyOnWriteArrayList));
                                                    a.this.t.b(string3, string4);
                                                    return;
                                                }
                                            } else {
                                                a.a(a.this, string4, a.this.af);
                                                if (a.this.t != null && !a.this.l) {
                                                    a.this.l = true;
                                                    com.mbridge.msdk.foundation.entity.e e2 = new com.mbridge.msdk.foundation.entity.e(15, "errorCode: 3502 errorMessage: temp preload success but isReady false");
                                                    if (a.this.ae != null && a.this.ae.size() > 0) {
                                                        com.mbridge.msdk.reward.c.a.a((CampaignEx)((CampaignEx)a.this.ae.get(0)), (Context)a.this.n, (com.mbridge.msdk.foundation.entity.e)e2, (String)a.this.v, (boolean)a.this.J, (String)string5, (String)campaignEx2.getRequestIdNotice());
                                                    }
                                                    c.b(a.this.t, e2.d());
                                                }
                                            }
                                        }

                                        @Override
                                        public final void a(String string2, String string3, String string4, String string5, String string6, a.a a2, com.mbridge.msdk.foundation.entity.e e2) {
                                            a.a(a.this, string4, a.this.af);
                                            if (a.this.t != null && !a.this.l) {
                                                a.this.l = true;
                                                if (a.this.ae != null && a.this.ae.size() > 0) {
                                                    StringBuilder stringBuilder = new StringBuilder();
                                                    stringBuilder.append("errorCode: 3301 errorMessage: temp preload failed: ");
                                                    stringBuilder.append(e2.d());
                                                    e2.b(stringBuilder.toString());
                                                    com.mbridge.msdk.reward.c.a.a((CampaignEx)((CampaignEx)a.this.ae.get(0)), (Context)a.this.n, (com.mbridge.msdk.foundation.entity.e)e2, (String)a.this.v, (boolean)a.this.J, (String)string5, (String)campaignEx2.getRequestIdNotice());
                                                }
                                                c.b(a.this.t, e2.d());
                                            }
                                        }
                                    });
                                }

                            };
                            handler.post(runnable);
                            continue;
                        }
                        com.mbridge.msdk.reward.adapter.c c22 = c2;
                        if (c22 != null && c22.a((List<CampaignEx>)copyOnWriteArrayList, bl, n2)) {
                            if (a.this.t == null || a.this.m) continue;
                            a.this.m = true;
                            aa.a("RewardVideoController", "Cache onVideoLoadSuccessForCache");
                            a.this.a((List<CampaignEx>)copyOnWriteArrayList);
                            a.this.t.b(string2, string3);
                            continue;
                        }
                        a a2 = a.this;
                        a.a(a2, string3, a2.af);
                        if (a.this.t == null || a.this.l) continue;
                        a.this.l = true;
                        aa.a("RewardVideoController", "Cache onVideoLoadFailForCache");
                        com.mbridge.msdk.foundation.entity.e e2 = new com.mbridge.msdk.foundation.entity.e(15, "errorCode: 3503 errorMessage: have no temp but isReady false");
                        if (a.this.ae != null && a.this.ae.size() > 0) {
                            com.mbridge.msdk.reward.c.a.a((CampaignEx)((CampaignEx)a.this.ae.get(0)), (Context)a.this.n, (com.mbridge.msdk.foundation.entity.e)e2, (String)a.this.v, (boolean)a.this.J, (String)string4, (String)campaignEx2.getRequestIdNotice());
                        }
                        c.b(a.this.t, e2.d());
                    }
                } else if (a.this.j && !a.this.k && a.this.D != null) {
                    a.this.k = true;
                    Handler handler = a.this.D;
                    Runnable runnable = new Runnable(){

                        public final void run() {
                            com.mbridge.msdk.reward.adapter.b.a().a(a.this.N, a.this.D, a.this.I, a.this.J, string4, campaignEx.getRequestIdNotice(), string2, string3, campaignEx.getCMPTEntryUrl(), a.this.E, campaignEx, (CopyOnWriteArrayList<CampaignEx>)copyOnWriteArrayList, g.a().b(campaignEx.getCMPTEntryUrl()), string3, a.this.q, new b.j(){

                                @Override
                                public final void a(String string2, String string3, String string4, String string5, String string6, a.a a2) {
                                    if (c2 != null && c2.a((List<CampaignEx>)copyOnWriteArrayList, bl, n2)) {
                                        if (a.this.t != null && !a.this.m) {
                                            a.this.m = true;
                                            aa.a("RewardVideoController", "Cache onVideoLoadSuccessForCache");
                                            a.this.a((List<CampaignEx>)((List)copyOnWriteArrayList));
                                            a.this.t.b(string3, string4);
                                            return;
                                        }
                                    } else {
                                        a.a(a.this, string4, a.this.af);
                                        if (a.this.t != null && !a.this.l) {
                                            a.this.l = true;
                                            com.mbridge.msdk.foundation.entity.e e2 = new com.mbridge.msdk.foundation.entity.e(15, "errorCode: 3504 errorMessage: tpl temp preload success but isReady false");
                                            if (a.this.ae != null && a.this.ae.size() > 0) {
                                                com.mbridge.msdk.reward.c.a.a((CampaignEx)((CampaignEx)a.this.ae.get(0)), (Context)a.this.n, (com.mbridge.msdk.foundation.entity.e)e2, (String)a.this.v, (boolean)a.this.J, (String)string5, (String)campaignEx.getRequestIdNotice());
                                            }
                                            c.b(a.this.t, e2.d());
                                        }
                                    }
                                }

                                @Override
                                public final void a(String string2, String string3, String string4, String string5, String string6, a.a a2, com.mbridge.msdk.foundation.entity.e e2) {
                                    a.a(a.this, string4, a.this.af);
                                    if (a.this.t != null && !a.this.l) {
                                        a.this.l = true;
                                        if (a.this.ae != null && a.this.ae.size() > 0) {
                                            StringBuilder stringBuilder = new StringBuilder();
                                            stringBuilder.append("errorCode: 3302 errorMessage: tpl temp preload failed: ");
                                            stringBuilder.append(e2.d());
                                            e2.b(stringBuilder.toString());
                                            com.mbridge.msdk.reward.c.a.a((CampaignEx)((CampaignEx)a.this.ae.get(0)), (Context)a.this.n, (com.mbridge.msdk.foundation.entity.e)e2, (String)a.this.v, (boolean)a.this.J, (String)string5, (String)campaignEx.getRequestIdNotice());
                                        }
                                        c.b(a.this.t, e2.d());
                                    }
                                }
                            }, true);
                        }

                    };
                    handler.post(runnable);
                }
            }

            @Override
            public final void a(String string2, String string3, String string4, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, com.mbridge.msdk.foundation.entity.e e2) {
                a.this.i = false;
                a a2 = a.this;
                a.a(a2, string3, a2.af);
                if (a.this.t != null && !a.this.l) {
                    a.this.l = true;
                    if (a.this.ae != null && a.this.ae.size() > 0) {
                        e2.b("errorCode: 3201 errorMessage: campaign resource download failed");
                        com.mbridge.msdk.reward.c.a.a((CampaignEx)((CampaignEx)a.this.ae.get(0)), (Context)a.this.n, (com.mbridge.msdk.foundation.entity.e)e2, (String)a.this.v, (boolean)a.this.J, (String)string4, (String)campaignEx.getRequestIdNotice());
                    }
                    c.b(a.this.t, e2.d());
                }
            }

        };
        b.i i2 = new b.i(){

            @Override
            public final void a(String string2, String string3, String string4, String string5) {
            }

            @Override
            public final void a(String string2, String string3, String string4, String string5, com.mbridge.msdk.foundation.entity.e e2) {
                a a2 = a.this;
                a.a(a2, string3, a2.af);
                if (!bl && a.this.t != null) {
                    if (!a.this.l) {
                        a.this.l = true;
                        if (a.this.ae != null && a.this.ae.size() > 0) {
                            e2.b("errorCode: 3202 errorMessage: temp resource download failed");
                            com.mbridge.msdk.reward.c.a.a((CampaignEx)((CampaignEx)a.this.ae.get(0)), (Context)a.this.n, (com.mbridge.msdk.foundation.entity.e)e2, (String)a.this.v, (boolean)a.this.J, (String)string4, (String)campaignEx.getRequestIdNotice());
                        }
                        c.b(a.this.t, e2.d());
                        return;
                    }
                } else if (n2 == 1 && !a.this.l && a.this.t != null) {
                    a.this.l = true;
                    if (a.this.ae != null && a.this.ae.size() > 0) {
                        e2.b("errorCode: 3202 errorMessage: temp resource download failed");
                        com.mbridge.msdk.reward.c.a.a((CampaignEx)((CampaignEx)a.this.ae.get(0)), (Context)a.this.n, (com.mbridge.msdk.foundation.entity.e)e2, (String)a.this.v, (boolean)a.this.J, (String)string4, (String)campaignEx.getRequestIdNotice());
                    }
                    c.b(a.this.t, e2.d());
                }
            }
        };
        b2.a(context, bl, n2, bl2, n3, string2, string3, string4, copyOnWriteArrayList, c3, i2);
        if (bl) {
            com.mbridge.msdk.reward.adapter.b b3 = com.mbridge.msdk.reward.adapter.b.a();
            Context context2 = this.n;
            String string5 = this.A;
            String string6 = this.v;
            String string7 = campaignEx.getRequestId();
            b.i i3 = new b.i(){

                @Override
                public final void a(final String string2, final String string3, final String string4, String string5) {
                    a.this.j = true;
                    if (a.this.i && !a.this.k && a.this.D != null) {
                        a.this.k = true;
                        a.this.D.post(new Runnable(){

                            public final void run() {
                                com.mbridge.msdk.reward.adapter.b.a().a(a.this.N, a.this.D, a.this.I, a.this.J, string4, campaignEx.getRequestIdNotice(), string2, string3, campaignEx.getCMPTEntryUrl(), a.this.E, campaignEx, (CopyOnWriteArrayList<CampaignEx>)copyOnWriteArrayList, g.a().b(campaignEx.getCMPTEntryUrl()), string3, a.this.q, new b.j(){

                                    @Override
                                    public final void a(String string2, String string3, String string4, String string5, String string6, a.a a2) {
                                        if (c2 != null && c2.a((List<CampaignEx>)copyOnWriteArrayList, bl, n2)) {
                                            if (a.this.t != null && !a.this.m) {
                                                a.this.m = true;
                                                aa.a("RewardVideoController", "Cache onVideoLoadSuccess");
                                                a.this.a((List<CampaignEx>)((List)copyOnWriteArrayList));
                                                a.this.t.b(string3, string4);
                                                return;
                                            }
                                        } else {
                                            a.a(a.this, string4, a.this.af);
                                            if (a.this.t != null && !a.this.l) {
                                                a.this.l = true;
                                                com.mbridge.msdk.foundation.entity.e e2 = new com.mbridge.msdk.foundation.entity.e(15, "errorCode: 3505 errorMessage: tpl temp preload success but isReady false");
                                                if (a.this.ae != null && a.this.ae.size() > 0) {
                                                    com.mbridge.msdk.reward.c.a.a((CampaignEx)((CampaignEx)a.this.ae.get(0)), (Context)a.this.n, (com.mbridge.msdk.foundation.entity.e)e2, (String)a.this.v, (boolean)a.this.J, (String)string5, (String)campaignEx.getRequestIdNotice());
                                                }
                                                c.b(a.this.t, e2.d());
                                            }
                                        }
                                    }

                                    @Override
                                    public final void a(String string2, String string3, String string4, String string5, String string6, a.a a2, com.mbridge.msdk.foundation.entity.e e2) {
                                        a.a(a.this, string4, a.this.af);
                                        if (a.this.t != null && !a.this.l) {
                                            a.this.l = true;
                                            if (a.this.ae != null && a.this.ae.size() > 0) {
                                                StringBuilder stringBuilder = new StringBuilder();
                                                stringBuilder.append("errorCode: 3303 errorMessage: tpl temp preload failed: ");
                                                stringBuilder.append(e2.d());
                                                e2.b(stringBuilder.toString());
                                                com.mbridge.msdk.reward.c.a.a((CampaignEx)((CampaignEx)a.this.ae.get(0)), (Context)a.this.n, (com.mbridge.msdk.foundation.entity.e)e2, (String)a.this.v, (boolean)a.this.J, (String)string5, (String)campaignEx.getRequestIdNotice());
                                            }
                                            c.b(a.this.t, e2.d());
                                        }
                                    }
                                }, true);
                            }

                        });
                    }
                }

                @Override
                public final void a(String string2, String string3, String string4, String string5, com.mbridge.msdk.foundation.entity.e e2) {
                    a a2 = a.this;
                    a.a(a2, string3, a2.af);
                    a.this.j = false;
                    if (a.this.t != null && !a.this.l) {
                        a.this.l = true;
                        if (a.this.ae != null && a.this.ae.size() > 0) {
                            e2.b("errorCode: 3203 errorMessage: tpl temp resource download failed");
                            com.mbridge.msdk.reward.c.a.a((CampaignEx)((CampaignEx)a.this.ae.get(0)), (Context)a.this.n, (com.mbridge.msdk.foundation.entity.e)e2, (String)a.this.v, (boolean)a.this.J, (String)string4, (String)campaignEx.getRequestIdNotice());
                        }
                        c.b(a.this.t, e2.d());
                    }
                }

            };
            b3.a(context2, campaignEx, string5, string6, string7, i3);
        }
    }

    private void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, String string2, String string3) {
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            HashMap hashMap = new HashMap();
            this.ad = true;
            this.t.a(this.J);
            c.e(this.t, this.A, this.v);
            CampaignEx campaignEx = (CampaignEx)copyOnWriteArrayList.get(0);
            a.a(campaignEx.getRequestId(), string2);
            com.mbridge.msdk.reward.adapter.c c2 = this.p;
            if (c2 != null && c2.a((List<CampaignEx>)copyOnWriteArrayList, true ^ TextUtils.isEmpty((CharSequence)campaignEx.getCMPTEntryUrl()), campaignEx.getNscpt())) {
                this.a((List<CampaignEx>)copyOnWriteArrayList);
                this.t.b(this.A, this.v);
            } else {
                this.a(copyOnWriteArrayList, this.p);
            }
            try {
                m m2 = m.a();
                String string4 = this.v;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(((CampaignEx)copyOnWriteArrayList.get(0)).getAdType());
                stringBuilder.append("");
                m2.a(string3, string4, stringBuilder.toString());
                hashMap.put((Object)"cache", (Object)"1");
                m.a().c(string3, "2000127", (Map<String, String>)hashMap);
                m.a().c(string3, "2000048", (Map<String, String>)hashMap);
                if (copyOnWriteArrayList.size() > 1) {
                    m.a().b((List<CampaignEx>)copyOnWriteArrayList);
                    return;
                }
                m.a().a((CampaignEx)copyOnWriteArrayList.get(0));
                return;
            }
            catch (Exception exception) {
                aa.d("RewardVideoController", exception.getMessage());
            }
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private boolean a(List<com.mbridge.msdk.foundation.entity.b> var1_1, String var2_2) {
        if (var1_1 == null) {
            return false;
        }
        var3_3 = var1_1.iterator();
        do lbl-1000: // 3 sources:
        {
            var4_4 = var3_3.hasNext();
            var5_5 = false;
            if (var4_4 == false) return var5_5;
            var6_6 = (com.mbridge.msdk.foundation.entity.b)var3_3.next();
            if (var6_6 == null || !var2_2.equals((Object)var6_6.a())) ** GOTO lbl-1000
            this.p.a(var6_6.b());
            this.p.c = var6_6.f();
        } while (!this.p.b());
        return true;
    }

    private CopyOnWriteArrayList<CampaignEx> b(String string2, List<CampaignEx> list) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        if (list != null && list.size() > 0 && !TextUtils.isEmpty((CharSequence)string2)) {
            for (CampaignEx campaignEx : list) {
                if (campaignEx == null || !string2.equals((Object)campaignEx.getBidToken())) continue;
                copyOnWriteArrayList.add((Object)campaignEx);
            }
        }
        return copyOnWriteArrayList;
    }

    private void b(String string2) {
        if (this.t != null) {
            this.ac = true;
            c.a(this.t, string2);
        }
    }

    /*
     * Exception decompiling
     */
    private void b(boolean var1, String var2, Map<String, String> var3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    private void c() {
        f.a(h.a(this.n)).a(this.v);
    }

    /*
     * Exception decompiling
     */
    private void c(String var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl328 : ALOAD_0 : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Exception decompiling
     */
    private boolean c(String var1, String var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl43.1 : INVOKESTATIC : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Exception decompiling
     */
    private void d() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl112.1 : RETURN : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void e() {
        int n2;
        List list = this.q.y();
        if (list == null) return;
        try {
            if (list.size() <= 0) return;
            n2 = 0;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        do {
            if (n2 >= list.size()) return;
            com.mbridge.msdk.videocommon.b.b b2 = (com.mbridge.msdk.videocommon.b.b)list.get(n2);
            Context context = this.n;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.A);
            stringBuilder.append("_");
            stringBuilder.append(b2.a());
            ai.a(context, stringBuilder.toString(), 0);
            ++n2;
        } while (true);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean f() {
        Map map;
        List list;
        try {
            list = this.q.y();
            if (this.r == null) {
                this.r = com.mbridge.msdk.videocommon.d.b.a().b();
            }
            map = this.r.j();
            if (list == null || list.size() <= 0) return true;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            aa.d("RewardVideoController", exception.getMessage());
            return true;
        }
        for (int i2 = 0; i2 < list.size(); ++i2) {
            int n2;
            com.mbridge.msdk.videocommon.b.b b2 = (com.mbridge.msdk.videocommon.b.b)list.get(i2);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(b2.a());
            stringBuilder.append("");
            if (map.containsKey((Object)stringBuilder.toString())) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(b2.a());
                stringBuilder2.append("");
                n2 = (Integer)map.get((Object)stringBuilder2.toString());
            } else {
                n2 = 0;
            }
            Context context = this.n;
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(this.A);
            stringBuilder3.append("_");
            stringBuilder3.append(b2.a());
            Object object = ai.b(context, stringBuilder3.toString(), 0);
            int n3 = object != null ? (Integer)object : 0;
            if (n3 >= n2) continue;
            return false;
        }
        return true;
    }

    private boolean g() {
        if (this.p == null) {
            this.i();
        }
        List list = com.mbridge.msdk.videocommon.a.a.a().a(this.v);
        boolean bl = false;
        if (list != null) {
            int n2 = list.size();
            bl = false;
            if (n2 > 0) {
                String string2 = com.mbridge.msdk.foundation.same.a.d.c((String)this.v);
                boolean bl2 = TextUtils.isEmpty((CharSequence)string2);
                bl = false;
                if (!bl2) {
                    bl = this.a((List<com.mbridge.msdk.foundation.entity.b>)list, string2);
                }
                if (!bl) {
                    for (com.mbridge.msdk.foundation.entity.b b2 : list) {
                        if (b2 == null) continue;
                        this.p.a(b2.b());
                        this.p.c = b2.f();
                        if (!this.p.b()) continue;
                        bl = true;
                        break;
                    }
                }
            }
        }
        return bl;
    }

    private boolean h() {
        List list;
        if (this.p == null) {
            this.i();
        }
        if ((list = com.mbridge.msdk.videocommon.a.a.a().a(this.v)) != null && list.size() > 0) {
            for (com.mbridge.msdk.foundation.entity.b b2 : list) {
                if (b2 == null) continue;
                this.p.a(b2.b());
                this.p.c = b2.f();
                if (this.p.c()) {
                    return true;
                }
                com.mbridge.msdk.videocommon.a.a.a().c(this.v, b2.b());
            }
        }
        return false;
    }

    private void i() {
        com.mbridge.msdk.reward.adapter.c c2;
        this.p = c2 = new com.mbridge.msdk.reward.adapter.c(this.n, this.A, this.v);
        c2.b(this.I);
        this.p.c(this.J);
        if (this.I) {
            this.p.a(this.F, this.G, this.H);
        }
        this.p.a(this.q);
    }

    public static void insertExcludeId(String string2, CampaignEx campaignEx) {
        if (!TextUtils.isEmpty((CharSequence)string2) && campaignEx != null && com.mbridge.msdk.foundation.controller.b.d().g() != null) {
            j j2 = j.a(h.a(com.mbridge.msdk.foundation.controller.b.d().g()));
            com.mbridge.msdk.foundation.entity.f f2 = new com.mbridge.msdk.foundation.entity.f();
            f2.a(System.currentTimeMillis());
            f2.b(string2);
            f2.a(campaignEx.getId());
            j2.a(f2);
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    static /* synthetic */ void j(a var0) {
        if (var0.w == null) return;
        if (!var0.P) ** GOTO lbl-1000
        var1_1 = var0.a();
        if (TextUtils.isEmpty((CharSequence)var1_1) != false) return;
        var2_2 = a.T;
        if (var2_2 != null && var2_2.containsKey((Object)var1_1) && !TextUtils.isEmpty((CharSequence)((CharSequence)a.T.get((Object)var1_1)))) {
            var3_3 = (String)a.T.get((Object)var1_1);
        } else lbl-1000: // 2 sources:
        {
            var3_3 = "";
        }
        var0.w.setBidToken(var3_3);
    }

    /*
     * Exception decompiling
     */
    private boolean j() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl45 : ICONST_0 : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    static /* synthetic */ String o(a a2) {
        return a2.y;
    }

    static /* synthetic */ ArrayList q(a a2) {
        return a2.O;
    }

    static /* synthetic */ String s(a a2) {
        return a2.B;
    }

    public final String a() {
        com.mbridge.msdk.reward.adapter.c c2 = this.p;
        if (c2 != null) {
            return c2.a(this.P);
        }
        return "";
    }

    public final void a(int n2) {
        this.E = n2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(int n2, int n3, int n4) {
        int n5;
        JSONObject jSONObject;
        int n6;
        this.F = n2;
        this.G = n3;
        if (n3 == com.mbridge.msdk.foundation.same.a.r) {
            int n7 = n4 < 0 ? 5 : n4;
            this.H = n7;
        }
        if (this.G == com.mbridge.msdk.foundation.same.a.q) {
            int n8 = n4 < 0 ? 80 : n4;
            this.H = n8;
        }
        try {
            jSONObject = new JSONObject();
            n6 = 1;
            jSONObject.put("ivRewardEnable", n6);
            n5 = n2 == com.mbridge.msdk.foundation.same.a.o ? 0 : 1;
        }
        catch (Exception exception) {
            aa.d("RewardVideoController", "setIVRewardEnable to SP was ERROR");
            return;
        }
        jSONObject.put("ivRewardMode", n5);
        if (n3 == com.mbridge.msdk.foundation.same.a.q) {
            n6 = 0;
        }
        jSONObject.put("ivRewardPlayValueMode", n6);
        jSONObject.put("ivRewardPlayValue", n4);
        com.mbridge.msdk.c.d.a();
        String string2 = this.v;
        String string3 = jSONObject.toString();
        com.mbridge.msdk.foundation.a.a.a a2 = com.mbridge.msdk.foundation.a.a.a.a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ivreward_");
        stringBuilder.append(string2);
        a2.a(stringBuilder.toString(), string3);
    }

    public final void a(InterVideoOutListener interVideoOutListener) {
        c c2;
        this.s = interVideoOutListener;
        this.t = c2 = new c(interVideoOutListener, this.D, this.v);
    }

    /*
     * Exception decompiling
     */
    public final void a(String var1, String var2, String var3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl481 : ALOAD_0 : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    public final void a(String string2, String string3, String string4, String string5) {
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            Context context = this.n;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("MBridge_ConfirmTitle");
            stringBuilder.append(this.v);
            ai.a(context, stringBuilder.toString(), string2.trim());
        }
        if (!TextUtils.isEmpty((CharSequence)string3)) {
            Context context = this.n;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("MBridge_ConfirmContent");
            stringBuilder.append(this.v);
            ai.a(context, stringBuilder.toString(), string3.trim());
        }
        if (!TextUtils.isEmpty((CharSequence)string5)) {
            Context context = this.n;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("MBridge_CancelText");
            stringBuilder.append(this.v);
            ai.a(context, stringBuilder.toString(), string5.trim());
        }
        if (!TextUtils.isEmpty((CharSequence)string4)) {
            Context context = this.n;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("MBridge_ConfirmText");
            stringBuilder.append(this.v);
            ai.a(context, stringBuilder.toString(), string4.trim());
        }
    }

    public final void a(boolean bl) {
        this.I = bl;
    }

    /*
     * Exception decompiling
     */
    public final void a(boolean var1, String var2, Map<String, String> var3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl55.1 : ACONST_NULL : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    public final void a(boolean bl, Map<String, String> map) {
        this.a(bl, "", map);
    }

    public final void b() {
        ConcurrentHashMap<String, String> concurrentHashMap;
        if (this.P && (concurrentHashMap = T) != null && !concurrentHashMap.containsKey((Object)this.a())) {
            T.remove((Object)this.a());
        }
    }

    public final void b(String string2, String string3) {
        try {
            this.n = com.mbridge.msdk.foundation.controller.b.d().g();
            this.v = string3;
            this.A = string2;
            this.w = new MBridgeIds(this.A, this.v);
            if (!TextUtils.isEmpty((CharSequence)b)) {
                this.w.setLocalRequestId(b);
            }
            this.r = com.mbridge.msdk.videocommon.d.b.a().b();
            Runnable runnable = new Runnable(){

                /*
                 * Enabled force condition propagation
                 * Lifted jumps to return sites
                 */
                public final void run() {
                    CopyOnWriteArrayList copyOnWriteArrayList;
                    if (a.this.n == null || TextUtils.isEmpty((CharSequence)a.this.v)) return;
                    com.mbridge.msdk.reward.c.a.a((Context)a.this.n, (String)a.this.v);
                    y.b();
                    y.c(e.b((com.mbridge.msdk.foundation.same.b.c)com.mbridge.msdk.foundation.same.b.c.e));
                    y.c(e.b((com.mbridge.msdk.foundation.same.b.c)com.mbridge.msdk.foundation.same.b.c.g));
                    com.mbridge.msdk.videocommon.d.b.a().b(a.this.v);
                    if (ac.a().a("c_d_v_w_i", false) || TextUtils.isEmpty((CharSequence)a.this.v) || (copyOnWriteArrayList = com.mbridge.msdk.videocommon.a.a.a().a(a.this.v, 1)) == null) return;
                    try {
                        if (copyOnWriteArrayList.size() <= 0) return;
                        com.mbridge.msdk.videocommon.download.c.getInstance().createUnitCache(a.this.n, a.this.v, copyOnWriteArrayList, 94, null);
                        return;
                    }
                    catch (Exception exception) {
                        if (!MBridgeConstans.DEBUG) return;
                        aa.b("RewardVideoController", "initRewardVideoController task ", exception);
                    }
                }
            };
            com.mbridge.msdk.foundation.same.f.b.a().execute(runnable);
            if (this.W == null) {
                this.W = h.a(com.mbridge.msdk.foundation.controller.b.d().g());
                return;
            }
        }
        catch (Throwable throwable) {
            aa.b("RewardVideoController", throwable.getMessage(), throwable);
        }
    }

    public final void b(boolean bl) {
        this.J = bl;
    }

    public final void c(boolean bl) {
        this.N = bl;
    }

    /*
     * Exception decompiling
     */
    public final boolean d(boolean var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    public final class a
    implements Runnable {
        private final com.mbridge.msdk.reward.adapter.c b;
        private final int c;
        private final boolean d;
        private boolean e = false;
        private String f = "";
        private int g;

        public a(com.mbridge.msdk.reward.adapter.c c2, int n2, boolean bl) {
            this.b = c2;
            this.c = n2;
            this.d = bl;
            this.e = false;
            if (c2 != null) {
                c2.d(false);
            }
        }

        public final void a() {
            this.e = true;
        }

        public final void a(int n2) {
            this.g = n2;
        }

        public final void a(String string2) {
            this.f = string2;
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public final void run() {
            block10 : {
                HashMap hashMap;
                String string2;
                StringBuilder stringBuilder;
                block9 : {
                    block8 : {
                        string2 = "2";
                        if (this.e) {
                            return;
                        }
                        com.mbridge.msdk.reward.adapter.c c2 = this.b;
                        if (c2 != null) {
                            c2.d(true);
                        }
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("adSource=");
                        stringBuilder2.append(this.c);
                        stringBuilder2.append(" CommonCancelTimeTask mIsDevCall\uff1a");
                        stringBuilder2.append(this.d);
                        aa.d("RewardVideoController", stringBuilder2.toString());
                        try {
                            hashMap = new HashMap();
                            StringBuilder stringBuilder3 = new StringBuilder();
                            stringBuilder3.append(this.g);
                            stringBuilder3.append("");
                            hashMap.put((Object)"timeout", (Object)stringBuilder3.toString());
                            hashMap.put((Object)"result", (Object)string2);
                            stringBuilder = new StringBuilder();
                            if (!this.d) break block8;
                            break block9;
                        }
                        catch (Exception exception) {
                            if (MBridgeConstans.DEBUG) {
                                exception.printStackTrace();
                            }
                            break block10;
                        }
                    }
                    string2 = "1";
                }
                stringBuilder.append(string2);
                stringBuilder.append("");
                hashMap.put((Object)"auto_load", (Object)stringBuilder.toString());
                if (TextUtils.isEmpty((CharSequence)this.f)) {
                    hashMap.put((Object)"unit_id", (Object)a.this.v);
                }
                m.a().a("2000126", this.f, (Map<String, String>)hashMap);
            }
            try {
                com.mbridge.msdk.foundation.entity.e e2 = new com.mbridge.msdk.foundation.entity.e(2, "v3 is timeout");
                com.mbridge.msdk.reward.c.a.a(null, (Context)a.this.n, (com.mbridge.msdk.foundation.entity.e)e2, (String)a.this.v, (boolean)a.this.J, (String)"", (String)"");
            }
            catch (Exception exception) {}
            a.this.b("v3 is timeout");
        }
    }

    public final class b
    implements com.mbridge.msdk.reward.adapter.a {
        private com.mbridge.msdk.reward.adapter.c b;
        private boolean c;
        private a d;

        public b(com.mbridge.msdk.reward.adapter.c c2, boolean bl) {
            this.b = c2;
            this.c = bl;
        }

        public final void a(a a2) {
            this.d = a2;
        }

        @Override
        public final void a(String string2) {
            a a2 = this.d;
            if (a2 != null) {
                a2.a();
                a.this.D.removeCallbacks((Runnable)this.d);
            }
            if (a.this.t != null) {
                c.f(a.this.t, a.this.A, a.this.v);
            }
        }

        @Override
        public final void a(List<CampaignEx> list) {
            com.mbridge.msdk.reward.adapter.c c2;
            a a2 = this.d;
            if (a2 != null) {
                a2.a();
                a.this.D.removeCallbacks((Runnable)this.d);
            }
            a.this.a((List<CampaignEx>)list);
            if (a.this.t != null) {
                a.this.t.a(a.this.A, a.this.v);
            }
            if ((c2 = this.b) != null) {
                c2.k = false;
            }
        }

        @Override
        public final void a(List<CampaignEx> list, String string2) {
            com.mbridge.msdk.reward.adapter.c c2;
            a a2 = this.d;
            if (a2 != null) {
                a2.a();
                a.this.D.removeCallbacks((Runnable)this.d);
            }
            if ((c2 = this.b) != null) {
                c2.k = false;
                this.b.a((com.mbridge.msdk.reward.adapter.a)null);
                this.b = null;
            }
            a.this.a((List<CampaignEx>)list);
            if (a.this.t != null) {
                c.a(a.this.t, string2);
            }
        }
    }

    private final class c {
        private WeakReference<InterVideoOutListener> b;
        private volatile AtomicInteger c;
        private Handler d;
        private String e;
        private boolean f;

        private c(InterVideoOutListener interVideoOutListener, Handler handler, String string2) {
            this.b = new WeakReference((Object)interVideoOutListener);
            this.c = new AtomicInteger(0);
            this.d = handler;
            this.e = string2;
        }

        static /* synthetic */ int a(c c2) {
            return c2.c.get();
        }

        static /* synthetic */ void a(c c2, int n2) {
            c2.c.set(n2);
        }

        static /* synthetic */ void a(c c2, String string2) {
            Handler handler;
            if (c2.a.this.p != null) {
                c2.a.this.p.a(c2.a.this.a);
                com.mbridge.msdk.reward.adapter.c c3 = c2.a.this.p;
                CampaignEx campaignEx = c2.a.this.R != null && c2.a.this.R.size() != 0 ? (CampaignEx)c2.a.this.R.get(0) : null;
                if (c3.a(campaignEx, true, m.a().a(c2.e, string2), 2)) {
                    return;
                }
                c2.a.this.p.a((com.mbridge.msdk.reward.adapter.a)null);
            }
            if ((handler = c2.d) != null) {
                handler.removeMessages(1001002);
            }
            if (c2.b != null && c2.c.get() != 2 && c2.d != null) {
                c2.a.this.ab = true;
                if (!c2.a.this.ad || string2.contains((CharSequence)"resource load timeout")) {
                    c2.a.this.ac = true;
                }
                if (c2.a.this.aa) {
                    c2.c.set(2);
                }
                if (c2.a.this.ab && c2.a.this.ac && !c2.a.this.aa) {
                    c2.c.set(2);
                    if ((InterVideoOutListener)c2.b.get() != null) {
                        Message message = Message.obtain();
                        message.obj = string2;
                        message.what = 16;
                        c2.d.sendMessage(message);
                        return;
                    }
                    if (c2.a.this.M && ac.a().a("r_l_b_m_t_r_i", true)) {
                        m.a().a("2000047", c2.a.this.x, (List<CampaignEx>)c2.a.this.R, c2.a.this.v, string2);
                    }
                }
            }
        }

        private void a(String string2, String string3) {
            Handler handler = this.d;
            if (handler != null) {
                handler.removeMessages(1001002);
            }
            if (this.b != null && this.c.get() != 2 && this.d != null) {
                this.c.set(2);
                if (!a.this.aa) {
                    a.this.aa = true;
                    if ((InterVideoOutListener)this.b.get() != null) {
                        Message message = Message.obtain();
                        Bundle bundle = new Bundle();
                        bundle.putString(MBridgeConstans.PLACEMENT_ID, string2);
                        bundle.putString("unit_id", string3);
                        message.setData(bundle);
                        message.obj = string3;
                        message.what = 9;
                        this.d.sendMessage(message);
                        return;
                    }
                    if (a.this.M && ac.a().a("r_l_b_m_t_r_i", true)) {
                        m.a().a("2000048", a.this.w.getLocalRequestId(), (List<CampaignEx>)a.this.R, a.this.v, "");
                    }
                }
            }
        }

        static /* synthetic */ AtomicInteger b(c c2) {
            return c2.c;
        }

        static /* synthetic */ void b(c c2, String string2) {
            if (c2.b != null && c2.c.get() != 2 && c2.d != null) {
                c2.a.this.ac = true;
                if (string2.contains((CharSequence)"resource load timeout")) {
                    c2.a.this.ab = true;
                }
                if (c2.a.this.ac && c2.a.this.ab && !c2.a.this.aa) {
                    c2.c.set(2);
                    Message message = Message.obtain();
                    if ((InterVideoOutListener)c2.b.get() != null) {
                        message.obj = string2;
                        message.what = 16;
                        c2.d.sendMessage(message);
                        return;
                    }
                    if (c2.a.this.M && ac.a().a("r_l_b_m_t_r_i", true)) {
                        m.a().a("2000047", c2.a.this.x, (List<CampaignEx>)c2.a.this.R, c2.a.this.v, string2);
                    }
                }
            }
        }

        private void b(String string2, String string3) {
            Handler handler = this.d;
            if (handler != null) {
                handler.removeMessages(1001002);
            }
            if (this.b != null && this.c.get() != 2 && this.d != null) {
                if (this.c.get() == 1) {
                    this.c.set(3);
                }
                if (!a.this.aa) {
                    a.this.aa = true;
                    if ((InterVideoOutListener)this.b.get() != null) {
                        Message message = Message.obtain();
                        Bundle bundle = new Bundle();
                        bundle.putString(MBridgeConstans.PLACEMENT_ID, string2);
                        bundle.putString("unit_id", string3);
                        message.setData(bundle);
                        message.obj = string3;
                        message.what = 9;
                        this.d.sendMessage(message);
                    } else if (a.this.M && ac.a().a("r_l_b_m_t_r_i", true)) {
                        m.a().a("2000048", a.this.w.getLocalRequestId(), (List<CampaignEx>)a.this.R, a.this.v, "");
                    }
                    if (a.this.ab) {
                        this.c.set(2);
                    }
                }
            }
        }

        static /* synthetic */ void c(c c2, String string2, String string3) {
            c2.c(string2, string3);
        }

        private void c(String string2, String string3) {
            if (this.d != null) {
                Message message = Message.obtain();
                message.obj = string2;
                message.what = 18;
                if (!TextUtils.isEmpty((CharSequence)string3)) {
                    Bundle bundle = new Bundle();
                    bundle.putString("local_id", string3);
                    message.setData(bundle);
                }
                this.d.sendMessage(message);
            }
        }

        static /* synthetic */ void d(c c2, String string2, String string3) {
            c2.c.set(2);
            c2.c(string2, string3);
        }

        static /* synthetic */ void e(c c2, String string2, String string3) {
            WeakReference<InterVideoOutListener> weakReference = c2.b;
            if (weakReference != null && (InterVideoOutListener)weakReference.get() != null && c2.d != null && !c2.a.this.Z) {
                c2.a.this.Z = true;
                Message message = Message.obtain();
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PLACEMENT_ID, string2);
                bundle.putString("unit_id", string3);
                bundle.putBoolean("is_cached_campaign", true);
                message.setData(bundle);
                message.obj = string3;
                message.what = 17;
                c2.d.sendMessage(message);
                if (ac.a().a("l_s_i_l_v_s", false)) {
                    c2.b(string2, string3);
                }
            }
        }

        static /* synthetic */ void f(c c2, String string2, String string3) {
            WeakReference<InterVideoOutListener> weakReference = c2.b;
            if (!(weakReference == null || (InterVideoOutListener)weakReference.get() == null || c2.c.get() != 1 && c2.c.get() != 3 || c2.d == null || c2.a.this.Z)) {
                c2.a.this.Z = true;
                Message message = Message.obtain();
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PLACEMENT_ID, string2);
                bundle.putString("unit_id", string3);
                bundle.putBoolean("is_cached_campaign", false);
                message.setData(bundle);
                message.obj = string3;
                message.what = 17;
                c2.d.sendMessage(message);
                if (ac.a().a("l_s_i_l_v_s", false)) {
                    c2.a(string2, string3);
                }
            }
        }

        public final void a(boolean bl) {
            this.f = bl;
        }
    }

    /*
     * Exception performing whole class analysis ignored.
     */
    private final class d
    implements com.mbridge.msdk.video.bt.module.b.h {
        private a b;
        private int c;
        private Handler d;
        private int e = 0;

        private d(a a3, int n2, Handler handler) {
            this.b = a3;
            this.c = n2;
            this.d = handler;
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public final void a() {
            a.this.e = false;
            try {
                com.mbridge.msdk.reward.a.a a2 = new com.mbridge.msdk.reward.a.a(a.this.v, a.this.I);
                a a3 = this.b;
                String string2 = a3 != null && a3.p != null ? a.c((a)this.b).b : "";
                a2.a(a.c, string2, 3, a.d);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            try {
                a a4 = this.b;
                if (a4 == null) return;
                a4.P = true;
                if (this.b.p != null) {
                    a.c((a)this.b).b = "";
                }
                Runnable runnable = new Runnable(this.c){
                    final /* synthetic */ int a;
                    {
                        this.a = n2;
                    }

                    /*
                     * Exception decompiling
                     */
                    public final void run() {
                        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl28 : ALOAD_0 : trying to set 1 previously set to 0
                        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
                        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
                        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
                        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
                        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
                        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
                        // org.benf.cfr.reader.entities.g.p(Method.java:396)
                        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
                        // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
                        // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
                        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
                        // org.benf.cfr.reader.b.a(Driver.java:128)
                        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
                        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
                        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
                        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
                        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
                        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
                        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
                        // java.lang.Thread.run(Thread.java:929)
                        throw new IllegalStateException("Decompilation failed");
                    }
                };
                com.mbridge.msdk.foundation.same.f.b.a().execute(runnable);
                if (a.this.J) {
                    a.j(a.this);
                }
                if (a.h(this.b) == null) return;
                if (TextUtils.isEmpty((CharSequence)a.b) && !TextUtils.isEmpty((CharSequence)a.g)) {
                    a.b = a.g;
                }
                a.h(this.b).onAdShow(a.b, a.k(a.this));
                this.e = 2;
                return;
            }
            catch (Throwable throwable) {
                if (!MBridgeConstans.DEBUG) return;
                throwable.printStackTrace();
            }
        }

        public final void a(int n2, String string2, String string3) {
            this.e = n2;
            a a2 = this.b;
            if (a2 != null && !a.i(a2) && !a.r(this.b) && a.p(this.b) != null && a.p(this.b).s(this.e) && a.d(this.b) != null && c.a(a.d(this.b)) != 1 && c.a(a.d(this.b)) != 3) {
                int n3;
                HashMap hashMap;
                Handler handler;
                if (a.q(a.this).contains((Object)this.e)) {
                    return;
                }
                a.q(a.this).add((Object)this.e);
                n3 = 1000 * a.p(this.b).B();
                if (this.e == 4) {
                    n3 = 3000;
                }
                if ((handler = this.d) != null) {
                    handler.removeMessages(1001001);
                    this.d.sendEmptyMessageDelayed(1001001, (long)n3);
                    return;
                }
                hashMap = new HashMap();
                try {
                    String string4 = SameMD5.getMD5(af.c());
                    hashMap.put((Object)"local_rid", (Object)string4);
                    com.mbridge.msdk.reward.c.a.a((String)"2000123", (String)a.g(a.this), (String)string4, (String)"auto_load", (int)94, (boolean)false);
                }
                catch (Exception exception) {}
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable((Map)hashMap){
                    final /* synthetic */ Map a;
                    {
                        this.a = map;
                    }

                    public final void run() {
                        if (d.this.b != null) {
                            d.this.b.a(false, (Map<String, String>)this.a);
                        }
                    }
                }, (long)n3);
            }
        }

        /*
         * Exception decompiling
         */
        public final void a(String var1) {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
            // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
            // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
            // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
            // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
            // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
            // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
            // org.benf.cfr.reader.entities.g.p(Method.java:396)
            // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
            // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
            // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
            // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
            // org.benf.cfr.reader.b.a(Driver.java:128)
            // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
            // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
            // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
            // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
            // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
            // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
            // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
            // java.lang.Thread.run(Thread.java:929)
            throw new IllegalStateException("Decompilation failed");
        }

        /*
         * Unable to fully structure code
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Lifted jumps to return sites
         */
        public final void a(String var1_1, String var2_2) {
            var4_3 = this.b;
            if (var4_3 == null) return;
            var5_4 = a.h(var4_3);
            if (var5_4 == null) return;
            try {
                a.h(this.b).onVideoComplete(a.k(a.this));
                ** GOTO lbl13
            }
            catch (Exception var6_5) {
                try {
                    if (MBridgeConstans.DEBUG) {
                        var6_5.printStackTrace();
                    }
lbl13: // 4 sources:
                    this.e = 5;
                    return;
                }
                catch (Exception var3_6) {
                    if (MBridgeConstans.DEBUG == false) return;
                    var3_6.printStackTrace();
                }
            }
        }

        /*
         * Enabled force condition propagation
         * Lifted jumps to return sites
         */
        public final void a(boolean bl, int n2) {
            a a2 = this.b;
            if (a2 == null) return;
            InterVideoOutListener interVideoOutListener = a.h(a2);
            if (interVideoOutListener == null) return;
            try {
                RewardInfo rewardInfo = new RewardInfo(bl, n2);
                a.h(this.b).onAdCloseWithIVReward(a.k(a.this), rewardInfo);
                return;
            }
            catch (Exception exception) {
                try {
                    if (!MBridgeConstans.DEBUG) return;
                    exception.printStackTrace();
                    return;
                }
                catch (Exception exception2) {
                    if (!MBridgeConstans.DEBUG) return;
                    exception2.printStackTrace();
                }
            }
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public final void a(boolean bl, com.mbridge.msdk.videocommon.b.c c2) {
            try {
                a a2 = this.b;
                if (a2 == null) return;
                if (a.h(a2) == null) return;
                if (c2 == null) {
                    c2 = com.mbridge.msdk.videocommon.b.c.b((String)a.s(this.b));
                }
                if (a.i(a.this)) {
                    a.j(a.this);
                    a.this.b();
                    com.mbridge.msdk.foundation.same.a.d.d((String)a.g(a.this), (String)a.this.a());
                }
                RewardInfo rewardInfo = new RewardInfo(bl, c2.a(), String.valueOf((int)c2.b()));
                if (TextUtils.isEmpty((CharSequence)a.b) && !TextUtils.isEmpty((CharSequence)a.g)) {
                    a.b = a.g;
                }
                a.h(this.b).onAdClose(a.b, a.k(a.this), rewardInfo);
                this.e = 7;
                a.a(this.b, false);
                a.q(a.this).clear();
                this.b = null;
                return;
            }
            catch (Exception exception) {
                if (!MBridgeConstans.DEBUG) return;
                exception.printStackTrace();
            }
        }

        /*
         * Enabled force condition propagation
         * Lifted jumps to return sites
         */
        public final void a(boolean bl, String string2, String string3) {
            a a2 = this.b;
            if (a2 == null) return;
            if (a.h(a2) == null) return;
            if (a.i(a.this)) {
                a.j(a.this);
            }
            a.a(this.b, false);
            try {
                a.h(this.b).onVideoAdClicked(bl, a.k(a.this));
                return;
            }
            catch (Exception exception) {
                try {
                    if (!MBridgeConstans.DEBUG) return;
                    exception.printStackTrace();
                    return;
                }
                catch (Exception exception2) {
                    if (!MBridgeConstans.DEBUG) return;
                    exception2.printStackTrace();
                }
            }
        }

        /*
         * Unable to fully structure code
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Lifted jumps to return sites
         */
        public final void b(String var1_1, String var2_2) {
            var4_3 = this.b;
            if (var4_3 == null) return;
            var5_4 = a.h(var4_3);
            if (var5_4 == null) return;
            try {
                a.h(this.b).onEndcardShow(a.k(a.this));
                var7_5 = com.mbridge.msdk.foundation.c.b.a();
                var8_6 = new StringBuilder();
                var8_6.append(var2_2);
                var8_6.append("_");
                var8_6.append(2);
                var7_5.b(var8_6.toString(), 2);
                ** GOTO lbl19
            }
            catch (Exception var6_7) {
                try {
                    if (MBridgeConstans.DEBUG) {
                        var6_7.printStackTrace();
                    }
lbl19: // 4 sources:
                    this.e = 6;
                    return;
                }
                catch (Exception var3_8) {
                    if (MBridgeConstans.DEBUG == false) return;
                    var3_8.printStackTrace();
                }
            }
        }

    }

}


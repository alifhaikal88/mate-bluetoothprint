/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.same.f.b
 *  com.mbridge.msdk.out.Campaign
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.System
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.List
 */
package com.mbridge.msdk.mbnative.a;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.c.c;
import com.mbridge.msdk.c.d;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbnative.a.b;
import com.mbridge.msdk.out.Campaign;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public final class a
extends b<String, List<Campaign>> {
    private f a;
    private int b;

    public a(int n2) {
        this.b = n2;
        this.a = f.a(h.a(com.mbridge.msdk.foundation.controller.b.d().g()));
    }

    @Override
    private boolean a(List<CampaignEx> list, int n2) {
        block3 : {
            long l2;
            long l3;
            long l4;
            block5 : {
                long l5;
                block6 : {
                    block4 : {
                        if (list == null || list.size() <= 0) break block3;
                        l3 = System.currentTimeMillis();
                        l4 = ((CampaignEx)list.get(0)).getTimestamp();
                        l2 = 0L;
                        if (n2 == 1) break block4;
                        if (n2 != 2) break block5;
                        c c2 = d.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
                        if (c2 == null) {
                            c2 = d.a().b();
                        }
                        l5 = c2.Q();
                        break block6;
                    }
                    c c3 = d.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
                    if (c3 == null) {
                        c3 = d.a().b();
                    }
                    l5 = c3.W();
                }
                l2 = l5 * 1000L;
            }
            if (l3 - l4 > l2) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final /* synthetic */ Object a(Object object, int n2) {
        String string2 = (String)object;
        List<CampaignEx> list = this.a.a(string2, n2, 2, this.b);
        if (list == null) {
            return null;
        }
        if (this.a(list, 2)) {
            this.a.a(string2, 2, this.b);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        return arrayList;
    }

    @Override
    public final /* synthetic */ void a(Object object, Object object2) {
        String string2 = (String)object;
        List list = (List)object2;
        if (!TextUtils.isEmpty((CharSequence)string2) && list != null && list.size() > 0) {
            f f2 = this.a;
            int n2 = this.b;
            f2.a(string2, 1, n2, false);
            this.a.a(string2, 2, this.b, false);
            for (int i2 = 0; i2 < list.size(); ++i2) {
                CampaignEx campaignEx = (CampaignEx)list.get(i2);
                campaignEx.setCacheLevel(1);
                this.a.a(campaignEx, string2, 1);
            }
        }
    }

    @Override
    public final /* synthetic */ void a(Object object, Object object2, String string2) {
        final String string3 = (String)object;
        final List list = (List)object2;
        boolean bl = true ^ TextUtils.isEmpty((CharSequence)string2);
        if (!TextUtils.isEmpty((CharSequence)string3) && list != null && list.size() > 0) {
            this.a.a(string3, 1, this.b, bl);
            this.a.a(string3, 2, this.b, bl);
            com.mbridge.msdk.foundation.same.f.b.a().execute(new Runnable(){

                public final void run() {
                    for (int i2 = 0; i2 < list.size(); ++i2) {
                        CampaignEx campaignEx = (CampaignEx)list.get(i2);
                        campaignEx.setCacheLevel(1);
                        a.this.a.a(campaignEx, string3, 1);
                    }
                }
            });
        }
    }

    @Override
    public final void a(String string2, Campaign campaign, String string3) {
        boolean bl = true ^ TextUtils.isEmpty((CharSequence)string3);
        if (campaign != null && !TextUtils.isEmpty((CharSequence)string2)) {
            try {
                CampaignEx campaignEx = (CampaignEx)campaign;
                if (this.a.a(campaignEx.getId(), campaignEx.getTab(), string2, campaignEx.getCacheLevel(), campaignEx.getType(), bl)) {
                    this.a.a(campaignEx.getId(), string2, campaignEx.getCacheLevel(), this.b, bl);
                    return;
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    @Override
    public final /* synthetic */ Object b(Object object, int n2) {
        ArrayList arrayList;
        String string2 = (String)object;
        List<CampaignEx> list = this.a.a(string2, n2, 1, this.b);
        if (list == null) {
            return null;
        }
        if (this.a(list, 1)) {
            int n3 = 0;
            do {
                int n4 = list.size();
                arrayList = null;
                if (n3 < n4) {
                    CampaignEx campaignEx = (CampaignEx)list.get(n3);
                    campaignEx.setCacheLevel(2);
                    this.a.a(campaignEx, string2, 1);
                    ++n3;
                    continue;
                }
                break;
            } while (true);
        } else {
            arrayList = new ArrayList();
            arrayList.addAll(list);
        }
        return arrayList;
    }

}


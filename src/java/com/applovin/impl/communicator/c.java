/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 */
package com.applovin.impl.communicator;

import java.util.ArrayList;
import java.util.List;

public class c {
    public static final List<String> a;

    static {
        ArrayList arrayList;
        a = arrayList = new ArrayList();
        arrayList.add((Object)"send_http_request");
        arrayList.add((Object)"send_http_request_v2");
        arrayList.add((Object)"set_ad_request_query_params");
        arrayList.add((Object)"set_ad_request_post_body");
        arrayList.add((Object)"set_mediate_request_post_body_data");
    }
}


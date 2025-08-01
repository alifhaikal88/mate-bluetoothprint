/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Intent
 *  android.content.IntentFilter
 *  android.net.Uri
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.Message
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Set
 */
package com.applovin.impl.sdk;

import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class AppLovinBroadcastManager {
    private static final Map<Receiver, ArrayList<b>> a = new HashMap();
    private static final Map<String, ArrayList<b>> b = new HashMap();
    private static final ArrayList<a> c = new ArrayList();
    private static final Handler d = new Handler(Looper.getMainLooper()){

        public void handleMessage(Message message) {
            if (message.what == 1) {
                AppLovinBroadcastManager.b();
                return;
            }
            super.handleMessage(message);
        }
    };

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static List<b> a(Intent intent) {
        Map<Receiver, ArrayList<b>> map;
        Map<Receiver, ArrayList<b>> map2 = map = a;
        synchronized (map2) {
            String string2 = intent.getAction();
            Uri uri = intent.getData();
            String string3 = intent.getScheme();
            Set set = intent.getCategories();
            List list = (List)b.get((Object)string2);
            if (list == null) {
                return null;
            }
            Iterator iterator = list.iterator();
            ArrayList arrayList = null;
            while (iterator.hasNext()) {
                b b2 = (b)iterator.next();
                if (b2.c || b2.a.match(string2, null, string3, uri, set, "AppLovinBroadcastManager") < 0) continue;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add((Object)b2);
                b2.c = true;
            }
            if (arrayList == null) {
                return null;
            }
            Iterator iterator2 = arrayList.iterator();
            while (iterator2.hasNext()) {
                ((b)iterator2.next()).c = false;
            }
            return arrayList;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private static void b() {
        block4 : do {
            Map<Receiver, ArrayList<b>> map;
            Map<Receiver, ArrayList<b>> map2 = map = a;
            // MONITORENTER : map2
            ArrayList<a> arrayList = c;
            int n2 = arrayList.size();
            if (n2 <= 0) {
                // MONITOREXIT : map2
                return;
            }
            Object[] arrobject = new a[n2];
            arrayList.toArray(arrobject);
            arrayList.clear();
            // MONITOREXIT : map2
            int n3 = 0;
            do {
                if (n3 >= n2) continue block4;
                Object object = arrobject[n3];
                if (object != null) {
                    for (b b2 : ((a)object).c) {
                        if (b2 == null || b2.d) continue;
                        b2.b.onReceive(((a)object).a, ((a)object).b);
                    }
                }
                ++n3;
            } while (true);
            break;
        } while (true);
        {
            catch (Throwable throwable) {}
            {
                // MONITOREXIT : map2
                throw throwable;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void registerReceiver(Receiver receiver, IntentFilter intentFilter) {
        Map<Receiver, ArrayList<b>> map;
        Map<Receiver, ArrayList<b>> map2 = map = a;
        synchronized (map2) {
            b b2 = new b(intentFilter, receiver);
            ArrayList arrayList = (ArrayList)map.get((Object)receiver);
            if (arrayList == null) {
                arrayList = new ArrayList(1);
                map.put((Object)receiver, (Object)arrayList);
            }
            arrayList.add((Object)b2);
            Iterator iterator = intentFilter.actionsIterator();
            while (iterator.hasNext()) {
                Map<String, ArrayList<b>> map3 = b;
                String string2 = (String)iterator.next();
                ArrayList arrayList2 = (ArrayList)map3.get((Object)string2);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList(1);
                    map3.put((Object)string2, (Object)arrayList2);
                }
                arrayList2.add((Object)b2);
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean sendBroadcast(Intent intent, Map<String, Object> map) {
        Map<Receiver, ArrayList<b>> map2;
        Map<Receiver, ArrayList<b>> map3 = map2 = a;
        synchronized (map3) {
            List<b> list = AppLovinBroadcastManager.a(intent);
            if (list == null) {
                return false;
            }
            c.add((Object)new a(intent, map, list));
            Handler handler = d;
            if (!handler.hasMessages(1)) {
                handler.sendEmptyMessage(1);
            }
            return true;
        }
    }

    public static void sendBroadcastSync(Intent intent, Map<String, Object> map) {
        List<b> list = AppLovinBroadcastManager.a(intent);
        if (list == null) {
            return;
        }
        for (b b2 : list) {
            if (b2.d) continue;
            b2.b.onReceive(intent, map);
        }
    }

    public static void sendBroadcastSyncWithPendingBroadcasts(Intent intent, Map<String, Object> map) {
        if (AppLovinBroadcastManager.sendBroadcast(intent, map)) {
            AppLovinBroadcastManager.b();
        }
    }

    public static boolean sendBroadcastWithAdObject(String string2, Object object) {
        HashMap hashMap = new HashMap(1);
        hashMap.put((Object)"ad", object);
        return AppLovinBroadcastManager.sendBroadcast(new Intent(string2), (Map<String, Object>)hashMap);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void unregisterReceiver(Receiver receiver) {
        Map<Receiver, ArrayList<b>> map;
        Map<Receiver, ArrayList<b>> map2 = map = a;
        synchronized (map2) {
            List list = (List)map.remove((Object)receiver);
            if (list == null) {
                return;
            }
            Iterator iterator = list.iterator();
            block3 : while (iterator.hasNext()) {
                b b2 = (b)iterator.next();
                b2.d = true;
                Iterator iterator2 = b2.a.actionsIterator();
                do {
                    if (!iterator2.hasNext()) continue block3;
                    String string2 = (String)iterator2.next();
                    List list2 = (List)b.get((Object)string2);
                    if (list2 == null) continue;
                    Iterator iterator3 = list2.iterator();
                    while (iterator3.hasNext()) {
                        if (((b)iterator3.next()).b != receiver) continue;
                        b2.d = true;
                        iterator3.remove();
                    }
                    if (list2.size() > 0) continue;
                    b.remove((Object)string2);
                } while (true);
                break;
            }
            return;
        }
    }

    public static interface Receiver {
        public void onReceive(Intent var1, Map<String, Object> var2);
    }

    private static class a {
        final Intent a;
        final Map<String, Object> b;
        final List<b> c;

        a(Intent intent, Map<String, Object> map, List<b> list) {
            this.a = intent;
            this.b = map;
            this.c = list;
        }
    }

    private static class b {
        final IntentFilter a;
        final Receiver b;
        boolean c;
        boolean d;

        b(IntentFilter intentFilter, Receiver receiver) {
            this.a = intentFilter;
            this.b = receiver;
        }
    }

}


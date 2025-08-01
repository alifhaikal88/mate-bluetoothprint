/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  android.os.StrictMode
 *  android.os.StrictMode$ThreadPolicy
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.c.d
 *  com.applovin.impl.sdk.e.ac
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.r$b
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.w
 *  java.lang.Boolean
 *  java.lang.Class
 *  java.lang.Double
 *  java.lang.Float
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Set
 */
package com.applovin.impl.sdk.c;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.c.d;
import com.applovin.impl.sdk.e.ac;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import java.util.Set;

public final class e {
    private static o a;
    private static SharedPreferences b;
    private final SharedPreferences c;

    public e(o o2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("com.applovin.sdk.preferences.");
        stringBuilder.append(o2.ax());
        String string = stringBuilder.toString();
        this.c = o.au().getSharedPreferences(string, 0);
        if (!o2.e()) {
            a = o2;
        }
    }

    private static SharedPreferences a(Context context) {
        if (b == null) {
            b = context.getSharedPreferences("com.applovin.sdk.shared", 0);
        }
        return b;
    }

    public static <T> T a(String string, T t2, Class class_, SharedPreferences sharedPreferences) {
        return e.a(string, t2, class_, sharedPreferences, true);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static <T> T a(String string, T t2, Class class_, SharedPreferences sharedPreferences, boolean bl) {
        StrictMode.ThreadPolicy threadPolicy;
        block29 : {
            block30 : {
                Object object;
                threadPolicy = StrictMode.allowThreadDiskReads();
                try {
                    void var11_18;
                    if (!sharedPreferences.contains(string)) break block29;
                    if (Boolean.class.equals((Object)class_)) {
                        if (t2 != null) {
                            Boolean bl2 = sharedPreferences.getBoolean(string, ((Boolean)t2).booleanValue());
                        } else {
                            Boolean bl3 = sharedPreferences.getBoolean(string, false);
                        }
                    } else if (Float.class.equals((Object)class_)) {
                        if (t2 != null) {
                            Float f2 = Float.valueOf((float)sharedPreferences.getFloat(string, ((Float)t2).floatValue()));
                        } else {
                            Float f3 = Float.valueOf((float)sharedPreferences.getFloat(string, 0.0f));
                        }
                    } else if (Integer.class.equals((Object)class_)) {
                        if (t2 != null) {
                            int n2 = t2.getClass().equals(Long.class) ? ((Long)t2).intValue() : ((Integer)t2).intValue();
                            Integer n3 = sharedPreferences.getInt(string, n2);
                        } else {
                            Integer n4 = sharedPreferences.getInt(string, 0);
                        }
                    } else if (Long.class.equals((Object)class_)) {
                        if (t2 != null) {
                            long l2 = t2.getClass().equals(Integer.class) ? ((Integer)t2).longValue() : ((Long)t2).longValue();
                            Long l3 = sharedPreferences.getLong(string, l2);
                        } else {
                            Long l4 = sharedPreferences.getLong(string, 0L);
                        }
                    } else if (Double.class.equals((Object)class_)) {
                        if (t2 != null) {
                            Double d2 = Double.longBitsToDouble((long)sharedPreferences.getLong(string, Double.doubleToRawLongBits((double)((Double)t2))));
                        } else {
                            Double d3 = Double.longBitsToDouble((long)sharedPreferences.getLong(string, 0L));
                        }
                    } else if (String.class.equals((Object)class_)) {
                        String string2 = sharedPreferences.getString(string, (String)t2);
                    } else if (Set.class.isAssignableFrom(class_)) {
                        Set set = sharedPreferences.getStringSet(string, (Set)t2);
                    } else {
                        T t3 = t2;
                    }
                    if (var11_18 == null) break block30;
                    object = class_.cast((Object)var11_18);
                }
                catch (Throwable throwable) {
                    if (!bl) return t2;
                    try {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Error getting value for key: ");
                        stringBuilder.append(string);
                        y.c("SharedPreferencesManager", stringBuilder.toString(), throwable);
                        return t2;
                    }
                    finally {
                        StrictMode.setThreadPolicy((StrictMode.ThreadPolicy)threadPolicy);
                    }
                }
                StrictMode.setThreadPolicy((StrictMode.ThreadPolicy)threadPolicy);
                return (T)object;
            }
            StrictMode.setThreadPolicy((StrictMode.ThreadPolicy)threadPolicy);
            return t2;
        }
        StrictMode.setThreadPolicy((StrictMode.ThreadPolicy)threadPolicy);
        return t2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void a(SharedPreferences.Editor editor) {
        try {
            o o2 = a;
            if (o2 != null && ((Boolean)o2.a(b.gl)).booleanValue()) {
                if (!w.b()) {
                    editor.commit();
                    return;
                }
                if (a.G() != null) {
                    a.G().a((com.applovin.impl.sdk.e.d)new ac(a, "commitSharedPreferencesChanges", new Runnable(){

                        public void run() {
                            Editor.this.commit();
                        }
                    }), r.b.c);
                    return;
                }
                editor.apply();
                return;
            }
            editor.apply();
            return;
        }
        catch (Throwable throwable) {
            y.c("SharedPreferencesManager", "Unable to apply changes", throwable);
            return;
        }
    }

    public static <T> void a(d<T> d2, T t2, Context context) {
        e.a(d2.a(), t2, e.a(context), null);
    }

    public static <T> void a(String string, T t2, SharedPreferences sharedPreferences, SharedPreferences.Editor editor) {
        boolean bl = true;
        boolean bl2 = editor != null;
        if (!bl2) {
            editor = sharedPreferences.edit();
        }
        if (t2 != null) {
            if (t2 instanceof Boolean) {
                editor.putBoolean(string, ((Boolean)t2).booleanValue());
            } else if (t2 instanceof Float) {
                editor.putFloat(string, ((Float)t2).floatValue());
            } else if (t2 instanceof Integer) {
                editor.putInt(string, ((Integer)t2).intValue());
            } else if (t2 instanceof Long) {
                editor.putLong(string, ((Long)t2).longValue());
            } else if (t2 instanceof Double) {
                editor.putLong(string, Double.doubleToRawLongBits((double)((Double)t2)));
            } else if (t2 instanceof String) {
                editor.putString(string, (String)t2);
            } else if (t2 instanceof Set) {
                editor.putStringSet(string, (Set)t2);
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to put default value of invalid type: ");
                stringBuilder.append(t2);
                y.j("SharedPreferencesManager", stringBuilder.toString());
                bl = false;
            }
        } else {
            editor.remove(string);
        }
        if (bl && !bl2) {
            e.a(editor);
        }
    }

    public static <T> T b(d<T> d2, T t2, Context context) {
        return e.a(d2.a(), t2, d2.b(), e.a(context));
    }

    public void a(SharedPreferences sharedPreferences) {
        e.a(sharedPreferences.edit().clear());
    }

    public <T> void a(d<T> d2) {
        e.a(this.c.edit().remove(d2.a()));
    }

    public <T> void a(d<T> d2, T t2) {
        this.a(d2, t2, this.c);
    }

    public <T> void a(d<T> d2, T t2, SharedPreferences sharedPreferences) {
        this.a(d2.a(), t2, sharedPreferences);
    }

    public <T> void a(String string, T t2, SharedPreferences.Editor editor) {
        e.a(string, t2, null, editor);
    }

    public <T> void a(String string, T t2, SharedPreferences sharedPreferences) {
        e.a(string, t2, sharedPreferences, null);
    }

    public <T> T b(d<T> d2, T t2) {
        return this.b(d2, t2, this.c);
    }

    public <T> T b(d<T> d2, T t2, SharedPreferences sharedPreferences) {
        return e.a(d2.a(), t2, d2.b(), sharedPreferences);
    }

}


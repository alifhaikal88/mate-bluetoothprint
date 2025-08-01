/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.vungle.ads.internal.persistence.FilePreferences$
 *  com.vungle.ads.internal.persistence.FilePreferences$$ExternalSyntheticLambda0
 *  com.vungle.ads.internal.util.CollectionsConcurrencyUtil
 *  com.vungle.ads.internal.util.PathProvider
 *  java.io.File
 *  java.io.Serializable
 *  java.lang.Boolean
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.Map
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.Executor
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 */
package com.vungle.ads.internal.persistence;

import com.vungle.ads.internal.persistence.FilePreferences$;
import com.vungle.ads.internal.util.CollectionsConcurrencyUtil;
import com.vungle.ads.internal.util.FileUtility;
import com.vungle.ads.internal.util.PathProvider;
import java.io.File;
import java.io.Serializable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(d1={"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0006\u0010\f\u001a\u00020\rJ\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\u0011J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000fJ\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0014J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u000bJ\u0016\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bJ6\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u0019j\b\u0012\u0004\u0012\u00020\u000b`\u001a2\u0006\u0010\u0010\u001a\u00020\u000b2\u0016\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u0019j\b\u0012\u0004\u0012\u00020\u000b`\u001aJ\u0016\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000fJ\u0016\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u0014J\u0016\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u0016J\u0016\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000bJ*\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000b2\u001a\u0010\u001c\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0019j\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\u001aJ\u000e\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000bR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2={"Lcom/vungle/ads/internal/persistence/FilePreferences;", "", "ioExecutor", "Ljava/util/concurrent/Executor;", "pathProvider", "Lcom/vungle/ads/internal/util/PathProvider;", "(Ljava/util/concurrent/Executor;Lcom/vungle/ads/internal/util/PathProvider;)V", "file", "Ljava/io/File;", "values", "Ljava/util/concurrent/ConcurrentHashMap;", "", "apply", "", "getBoolean", "", "key", "(Ljava/lang/String;)Ljava/lang/Boolean;", "defaultValue", "getInt", "", "getLong", "", "getString", "getStringSet", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "put", "value", "remove", "Companion", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class FilePreferences {
    public static final Companion Companion = new Companion(null);
    private static final String FILENAME = "settings_vungle";
    private final File file;
    private final Executor ioExecutor;
    private final PathProvider pathProvider;
    private final ConcurrentHashMap<String, Object> values;

    public static /* synthetic */ void $r8$lambda$zFnRU3dlQ-egHZHMj1Y3JlGrqyA(FilePreferences filePreferences, Serializable serializable) {
        FilePreferences.apply$lambda-0(filePreferences, serializable);
    }

    public FilePreferences(Executor executor, PathProvider pathProvider) {
        ConcurrentHashMap concurrentHashMap;
        File file;
        Intrinsics.checkNotNullParameter((Object)executor, (String)"ioExecutor");
        Intrinsics.checkNotNullParameter((Object)pathProvider, (String)"pathProvider");
        this.ioExecutor = executor;
        this.pathProvider = pathProvider;
        this.file = file = new File(pathProvider.getSharedPrefsDir(), FILENAME);
        this.values = concurrentHashMap = new ConcurrentHashMap();
        Object t = FileUtility.readSerializable(file);
        if (t instanceof HashMap) {
            concurrentHashMap.putAll((Map)((HashMap)t));
        }
    }

    private static final void apply$lambda-0(FilePreferences filePreferences, Serializable serializable) {
        Intrinsics.checkNotNullParameter((Object)filePreferences, (String)"this$0");
        Intrinsics.checkNotNullParameter((Object)serializable, (String)"$serializable");
        FileUtility.writeSerializable(filePreferences.file, serializable);
    }

    public final void apply() {
        Serializable serializable = (Serializable)new HashMap((Map)this.values);
        this.ioExecutor.execute((Runnable)new $ExternalSyntheticLambda0(this, serializable));
    }

    public final Boolean getBoolean(String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"key");
        Object object = this.values.get((Object)string);
        if (object instanceof Boolean) {
            return (Boolean)object;
        }
        return null;
    }

    public final boolean getBoolean(String string, boolean bl) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"key");
        Object object = this.values.get((Object)string);
        if (object instanceof Boolean) {
            bl = (Boolean)object;
        }
        return bl;
    }

    public final int getInt(String string, int n) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"key");
        Object object = this.values.get((Object)string);
        if (object instanceof Integer) {
            n = ((Number)object).intValue();
        }
        return n;
    }

    public final long getLong(String string, long l) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"key");
        Object object = this.values.get((Object)string);
        if (object instanceof Long) {
            l = ((Number)object).longValue();
        }
        return l;
    }

    public final String getString(String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"key");
        Object object = this.values.get((Object)string);
        if (object instanceof String) {
            return (String)object;
        }
        return null;
    }

    public final String getString(String string, String string2) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"key");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"defaultValue");
        Object object = this.values.get((Object)string);
        if (object instanceof String) {
            string2 = (String)object;
        }
        return string2;
    }

    public final HashSet<String> getStringSet(String string, HashSet<String> hashSet) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"key");
        Intrinsics.checkNotNullParameter(hashSet, (String)"defaultValue");
        Object object = this.values.get((Object)string);
        if (object instanceof HashSet) {
            hashSet = CollectionsConcurrencyUtil.getNewHashSet((HashSet)((HashSet)object));
        }
        return hashSet;
    }

    public final FilePreferences put(String string, int n) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"key");
        Integer n2 = n;
        ((Map)this.values).put((Object)string, (Object)n2);
        return this;
    }

    public final FilePreferences put(String string, long l) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"key");
        Long l2 = l;
        ((Map)this.values).put((Object)string, (Object)l2);
        return this;
    }

    public final FilePreferences put(String string, String string2) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"key");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"value");
        ((Map)this.values).put((Object)string, (Object)string2);
        return this;
    }

    public final FilePreferences put(String string, HashSet<String> hashSet) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"key");
        ((Map)this.values).put((Object)string, (Object)CollectionsConcurrencyUtil.getNewHashSet(hashSet));
        return this;
    }

    public final FilePreferences put(String string, boolean bl) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"key");
        Boolean bl2 = bl;
        ((Map)this.values).put((Object)string, (Object)bl2);
        return this;
    }

    public final FilePreferences remove(String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"key");
        if (this.values.containsKey((Object)string)) {
            this.values.remove((Object)string);
        }
        return this;
    }

    @Metadata(d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u00020\u00048\u0006X\u0087D\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2={"Lcom/vungle/ads/internal/persistence/FilePreferences$Companion;", "", "()V", "FILENAME", "", "getFILENAME$annotations", "getFILENAME", "()Ljava/lang/String;", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getFILENAME$annotations() {
        }

        public final String getFILENAME() {
            return FILENAME;
        }
    }

}


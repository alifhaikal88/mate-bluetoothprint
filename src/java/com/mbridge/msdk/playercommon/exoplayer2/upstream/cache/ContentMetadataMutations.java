/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 */
package com.mbridge.msdk.playercommon.exoplayer2.upstream.cache;

import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ContentMetadataMutations {
    private final Map<String, Object> editedValues = new HashMap();
    private final List<String> removedValues = new ArrayList();

    private ContentMetadataMutations checkAndSet(String string, Object object) {
        this.editedValues.put(Assertions.checkNotNull((Object)string), Assertions.checkNotNull((Object)object));
        this.removedValues.remove((Object)string);
        return this;
    }

    public Map<String, Object> getEditedValues() {
        HashMap hashMap = new HashMap(this.editedValues);
        for (Map.Entry entry : hashMap.entrySet()) {
            Object object = entry.getValue();
            if (!(object instanceof byte[])) continue;
            byte[] arrby = (byte[])object;
            entry.setValue((Object)Arrays.copyOf((byte[])arrby, (int)arrby.length));
        }
        return Collections.unmodifiableMap((Map)hashMap);
    }

    public List<String> getRemovedValues() {
        return Collections.unmodifiableList((List)new ArrayList(this.removedValues));
    }

    public ContentMetadataMutations remove(String string) {
        this.removedValues.add((Object)string);
        this.editedValues.remove((Object)string);
        return this;
    }

    public ContentMetadataMutations set(String string, long l2) {
        return this.checkAndSet(string, l2);
    }

    public ContentMetadataMutations set(String string, String string2) {
        return this.checkAndSet(string, string2);
    }

    public ContentMetadataMutations set(String string, byte[] arrby) {
        return this.checkAndSet(string, Arrays.copyOf((byte[])arrby, (int)arrby.length));
    }
}


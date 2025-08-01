/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadAction
 *  com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadAction$Deserializer
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.io.DataInputStream
 *  java.io.DataOutputStream
 *  java.io.IOException
 *  java.lang.Comparable
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.List
 */
package com.mbridge.msdk.playercommon.exoplayer2.offline;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadAction;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public abstract class SegmentDownloadAction<K extends Comparable<K>>
extends DownloadAction {
    public final List<K> keys;

    protected SegmentDownloadAction(String string, int n2, Uri uri, boolean bl, byte[] arrby, List<K> list) {
        super(string, n2, uri, bl, arrby);
        if (bl) {
            Assertions.checkArgument((boolean)list.isEmpty());
            this.keys = Collections.emptyList();
            return;
        }
        ArrayList arrayList = new ArrayList(list);
        Collections.sort((List)arrayList);
        this.keys = Collections.unmodifiableList((List)arrayList);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!super.equals(object)) {
            return false;
        }
        SegmentDownloadAction segmentDownloadAction = (SegmentDownloadAction)((Object)object);
        return this.keys.equals(segmentDownloadAction.keys);
    }

    public int hashCode() {
        return 31 * super.hashCode() + this.keys.hashCode();
    }

    protected abstract void writeKey(DataOutputStream var1, K var2) throws IOException;

    public final void writeToStream(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeUTF(this.uri.toString());
        dataOutputStream.writeBoolean(this.isRemoveAction);
        dataOutputStream.writeInt(this.data.length);
        dataOutputStream.write(this.data);
        dataOutputStream.writeInt(this.keys.size());
        for (int i2 = 0; i2 < this.keys.size(); ++i2) {
            this.writeKey(dataOutputStream, (K)((Comparable)this.keys.get(i2)));
        }
    }

    protected static abstract class SegmentDownloadActionDeserializer<K>
    extends DownloadAction.Deserializer {
        public SegmentDownloadActionDeserializer(String string, int n2) {
            super(string, n2);
        }

        protected abstract DownloadAction createDownloadAction(Uri var1, boolean var2, byte[] var3, List<K> var4);

        public final DownloadAction readFromStream(int n2, DataInputStream dataInputStream) throws IOException {
            Uri uri = Uri.parse((String)dataInputStream.readUTF());
            boolean bl = dataInputStream.readBoolean();
            byte[] arrby = new byte[dataInputStream.readInt()];
            dataInputStream.readFully(arrby);
            int n3 = dataInputStream.readInt();
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < n3; ++i2) {
                arrayList.add(this.readKey(dataInputStream));
            }
            return this.createDownloadAction(uri, bl, arrby, (List<K>)arrayList);
        }

        protected abstract K readKey(DataInputStream var1) throws IOException;
    }

}


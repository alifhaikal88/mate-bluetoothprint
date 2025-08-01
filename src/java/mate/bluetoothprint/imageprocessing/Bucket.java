/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.Serializable
 *  java.lang.Object
 *  java.lang.String
 */
package mate.bluetoothprint.imageprocessing;

import java.io.Serializable;

public class Bucket
implements Serializable {
    private String bucket;
    private String bucketId;
    private long id;
    private String name;
    private String path;
    private boolean selected;
    public boolean toUpdate;

    public Bucket(long l2, String string2, String string3, String string4, String string5, boolean bl) {
        this.id = l2;
        this.name = string2;
        this.bucketId = string3;
        this.bucket = string4;
        this.path = string5;
        this.selected = bl;
    }

    public String getBucket() {
        return this.bucket;
    }

    public String getBucketId() {
        return this.bucketId;
    }

    public long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getPath() {
        return this.path;
    }

    public boolean getSelected() {
        return this.selected;
    }

    public boolean getToUpdate() {
        return this.toUpdate;
    }

    public void setSelected(boolean bl) {
        this.selected = bl;
    }

    public void setToUpdate() {
        this.toUpdate = true;
    }
}


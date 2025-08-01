/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package mate.bluetoothprint.model;

public class TextOCR {
    public int align = 0;
    public int firstJoinyLeft = 0;
    public int firstJoinyRight = 0;
    public String groupId = "";
    public boolean isSecondaryContent = false;
    public int joinyCount = 0;
    public int lastTopDifference = 0;
    public int left;
    public String line;
    public int right;
    public int topMax;
    public int topMin;

    public TextOCR(String string2) {
        this.line = string2;
    }

    public void incrementJoinyCount() {
        this.joinyCount = 1 + this.joinyCount;
    }

    public void incrementJoinyCount(int n2, int n3) {
        this.firstJoinyLeft = n2;
        this.firstJoinyRight = n3;
        this.joinyCount = 1 + this.joinyCount;
    }

    public void joinGroup(String string2) {
        this.isSecondaryContent = true;
        this.groupId = string2;
    }

    public void setAlign(int n2) {
        this.align = n2;
    }

    public void setGroupId(String string2) {
        this.groupId = string2;
    }

    public void setLastTopDifference(int n2) {
        this.lastTopDifference = n2;
    }

    public void setParams(int n2, int n3, int n4, int n5) {
        this.topMin = n2;
        this.topMax = n3;
        this.left = n4;
        this.right = n5;
    }
}


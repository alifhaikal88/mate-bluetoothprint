/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.Float
 *  java.lang.Object
 *  java.util.Arrays
 */
package com.bytedance.sdk.component.adexpress.dynamic.b;

import java.util.Arrays;

public class i {
    public float a;
    public float b;

    public i(float f2, float f3) {
        this.a = f2;
        this.b = f3;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            i i2 = (i)object;
            return Float.compare((float)i2.a, (float)this.a) == 0 && Float.compare((float)i2.b, (float)this.b) == 0;
        }
        return false;
    }

    public int hashCode() {
        Object[] arrobject = new Object[]{Float.valueOf((float)this.a), Float.valueOf((float)this.b)};
        return Arrays.hashCode((Object[])arrobject);
    }
}


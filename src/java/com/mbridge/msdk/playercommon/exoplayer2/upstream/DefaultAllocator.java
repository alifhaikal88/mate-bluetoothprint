/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.lang.IllegalArgumentException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.Arrays
 */
package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocation;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.Arrays;

public final class DefaultAllocator
implements Allocator {
    private static final int AVAILABLE_EXTRA_CAPACITY = 100;
    private int allocatedCount;
    private Allocation[] availableAllocations;
    private int availableCount;
    private final int individualAllocationSize;
    private final byte[] initialAllocationBlock;
    private final Allocation[] singleAllocationReleaseHolder;
    private int targetBufferSize;
    private final boolean trimOnReset;

    public DefaultAllocator(boolean bl, int n2) {
        this(bl, n2, 0);
    }

    public DefaultAllocator(boolean bl, int n2, int n3) {
        boolean bl2 = n2 > 0;
        Assertions.checkArgument((boolean)bl2);
        boolean bl3 = n3 >= 0;
        Assertions.checkArgument((boolean)bl3);
        this.trimOnReset = bl;
        this.individualAllocationSize = n2;
        this.availableCount = n3;
        this.availableAllocations = new Allocation[n3 + 100];
        if (n3 > 0) {
            this.initialAllocationBlock = new byte[n3 * n2];
            for (int i2 = 0; i2 < n3; ++i2) {
                int n4 = i2 * n2;
                this.availableAllocations[i2] = new Allocation(this.initialAllocationBlock, n4);
            }
        } else {
            this.initialAllocationBlock = null;
        }
        this.singleAllocationReleaseHolder = new Allocation[1];
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final Allocation allocate() {
        DefaultAllocator defaultAllocator = this;
        synchronized (defaultAllocator) {
            this.allocatedCount = 1 + this.allocatedCount;
            int n2 = this.availableCount;
            if (n2 <= 0) return new Allocation(new byte[this.individualAllocationSize], 0);
            Allocation[] arrallocation = this.availableAllocations;
            int n3 = n2 - 1;
            this.availableCount = n3;
            Allocation allocation = arrallocation[n3];
            arrallocation[n3] = null;
            return allocation;
        }
    }

    public final int getIndividualAllocationLength() {
        return this.individualAllocationSize;
    }

    public final int getTotalBytesAllocated() {
        DefaultAllocator defaultAllocator = this;
        synchronized (defaultAllocator) {
            int n2 = this.allocatedCount;
            int n3 = this.individualAllocationSize;
            int n4 = n2 * n3;
            return n4;
        }
    }

    public final void release(Allocation allocation) {
        DefaultAllocator defaultAllocator = this;
        synchronized (defaultAllocator) {
            Allocation[] arrallocation = this.singleAllocationReleaseHolder;
            arrallocation[0] = allocation;
            this.release(arrallocation);
            return;
        }
    }

    public final void release(Allocation[] arrallocation) {
        DefaultAllocator defaultAllocator = this;
        synchronized (defaultAllocator) {
            int n2 = this.availableCount;
            int n3 = n2 + arrallocation.length;
            Object[] arrobject = this.availableAllocations;
            if (n3 >= arrobject.length) {
                this.availableAllocations = (Allocation[])Arrays.copyOf((Object[])arrobject, (int)Math.max((int)(2 * arrobject.length), (int)(n2 + arrallocation.length)));
            }
            int n4 = arrallocation.length;
            for (int i2 = 0; i2 < n4; ++i2) {
                Allocation allocation = arrallocation[i2];
                if (allocation.data != this.initialAllocationBlock && allocation.data.length != this.individualAllocationSize) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unexpected allocation: ");
                    stringBuilder.append(System.identityHashCode((Object)allocation.data));
                    stringBuilder.append(", ");
                    stringBuilder.append(System.identityHashCode((Object)this.initialAllocationBlock));
                    stringBuilder.append(", ");
                    stringBuilder.append(allocation.data.length);
                    stringBuilder.append(", ");
                    stringBuilder.append(this.individualAllocationSize);
                    throw new IllegalArgumentException(stringBuilder.toString());
                }
                Allocation[] arrallocation2 = this.availableAllocations;
                int n5 = this.availableCount;
                this.availableCount = n5 + 1;
                arrallocation2[n5] = allocation;
            }
            try {
                this.allocatedCount -= arrallocation.length;
                this.notifyAll();
                return;
            }
            catch (Throwable throwable) {
                throw throwable;
            }
        }
    }

    public final void reset() {
        DefaultAllocator defaultAllocator = this;
        synchronized (defaultAllocator) {
            if (this.trimOnReset) {
                this.setTargetBufferSize(0);
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void setTargetBufferSize(int n2) {
        DefaultAllocator defaultAllocator = this;
        synchronized (defaultAllocator) {
            boolean bl = n2 < this.targetBufferSize;
            this.targetBufferSize = n2;
            if (bl) {
                this.trim();
            }
            return;
        }
    }

    public final void trim() {
        DefaultAllocator defaultAllocator = this;
        synchronized (defaultAllocator) {
            int n2;
            block14 : {
                int n3;
                int n4;
                block13 : {
                    int n5 = Util.ceilDivide(this.targetBufferSize, this.individualAllocationSize) - this.allocatedCount;
                    n4 = 0;
                    n2 = Math.max((int)0, (int)n5);
                    n3 = this.availableCount;
                    if (n2 < n3) break block13;
                    return;
                }
                if (this.initialAllocationBlock == null) break block14;
                int n6 = n3 - 1;
                while (n4 <= n6) {
                    Allocation allocation;
                    Allocation allocation2;
                    block16 : {
                        block15 : {
                            allocation2 = this.availableAllocations[n4];
                            if (allocation2.data != this.initialAllocationBlock) break block15;
                            ++n4;
                            continue;
                        }
                        allocation = this.availableAllocations[n6];
                        if (allocation.data == this.initialAllocationBlock) break block16;
                        --n6;
                        continue;
                    }
                    Allocation[] arrallocation = this.availableAllocations;
                    int n7 = n4 + 1;
                    arrallocation[n4] = allocation;
                    int n8 = n6 - 1;
                    arrallocation[n6] = allocation2;
                    n6 = n8;
                    n4 = n7;
                }
                try {
                    n2 = Math.max((int)n2, (int)n4);
                    int n9 = this.availableCount;
                    if (n2 < n9) break block14;
                }
                catch (Throwable throwable) {}
                {
                    throw throwable;
                }
                return;
            }
            Arrays.fill((Object[])this.availableAllocations, (int)n2, (int)this.availableCount, null);
            this.availableCount = n2;
            return;
        }
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.decoder.Decoder
 *  com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderInputBuffer
 *  com.mbridge.msdk.playercommon.exoplayer2.decoder.OutputBuffer
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.lang.Exception
 *  java.lang.IllegalStateException
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.OutOfMemoryError
 *  java.lang.RuntimeException
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.ArrayDeque
 */
package com.mbridge.msdk.playercommon.exoplayer2.decoder;

import com.mbridge.msdk.playercommon.exoplayer2.decoder.Decoder;
import com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderInputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.decoder.OutputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.util.ArrayDeque;

public abstract class SimpleDecoder<I extends DecoderInputBuffer, O extends OutputBuffer, E extends Exception>
implements Decoder<I, O, E> {
    private int availableInputBufferCount;
    private final I[] availableInputBuffers;
    private int availableOutputBufferCount;
    private final O[] availableOutputBuffers;
    private final Thread decodeThread;
    private I dequeuedInputBuffer;
    private E exception;
    private boolean flushed;
    private final Object lock = new Object();
    private final ArrayDeque<I> queuedInputBuffers = new ArrayDeque();
    private final ArrayDeque<O> queuedOutputBuffers = new ArrayDeque();
    private boolean released;
    private int skippedOutputBufferCount;

    protected SimpleDecoder(I[] arrI, O[] arrO) {
        Thread thread;
        this.availableInputBuffers = arrI;
        this.availableInputBufferCount = arrI.length;
        int n2 = 0;
        for (int i2 = 0; i2 < this.availableInputBufferCount; ++i2) {
            this.availableInputBuffers[i2] = this.createInputBuffer();
        }
        this.availableOutputBuffers = arrO;
        this.availableOutputBufferCount = arrO.length;
        while (n2 < this.availableOutputBufferCount) {
            this.availableOutputBuffers[n2] = this.createOutputBuffer();
            ++n2;
        }
        this.decodeThread = thread = new Thread(){

            public void run() {
                SimpleDecoder.this.run();
            }
        };
        thread.start();
    }

    private boolean canDecodeBuffer() {
        return !this.queuedInputBuffers.isEmpty() && this.availableOutputBufferCount > 0;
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
    private boolean decode() throws InterruptedException {
        int n2;
        Object object2;
        Object object;
        Object object3 = object = this.lock;
        // MONITORENTER : object3
        while (!this.released && !this.canDecodeBuffer()) {
            this.lock.wait();
        }
        if (this.released) {
            // MONITOREXIT : object3
            return false;
        }
        DecoderInputBuffer decoderInputBuffer = (DecoderInputBuffer)this.queuedInputBuffers.removeFirst();
        O[] arrO = this.availableOutputBuffers;
        this.availableOutputBufferCount = n2 = this.availableOutputBufferCount - 1;
        O o = arrO[n2];
        boolean bl = this.flushed;
        this.flushed = false;
        // MONITOREXIT : object3
        {
            catch (Throwable throwable) {}
            {
                // MONITOREXIT : object3
                throw throwable;
            }
        }
        if (decoderInputBuffer.isEndOfStream()) {
            o.addFlag(4);
        } else {
            if (decoderInputBuffer.isDecodeOnly()) {
                o.addFlag(Integer.MIN_VALUE);
            }
            try {
                this.exception = this.decode((I)decoderInputBuffer, o, bl);
            }
            catch (OutOfMemoryError outOfMemoryError) {
                this.exception = this.createUnexpectedDecodeException(outOfMemoryError);
            }
            catch (RuntimeException runtimeException) {
                this.exception = this.createUnexpectedDecodeException(runtimeException);
            }
            if (this.exception != null) {
                Object object4;
                Object object5 = object4 = this.lock;
                // MONITORENTER : object5
                // MONITOREXIT : object5
                return false;
            }
        }
        Object object6 = object2 = this.lock;
        // MONITORENTER : object6
        if (this.flushed) {
            this.releaseOutputBufferInternal(o);
        } else if (o.isDecodeOnly()) {
            this.skippedOutputBufferCount = 1 + this.skippedOutputBufferCount;
            this.releaseOutputBufferInternal(o);
        } else {
            ((OutputBuffer)o).skippedOutputBufferCount = this.skippedOutputBufferCount;
            this.skippedOutputBufferCount = 0;
            this.queuedOutputBuffers.addLast(o);
        }
        this.releaseInputBufferInternal((I)decoderInputBuffer);
        // MONITOREXIT : object6
        return true;
    }

    private void maybeNotifyDecodeLoop() {
        if (this.canDecodeBuffer()) {
            this.lock.notify();
        }
    }

    private void maybeThrowException() throws Exception {
        E e2 = this.exception;
        if (e2 == null) {
            return;
        }
        throw e2;
    }

    private void releaseInputBufferInternal(I i2) {
        i2.clear();
        I[] arrI = this.availableInputBuffers;
        int n2 = this.availableInputBufferCount;
        this.availableInputBufferCount = n2 + 1;
        arrI[n2] = i2;
    }

    private void releaseOutputBufferInternal(O o) {
        o.clear();
        O[] arrO = this.availableOutputBuffers;
        int n2 = this.availableOutputBufferCount;
        this.availableOutputBufferCount = n2 + 1;
        arrO[n2] = o;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void run() {
        try {
            do {
                boolean bl = this.decode();
                if (!bl) return;
            } while (true);
        }
        catch (InterruptedException interruptedException) {
            IllegalStateException illegalStateException = new IllegalStateException((Throwable)interruptedException);
            throw illegalStateException;
        }
    }

    protected abstract I createInputBuffer();

    protected abstract O createOutputBuffer();

    protected abstract E createUnexpectedDecodeException(Throwable var1);

    protected abstract E decode(I var1, O var2, boolean var3);

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final I dequeueInputBuffer() throws Exception {
        Object object;
        Object object2 = object = this.lock;
        synchronized (object2) {
            I i2;
            this.maybeThrowException();
            boolean bl = this.dequeuedInputBuffer == null;
            Assertions.checkState((boolean)bl);
            int n2 = this.availableInputBufferCount;
            if (n2 == 0) {
                i2 = null;
            } else {
                int n3;
                I[] arrI = this.availableInputBuffers;
                this.availableInputBufferCount = n3 = n2 - 1;
                i2 = arrI[n3];
            }
            this.dequeuedInputBuffer = i2;
            return i2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final O dequeueOutputBuffer() throws Exception {
        Object object;
        Object object2 = object = this.lock;
        synchronized (object2) {
            this.maybeThrowException();
            if (this.queuedOutputBuffers.isEmpty()) {
                return null;
            }
            OutputBuffer outputBuffer = (OutputBuffer)this.queuedOutputBuffers.removeFirst();
            return (O)outputBuffer;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void flush() {
        Object object;
        Object object2 = object = this.lock;
        synchronized (object2) {
            this.flushed = true;
            this.skippedOutputBufferCount = 0;
            I i2 = this.dequeuedInputBuffer;
            if (i2 != null) {
                this.releaseInputBufferInternal(i2);
                this.dequeuedInputBuffer = null;
            }
            do {
                if (this.queuedInputBuffers.isEmpty()) {
                    while (!this.queuedOutputBuffers.isEmpty()) {
                        this.releaseOutputBufferInternal((O)((OutputBuffer)this.queuedOutputBuffers.removeFirst()));
                    }
                    return;
                }
                this.releaseInputBufferInternal((I)((DecoderInputBuffer)this.queuedInputBuffers.removeFirst()));
            } while (true);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void queueInputBuffer(I i2) throws Exception {
        Object object;
        Object object2 = object = this.lock;
        synchronized (object2) {
            this.maybeThrowException();
            boolean bl = i2 == this.dequeuedInputBuffer;
            Assertions.checkArgument((boolean)bl);
            this.queuedInputBuffers.addLast(i2);
            this.maybeNotifyDecodeLoop();
            this.dequeuedInputBuffer = null;
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void release() {
        Object object;
        Object object2 = object = this.lock;
        synchronized (object2) {
            this.released = true;
            this.lock.notify();
        }
        try {
            this.decodeThread.join();
            return;
        }
        catch (InterruptedException interruptedException) {
            Thread.currentThread().interrupt();
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected void releaseOutputBuffer(O o) {
        Object object;
        Object object2 = object = this.lock;
        synchronized (object2) {
            this.releaseOutputBufferInternal(o);
            this.maybeNotifyDecodeLoop();
            return;
        }
    }

    protected final void setInitialInputBufferSize(int n2) {
        int n3 = this.availableInputBufferCount;
        int n4 = this.availableInputBuffers.length;
        boolean bl = n3 == n4;
        Assertions.checkState((boolean)bl);
        I[] arrI = this.availableInputBuffers;
        int n5 = arrI.length;
        for (int i2 = 0; i2 < n5; ++i2) {
            arrI[i2].ensureSpaceForWrite(n2);
        }
    }

}


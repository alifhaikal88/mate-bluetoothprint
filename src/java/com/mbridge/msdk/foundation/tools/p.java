/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.concurrent.Executor
 */
package com.mbridge.msdk.foundation.tools;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.n;
import java.util.concurrent.Executor;

public final class p
implements Executor {
    private Runnable a;
    private Runnable b;

    private Runnable a(final Runnable runnable) {
        return new Runnable(){

            /*
             * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
             * Unable to fully structure code
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             * Lifted jumps to return sites
             */
            public final void run() {
                runnable.run();
lbl3: // 3 sources:
                do {
                    p.a(p.this);
                    return;
                    break;
                } while (true);
                {
                    catch (Throwable var2_1) {
                    }
                    catch (Exception var1_2) {}
                    {
                        if (!MBridgeConstans.DEBUG) ** GOTO lbl3
                        aa.d("LimitExecutor", var1_2.getMessage());
                        ** continue;
                    }
                }
                p.a(p.this);
                throw var2_1;
            }
        };
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a() {
        p p2 = this;
        synchronized (p2) {
            Runnable runnable;
            this.a = runnable = this.b;
            this.b = null;
            if (runnable != null) {
                n.a().execute(this.a);
            }
            return;
        }
    }

    static /* synthetic */ void a(p p2) {
        p2.a();
    }

    public final void execute(Runnable runnable) {
        p p2 = this;
        synchronized (p2) {
            if (this.a == null) {
                this.a = this.a(runnable);
                n.a().execute(this.a);
            } else if (this.b == null) {
                this.b = this.a(runnable);
            }
            return;
        }
    }

}


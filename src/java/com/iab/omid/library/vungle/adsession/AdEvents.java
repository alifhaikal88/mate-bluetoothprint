/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.iab.omid.library.vungle.adsession.a
 *  com.iab.omid.library.vungle.adsession.media.VastProperties
 *  com.iab.omid.library.vungle.publisher.AdSessionStatePublisher
 *  com.iab.omid.library.vungle.utils.g
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.iab.omid.library.vungle.adsession;

import com.iab.omid.library.vungle.adsession.AdSession;
import com.iab.omid.library.vungle.adsession.a;
import com.iab.omid.library.vungle.adsession.media.VastProperties;
import com.iab.omid.library.vungle.publisher.AdSessionStatePublisher;
import com.iab.omid.library.vungle.utils.g;
import org.json.JSONObject;

public final class AdEvents {
    private final a adSession;

    private AdEvents(a a2) {
        this.adSession = a2;
    }

    public static AdEvents createAdEvents(AdSession adSession) {
        a a2 = (a)adSession;
        g.a((Object)adSession, (String)"AdSession is null");
        g.g((a)a2);
        g.b((a)a2);
        AdEvents adEvents = new AdEvents(a2);
        a2.getAdSessionStatePublisher().a(adEvents);
        return adEvents;
    }

    /*
     * Exception decompiling
     */
    public void impressionOccurred() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl15.1 : ALOAD_0 : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    public void loaded() {
        g.a((a)this.adSession);
        g.e((a)this.adSession);
        this.adSession.l();
    }

    public void loaded(VastProperties vastProperties) {
        g.a((Object)vastProperties, (String)"VastProperties is null");
        g.a((a)this.adSession);
        g.e((a)this.adSession);
        this.adSession.a(vastProperties.a());
    }
}


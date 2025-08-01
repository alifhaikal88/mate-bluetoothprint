/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.scar.adapter.common.GMAEvent
 *  com.unity3d.services.core.webview.WebViewApp
 *  com.unity3d.services.core.webview.WebViewEventCategory
 *  java.lang.Class
 *  java.lang.ClassNotFoundException
 *  java.lang.Enum
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.reflect.Method
 *  java.util.HashMap
 *  java.util.Map
 */
package com.unity3d.services.core.reflection;

import com.unity3d.scar.adapter.common.GMAEvent;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.webview.WebViewApp;
import com.unity3d.services.core.webview.WebViewEventCategory;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

public abstract class GenericBridge {
    private final String _className = this.getClassName();
    private final Map<String, Class<?>[]> _functionAndParameters;
    private final Map<String, Method> _methodMap;
    private boolean _methodMapBuilt = false;

    public GenericBridge(Map<String, Class<?>[]> map) {
        this._functionAndParameters = map;
        this._methodMap = new HashMap();
        this.buildMethodMap();
    }

    /*
     * Exception decompiling
     */
    private void buildMethodMap() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl8 : ALOAD_1 : trying to set 1 previously set to 0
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

    private Method getMethod(String string) {
        return (Method)this._methodMap.get((Object)string);
    }

    private /* varargs */ Method getReflectiveMethod(Class<?> class_, String string, Class<?> ... arrclass) {
        try {
            Method method = class_.getDeclaredMethod(string, arrclass);
            return method;
        }
        catch (Exception exception) {
            Object[] arrobject = new Object[2];
            arrobject[0] = string;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(class_.getName());
            stringBuilder.append(" ");
            stringBuilder.append(exception.getLocalizedMessage());
            arrobject[1] = stringBuilder.toString();
            DeviceLog.debug("ERROR: Could not find method %s in %s", arrobject);
            WebViewApp.getCurrentApp().sendEvent((Enum)WebViewEventCategory.GMA, (Enum)GMAEvent.METHOD_ERROR, new Object[0]);
            return null;
        }
    }

    public /* varargs */ <T> T callNonVoidMethod(String string, Object object, Object ... arrobject) {
        Object object2;
        Method method = this.getMethod(string);
        if (method == null) {
            DeviceLog.debug("ERROR: Could not find method %s", string);
            return null;
        }
        try {
            object2 = method.invoke(object, arrobject);
        }
        catch (Exception exception) {
            Object[] arrobject2 = new Object[]{string, exception.getLocalizedMessage()};
            DeviceLog.debug("ERROR: Could not invoke method %s : %s", arrobject2);
            return null;
        }
        return (T)object2;
    }

    public /* varargs */ void callVoidMethod(String string, Object object, Object ... arrobject) {
        Method method = this.getMethod(string);
        if (method == null) {
            DeviceLog.debug("ERROR: Could not find method %s", string);
            return;
        }
        try {
            method.invoke(object, arrobject);
            return;
        }
        catch (Exception exception) {
            Object[] arrobject2 = new Object[]{string, exception.getLocalizedMessage()};
            DeviceLog.debug("ERROR: Could not invoke method %s : %s", arrobject2);
            return;
        }
    }

    public Class<?> classForName() {
        try {
            Class class_ = Class.forName((String)this._className);
            return class_;
        }
        catch (ClassNotFoundException classNotFoundException) {
            Object[] arrobject = new Object[]{this._className, classNotFoundException.getLocalizedMessage()};
            DeviceLog.debug("ERROR: Could not find Class %s %s", arrobject);
            return null;
        }
    }

    public boolean exists() {
        if (this.classForName() == null) {
            Object[] arrobject = new Object[]{this._className};
            DeviceLog.debug("ERROR: Could not find class %s", arrobject);
            return false;
        }
        if (!this._methodMapBuilt) {
            this.buildMethodMap();
        }
        return this._methodMap.size() == this.getFunctionMap().size();
    }

    protected abstract String getClassName();

    public Map<String, Class<?>[]> getFunctionMap() {
        return this._functionAndParameters;
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.ActivityManager
 *  android.app.ActivityManager$ProcessErrorStateInfo
 *  com.apm.insight.i
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.apm.insight.b;

import android.app.ActivityManager;
import com.apm.insight.i;

public class a {
    static String a(ActivityManager.ProcessErrorStateInfo processErrorStateInfo) {
        if (!i.s()) {
            return "|------------- processErrorStateInfo--------------|\ndisable anr info\n\"-----------------------end----------------------------\"";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("|------------- processErrorStateInfo--------------|\n");
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("condition: ");
        stringBuilder2.append(processErrorStateInfo.condition);
        stringBuilder2.append("\n");
        stringBuilder.append(stringBuilder2.toString());
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("processName: ");
        stringBuilder3.append(processErrorStateInfo.processName);
        stringBuilder3.append("\n");
        stringBuilder.append(stringBuilder3.toString());
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append("pid: ");
        stringBuilder4.append(processErrorStateInfo.pid);
        stringBuilder4.append("\n");
        stringBuilder.append(stringBuilder4.toString());
        StringBuilder stringBuilder5 = new StringBuilder();
        stringBuilder5.append("uid: ");
        stringBuilder5.append(processErrorStateInfo.uid);
        stringBuilder5.append("\n");
        stringBuilder.append(stringBuilder5.toString());
        StringBuilder stringBuilder6 = new StringBuilder();
        stringBuilder6.append("tag: ");
        stringBuilder6.append(processErrorStateInfo.tag);
        stringBuilder6.append("\n");
        stringBuilder.append(stringBuilder6.toString());
        StringBuilder stringBuilder7 = new StringBuilder();
        stringBuilder7.append("shortMsg : ");
        stringBuilder7.append(processErrorStateInfo.shortMsg);
        stringBuilder7.append("\n");
        stringBuilder.append(stringBuilder7.toString());
        StringBuilder stringBuilder8 = new StringBuilder();
        stringBuilder8.append("longMsg : ");
        stringBuilder8.append(processErrorStateInfo.longMsg);
        stringBuilder8.append("\n");
        stringBuilder.append(stringBuilder8.toString());
        stringBuilder.append("-----------------------end----------------------------");
        return stringBuilder.toString();
    }

    static boolean a(ActivityManager.ProcessErrorStateInfo processErrorStateInfo, ActivityManager.ProcessErrorStateInfo processErrorStateInfo2) {
        return String.valueOf((int)processErrorStateInfo.condition).equals((Object)String.valueOf((int)processErrorStateInfo2.condition)) && String.valueOf((Object)processErrorStateInfo.processName).equals((Object)String.valueOf((Object)processErrorStateInfo2.processName)) && String.valueOf((int)processErrorStateInfo.pid).equals((Object)String.valueOf((int)processErrorStateInfo2.pid)) && String.valueOf((int)processErrorStateInfo.uid).equals((Object)String.valueOf((int)processErrorStateInfo2.uid)) && String.valueOf((Object)processErrorStateInfo.tag).equals((Object)String.valueOf((Object)processErrorStateInfo2.tag)) && String.valueOf((Object)processErrorStateInfo.shortMsg).equals((Object)String.valueOf((Object)processErrorStateInfo2.shortMsg)) && String.valueOf((Object)processErrorStateInfo.longMsg).equals((Object)String.valueOf((Object)processErrorStateInfo2.longMsg));
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 */
package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

public class FilterWord {
    private String a;
    private String b;
    private boolean c;
    private List<FilterWord> d;

    public FilterWord() {
    }

    public FilterWord(String string, String string2) {
        this.a = string;
        this.b = string2;
    }

    public void addOption(FilterWord filterWord) {
        if (filterWord == null) {
            return;
        }
        if (this.d == null) {
            this.d = new ArrayList();
        }
        this.d.add((Object)filterWord);
    }

    public String getId() {
        return this.a;
    }

    public boolean getIsSelected() {
        return this.c;
    }

    public String getName() {
        return this.b;
    }

    public List<FilterWord> getOptions() {
        return this.d;
    }

    public boolean hasSecondOptions() {
        List<FilterWord> list = this.d;
        return list != null && !list.isEmpty();
    }

    public boolean isValid() {
        return !TextUtils.isEmpty((CharSequence)this.a) && !TextUtils.isEmpty((CharSequence)this.b);
    }

    public void setId(String string) {
        this.a = string;
    }

    public void setIsSelected(boolean bl) {
        this.c = bl;
    }

    public void setName(String string) {
        this.b = string;
    }
}


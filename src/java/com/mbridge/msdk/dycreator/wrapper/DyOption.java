/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  java.io.File
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 */
package com.mbridge.msdk.dycreator.wrapper;

import com.mbridge.msdk.dycreator.listener.DyCountDownListenerWrapper;
import com.mbridge.msdk.dycreator.wrapper.DyAdType;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import java.util.List;

public class DyOption {
    private List<String> a;
    private File b;
    private CampaignEx c;
    private DyAdType d;
    private String e;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private DyCountDownListenerWrapper r;

    public DyOption(Builder builder) {
        this.a = builder.a;
        this.b = builder.b;
        this.c = builder.c;
        this.d = builder.d;
        this.g = builder.e;
        this.e = builder.f;
        this.f = builder.g;
        this.h = builder.h;
        this.j = builder.j;
        this.i = builder.i;
        this.k = builder.k;
        this.l = builder.l;
        this.m = builder.m;
        this.n = builder.n;
        this.o = builder.o;
        this.q = builder.p;
    }

    public String getAdChoiceLink() {
        return this.e;
    }

    public CampaignEx getCampaignEx() {
        return this.c;
    }

    public int getCountDownTime() {
        return this.o;
    }

    public int getCurrentCountDown() {
        return this.p;
    }

    public DyAdType getDyAdType() {
        return this.d;
    }

    public File getFile() {
        return this.b;
    }

    public List<String> getFileDirs() {
        return this.a;
    }

    public int getOrientation() {
        return this.n;
    }

    public int getShakeStrenght() {
        return this.l;
    }

    public int getShakeTime() {
        return this.m;
    }

    public int getTemplateType() {
        return this.q;
    }

    public boolean isApkInfoVisible() {
        return this.j;
    }

    public boolean isCanSkip() {
        return this.g;
    }

    public boolean isClickButtonVisible() {
        return this.h;
    }

    public boolean isClickScreen() {
        return this.f;
    }

    public boolean isLogoVisible() {
        return this.k;
    }

    public boolean isShakeVisible() {
        return this.i;
    }

    public void setDyCountDownListener(int n2) {
        DyCountDownListenerWrapper dyCountDownListenerWrapper = this.r;
        if (dyCountDownListenerWrapper != null) {
            dyCountDownListenerWrapper.getCountDownValue(n2);
        }
        this.p = n2;
    }

    public void setDyCountDownListenerWrapper(DyCountDownListenerWrapper dyCountDownListenerWrapper) {
        this.r = dyCountDownListenerWrapper;
    }

    public static class Builder
    implements IViewOptionBuilder {
        private List<String> a;
        private File b;
        private CampaignEx c;
        private DyAdType d;
        private boolean e;
        private String f;
        private boolean g;
        private boolean h;
        private boolean i;
        private boolean j;
        private boolean k;
        private int l;
        private int m;
        private int n;
        private int o;
        private int p;

        @Override
        public IViewOptionBuilder adChoiceLink(String string2) {
            this.f = string2;
            return this;
        }

        @Override
        public DyOption build() {
            return new DyOption(this);
        }

        @Override
        public IViewOptionBuilder campaignEx(CampaignEx campaignEx) {
            this.c = campaignEx;
            return this;
        }

        @Override
        public IViewOptionBuilder canSkip(boolean bl) {
            this.e = bl;
            return this;
        }

        @Override
        public IViewOptionBuilder countDownTime(int n2) {
            this.o = n2;
            return this;
        }

        @Override
        public IViewOptionBuilder dyAdType(DyAdType dyAdType) {
            this.d = dyAdType;
            return this;
        }

        @Override
        public IViewOptionBuilder file(File file) {
            this.b = file;
            return this;
        }

        @Override
        public IViewOptionBuilder fileDirs(List<String> list) {
            this.a = list;
            return this;
        }

        @Override
        public IViewOptionBuilder isApkInfoVisible(boolean bl) {
            this.j = bl;
            return this;
        }

        @Override
        public IViewOptionBuilder isClickButtonVisible(boolean bl) {
            this.h = bl;
            return this;
        }

        @Override
        public IViewOptionBuilder isLogoVisible(boolean bl) {
            this.k = bl;
            return this;
        }

        @Override
        public IViewOptionBuilder isScreenClick(boolean bl) {
            this.g = bl;
            return this;
        }

        @Override
        public IViewOptionBuilder isShakeVisible(boolean bl) {
            this.i = bl;
            return this;
        }

        @Override
        public IViewOptionBuilder orientation(int n2) {
            this.n = n2;
            return this;
        }

        @Override
        public IViewOptionBuilder shakeStrenght(int n2) {
            this.l = n2;
            return this;
        }

        @Override
        public IViewOptionBuilder shakeTime(int n2) {
            this.m = n2;
            return this;
        }

        @Override
        public IViewOptionBuilder templateType(int n2) {
            this.p = n2;
            return this;
        }
    }

    public static interface IViewOptionBuilder {
        public IViewOptionBuilder adChoiceLink(String var1);

        public DyOption build();

        public IViewOptionBuilder campaignEx(CampaignEx var1);

        public IViewOptionBuilder canSkip(boolean var1);

        public IViewOptionBuilder countDownTime(int var1);

        public IViewOptionBuilder dyAdType(DyAdType var1);

        public IViewOptionBuilder file(File var1);

        public IViewOptionBuilder fileDirs(List<String> var1);

        public IViewOptionBuilder isApkInfoVisible(boolean var1);

        public IViewOptionBuilder isClickButtonVisible(boolean var1);

        public IViewOptionBuilder isLogoVisible(boolean var1);

        public IViewOptionBuilder isScreenClick(boolean var1);

        public IViewOptionBuilder isShakeVisible(boolean var1);

        public IViewOptionBuilder orientation(int var1);

        public IViewOptionBuilder shakeStrenght(int var1);

        public IViewOptionBuilder shakeTime(int var1);

        public IViewOptionBuilder templateType(int var1);
    }

}


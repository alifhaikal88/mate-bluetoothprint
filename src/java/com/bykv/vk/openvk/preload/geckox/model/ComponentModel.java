/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.a.a.c
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 *  java.util.Map
 */
package com.bykv.vk.openvk.preload.geckox.model;

import com.bykv.vk.openvk.preload.a.a.c;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import java.util.List;
import java.util.Map;

public class ComponentModel {
    @c(a="packages")
    private Map<String, List<UpdatePackage>> packages;
    @c(a="universal_strategies")
    private Map<String, b> universalStrategies;

    public Map<String, List<UpdatePackage>> getPackages() {
        return this.packages;
    }

    public Map<String, b> getUniversalStrategies() {
        return this.universalStrategies;
    }

    public static final class a {
        @c(a="c")
        public String a;
        @c(a="clean_type")
        public int b;
        @c(a="version")
        public List<Long> c;
    }

    public static final class b {
        @c(a="specified_clean")
        public List<a> a;
    }

}


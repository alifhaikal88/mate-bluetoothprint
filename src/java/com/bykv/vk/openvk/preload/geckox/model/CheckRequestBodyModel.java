/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.a.a.c
 *  com.bykv.vk.openvk.preload.geckox.model.Common
 *  java.lang.Enum
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 */
package com.bykv.vk.openvk.preload.geckox.model;

import com.bykv.vk.openvk.preload.a.a.c;
import com.bykv.vk.openvk.preload.geckox.model.Common;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CheckRequestBodyModel {
    @c(a="common")
    private Common common;
    @c(a="custom")
    private Map<String, Map<String, Object>> custom;
    @c(a="deployment")
    private Map<String, List<ChannelInfo>> deployment;
    @c(a="deployments")
    private Map<String, Object> deployments;
    @c(a="local")
    private Map<String, Map<String, LocalChannel>> local;

    public void putChannelInfo(String string, List<ChannelInfo> list) {
        if (this.deployment == null) {
            this.deployment = new HashMap();
        }
        this.deployment.put((Object)string, list);
    }

    public void setCommon(Common common) {
        this.common = common;
    }

    public void setCustom(Map<String, Map<String, Object>> map) {
        this.custom = map;
    }

    public void setDeployments(Map<String, Object> map) {
        this.deployments = map;
    }

    public void setLocal(Map<String, Map<String, LocalChannel>> map) {
        this.local = map;
    }

    public static class Channel {
        @c(a="c")
        String channelName;
        @c(a="l_v")
        public String localVersion;

        public Channel(String string) {
            this.channelName = string;
        }
    }

    public static class ChannelInfo {
        @c(a="channel")
        private String channel;
        @c(a="local_version")
        private long localVersion;

        public ChannelInfo(String string, long l2) {
            this.channel = string;
            this.localVersion = l2;
        }
    }

    public static class Channels {
        @c(a="channels")
        public List<Channel> channels = new ArrayList();
    }

    public static class Group {
        @c(a="group_name")
        public String groupName;
        @c(a="target_channels")
        public List<TargetChannel> targetChannels;
    }

    public static final class GroupType
    extends Enum<GroupType> {
        private static final /* synthetic */ GroupType[] $VALUES;
        public static final /* enum */ GroupType HIGHPRIORITY;
        public static final /* enum */ GroupType NORMAL;
        private String value;

        static {
            GroupType groupType;
            GroupType groupType2;
            NORMAL = groupType = new GroupType("normal");
            HIGHPRIORITY = groupType2 = new GroupType("high_priority");
            $VALUES = new GroupType[]{groupType, groupType2};
        }

        private GroupType(String string2) {
            this.value = string2;
        }

        public static GroupType valueOf(String string) {
            return (GroupType)Enum.valueOf(GroupType.class, (String)string);
        }

        public static GroupType[] values() {
            return (GroupType[])$VALUES.clone();
        }

        public final String getValue() {
            return this.value;
        }
    }

    public static class LocalChannel {
        @c(a="l_v")
        public Long localVersion;
    }

    public static class ProcessorParams {
        @c(a="domain")
        public String domain;
    }

    public static class TargetChannel {
        @c(a="c")
        public String channelName;
        @c(a="t_v")
        public Long targetVersion;

        public TargetChannel() {
        }

        public TargetChannel(String string) {
            this.channelName = string;
        }

        public TargetChannel(String string, Long l2) {
            this.channelName = string;
            this.targetVersion = l2;
        }
    }

}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.a.a.c
 *  java.lang.Deprecated
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 */
package com.bykv.vk.openvk.preload.geckox.model;

import com.bykv.vk.openvk.preload.a.a.c;
import java.util.List;

public class UpdatePackage {
    private String accessKey;
    @c(a="channel")
    private String channel;
    @c(a="channel_index")
    private int channelIndex;
    @c(a="content")
    private Content content;
    @c(a="group_name")
    private String groupName;
    private long localVersion;
    @c(a="package_type")
    private int packageType;
    @c(a="package_version")
    private long version;

    public UpdatePackage() {
    }

    public UpdatePackage(long l2, String string2, Package package_, Package package_2) {
        Content content;
        this.version = l2;
        this.channel = string2;
        this.content = content = new Content();
        content.fullPackage = package_;
        this.content.patch = package_2;
    }

    public String getAccessKey() {
        return this.accessKey;
    }

    public String getChannel() {
        return this.channel;
    }

    public int getChannelIndex() {
        return this.channelIndex;
    }

    public Package getFullPackage() {
        return this.content.fullPackage;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public long getLocalVersion() {
        return this.localVersion;
    }

    public int getPackageType() {
        return this.packageType;
    }

    public Package getPatch() {
        return this.content.patch;
    }

    public Strategy getStrategy() {
        return this.content.strategy;
    }

    public long getVersion() {
        return this.version;
    }

    public boolean isFullUpdate() {
        return this.getFullPackage() != null && this.getFullPackage().getUrlList().size() > 0;
    }

    public boolean isPatchUpdate() {
        return this.getPatch() != null && this.getPatch().getUrlList().size() > 0;
    }

    public void setAccessKey(String string2) {
        this.accessKey = string2;
    }

    public void setChannel(String string2) {
        this.channel = string2;
    }

    public void setChannelIndex(int n2) {
        this.channelIndex = n2;
    }

    public void setFullPackage(Package package_) {
        this.content.fullPackage = package_;
    }

    public void setGroupName(String string2) {
        this.groupName = string2;
    }

    public void setLocalVersion(long l2) {
        this.localVersion = l2;
    }

    public void setPatch(Package package_) {
        this.content.patch = package_;
    }

    public void setStrategy(Strategy strategy) {
        this.content.strategy = strategy;
    }

    public void setVersion(long l2) {
        this.version = l2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("UpdatePackage{version=");
        stringBuilder.append(this.version);
        stringBuilder.append(", channel='");
        stringBuilder.append(this.channel);
        stringBuilder.append('\'');
        stringBuilder.append(", content=");
        stringBuilder.append((Object)this.content);
        stringBuilder.append(", packageType=");
        stringBuilder.append(this.packageType);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public static class Content {
        @c(a="package")
        private Package fullPackage;
        @c(a="patch")
        private Package patch;
        @c(a="strategies")
        private Strategy strategy;
    }

    public static final class FileType {
        public static final int COMPRESSED_FILE = 0;
        public static final int MY_ARCHIVE_FILE = 2;
        public static final int UNCOMPRESSED_FILE = 1;
    }

    public static class Package {
        @c(a="id")
        long id;
        @c(a="size")
        long length;
        @c(a="md5")
        String md5;
        @Deprecated
        String url;
        @c(a="url_list")
        List<String> urlList;

        public Package() {
        }

        public Package(int n2, List<String> list, String string2) {
            this.id = n2;
            this.urlList = list;
            this.md5 = string2;
        }

        public long getId() {
            return this.id;
        }

        public long getLength() {
            return this.length;
        }

        public String getMd5() {
            return this.md5;
        }

        public String getUrl() {
            return this.url;
        }

        public List<String> getUrlList() {
            return this.urlList;
        }

        public void setId(int n2) {
            this.id = n2;
        }

        public void setMd5(String string2) {
            this.md5 = string2;
        }

        public void setUrl(String string2) {
            this.url = string2;
        }

        public void setUrlList(List<String> list) {
            this.urlList = list;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder("Package{url='");
            stringBuilder.append(this.url);
            stringBuilder.append('\'');
            stringBuilder.append(", md5='");
            stringBuilder.append(this.md5);
            stringBuilder.append('\'');
            stringBuilder.append('}');
            return stringBuilder.toString();
        }
    }

    public static class Strategy {
        @c(a="del_if_download_failed")
        private boolean deleteIfFail;
        @c(a="del_old_pkg_before_download")
        private boolean deleteOldPackageBeforeDownload;
        @c(a="need_unzip")
        private boolean needUnzip;

        public Strategy(int n2) {
            int n3 = 1;
            if (n2 != n3) {
                n3 = 0;
            }
            this.deleteIfFail = n3;
        }

        public boolean isDeleteIfFail() {
            return this.deleteIfFail;
        }

        public boolean isDeleteOldPackageBeforeDownload() {
            return this.deleteOldPackageBeforeDownload;
        }

        public boolean isNeedUnzip() {
            return this.needUnzip;
        }

        public void setDeleteIfFail(boolean bl) {
            this.deleteIfFail = bl;
        }

        public void setDeleteOldPackageBeforeDownload(boolean bl) {
            this.deleteOldPackageBeforeDownload = bl;
        }

        public void setNeedUnzip(boolean bl) {
            this.needUnzip = bl;
        }
    }

}


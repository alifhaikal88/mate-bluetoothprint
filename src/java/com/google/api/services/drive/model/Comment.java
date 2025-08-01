/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.json.GenericJson
 *  com.google.api.client.util.DateTime
 *  com.google.api.services.drive.model.Reply
 *  com.google.api.services.drive.model.User
 *  java.lang.Boolean
 *  java.lang.CloneNotSupportedException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 */
package com.google.api.services.drive.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.DateTime;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import com.google.api.services.drive.model.Reply;
import com.google.api.services.drive.model.User;
import java.util.List;

public final class Comment
extends GenericJson {
    @Key
    private String anchor;
    @Key
    private User author;
    @Key
    private String content;
    @Key
    private DateTime createdTime;
    @Key
    private Boolean deleted;
    @Key
    private String htmlContent;
    @Key
    private String id;
    @Key
    private String kind;
    @Key
    private DateTime modifiedTime;
    @Key
    private QuotedFileContent quotedFileContent;
    @Key
    private List<Reply> replies;
    @Key
    private Boolean resolved;

    public Comment clone() {
        return (Comment)super.clone();
    }

    public String getAnchor() {
        return this.anchor;
    }

    public User getAuthor() {
        return this.author;
    }

    public String getContent() {
        return this.content;
    }

    public DateTime getCreatedTime() {
        return this.createdTime;
    }

    public Boolean getDeleted() {
        return this.deleted;
    }

    public String getHtmlContent() {
        return this.htmlContent;
    }

    public String getId() {
        return this.id;
    }

    public String getKind() {
        return this.kind;
    }

    public DateTime getModifiedTime() {
        return this.modifiedTime;
    }

    public QuotedFileContent getQuotedFileContent() {
        return this.quotedFileContent;
    }

    public List<Reply> getReplies() {
        return this.replies;
    }

    public Boolean getResolved() {
        return this.resolved;
    }

    public Comment set(String string, Object object) {
        return (Comment)super.set(string, object);
    }

    public Comment setAnchor(String string) {
        this.anchor = string;
        return this;
    }

    public Comment setAuthor(User user) {
        this.author = user;
        return this;
    }

    public Comment setContent(String string) {
        this.content = string;
        return this;
    }

    public Comment setCreatedTime(DateTime dateTime) {
        this.createdTime = dateTime;
        return this;
    }

    public Comment setDeleted(Boolean bl) {
        this.deleted = bl;
        return this;
    }

    public Comment setHtmlContent(String string) {
        this.htmlContent = string;
        return this;
    }

    public Comment setId(String string) {
        this.id = string;
        return this;
    }

    public Comment setKind(String string) {
        this.kind = string;
        return this;
    }

    public Comment setModifiedTime(DateTime dateTime) {
        this.modifiedTime = dateTime;
        return this;
    }

    public Comment setQuotedFileContent(QuotedFileContent quotedFileContent) {
        this.quotedFileContent = quotedFileContent;
        return this;
    }

    public Comment setReplies(List<Reply> list) {
        this.replies = list;
        return this;
    }

    public Comment setResolved(Boolean bl) {
        this.resolved = bl;
        return this;
    }

    public static final class QuotedFileContent
    extends GenericJson {
        @Key
        private String mimeType;
        @Key
        private String value;

        public QuotedFileContent clone() {
            return (QuotedFileContent)super.clone();
        }

        public String getMimeType() {
            return this.mimeType;
        }

        public String getValue() {
            return this.value;
        }

        public QuotedFileContent set(String string, Object object) {
            return (QuotedFileContent)super.set(string, object);
        }

        public QuotedFileContent setMimeType(String string) {
            this.mimeType = string;
            return this;
        }

        public QuotedFileContent setValue(String string) {
            this.value = string;
            return this;
        }
    }

}


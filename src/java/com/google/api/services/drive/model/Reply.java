/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.util.DateTime
 *  com.google.api.services.drive.model.User
 *  java.lang.Boolean
 *  java.lang.CloneNotSupportedException
 *  java.lang.Object
 *  java.lang.String
 */
package com.google.api.services.drive.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.DateTime;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import com.google.api.services.drive.model.User;

public final class Reply
extends GenericJson {
    @Key
    private String action;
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

    @Override
    public Reply clone() {
        return (Reply)super.clone();
    }

    public String getAction() {
        return this.action;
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

    @Override
    public Reply set(String string, Object object) {
        return (Reply)super.set(string, object);
    }

    public Reply setAction(String string) {
        this.action = string;
        return this;
    }

    public Reply setAuthor(User user) {
        this.author = user;
        return this;
    }

    public Reply setContent(String string) {
        this.content = string;
        return this;
    }

    public Reply setCreatedTime(DateTime dateTime) {
        this.createdTime = dateTime;
        return this;
    }

    public Reply setDeleted(Boolean bl) {
        this.deleted = bl;
        return this;
    }

    public Reply setHtmlContent(String string) {
        this.htmlContent = string;
        return this;
    }

    public Reply setId(String string) {
        this.id = string;
        return this;
    }

    public Reply setKind(String string) {
        this.kind = string;
        return this;
    }

    public Reply setModifiedTime(DateTime dateTime) {
        this.modifiedTime = dateTime;
        return this;
    }
}


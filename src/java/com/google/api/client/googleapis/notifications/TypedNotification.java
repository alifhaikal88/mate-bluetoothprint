/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.googleapis.notifications.UnparsedNotification
 *  java.lang.Object
 *  java.lang.String
 */
package com.google.api.client.googleapis.notifications;

import com.google.api.client.googleapis.notifications.AbstractNotification;
import com.google.api.client.googleapis.notifications.UnparsedNotification;
import com.google.api.client.util.Objects;

public class TypedNotification<T>
extends AbstractNotification {
    private T content;

    public TypedNotification(long l, String string, String string2, String string3, String string4) {
        super(l, string, string2, string3, string4);
    }

    public TypedNotification(UnparsedNotification unparsedNotification) {
        super((AbstractNotification)unparsedNotification);
    }

    public final T getContent() {
        return this.content;
    }

    @Override
    public TypedNotification<T> setChanged(String string) {
        return (TypedNotification)super.setChanged(string);
    }

    @Override
    public TypedNotification<T> setChannelExpiration(String string) {
        return (TypedNotification)super.setChannelExpiration(string);
    }

    @Override
    public TypedNotification<T> setChannelId(String string) {
        return (TypedNotification)super.setChannelId(string);
    }

    @Override
    public TypedNotification<T> setChannelToken(String string) {
        return (TypedNotification)super.setChannelToken(string);
    }

    public TypedNotification<T> setContent(T t2) {
        this.content = t2;
        return this;
    }

    @Override
    public TypedNotification<T> setMessageNumber(long l) {
        return (TypedNotification)super.setMessageNumber(l);
    }

    @Override
    public TypedNotification<T> setResourceId(String string) {
        return (TypedNotification)super.setResourceId(string);
    }

    @Override
    public TypedNotification<T> setResourceState(String string) {
        return (TypedNotification)super.setResourceState(string);
    }

    @Override
    public TypedNotification<T> setResourceUri(String string) {
        return (TypedNotification)super.setResourceUri(string);
    }

    @Override
    public String toString() {
        return super.toStringHelper().add("content", this.content).toString();
    }
}


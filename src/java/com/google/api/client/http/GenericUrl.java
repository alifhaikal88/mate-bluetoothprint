/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.util.Preconditions
 *  com.google.api.client.util.escape.CharEscapers
 *  java.lang.CloneNotSupportedException
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.net.MalformedURLException
 *  java.net.URI
 *  java.net.URISyntaxException
 *  java.net.URL
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Locale
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 */
package com.google.api.client.http;

import com.google.api.client.http.UrlEncodedParser;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.escape.CharEscapers;
import com.google.api.client.util.escape.Escaper;
import com.google.api.client.util.escape.PercentEscaper;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public class GenericUrl
extends GenericData {
    private static final Escaper URI_FRAGMENT_ESCAPER = new PercentEscaper("=&-_.!~*'()@:$,;/?:");
    private String fragment;
    private String host;
    private List<String> pathParts;
    private int port = -1;
    private String scheme;
    private String userInfo;
    private boolean verbatim;

    public GenericUrl() {
    }

    public GenericUrl(String string) {
        this(string, false);
    }

    private GenericUrl(String string, String string2, int n2, String string3, String string4, String string5, String string6, boolean bl) {
        this.scheme = string.toLowerCase(Locale.US);
        this.host = string2;
        this.port = n2;
        this.pathParts = GenericUrl.toPathParts(string3, bl);
        this.verbatim = bl;
        if (bl) {
            this.fragment = string4;
            if (string5 != null) {
                UrlEncodedParser.parse(string5, (Object)this, false);
            }
            this.userInfo = string6;
            return;
        }
        String string7 = string4 != null ? CharEscapers.decodeUri((String)string4) : null;
        this.fragment = string7;
        if (string5 != null) {
            UrlEncodedParser.parse(string5, (Object)this);
        }
        String string8 = null;
        if (string6 != null) {
            string8 = CharEscapers.decodeUri((String)string6);
        }
        this.userInfo = string8;
    }

    public GenericUrl(String string, boolean bl) {
        this(GenericUrl.parseURL(string), bl);
    }

    public GenericUrl(URI uRI) {
        this(uRI, false);
    }

    public GenericUrl(URI uRI, boolean bl) {
        this(uRI.getScheme(), uRI.getHost(), uRI.getPort(), uRI.getRawPath(), uRI.getRawFragment(), uRI.getRawQuery(), uRI.getRawUserInfo(), bl);
    }

    public GenericUrl(URL uRL) {
        this(uRL, false);
    }

    public GenericUrl(URL uRL, boolean bl) {
        this(uRL.getProtocol(), uRL.getHost(), uRL.getPort(), uRL.getPath(), uRL.getRef(), uRL.getQuery(), uRL.getUserInfo(), bl);
    }

    static void addQueryParams(Set<Map.Entry<String, Object>> set, StringBuilder stringBuilder, boolean bl) {
        Iterator iterator = set.iterator();
        boolean bl2 = true;
        while (iterator.hasNext()) {
            Map.Entry entry = (Map.Entry)iterator.next();
            Object object = entry.getValue();
            if (object == null) continue;
            String string = bl ? (String)entry.getKey() : CharEscapers.escapeUriQuery((String)((String)entry.getKey()));
            if (object instanceof Collection) {
                Iterator iterator2 = ((Collection)object).iterator();
                while (iterator2.hasNext()) {
                    bl2 = GenericUrl.appendParam(bl2, stringBuilder, string, iterator2.next(), bl);
                }
                continue;
            }
            bl2 = GenericUrl.appendParam(bl2, stringBuilder, string, object, bl);
        }
    }

    private static boolean appendParam(boolean bl, StringBuilder stringBuilder, String string, Object object, boolean bl2) {
        if (bl) {
            stringBuilder.append('?');
            bl = false;
        } else {
            stringBuilder.append('&');
        }
        stringBuilder.append(string);
        String string2 = bl2 ? object.toString() : CharEscapers.escapeUriQuery((String)object.toString());
        if (string2.length() != 0) {
            stringBuilder.append('=');
            stringBuilder.append(string2);
        }
        return bl;
    }

    private void appendRawPathFromParts(StringBuilder stringBuilder) {
        int n2 = this.pathParts.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            String string = (String)this.pathParts.get(i2);
            if (i2 != 0) {
                stringBuilder.append('/');
            }
            if (string.length() == 0) continue;
            if (!this.verbatim) {
                string = CharEscapers.escapeUriPath((String)string);
            }
            stringBuilder.append(string);
        }
    }

    private static URL parseURL(String string) {
        try {
            URL uRL = new URL(string);
            return uRL;
        }
        catch (MalformedURLException malformedURLException) {
            throw new IllegalArgumentException((Throwable)malformedURLException);
        }
    }

    public static List<String> toPathParts(String string) {
        return GenericUrl.toPathParts(string, false);
    }

    public static List<String> toPathParts(String string, boolean bl) {
        if (string != null && string.length() != 0) {
            ArrayList arrayList = new ArrayList();
            boolean bl2 = true;
            int n2 = 0;
            while (bl2) {
                int n3 = string.indexOf(47, n2);
                boolean bl3 = n3 != -1;
                String string2 = bl3 ? string.substring(n2, n3) : string.substring(n2);
                if (!bl) {
                    string2 = CharEscapers.decodeUriPath((String)string2);
                }
                arrayList.add((Object)string2);
                n2 = n3 + 1;
                bl2 = bl3;
            }
            return arrayList;
        }
        return null;
    }

    private static URI toURI(String string) {
        try {
            URI uRI = new URI(string);
            return uRI;
        }
        catch (URISyntaxException uRISyntaxException) {
            throw new IllegalArgumentException((Throwable)uRISyntaxException);
        }
    }

    public void appendRawPath(String string) {
        if (string != null && string.length() != 0) {
            List<String> list = GenericUrl.toPathParts(string, this.verbatim);
            List<String> list2 = this.pathParts;
            if (list2 != null && !list2.isEmpty()) {
                int n2 = this.pathParts.size();
                List<String> list3 = this.pathParts;
                int n3 = n2 - 1;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append((String)this.pathParts.get(n3));
                stringBuilder.append((String)list.get(0));
                list3.set(n3, (Object)stringBuilder.toString());
                this.pathParts.addAll((Collection)list.subList(1, list.size()));
                return;
            }
            this.pathParts = list;
        }
    }

    public final String build() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.buildAuthority());
        stringBuilder.append(this.buildRelativeUrl());
        return stringBuilder.toString();
    }

    public final String buildAuthority() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)Preconditions.checkNotNull((Object)this.scheme));
        stringBuilder.append("://");
        String string = this.userInfo;
        if (string != null) {
            if (!this.verbatim) {
                string = CharEscapers.escapeUriUserInfo((String)string);
            }
            stringBuilder.append(string);
            stringBuilder.append('@');
        }
        stringBuilder.append((String)Preconditions.checkNotNull((Object)this.host));
        int n2 = this.port;
        if (n2 != -1) {
            stringBuilder.append(':');
            stringBuilder.append(n2);
        }
        return stringBuilder.toString();
    }

    public final String buildRelativeUrl() {
        StringBuilder stringBuilder = new StringBuilder();
        if (this.pathParts != null) {
            this.appendRawPathFromParts(stringBuilder);
        }
        GenericUrl.addQueryParams(this.entrySet(), stringBuilder, this.verbatim);
        String string = this.fragment;
        if (string != null) {
            stringBuilder.append('#');
            if (!this.verbatim) {
                string = URI_FRAGMENT_ESCAPER.escape(string);
            }
            stringBuilder.append(string);
        }
        return stringBuilder.toString();
    }

    @Override
    public GenericUrl clone() {
        GenericUrl genericUrl = (GenericUrl)super.clone();
        if (this.pathParts != null) {
            genericUrl.pathParts = new ArrayList(this.pathParts);
        }
        return genericUrl;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (super.equals(object) && object instanceof GenericUrl) {
            GenericUrl genericUrl = (GenericUrl)((Object)object);
            return this.build().equals((Object)genericUrl.build());
        }
        return false;
    }

    public Collection<Object> getAll(String string) {
        Object object = this.get(string);
        if (object == null) {
            return Collections.emptySet();
        }
        if (object instanceof Collection) {
            return Collections.unmodifiableCollection((Collection)((Collection)object));
        }
        return Collections.singleton((Object)object);
    }

    public Object getFirst(String string) {
        Object object = this.get(string);
        if (object instanceof Collection) {
            Iterator iterator = ((Collection)object).iterator();
            if (iterator.hasNext()) {
                return iterator.next();
            }
            object = null;
        }
        return object;
    }

    public String getFragment() {
        return this.fragment;
    }

    public String getHost() {
        return this.host;
    }

    public List<String> getPathParts() {
        return this.pathParts;
    }

    public int getPort() {
        return this.port;
    }

    public String getRawPath() {
        if (this.pathParts == null) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        this.appendRawPathFromParts(stringBuilder);
        return stringBuilder.toString();
    }

    public final String getScheme() {
        return this.scheme;
    }

    public final String getUserInfo() {
        return this.userInfo;
    }

    @Override
    public int hashCode() {
        return this.build().hashCode();
    }

    @Override
    public GenericUrl set(String string, Object object) {
        return (GenericUrl)super.set(string, object);
    }

    public final void setFragment(String string) {
        this.fragment = string;
    }

    public final void setHost(String string) {
        this.host = (String)Preconditions.checkNotNull((Object)string);
    }

    public void setPathParts(List<String> list) {
        this.pathParts = list;
    }

    public final void setPort(int n2) {
        boolean bl = n2 >= -1;
        Preconditions.checkArgument((boolean)bl, (Object)"expected port >= -1");
        this.port = n2;
    }

    public void setRawPath(String string) {
        this.pathParts = GenericUrl.toPathParts(string, this.verbatim);
    }

    public final void setScheme(String string) {
        this.scheme = (String)Preconditions.checkNotNull((Object)string);
    }

    public final void setUserInfo(String string) {
        this.userInfo = string;
    }

    @Override
    public String toString() {
        return this.build();
    }

    public final URI toURI() {
        return GenericUrl.toURI(this.build());
    }

    public final URL toURL() {
        return GenericUrl.parseURL(this.build());
    }

    public final URL toURL(String string) {
        try {
            URL uRL = new URL(this.toURL(), string);
            return uRL;
        }
        catch (MalformedURLException malformedURLException) {
            throw new IllegalArgumentException((Throwable)malformedURLException);
        }
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.http.LowLevelHttpRequest
 *  com.google.api.client.util.Base64
 *  com.google.api.client.util.ClassInfo
 *  com.google.api.client.util.Preconditions
 *  com.google.api.client.util.StringUtils
 *  com.google.api.client.util.Types
 *  java.io.IOException
 *  java.io.Writer
 *  java.lang.Class
 *  java.lang.CloneNotSupportedException
 *  java.lang.Enum
 *  java.lang.Iterable
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.UnsupportedOperationException
 *  java.lang.reflect.Field
 *  java.lang.reflect.Type
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.EnumSet
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Locale
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.logging.Level
 *  java.util.logging.Logger
 */
package com.google.api.client.http;

import com.google.api.client.http.LowLevelHttpRequest;
import com.google.api.client.http.LowLevelHttpResponse;
import com.google.api.client.util.ArrayValueMap;
import com.google.api.client.util.Base64;
import com.google.api.client.util.ClassInfo;
import com.google.api.client.util.Data;
import com.google.api.client.util.FieldInfo;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.StringUtils;
import com.google.api.client.util.Throwables;
import com.google.api.client.util.Types;
import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

public class HttpHeaders
extends GenericData {
    @Key(value="Accept")
    private List<String> accept;
    @Key(value="Accept-Encoding")
    private List<String> acceptEncoding = new ArrayList((Collection)Collections.singleton((Object)"gzip"));
    @Key(value="Age")
    private List<Long> age;
    @Key(value="WWW-Authenticate")
    private List<String> authenticate;
    @Key(value="Authorization")
    private List<String> authorization;
    @Key(value="Cache-Control")
    private List<String> cacheControl;
    @Key(value="Content-Encoding")
    private List<String> contentEncoding;
    @Key(value="Content-Length")
    private List<Long> contentLength;
    @Key(value="Content-MD5")
    private List<String> contentMD5;
    @Key(value="Content-Range")
    private List<String> contentRange;
    @Key(value="Content-Type")
    private List<String> contentType;
    @Key(value="Cookie")
    private List<String> cookie;
    @Key(value="Date")
    private List<String> date;
    @Key(value="ETag")
    private List<String> etag;
    @Key(value="Expires")
    private List<String> expires;
    @Key(value="If-Match")
    private List<String> ifMatch;
    @Key(value="If-Modified-Since")
    private List<String> ifModifiedSince;
    @Key(value="If-None-Match")
    private List<String> ifNoneMatch;
    @Key(value="If-Range")
    private List<String> ifRange;
    @Key(value="If-Unmodified-Since")
    private List<String> ifUnmodifiedSince;
    @Key(value="Last-Modified")
    private List<String> lastModified;
    @Key(value="Location")
    private List<String> location;
    @Key(value="MIME-Version")
    private List<String> mimeVersion;
    @Key(value="Range")
    private List<String> range;
    @Key(value="Retry-After")
    private List<String> retryAfter;
    @Key(value="User-Agent")
    private List<String> userAgent;
    @Key(value="Warning")
    private List<String> warning;

    public HttpHeaders() {
        super((EnumSet<GenericData.Flags>)EnumSet.of((Enum)GenericData.Flags.IGNORE_CASE));
    }

    private static void addHeader(Logger logger, StringBuilder stringBuilder, StringBuilder stringBuilder2, LowLevelHttpRequest lowLevelHttpRequest, String string, Object object, Writer writer) throws IOException {
        if (object != null) {
            if (Data.isNull(object)) {
                return;
            }
            String string2 = HttpHeaders.toStringValue(object);
            String string3 = !"Authorization".equalsIgnoreCase(string) && !"Cookie".equalsIgnoreCase(string) || logger != null && logger.isLoggable(Level.ALL) ? string2 : "<Not Logged>";
            if (stringBuilder != null) {
                stringBuilder.append(string);
                stringBuilder.append(": ");
                stringBuilder.append(string3);
                stringBuilder.append(StringUtils.LINE_SEPARATOR);
            }
            if (stringBuilder2 != null) {
                stringBuilder2.append(" -H '");
                stringBuilder2.append(string);
                stringBuilder2.append(": ");
                stringBuilder2.append(string3);
                stringBuilder2.append("'");
            }
            if (lowLevelHttpRequest != null) {
                lowLevelHttpRequest.addHeader(string, string2);
            }
            if (writer != null) {
                writer.write(string);
                writer.write(": ");
                writer.write(string2);
                writer.write("\r\n");
            }
        }
    }

    private <T> List<T> getAsList(T t2) {
        if (t2 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(t2);
        return arrayList;
    }

    private <T> T getFirstHeaderValue(List<T> list) {
        if (list == null) {
            return null;
        }
        return (T)list.get(0);
    }

    private static Object parseValue(Type type, List<Type> list, String string) {
        return Data.parsePrimitiveValue(Data.resolveWildcardTypeOrTypeVariable(list, type), string);
    }

    static void serializeHeaders(HttpHeaders httpHeaders, StringBuilder stringBuilder, StringBuilder stringBuilder2, Logger logger, LowLevelHttpRequest lowLevelHttpRequest) throws IOException {
        HttpHeaders.serializeHeaders(httpHeaders, stringBuilder, stringBuilder2, logger, lowLevelHttpRequest, null);
    }

    static void serializeHeaders(HttpHeaders httpHeaders, StringBuilder stringBuilder, StringBuilder stringBuilder2, Logger logger, LowLevelHttpRequest lowLevelHttpRequest, Writer writer) throws IOException {
        HashSet hashSet = new HashSet();
        for (Map.Entry entry : httpHeaders.entrySet()) {
            String string = (String)entry.getKey();
            Preconditions.checkArgument((boolean)hashSet.add((Object)string), (String)"multiple headers of the same name (headers are case insensitive): %s", (Object[])new Object[]{string});
            Object object = entry.getValue();
            if (object == null) continue;
            FieldInfo fieldInfo = httpHeaders.getClassInfo().getFieldInfo(string);
            if (fieldInfo != null) {
                string = fieldInfo.getName();
            }
            String string2 = string;
            Class class_ = object.getClass();
            if (!(object instanceof Iterable) && !class_.isArray()) {
                HttpHeaders.addHeader(logger, stringBuilder, stringBuilder2, lowLevelHttpRequest, string2, object, writer);
                continue;
            }
            Iterator iterator = Types.iterableOf((Object)object).iterator();
            while (iterator.hasNext()) {
                HttpHeaders.addHeader(logger, stringBuilder, stringBuilder2, lowLevelHttpRequest, string2, iterator.next(), writer);
            }
        }
        if (writer != null) {
            writer.flush();
        }
    }

    public static void serializeHeadersForMultipartRequests(HttpHeaders httpHeaders, StringBuilder stringBuilder, Logger logger, Writer writer) throws IOException {
        HttpHeaders.serializeHeaders(httpHeaders, stringBuilder, null, logger, null, writer);
    }

    private static String toStringValue(Object object) {
        if (object instanceof Enum) {
            return FieldInfo.of((Enum)object).getName();
        }
        return object.toString();
    }

    public HttpHeaders addWarning(String string) {
        if (string == null) {
            return this;
        }
        List<String> list = this.warning;
        if (list == null) {
            this.warning = this.getAsList(string);
            return this;
        }
        list.add((Object)string);
        return this;
    }

    @Override
    public HttpHeaders clone() {
        return (HttpHeaders)super.clone();
    }

    public final void fromHttpHeaders(HttpHeaders httpHeaders) {
        try {
            ParseHeaderState parseHeaderState = new ParseHeaderState(this, null);
            HttpHeaders.serializeHeaders(httpHeaders, null, null, null, new HeaderParsingFakeLevelHttpRequest(this, parseHeaderState));
            parseHeaderState.finish();
            return;
        }
        catch (IOException iOException) {
            throw Throwables.propagate(iOException);
        }
    }

    public final void fromHttpResponse(LowLevelHttpResponse lowLevelHttpResponse, StringBuilder stringBuilder) throws IOException {
        this.clear();
        ParseHeaderState parseHeaderState = new ParseHeaderState(this, stringBuilder);
        int n2 = lowLevelHttpResponse.getHeaderCount();
        for (int i2 = 0; i2 < n2; ++i2) {
            this.parseHeader(lowLevelHttpResponse.getHeaderName(i2), lowLevelHttpResponse.getHeaderValue(i2), parseHeaderState);
        }
        parseHeaderState.finish();
    }

    public final String getAccept() {
        return this.getFirstHeaderValue(this.accept);
    }

    public final String getAcceptEncoding() {
        return this.getFirstHeaderValue(this.acceptEncoding);
    }

    public final Long getAge() {
        return this.getFirstHeaderValue(this.age);
    }

    public final String getAuthenticate() {
        return this.getFirstHeaderValue(this.authenticate);
    }

    public final List<String> getAuthenticateAsList() {
        return this.authenticate;
    }

    public final String getAuthorization() {
        return this.getFirstHeaderValue(this.authorization);
    }

    public final List<String> getAuthorizationAsList() {
        return this.authorization;
    }

    public final String getCacheControl() {
        return this.getFirstHeaderValue(this.cacheControl);
    }

    public final String getContentEncoding() {
        return this.getFirstHeaderValue(this.contentEncoding);
    }

    public final Long getContentLength() {
        return this.getFirstHeaderValue(this.contentLength);
    }

    public final String getContentMD5() {
        return this.getFirstHeaderValue(this.contentMD5);
    }

    public final String getContentRange() {
        return this.getFirstHeaderValue(this.contentRange);
    }

    public final String getContentType() {
        return this.getFirstHeaderValue(this.contentType);
    }

    public final String getCookie() {
        return this.getFirstHeaderValue(this.cookie);
    }

    public final String getDate() {
        return this.getFirstHeaderValue(this.date);
    }

    public final String getETag() {
        return this.getFirstHeaderValue(this.etag);
    }

    public final String getExpires() {
        return this.getFirstHeaderValue(this.expires);
    }

    public String getFirstHeaderStringValue(String string) {
        Iterator iterator;
        Object object = this.get(string.toLowerCase(Locale.US));
        if (object == null) {
            return null;
        }
        Class class_ = object.getClass();
        if ((object instanceof Iterable || class_.isArray()) && (iterator = Types.iterableOf((Object)object).iterator()).hasNext()) {
            return HttpHeaders.toStringValue(iterator.next());
        }
        return HttpHeaders.toStringValue(object);
    }

    public List<String> getHeaderStringValues(String string) {
        Object object = this.get(string.toLowerCase(Locale.US));
        if (object == null) {
            return Collections.emptyList();
        }
        Class class_ = object.getClass();
        if (!(object instanceof Iterable) && !class_.isArray()) {
            return Collections.singletonList((Object)HttpHeaders.toStringValue(object));
        }
        ArrayList arrayList = new ArrayList();
        Iterator iterator = Types.iterableOf((Object)object).iterator();
        while (iterator.hasNext()) {
            arrayList.add((Object)HttpHeaders.toStringValue(iterator.next()));
        }
        return Collections.unmodifiableList((List)arrayList);
    }

    public final String getIfMatch() {
        return this.getFirstHeaderValue(this.ifMatch);
    }

    public final String getIfModifiedSince() {
        return this.getFirstHeaderValue(this.ifModifiedSince);
    }

    public final String getIfNoneMatch() {
        return this.getFirstHeaderValue(this.ifNoneMatch);
    }

    public final String getIfRange() {
        return this.getFirstHeaderValue(this.ifRange);
    }

    public final String getIfUnmodifiedSince() {
        return this.getFirstHeaderValue(this.ifUnmodifiedSince);
    }

    public final String getLastModified() {
        return this.getFirstHeaderValue(this.lastModified);
    }

    public final String getLocation() {
        return this.getFirstHeaderValue(this.location);
    }

    public final String getMimeVersion() {
        return this.getFirstHeaderValue(this.mimeVersion);
    }

    public final String getRange() {
        return this.getFirstHeaderValue(this.range);
    }

    public final String getRetryAfter() {
        return this.getFirstHeaderValue(this.retryAfter);
    }

    public final String getUserAgent() {
        return this.getFirstHeaderValue(this.userAgent);
    }

    public final List<String> getWarning() {
        if (this.warning == null) {
            return null;
        }
        return new ArrayList(this.warning);
    }

    void parseHeader(String string, String string2, ParseHeaderState parseHeaderState) {
        FieldInfo fieldInfo;
        List<Type> list = parseHeaderState.context;
        ClassInfo classInfo = parseHeaderState.classInfo;
        ArrayValueMap arrayValueMap = parseHeaderState.arrayValueMap;
        StringBuilder stringBuilder = parseHeaderState.logger;
        if (stringBuilder != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(string);
            stringBuilder2.append(": ");
            stringBuilder2.append(string2);
            stringBuilder.append(stringBuilder2.toString());
            stringBuilder.append(StringUtils.LINE_SEPARATOR);
        }
        if ((fieldInfo = classInfo.getFieldInfo(string)) != null) {
            Type type = Data.resolveWildcardTypeOrTypeVariable(list, fieldInfo.getGenericType());
            if (Types.isArray((Type)type)) {
                Class class_ = Types.getRawArrayComponentType(list, (Type)Types.getArrayComponentType((Type)type));
                arrayValueMap.put(fieldInfo.getField(), class_, HttpHeaders.parseValue((Type)class_, list, string2));
                return;
            }
            if (Types.isAssignableToOrFrom((Class)Types.getRawArrayComponentType(list, (Type)type), Iterable.class)) {
                Collection<Object> collection = (Collection<Object>)fieldInfo.getValue((Object)this);
                if (collection == null) {
                    collection = Data.newCollectionInstance(type);
                    fieldInfo.setValue((Object)this, collection);
                }
                Type type2 = type == Object.class ? null : Types.getIterableParameter((Type)type);
                collection.add(HttpHeaders.parseValue(type2, list, string2));
                return;
            }
            fieldInfo.setValue((Object)this, HttpHeaders.parseValue(type, list, string2));
            return;
        }
        ArrayList arrayList = (ArrayList)this.get(string);
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.set(string, (Object)arrayList);
        }
        arrayList.add((Object)string2);
    }

    @Override
    public HttpHeaders set(String string, Object object) {
        return (HttpHeaders)super.set(string, object);
    }

    public HttpHeaders setAccept(String string) {
        this.accept = this.getAsList(string);
        return this;
    }

    public HttpHeaders setAcceptEncoding(String string) {
        this.acceptEncoding = this.getAsList(string);
        return this;
    }

    public HttpHeaders setAge(Long l2) {
        this.age = this.getAsList((T)l2);
        return this;
    }

    public HttpHeaders setAuthenticate(String string) {
        this.authenticate = this.getAsList(string);
        return this;
    }

    public HttpHeaders setAuthorization(String string) {
        return this.setAuthorization(this.getAsList(string));
    }

    public HttpHeaders setAuthorization(List<String> list) {
        this.authorization = list;
        return this;
    }

    public HttpHeaders setBasicAuthentication(String string, String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)Preconditions.checkNotNull((Object)string));
        stringBuilder.append(":");
        stringBuilder.append((String)Preconditions.checkNotNull((Object)string2));
        String string3 = Base64.encodeBase64String((byte[])StringUtils.getBytesUtf8((String)stringBuilder.toString()));
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Basic ");
        stringBuilder2.append(string3);
        return this.setAuthorization(stringBuilder2.toString());
    }

    public HttpHeaders setCacheControl(String string) {
        this.cacheControl = this.getAsList(string);
        return this;
    }

    public HttpHeaders setContentEncoding(String string) {
        this.contentEncoding = this.getAsList(string);
        return this;
    }

    public HttpHeaders setContentLength(Long l2) {
        this.contentLength = this.getAsList((T)l2);
        return this;
    }

    public HttpHeaders setContentMD5(String string) {
        this.contentMD5 = this.getAsList(string);
        return this;
    }

    public HttpHeaders setContentRange(String string) {
        this.contentRange = this.getAsList(string);
        return this;
    }

    public HttpHeaders setContentType(String string) {
        this.contentType = this.getAsList(string);
        return this;
    }

    public HttpHeaders setCookie(String string) {
        this.cookie = this.getAsList(string);
        return this;
    }

    public HttpHeaders setDate(String string) {
        this.date = this.getAsList(string);
        return this;
    }

    public HttpHeaders setETag(String string) {
        this.etag = this.getAsList(string);
        return this;
    }

    public HttpHeaders setExpires(String string) {
        this.expires = this.getAsList(string);
        return this;
    }

    public HttpHeaders setIfMatch(String string) {
        this.ifMatch = this.getAsList(string);
        return this;
    }

    public HttpHeaders setIfModifiedSince(String string) {
        this.ifModifiedSince = this.getAsList(string);
        return this;
    }

    public HttpHeaders setIfNoneMatch(String string) {
        this.ifNoneMatch = this.getAsList(string);
        return this;
    }

    public HttpHeaders setIfRange(String string) {
        this.ifRange = this.getAsList(string);
        return this;
    }

    public HttpHeaders setIfUnmodifiedSince(String string) {
        this.ifUnmodifiedSince = this.getAsList(string);
        return this;
    }

    public HttpHeaders setLastModified(String string) {
        this.lastModified = this.getAsList(string);
        return this;
    }

    public HttpHeaders setLocation(String string) {
        this.location = this.getAsList(string);
        return this;
    }

    public HttpHeaders setMimeVersion(String string) {
        this.mimeVersion = this.getAsList(string);
        return this;
    }

    public HttpHeaders setRange(String string) {
        this.range = this.getAsList(string);
        return this;
    }

    public HttpHeaders setRetryAfter(String string) {
        this.retryAfter = this.getAsList(string);
        return this;
    }

    public HttpHeaders setUserAgent(String string) {
        this.userAgent = this.getAsList(string);
        return this;
    }

    private static class HeaderParsingFakeLevelHttpRequest
    extends LowLevelHttpRequest {
        private final ParseHeaderState state;
        private final HttpHeaders target;

        HeaderParsingFakeLevelHttpRequest(HttpHeaders httpHeaders, ParseHeaderState parseHeaderState) {
            this.target = httpHeaders;
            this.state = parseHeaderState;
        }

        public void addHeader(String string, String string2) {
            this.target.parseHeader(string, string2, this.state);
        }

        public LowLevelHttpResponse execute() throws IOException {
            throw new UnsupportedOperationException();
        }
    }

    private static final class ParseHeaderState {
        final ArrayValueMap arrayValueMap;
        final ClassInfo classInfo;
        final List<Type> context;
        final StringBuilder logger;

        public ParseHeaderState(HttpHeaders httpHeaders, StringBuilder stringBuilder) {
            Class class_ = httpHeaders.getClass();
            this.context = Arrays.asList((Object[])new Type[]{class_});
            this.classInfo = ClassInfo.of((Class)class_, (boolean)true);
            this.logger = stringBuilder;
            this.arrayValueMap = new ArrayValueMap((Object)httpHeaders);
        }

        void finish() {
            this.arrayValueMap.setValues();
        }
    }

}


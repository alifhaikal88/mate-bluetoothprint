/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.googleapis.GoogleUtils
 *  com.google.api.client.googleapis.media.MediaHttpUploader
 *  com.google.api.client.googleapis.services.AbstractGoogleClient
 *  com.google.api.client.googleapis.services.AbstractGoogleClient$Builder
 *  com.google.api.client.googleapis.services.AbstractGoogleClientRequest
 *  com.google.api.client.googleapis.services.GoogleClientRequestInitializer
 *  com.google.api.client.googleapis.services.json.AbstractGoogleJsonClient
 *  com.google.api.client.googleapis.services.json.AbstractGoogleJsonClient$Builder
 *  com.google.api.client.googleapis.services.json.AbstractGoogleJsonClientRequest
 *  com.google.api.client.http.AbstractInputStreamContent
 *  com.google.api.client.http.GenericUrl
 *  com.google.api.client.http.HttpRequest
 *  com.google.api.client.http.HttpRequestInitializer
 *  com.google.api.client.http.HttpResponse
 *  com.google.api.client.http.HttpTransport
 *  com.google.api.client.json.JsonFactory
 *  com.google.api.client.util.Data
 *  com.google.api.client.util.GenericData
 *  com.google.api.client.util.Preconditions
 *  com.google.api.services.drive.DriveRequest
 *  com.google.api.services.drive.DriveRequestInitializer
 *  com.google.api.services.drive.model.About
 *  com.google.api.services.drive.model.ChangeList
 *  com.google.api.services.drive.model.Channel
 *  com.google.api.services.drive.model.Comment
 *  com.google.api.services.drive.model.CommentList
 *  com.google.api.services.drive.model.File
 *  com.google.api.services.drive.model.FileList
 *  com.google.api.services.drive.model.GeneratedIds
 *  com.google.api.services.drive.model.Permission
 *  com.google.api.services.drive.model.PermissionList
 *  com.google.api.services.drive.model.Reply
 *  com.google.api.services.drive.model.ReplyList
 *  com.google.api.services.drive.model.Revision
 *  com.google.api.services.drive.model.RevisionList
 *  com.google.api.services.drive.model.StartPageToken
 *  com.google.api.services.drive.model.TeamDrive
 *  com.google.api.services.drive.model.TeamDriveList
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.lang.Boolean
 *  java.lang.Class
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Void
 */
package com.google.api.services.drive;

import com.google.api.client.googleapis.GoogleUtils;
import com.google.api.client.googleapis.media.MediaHttpUploader;
import com.google.api.client.googleapis.services.AbstractGoogleClient;
import com.google.api.client.googleapis.services.AbstractGoogleClientRequest;
import com.google.api.client.googleapis.services.GoogleClientRequestInitializer;
import com.google.api.client.googleapis.services.json.AbstractGoogleJsonClient;
import com.google.api.client.googleapis.services.json.AbstractGoogleJsonClientRequest;
import com.google.api.client.http.AbstractInputStreamContent;
import com.google.api.client.http.GenericUrl;
import com.google.api.client.http.HttpRequest;
import com.google.api.client.http.HttpRequestInitializer;
import com.google.api.client.http.HttpResponse;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.http.UriTemplate;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.util.Data;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import com.google.api.client.util.Preconditions;
import com.google.api.services.drive.DriveRequest;
import com.google.api.services.drive.DriveRequestInitializer;
import com.google.api.services.drive.model.ChangeList;
import com.google.api.services.drive.model.Channel;
import com.google.api.services.drive.model.Comment;
import com.google.api.services.drive.model.CommentList;
import com.google.api.services.drive.model.File;
import com.google.api.services.drive.model.FileList;
import com.google.api.services.drive.model.GeneratedIds;
import com.google.api.services.drive.model.Permission;
import com.google.api.services.drive.model.PermissionList;
import com.google.api.services.drive.model.Reply;
import com.google.api.services.drive.model.ReplyList;
import com.google.api.services.drive.model.Revision;
import com.google.api.services.drive.model.RevisionList;
import com.google.api.services.drive.model.StartPageToken;
import com.google.api.services.drive.model.TeamDrive;
import com.google.api.services.drive.model.TeamDriveList;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class Drive
extends AbstractGoogleJsonClient {
    public static final String DEFAULT_BASE_URL = "https://www.googleapis.com/drive/v3/";
    public static final String DEFAULT_BATCH_PATH = "batch/drive/v3";
    public static final String DEFAULT_ROOT_URL = "https://www.googleapis.com/";
    public static final String DEFAULT_SERVICE_PATH = "drive/v3/";

    static {
        boolean bl = GoogleUtils.MAJOR_VERSION == 1 && GoogleUtils.MINOR_VERSION >= 15;
        Object[] arrobject = new Object[]{GoogleUtils.VERSION};
        Preconditions.checkState((boolean)bl, (String)"You are currently running with version %s of google-api-client. You need at least version 1.15 of google-api-client to run version 1.25.0 of the Drive API library.", (Object[])arrobject);
    }

    public Drive(HttpTransport httpTransport, JsonFactory jsonFactory, HttpRequestInitializer httpRequestInitializer) {
        this(new Builder(httpTransport, jsonFactory, httpRequestInitializer));
    }

    Drive(Builder builder) {
        super((AbstractGoogleJsonClient.Builder)builder);
    }

    public About about() {
        return new About();
    }

    public Changes changes() {
        return new Changes();
    }

    public Channels channels() {
        return new Channels();
    }

    public Comments comments() {
        return new Comments();
    }

    public Files files() {
        return new Files();
    }

    protected void initialize(AbstractGoogleClientRequest<?> abstractGoogleClientRequest) throws IOException {
        super.initialize(abstractGoogleClientRequest);
    }

    public Permissions permissions() {
        return new Permissions();
    }

    public Replies replies() {
        return new Replies();
    }

    public Revisions revisions() {
        return new Revisions();
    }

    public Teamdrives teamdrives() {
        return new Teamdrives();
    }

    public class About {
        public Get get() throws IOException {
            Get get = new Get();
            Drive.this.initialize((AbstractGoogleClientRequest<?>)get);
            return get;
        }

        public class Get
        extends DriveRequest<com.google.api.services.drive.model.About> {
            private static final String REST_PATH = "about";

            protected Get() {
                super(Drive.this, "GET", REST_PATH, null, com.google.api.services.drive.model.About.class);
            }

            public HttpRequest buildHttpRequestUsingHead() throws IOException {
                return super.buildHttpRequestUsingHead();
            }

            public HttpResponse executeUsingHead() throws IOException {
                return super.executeUsingHead();
            }

            public Get set(String string2, Object object) {
                return (Get)super.set(string2, object);
            }

            public Get setAlt(String string2) {
                return (Get)super.setAlt(string2);
            }

            public Get setFields(String string2) {
                return (Get)super.setFields(string2);
            }

            public Get setKey(String string2) {
                return (Get)super.setKey(string2);
            }

            public Get setOauthToken(String string2) {
                return (Get)super.setOauthToken(string2);
            }

            public Get setPrettyPrint(Boolean bl) {
                return (Get)super.setPrettyPrint(bl);
            }

            public Get setQuotaUser(String string2) {
                return (Get)super.setQuotaUser(string2);
            }

            public Get setUserIp(String string2) {
                return (Get)super.setUserIp(string2);
            }
        }

    }

    public static final class Builder
    extends AbstractGoogleJsonClient.Builder {
        public Builder(HttpTransport httpTransport, JsonFactory jsonFactory, HttpRequestInitializer httpRequestInitializer) {
            super(httpTransport, jsonFactory, Drive.DEFAULT_ROOT_URL, Drive.DEFAULT_SERVICE_PATH, httpRequestInitializer, false);
            this.setBatchPath(Drive.DEFAULT_BATCH_PATH);
        }

        public Drive build() {
            return new Drive(this);
        }

        public Builder setApplicationName(String string2) {
            return (Builder)super.setApplicationName(string2);
        }

        public Builder setBatchPath(String string2) {
            return (Builder)super.setBatchPath(string2);
        }

        public Builder setDriveRequestInitializer(DriveRequestInitializer driveRequestInitializer) {
            return (Builder)super.setGoogleClientRequestInitializer((GoogleClientRequestInitializer)driveRequestInitializer);
        }

        public Builder setGoogleClientRequestInitializer(GoogleClientRequestInitializer googleClientRequestInitializer) {
            return (Builder)super.setGoogleClientRequestInitializer(googleClientRequestInitializer);
        }

        public Builder setHttpRequestInitializer(HttpRequestInitializer httpRequestInitializer) {
            return (Builder)super.setHttpRequestInitializer(httpRequestInitializer);
        }

        public Builder setRootUrl(String string2) {
            return (Builder)super.setRootUrl(string2);
        }

        public Builder setServicePath(String string2) {
            return (Builder)super.setServicePath(string2);
        }

        public Builder setSuppressAllChecks(boolean bl) {
            return (Builder)super.setSuppressAllChecks(bl);
        }

        public Builder setSuppressPatternChecks(boolean bl) {
            return (Builder)super.setSuppressPatternChecks(bl);
        }

        public Builder setSuppressRequiredParameterChecks(boolean bl) {
            return (Builder)super.setSuppressRequiredParameterChecks(bl);
        }
    }

    public class Changes {
        public GetStartPageToken getStartPageToken() throws IOException {
            GetStartPageToken getStartPageToken = new GetStartPageToken();
            Drive.this.initialize((AbstractGoogleClientRequest<?>)getStartPageToken);
            return getStartPageToken;
        }

        public List list(String string2) throws IOException {
            List list = new List(string2);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)list);
            return list;
        }

        public Watch watch(String string2, Channel channel) throws IOException {
            Watch watch = new Watch(string2, channel);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)watch);
            return watch;
        }

        public class GetStartPageToken
        extends DriveRequest<StartPageToken> {
            private static final String REST_PATH = "changes/startPageToken";
            @Key
            private Boolean supportsTeamDrives;
            @Key
            private String teamDriveId;

            protected GetStartPageToken() {
                super(Drive.this, "GET", REST_PATH, null, StartPageToken.class);
            }

            public HttpRequest buildHttpRequestUsingHead() throws IOException {
                return super.buildHttpRequestUsingHead();
            }

            public HttpResponse executeUsingHead() throws IOException {
                return super.executeUsingHead();
            }

            public Boolean getSupportsTeamDrives() {
                return this.supportsTeamDrives;
            }

            public String getTeamDriveId() {
                return this.teamDriveId;
            }

            public boolean isSupportsTeamDrives() {
                Boolean bl = this.supportsTeamDrives;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.supportsTeamDrives;
                }
                return false;
            }

            public GetStartPageToken set(String string2, Object object) {
                return (GetStartPageToken)super.set(string2, object);
            }

            public GetStartPageToken setAlt(String string2) {
                return (GetStartPageToken)super.setAlt(string2);
            }

            public GetStartPageToken setFields(String string2) {
                return (GetStartPageToken)super.setFields(string2);
            }

            public GetStartPageToken setKey(String string2) {
                return (GetStartPageToken)super.setKey(string2);
            }

            public GetStartPageToken setOauthToken(String string2) {
                return (GetStartPageToken)super.setOauthToken(string2);
            }

            public GetStartPageToken setPrettyPrint(Boolean bl) {
                return (GetStartPageToken)super.setPrettyPrint(bl);
            }

            public GetStartPageToken setQuotaUser(String string2) {
                return (GetStartPageToken)super.setQuotaUser(string2);
            }

            public GetStartPageToken setSupportsTeamDrives(Boolean bl) {
                this.supportsTeamDrives = bl;
                return this;
            }

            public GetStartPageToken setTeamDriveId(String string2) {
                this.teamDriveId = string2;
                return this;
            }

            public GetStartPageToken setUserIp(String string2) {
                return (GetStartPageToken)super.setUserIp(string2);
            }
        }

        public class List
        extends DriveRequest<ChangeList> {
            private static final String REST_PATH = "changes";
            @Key
            private Boolean includeCorpusRemovals;
            @Key
            private Boolean includeRemoved;
            @Key
            private Boolean includeTeamDriveItems;
            @Key
            private Integer pageSize;
            @Key
            private String pageToken;
            @Key
            private Boolean restrictToMyDrive;
            @Key
            private String spaces;
            @Key
            private Boolean supportsTeamDrives;
            @Key
            private String teamDriveId;

            protected List(String string2) {
                super(Drive.this, "GET", REST_PATH, null, ChangeList.class);
                this.pageToken = (String)Preconditions.checkNotNull((Object)string2, (Object)"Required parameter pageToken must be specified.");
            }

            public HttpRequest buildHttpRequestUsingHead() throws IOException {
                return super.buildHttpRequestUsingHead();
            }

            public HttpResponse executeUsingHead() throws IOException {
                return super.executeUsingHead();
            }

            public Boolean getIncludeCorpusRemovals() {
                return this.includeCorpusRemovals;
            }

            public Boolean getIncludeRemoved() {
                return this.includeRemoved;
            }

            public Boolean getIncludeTeamDriveItems() {
                return this.includeTeamDriveItems;
            }

            public Integer getPageSize() {
                return this.pageSize;
            }

            public String getPageToken() {
                return this.pageToken;
            }

            public Boolean getRestrictToMyDrive() {
                return this.restrictToMyDrive;
            }

            public String getSpaces() {
                return this.spaces;
            }

            public Boolean getSupportsTeamDrives() {
                return this.supportsTeamDrives;
            }

            public String getTeamDriveId() {
                return this.teamDriveId;
            }

            public boolean isIncludeCorpusRemovals() {
                Boolean bl = this.includeCorpusRemovals;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.includeCorpusRemovals;
                }
                return false;
            }

            public boolean isIncludeRemoved() {
                Boolean bl = this.includeRemoved;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.includeRemoved;
                }
                return true;
            }

            public boolean isIncludeTeamDriveItems() {
                Boolean bl = this.includeTeamDriveItems;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.includeTeamDriveItems;
                }
                return false;
            }

            public boolean isRestrictToMyDrive() {
                Boolean bl = this.restrictToMyDrive;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.restrictToMyDrive;
                }
                return false;
            }

            public boolean isSupportsTeamDrives() {
                Boolean bl = this.supportsTeamDrives;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.supportsTeamDrives;
                }
                return false;
            }

            public List set(String string2, Object object) {
                return (List)super.set(string2, object);
            }

            public List setAlt(String string2) {
                return (List)super.setAlt(string2);
            }

            public List setFields(String string2) {
                return (List)super.setFields(string2);
            }

            public List setIncludeCorpusRemovals(Boolean bl) {
                this.includeCorpusRemovals = bl;
                return this;
            }

            public List setIncludeRemoved(Boolean bl) {
                this.includeRemoved = bl;
                return this;
            }

            public List setIncludeTeamDriveItems(Boolean bl) {
                this.includeTeamDriveItems = bl;
                return this;
            }

            public List setKey(String string2) {
                return (List)super.setKey(string2);
            }

            public List setOauthToken(String string2) {
                return (List)super.setOauthToken(string2);
            }

            public List setPageSize(Integer n2) {
                this.pageSize = n2;
                return this;
            }

            public List setPageToken(String string2) {
                this.pageToken = string2;
                return this;
            }

            public List setPrettyPrint(Boolean bl) {
                return (List)super.setPrettyPrint(bl);
            }

            public List setQuotaUser(String string2) {
                return (List)super.setQuotaUser(string2);
            }

            public List setRestrictToMyDrive(Boolean bl) {
                this.restrictToMyDrive = bl;
                return this;
            }

            public List setSpaces(String string2) {
                this.spaces = string2;
                return this;
            }

            public List setSupportsTeamDrives(Boolean bl) {
                this.supportsTeamDrives = bl;
                return this;
            }

            public List setTeamDriveId(String string2) {
                this.teamDriveId = string2;
                return this;
            }

            public List setUserIp(String string2) {
                return (List)super.setUserIp(string2);
            }
        }

        public class Watch
        extends DriveRequest<Channel> {
            private static final String REST_PATH = "changes/watch";
            @Key
            private Boolean includeCorpusRemovals;
            @Key
            private Boolean includeRemoved;
            @Key
            private Boolean includeTeamDriveItems;
            @Key
            private Integer pageSize;
            @Key
            private String pageToken;
            @Key
            private Boolean restrictToMyDrive;
            @Key
            private String spaces;
            @Key
            private Boolean supportsTeamDrives;
            @Key
            private String teamDriveId;

            protected Watch(String string2, Channel channel) {
                super(Drive.this, "POST", REST_PATH, (Object)channel, Channel.class);
                this.pageToken = (String)Preconditions.checkNotNull((Object)string2, (Object)"Required parameter pageToken must be specified.");
            }

            public Boolean getIncludeCorpusRemovals() {
                return this.includeCorpusRemovals;
            }

            public Boolean getIncludeRemoved() {
                return this.includeRemoved;
            }

            public Boolean getIncludeTeamDriveItems() {
                return this.includeTeamDriveItems;
            }

            public Integer getPageSize() {
                return this.pageSize;
            }

            public String getPageToken() {
                return this.pageToken;
            }

            public Boolean getRestrictToMyDrive() {
                return this.restrictToMyDrive;
            }

            public String getSpaces() {
                return this.spaces;
            }

            public Boolean getSupportsTeamDrives() {
                return this.supportsTeamDrives;
            }

            public String getTeamDriveId() {
                return this.teamDriveId;
            }

            public boolean isIncludeCorpusRemovals() {
                Boolean bl = this.includeCorpusRemovals;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.includeCorpusRemovals;
                }
                return false;
            }

            public boolean isIncludeRemoved() {
                Boolean bl = this.includeRemoved;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.includeRemoved;
                }
                return true;
            }

            public boolean isIncludeTeamDriveItems() {
                Boolean bl = this.includeTeamDriveItems;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.includeTeamDriveItems;
                }
                return false;
            }

            public boolean isRestrictToMyDrive() {
                Boolean bl = this.restrictToMyDrive;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.restrictToMyDrive;
                }
                return false;
            }

            public boolean isSupportsTeamDrives() {
                Boolean bl = this.supportsTeamDrives;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.supportsTeamDrives;
                }
                return false;
            }

            public Watch set(String string2, Object object) {
                return (Watch)super.set(string2, object);
            }

            public Watch setAlt(String string2) {
                return (Watch)super.setAlt(string2);
            }

            public Watch setFields(String string2) {
                return (Watch)super.setFields(string2);
            }

            public Watch setIncludeCorpusRemovals(Boolean bl) {
                this.includeCorpusRemovals = bl;
                return this;
            }

            public Watch setIncludeRemoved(Boolean bl) {
                this.includeRemoved = bl;
                return this;
            }

            public Watch setIncludeTeamDriveItems(Boolean bl) {
                this.includeTeamDriveItems = bl;
                return this;
            }

            public Watch setKey(String string2) {
                return (Watch)super.setKey(string2);
            }

            public Watch setOauthToken(String string2) {
                return (Watch)super.setOauthToken(string2);
            }

            public Watch setPageSize(Integer n2) {
                this.pageSize = n2;
                return this;
            }

            public Watch setPageToken(String string2) {
                this.pageToken = string2;
                return this;
            }

            public Watch setPrettyPrint(Boolean bl) {
                return (Watch)super.setPrettyPrint(bl);
            }

            public Watch setQuotaUser(String string2) {
                return (Watch)super.setQuotaUser(string2);
            }

            public Watch setRestrictToMyDrive(Boolean bl) {
                this.restrictToMyDrive = bl;
                return this;
            }

            public Watch setSpaces(String string2) {
                this.spaces = string2;
                return this;
            }

            public Watch setSupportsTeamDrives(Boolean bl) {
                this.supportsTeamDrives = bl;
                return this;
            }

            public Watch setTeamDriveId(String string2) {
                this.teamDriveId = string2;
                return this;
            }

            public Watch setUserIp(String string2) {
                return (Watch)super.setUserIp(string2);
            }
        }

    }

    public class Channels {
        public Stop stop(Channel channel) throws IOException {
            Stop stop = new Stop(channel);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)stop);
            return stop;
        }

        public class Stop
        extends DriveRequest<Void> {
            private static final String REST_PATH = "channels/stop";

            protected Stop(Channel channel) {
                super(Drive.this, "POST", REST_PATH, (Object)channel, Void.class);
            }

            public Stop set(String string2, Object object) {
                return (Stop)super.set(string2, object);
            }

            public Stop setAlt(String string2) {
                return (Stop)super.setAlt(string2);
            }

            public Stop setFields(String string2) {
                return (Stop)super.setFields(string2);
            }

            public Stop setKey(String string2) {
                return (Stop)super.setKey(string2);
            }

            public Stop setOauthToken(String string2) {
                return (Stop)super.setOauthToken(string2);
            }

            public Stop setPrettyPrint(Boolean bl) {
                return (Stop)super.setPrettyPrint(bl);
            }

            public Stop setQuotaUser(String string2) {
                return (Stop)super.setQuotaUser(string2);
            }

            public Stop setUserIp(String string2) {
                return (Stop)super.setUserIp(string2);
            }
        }

    }

    public class Comments {
        public Create create(String string2, Comment comment) throws IOException {
            Create create = new Create(string2, comment);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)create);
            return create;
        }

        public Delete delete(String string2, String string3) throws IOException {
            Delete delete = new Delete(string2, string3);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)delete);
            return delete;
        }

        public Get get(String string2, String string3) throws IOException {
            Get get = new Get(string2, string3);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)get);
            return get;
        }

        public List list(String string2) throws IOException {
            List list = new List(string2);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)list);
            return list;
        }

        public Update update(String string2, String string3, Comment comment) throws IOException {
            Update update = new Update(string2, string3, comment);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)update);
            return update;
        }

        public class Create
        extends DriveRequest<Comment> {
            private static final String REST_PATH = "files/{fileId}/comments";
            @Key
            private String fileId;

            protected Create(String string2, Comment comment) {
                super(Drive.this, "POST", REST_PATH, (Object)comment, Comment.class);
                this.fileId = (String)Preconditions.checkNotNull((Object)string2, (Object)"Required parameter fileId must be specified.");
                this.checkRequiredParameter((Object)comment, "content");
                this.checkRequiredParameter((Object)comment.getContent(), "Comment.getContent()");
            }

            public String getFileId() {
                return this.fileId;
            }

            public Create set(String string2, Object object) {
                return (Create)super.set(string2, object);
            }

            public Create setAlt(String string2) {
                return (Create)super.setAlt(string2);
            }

            public Create setFields(String string2) {
                return (Create)super.setFields(string2);
            }

            public Create setFileId(String string2) {
                this.fileId = string2;
                return this;
            }

            public Create setKey(String string2) {
                return (Create)super.setKey(string2);
            }

            public Create setOauthToken(String string2) {
                return (Create)super.setOauthToken(string2);
            }

            public Create setPrettyPrint(Boolean bl) {
                return (Create)super.setPrettyPrint(bl);
            }

            public Create setQuotaUser(String string2) {
                return (Create)super.setQuotaUser(string2);
            }

            public Create setUserIp(String string2) {
                return (Create)super.setUserIp(string2);
            }
        }

        public class Delete
        extends DriveRequest<Void> {
            private static final String REST_PATH = "files/{fileId}/comments/{commentId}";
            @Key
            private String commentId;
            @Key
            private String fileId;

            protected Delete(String string2, String string3) {
                super(Drive.this, "DELETE", REST_PATH, null, Void.class);
                this.fileId = (String)Preconditions.checkNotNull((Object)string2, (Object)"Required parameter fileId must be specified.");
                this.commentId = (String)Preconditions.checkNotNull((Object)string3, (Object)"Required parameter commentId must be specified.");
            }

            public String getCommentId() {
                return this.commentId;
            }

            public String getFileId() {
                return this.fileId;
            }

            public Delete set(String string2, Object object) {
                return (Delete)super.set(string2, object);
            }

            public Delete setAlt(String string2) {
                return (Delete)super.setAlt(string2);
            }

            public Delete setCommentId(String string2) {
                this.commentId = string2;
                return this;
            }

            public Delete setFields(String string2) {
                return (Delete)super.setFields(string2);
            }

            public Delete setFileId(String string2) {
                this.fileId = string2;
                return this;
            }

            public Delete setKey(String string2) {
                return (Delete)super.setKey(string2);
            }

            public Delete setOauthToken(String string2) {
                return (Delete)super.setOauthToken(string2);
            }

            public Delete setPrettyPrint(Boolean bl) {
                return (Delete)super.setPrettyPrint(bl);
            }

            public Delete setQuotaUser(String string2) {
                return (Delete)super.setQuotaUser(string2);
            }

            public Delete setUserIp(String string2) {
                return (Delete)super.setUserIp(string2);
            }
        }

        public class Get
        extends DriveRequest<Comment> {
            private static final String REST_PATH = "files/{fileId}/comments/{commentId}";
            @Key
            private String commentId;
            @Key
            private String fileId;
            @Key
            private Boolean includeDeleted;

            protected Get(String string2, String string3) {
                super(Drive.this, "GET", REST_PATH, null, Comment.class);
                this.fileId = (String)Preconditions.checkNotNull((Object)string2, (Object)"Required parameter fileId must be specified.");
                this.commentId = (String)Preconditions.checkNotNull((Object)string3, (Object)"Required parameter commentId must be specified.");
            }

            public HttpRequest buildHttpRequestUsingHead() throws IOException {
                return super.buildHttpRequestUsingHead();
            }

            public HttpResponse executeUsingHead() throws IOException {
                return super.executeUsingHead();
            }

            public String getCommentId() {
                return this.commentId;
            }

            public String getFileId() {
                return this.fileId;
            }

            public Boolean getIncludeDeleted() {
                return this.includeDeleted;
            }

            public boolean isIncludeDeleted() {
                Boolean bl = this.includeDeleted;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.includeDeleted;
                }
                return false;
            }

            public Get set(String string2, Object object) {
                return (Get)super.set(string2, object);
            }

            public Get setAlt(String string2) {
                return (Get)super.setAlt(string2);
            }

            public Get setCommentId(String string2) {
                this.commentId = string2;
                return this;
            }

            public Get setFields(String string2) {
                return (Get)super.setFields(string2);
            }

            public Get setFileId(String string2) {
                this.fileId = string2;
                return this;
            }

            public Get setIncludeDeleted(Boolean bl) {
                this.includeDeleted = bl;
                return this;
            }

            public Get setKey(String string2) {
                return (Get)super.setKey(string2);
            }

            public Get setOauthToken(String string2) {
                return (Get)super.setOauthToken(string2);
            }

            public Get setPrettyPrint(Boolean bl) {
                return (Get)super.setPrettyPrint(bl);
            }

            public Get setQuotaUser(String string2) {
                return (Get)super.setQuotaUser(string2);
            }

            public Get setUserIp(String string2) {
                return (Get)super.setUserIp(string2);
            }
        }

        public class List
        extends DriveRequest<CommentList> {
            private static final String REST_PATH = "files/{fileId}/comments";
            @Key
            private String fileId;
            @Key
            private Boolean includeDeleted;
            @Key
            private Integer pageSize;
            @Key
            private String pageToken;
            @Key
            private String startModifiedTime;

            protected List(String string2) {
                super(Drive.this, "GET", REST_PATH, null, CommentList.class);
                this.fileId = (String)Preconditions.checkNotNull((Object)string2, (Object)"Required parameter fileId must be specified.");
            }

            public HttpRequest buildHttpRequestUsingHead() throws IOException {
                return super.buildHttpRequestUsingHead();
            }

            public HttpResponse executeUsingHead() throws IOException {
                return super.executeUsingHead();
            }

            public String getFileId() {
                return this.fileId;
            }

            public Boolean getIncludeDeleted() {
                return this.includeDeleted;
            }

            public Integer getPageSize() {
                return this.pageSize;
            }

            public String getPageToken() {
                return this.pageToken;
            }

            public String getStartModifiedTime() {
                return this.startModifiedTime;
            }

            public boolean isIncludeDeleted() {
                Boolean bl = this.includeDeleted;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.includeDeleted;
                }
                return false;
            }

            public List set(String string2, Object object) {
                return (List)super.set(string2, object);
            }

            public List setAlt(String string2) {
                return (List)super.setAlt(string2);
            }

            public List setFields(String string2) {
                return (List)super.setFields(string2);
            }

            public List setFileId(String string2) {
                this.fileId = string2;
                return this;
            }

            public List setIncludeDeleted(Boolean bl) {
                this.includeDeleted = bl;
                return this;
            }

            public List setKey(String string2) {
                return (List)super.setKey(string2);
            }

            public List setOauthToken(String string2) {
                return (List)super.setOauthToken(string2);
            }

            public List setPageSize(Integer n2) {
                this.pageSize = n2;
                return this;
            }

            public List setPageToken(String string2) {
                this.pageToken = string2;
                return this;
            }

            public List setPrettyPrint(Boolean bl) {
                return (List)super.setPrettyPrint(bl);
            }

            public List setQuotaUser(String string2) {
                return (List)super.setQuotaUser(string2);
            }

            public List setStartModifiedTime(String string2) {
                this.startModifiedTime = string2;
                return this;
            }

            public List setUserIp(String string2) {
                return (List)super.setUserIp(string2);
            }
        }

        public class Update
        extends DriveRequest<Comment> {
            private static final String REST_PATH = "files/{fileId}/comments/{commentId}";
            @Key
            private String commentId;
            @Key
            private String fileId;

            protected Update(String string2, String string3, Comment comment) {
                super(Drive.this, "PATCH", REST_PATH, (Object)comment, Comment.class);
                this.fileId = (String)Preconditions.checkNotNull((Object)string2, (Object)"Required parameter fileId must be specified.");
                this.commentId = (String)Preconditions.checkNotNull((Object)string3, (Object)"Required parameter commentId must be specified.");
                this.checkRequiredParameter((Object)comment, "content");
                this.checkRequiredParameter((Object)comment.getContent(), "Comment.getContent()");
            }

            public String getCommentId() {
                return this.commentId;
            }

            public String getFileId() {
                return this.fileId;
            }

            public Update set(String string2, Object object) {
                return (Update)super.set(string2, object);
            }

            public Update setAlt(String string2) {
                return (Update)super.setAlt(string2);
            }

            public Update setCommentId(String string2) {
                this.commentId = string2;
                return this;
            }

            public Update setFields(String string2) {
                return (Update)super.setFields(string2);
            }

            public Update setFileId(String string2) {
                this.fileId = string2;
                return this;
            }

            public Update setKey(String string2) {
                return (Update)super.setKey(string2);
            }

            public Update setOauthToken(String string2) {
                return (Update)super.setOauthToken(string2);
            }

            public Update setPrettyPrint(Boolean bl) {
                return (Update)super.setPrettyPrint(bl);
            }

            public Update setQuotaUser(String string2) {
                return (Update)super.setQuotaUser(string2);
            }

            public Update setUserIp(String string2) {
                return (Update)super.setUserIp(string2);
            }
        }

    }

    public class Files {
        public Copy copy(String string2, File file) throws IOException {
            Copy copy = new Copy(string2, file);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)copy);
            return copy;
        }

        public Create create(File file) throws IOException {
            Create create = new Create(file);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)create);
            return create;
        }

        public Create create(File file, AbstractInputStreamContent abstractInputStreamContent) throws IOException {
            Create create = new Create(file, abstractInputStreamContent);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)create);
            return create;
        }

        public Delete delete(String string2) throws IOException {
            Delete delete = new Delete(string2);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)delete);
            return delete;
        }

        public EmptyTrash emptyTrash() throws IOException {
            EmptyTrash emptyTrash = new EmptyTrash();
            Drive.this.initialize((AbstractGoogleClientRequest<?>)emptyTrash);
            return emptyTrash;
        }

        public Export export(String string2, String string3) throws IOException {
            Export export = new Export(string2, string3);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)export);
            return export;
        }

        public GenerateIds generateIds() throws IOException {
            GenerateIds generateIds = new GenerateIds();
            Drive.this.initialize((AbstractGoogleClientRequest<?>)generateIds);
            return generateIds;
        }

        public Get get(String string2) throws IOException {
            Get get = new Get(string2);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)get);
            return get;
        }

        public List list() throws IOException {
            List list = new List();
            Drive.this.initialize((AbstractGoogleClientRequest<?>)list);
            return list;
        }

        public Update update(String string2, File file) throws IOException {
            Update update = new Update(string2, file);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)update);
            return update;
        }

        public Update update(String string2, File file, AbstractInputStreamContent abstractInputStreamContent) throws IOException {
            Update update = new Update(string2, file, abstractInputStreamContent);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)update);
            return update;
        }

        public Watch watch(String string2, Channel channel) throws IOException {
            Watch watch = new Watch(string2, channel);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)watch);
            return watch;
        }

        public class Copy
        extends DriveRequest<File> {
            private static final String REST_PATH = "files/{fileId}/copy";
            @Key
            private String fileId;
            @Key
            private Boolean ignoreDefaultVisibility;
            @Key
            private Boolean keepRevisionForever;
            @Key
            private String ocrLanguage;
            @Key
            private Boolean supportsTeamDrives;

            protected Copy(String string2, File file) {
                super(Drive.this, "POST", REST_PATH, (Object)file, File.class);
                this.fileId = (String)Preconditions.checkNotNull((Object)string2, (Object)"Required parameter fileId must be specified.");
            }

            public String getFileId() {
                return this.fileId;
            }

            public Boolean getIgnoreDefaultVisibility() {
                return this.ignoreDefaultVisibility;
            }

            public Boolean getKeepRevisionForever() {
                return this.keepRevisionForever;
            }

            public String getOcrLanguage() {
                return this.ocrLanguage;
            }

            public Boolean getSupportsTeamDrives() {
                return this.supportsTeamDrives;
            }

            public boolean isIgnoreDefaultVisibility() {
                Boolean bl = this.ignoreDefaultVisibility;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.ignoreDefaultVisibility;
                }
                return false;
            }

            public boolean isKeepRevisionForever() {
                Boolean bl = this.keepRevisionForever;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.keepRevisionForever;
                }
                return false;
            }

            public boolean isSupportsTeamDrives() {
                Boolean bl = this.supportsTeamDrives;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.supportsTeamDrives;
                }
                return false;
            }

            public Copy set(String string2, Object object) {
                return (Copy)super.set(string2, object);
            }

            public Copy setAlt(String string2) {
                return (Copy)super.setAlt(string2);
            }

            public Copy setFields(String string2) {
                return (Copy)super.setFields(string2);
            }

            public Copy setFileId(String string2) {
                this.fileId = string2;
                return this;
            }

            public Copy setIgnoreDefaultVisibility(Boolean bl) {
                this.ignoreDefaultVisibility = bl;
                return this;
            }

            public Copy setKeepRevisionForever(Boolean bl) {
                this.keepRevisionForever = bl;
                return this;
            }

            public Copy setKey(String string2) {
                return (Copy)super.setKey(string2);
            }

            public Copy setOauthToken(String string2) {
                return (Copy)super.setOauthToken(string2);
            }

            public Copy setOcrLanguage(String string2) {
                this.ocrLanguage = string2;
                return this;
            }

            public Copy setPrettyPrint(Boolean bl) {
                return (Copy)super.setPrettyPrint(bl);
            }

            public Copy setQuotaUser(String string2) {
                return (Copy)super.setQuotaUser(string2);
            }

            public Copy setSupportsTeamDrives(Boolean bl) {
                this.supportsTeamDrives = bl;
                return this;
            }

            public Copy setUserIp(String string2) {
                return (Copy)super.setUserIp(string2);
            }
        }

        public class Create
        extends DriveRequest<File> {
            private static final String REST_PATH = "files";
            @Key
            private Boolean ignoreDefaultVisibility;
            @Key
            private Boolean keepRevisionForever;
            @Key
            private String ocrLanguage;
            @Key
            private Boolean supportsTeamDrives;
            @Key
            private Boolean useContentAsIndexableText;

            protected Create(File file) {
                super(Drive.this, "POST", REST_PATH, (Object)file, File.class);
            }

            protected Create(File file, AbstractInputStreamContent abstractInputStreamContent) {
                Drive drive = Drive.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("/upload/");
                stringBuilder.append(Drive.this.getServicePath());
                stringBuilder.append(REST_PATH);
                super(drive, "POST", stringBuilder.toString(), (Object)file, File.class);
                this.initializeMediaUpload(abstractInputStreamContent);
            }

            public Boolean getIgnoreDefaultVisibility() {
                return this.ignoreDefaultVisibility;
            }

            public Boolean getKeepRevisionForever() {
                return this.keepRevisionForever;
            }

            public String getOcrLanguage() {
                return this.ocrLanguage;
            }

            public Boolean getSupportsTeamDrives() {
                return this.supportsTeamDrives;
            }

            public Boolean getUseContentAsIndexableText() {
                return this.useContentAsIndexableText;
            }

            public boolean isIgnoreDefaultVisibility() {
                Boolean bl = this.ignoreDefaultVisibility;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.ignoreDefaultVisibility;
                }
                return false;
            }

            public boolean isKeepRevisionForever() {
                Boolean bl = this.keepRevisionForever;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.keepRevisionForever;
                }
                return false;
            }

            public boolean isSupportsTeamDrives() {
                Boolean bl = this.supportsTeamDrives;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.supportsTeamDrives;
                }
                return false;
            }

            public boolean isUseContentAsIndexableText() {
                Boolean bl = this.useContentAsIndexableText;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.useContentAsIndexableText;
                }
                return false;
            }

            public Create set(String string2, Object object) {
                return (Create)super.set(string2, object);
            }

            public Create setAlt(String string2) {
                return (Create)super.setAlt(string2);
            }

            public Create setFields(String string2) {
                return (Create)super.setFields(string2);
            }

            public Create setIgnoreDefaultVisibility(Boolean bl) {
                this.ignoreDefaultVisibility = bl;
                return this;
            }

            public Create setKeepRevisionForever(Boolean bl) {
                this.keepRevisionForever = bl;
                return this;
            }

            public Create setKey(String string2) {
                return (Create)super.setKey(string2);
            }

            public Create setOauthToken(String string2) {
                return (Create)super.setOauthToken(string2);
            }

            public Create setOcrLanguage(String string2) {
                this.ocrLanguage = string2;
                return this;
            }

            public Create setPrettyPrint(Boolean bl) {
                return (Create)super.setPrettyPrint(bl);
            }

            public Create setQuotaUser(String string2) {
                return (Create)super.setQuotaUser(string2);
            }

            public Create setSupportsTeamDrives(Boolean bl) {
                this.supportsTeamDrives = bl;
                return this;
            }

            public Create setUseContentAsIndexableText(Boolean bl) {
                this.useContentAsIndexableText = bl;
                return this;
            }

            public Create setUserIp(String string2) {
                return (Create)super.setUserIp(string2);
            }
        }

        public class Delete
        extends DriveRequest<Void> {
            private static final String REST_PATH = "files/{fileId}";
            @Key
            private String fileId;
            @Key
            private Boolean supportsTeamDrives;

            protected Delete(String string2) {
                super(Drive.this, "DELETE", REST_PATH, null, Void.class);
                this.fileId = (String)Preconditions.checkNotNull((Object)string2, (Object)"Required parameter fileId must be specified.");
            }

            public String getFileId() {
                return this.fileId;
            }

            public Boolean getSupportsTeamDrives() {
                return this.supportsTeamDrives;
            }

            public boolean isSupportsTeamDrives() {
                Boolean bl = this.supportsTeamDrives;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.supportsTeamDrives;
                }
                return false;
            }

            public Delete set(String string2, Object object) {
                return (Delete)super.set(string2, object);
            }

            public Delete setAlt(String string2) {
                return (Delete)super.setAlt(string2);
            }

            public Delete setFields(String string2) {
                return (Delete)super.setFields(string2);
            }

            public Delete setFileId(String string2) {
                this.fileId = string2;
                return this;
            }

            public Delete setKey(String string2) {
                return (Delete)super.setKey(string2);
            }

            public Delete setOauthToken(String string2) {
                return (Delete)super.setOauthToken(string2);
            }

            public Delete setPrettyPrint(Boolean bl) {
                return (Delete)super.setPrettyPrint(bl);
            }

            public Delete setQuotaUser(String string2) {
                return (Delete)super.setQuotaUser(string2);
            }

            public Delete setSupportsTeamDrives(Boolean bl) {
                this.supportsTeamDrives = bl;
                return this;
            }

            public Delete setUserIp(String string2) {
                return (Delete)super.setUserIp(string2);
            }
        }

        public class EmptyTrash
        extends DriveRequest<Void> {
            private static final String REST_PATH = "files/trash";

            protected EmptyTrash() {
                super(Drive.this, "DELETE", REST_PATH, null, Void.class);
            }

            public EmptyTrash set(String string2, Object object) {
                return (EmptyTrash)super.set(string2, object);
            }

            public EmptyTrash setAlt(String string2) {
                return (EmptyTrash)super.setAlt(string2);
            }

            public EmptyTrash setFields(String string2) {
                return (EmptyTrash)super.setFields(string2);
            }

            public EmptyTrash setKey(String string2) {
                return (EmptyTrash)super.setKey(string2);
            }

            public EmptyTrash setOauthToken(String string2) {
                return (EmptyTrash)super.setOauthToken(string2);
            }

            public EmptyTrash setPrettyPrint(Boolean bl) {
                return (EmptyTrash)super.setPrettyPrint(bl);
            }

            public EmptyTrash setQuotaUser(String string2) {
                return (EmptyTrash)super.setQuotaUser(string2);
            }

            public EmptyTrash setUserIp(String string2) {
                return (EmptyTrash)super.setUserIp(string2);
            }
        }

        public class Export
        extends DriveRequest<Void> {
            private static final String REST_PATH = "files/{fileId}/export";
            @Key
            private String fileId;
            @Key
            private String mimeType;

            protected Export(String string2, String string3) {
                super(Drive.this, "GET", REST_PATH, null, Void.class);
                this.fileId = (String)Preconditions.checkNotNull((Object)string2, (Object)"Required parameter fileId must be specified.");
                this.mimeType = (String)Preconditions.checkNotNull((Object)string3, (Object)"Required parameter mimeType must be specified.");
                this.initializeMediaDownload();
            }

            public HttpRequest buildHttpRequestUsingHead() throws IOException {
                return super.buildHttpRequestUsingHead();
            }

            public HttpResponse executeMedia() throws IOException {
                return super.executeMedia();
            }

            public void executeMediaAndDownloadTo(OutputStream outputStream) throws IOException {
                super.executeMediaAndDownloadTo(outputStream);
            }

            public InputStream executeMediaAsInputStream() throws IOException {
                return super.executeMediaAsInputStream();
            }

            public HttpResponse executeUsingHead() throws IOException {
                return super.executeUsingHead();
            }

            public String getFileId() {
                return this.fileId;
            }

            public String getMimeType() {
                return this.mimeType;
            }

            public Export set(String string2, Object object) {
                return (Export)super.set(string2, object);
            }

            public Export setAlt(String string2) {
                return (Export)super.setAlt(string2);
            }

            public Export setFields(String string2) {
                return (Export)super.setFields(string2);
            }

            public Export setFileId(String string2) {
                this.fileId = string2;
                return this;
            }

            public Export setKey(String string2) {
                return (Export)super.setKey(string2);
            }

            public Export setMimeType(String string2) {
                this.mimeType = string2;
                return this;
            }

            public Export setOauthToken(String string2) {
                return (Export)super.setOauthToken(string2);
            }

            public Export setPrettyPrint(Boolean bl) {
                return (Export)super.setPrettyPrint(bl);
            }

            public Export setQuotaUser(String string2) {
                return (Export)super.setQuotaUser(string2);
            }

            public Export setUserIp(String string2) {
                return (Export)super.setUserIp(string2);
            }
        }

        public class GenerateIds
        extends DriveRequest<GeneratedIds> {
            private static final String REST_PATH = "files/generateIds";
            @Key
            private Integer count;
            @Key
            private String space;

            protected GenerateIds() {
                super(Drive.this, "GET", REST_PATH, null, GeneratedIds.class);
            }

            public HttpRequest buildHttpRequestUsingHead() throws IOException {
                return super.buildHttpRequestUsingHead();
            }

            public HttpResponse executeUsingHead() throws IOException {
                return super.executeUsingHead();
            }

            public Integer getCount() {
                return this.count;
            }

            public String getSpace() {
                return this.space;
            }

            public GenerateIds set(String string2, Object object) {
                return (GenerateIds)super.set(string2, object);
            }

            public GenerateIds setAlt(String string2) {
                return (GenerateIds)super.setAlt(string2);
            }

            public GenerateIds setCount(Integer n2) {
                this.count = n2;
                return this;
            }

            public GenerateIds setFields(String string2) {
                return (GenerateIds)super.setFields(string2);
            }

            public GenerateIds setKey(String string2) {
                return (GenerateIds)super.setKey(string2);
            }

            public GenerateIds setOauthToken(String string2) {
                return (GenerateIds)super.setOauthToken(string2);
            }

            public GenerateIds setPrettyPrint(Boolean bl) {
                return (GenerateIds)super.setPrettyPrint(bl);
            }

            public GenerateIds setQuotaUser(String string2) {
                return (GenerateIds)super.setQuotaUser(string2);
            }

            public GenerateIds setSpace(String string2) {
                this.space = string2;
                return this;
            }

            public GenerateIds setUserIp(String string2) {
                return (GenerateIds)super.setUserIp(string2);
            }
        }

        public class Get
        extends DriveRequest<File> {
            private static final String REST_PATH = "files/{fileId}";
            @Key
            private Boolean acknowledgeAbuse;
            @Key
            private String fileId;
            @Key
            private Boolean supportsTeamDrives;

            protected Get(String string2) {
                super(Drive.this, "GET", REST_PATH, null, File.class);
                this.fileId = (String)Preconditions.checkNotNull((Object)string2, (Object)"Required parameter fileId must be specified.");
                this.initializeMediaDownload();
            }

            public GenericUrl buildHttpRequestUrl() {
                String string2;
                if ("media".equals(this.get((Object)"alt")) && this.getMediaHttpUploader() == null) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(Drive.this.getRootUrl());
                    stringBuilder.append("download/");
                    stringBuilder.append(Drive.this.getServicePath());
                    string2 = stringBuilder.toString();
                } else {
                    string2 = Drive.this.getBaseUrl();
                }
                return new GenericUrl(UriTemplate.expand(string2, this.getUriTemplate(), (Object)this, true));
            }

            public HttpRequest buildHttpRequestUsingHead() throws IOException {
                return super.buildHttpRequestUsingHead();
            }

            public HttpResponse executeMedia() throws IOException {
                return super.executeMedia();
            }

            public void executeMediaAndDownloadTo(OutputStream outputStream) throws IOException {
                super.executeMediaAndDownloadTo(outputStream);
            }

            public InputStream executeMediaAsInputStream() throws IOException {
                return super.executeMediaAsInputStream();
            }

            public HttpResponse executeUsingHead() throws IOException {
                return super.executeUsingHead();
            }

            public Boolean getAcknowledgeAbuse() {
                return this.acknowledgeAbuse;
            }

            public String getFileId() {
                return this.fileId;
            }

            public Boolean getSupportsTeamDrives() {
                return this.supportsTeamDrives;
            }

            public boolean isAcknowledgeAbuse() {
                Boolean bl = this.acknowledgeAbuse;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.acknowledgeAbuse;
                }
                return false;
            }

            public boolean isSupportsTeamDrives() {
                Boolean bl = this.supportsTeamDrives;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.supportsTeamDrives;
                }
                return false;
            }

            public Get set(String string2, Object object) {
                return (Get)super.set(string2, object);
            }

            public Get setAcknowledgeAbuse(Boolean bl) {
                this.acknowledgeAbuse = bl;
                return this;
            }

            public Get setAlt(String string2) {
                return (Get)super.setAlt(string2);
            }

            public Get setFields(String string2) {
                return (Get)super.setFields(string2);
            }

            public Get setFileId(String string2) {
                this.fileId = string2;
                return this;
            }

            public Get setKey(String string2) {
                return (Get)super.setKey(string2);
            }

            public Get setOauthToken(String string2) {
                return (Get)super.setOauthToken(string2);
            }

            public Get setPrettyPrint(Boolean bl) {
                return (Get)super.setPrettyPrint(bl);
            }

            public Get setQuotaUser(String string2) {
                return (Get)super.setQuotaUser(string2);
            }

            public Get setSupportsTeamDrives(Boolean bl) {
                this.supportsTeamDrives = bl;
                return this;
            }

            public Get setUserIp(String string2) {
                return (Get)super.setUserIp(string2);
            }
        }

        public class List
        extends DriveRequest<FileList> {
            private static final String REST_PATH = "files";
            @Key
            private String corpora;
            @Key
            private String corpus;
            @Key
            private Boolean includeTeamDriveItems;
            @Key
            private String orderBy;
            @Key
            private Integer pageSize;
            @Key
            private String pageToken;
            @Key
            private String q;
            @Key
            private String spaces;
            @Key
            private Boolean supportsTeamDrives;
            @Key
            private String teamDriveId;

            protected List() {
                super(Drive.this, "GET", REST_PATH, null, FileList.class);
            }

            public HttpRequest buildHttpRequestUsingHead() throws IOException {
                return super.buildHttpRequestUsingHead();
            }

            public HttpResponse executeUsingHead() throws IOException {
                return super.executeUsingHead();
            }

            public String getCorpora() {
                return this.corpora;
            }

            public String getCorpus() {
                return this.corpus;
            }

            public Boolean getIncludeTeamDriveItems() {
                return this.includeTeamDriveItems;
            }

            public String getOrderBy() {
                return this.orderBy;
            }

            public Integer getPageSize() {
                return this.pageSize;
            }

            public String getPageToken() {
                return this.pageToken;
            }

            public String getQ() {
                return this.q;
            }

            public String getSpaces() {
                return this.spaces;
            }

            public Boolean getSupportsTeamDrives() {
                return this.supportsTeamDrives;
            }

            public String getTeamDriveId() {
                return this.teamDriveId;
            }

            public boolean isIncludeTeamDriveItems() {
                Boolean bl = this.includeTeamDriveItems;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.includeTeamDriveItems;
                }
                return false;
            }

            public boolean isSupportsTeamDrives() {
                Boolean bl = this.supportsTeamDrives;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.supportsTeamDrives;
                }
                return false;
            }

            public List set(String string2, Object object) {
                return (List)super.set(string2, object);
            }

            public List setAlt(String string2) {
                return (List)super.setAlt(string2);
            }

            public List setCorpora(String string2) {
                this.corpora = string2;
                return this;
            }

            public List setCorpus(String string2) {
                this.corpus = string2;
                return this;
            }

            public List setFields(String string2) {
                return (List)super.setFields(string2);
            }

            public List setIncludeTeamDriveItems(Boolean bl) {
                this.includeTeamDriveItems = bl;
                return this;
            }

            public List setKey(String string2) {
                return (List)super.setKey(string2);
            }

            public List setOauthToken(String string2) {
                return (List)super.setOauthToken(string2);
            }

            public List setOrderBy(String string2) {
                this.orderBy = string2;
                return this;
            }

            public List setPageSize(Integer n2) {
                this.pageSize = n2;
                return this;
            }

            public List setPageToken(String string2) {
                this.pageToken = string2;
                return this;
            }

            public List setPrettyPrint(Boolean bl) {
                return (List)super.setPrettyPrint(bl);
            }

            public List setQ(String string2) {
                this.q = string2;
                return this;
            }

            public List setQuotaUser(String string2) {
                return (List)super.setQuotaUser(string2);
            }

            public List setSpaces(String string2) {
                this.spaces = string2;
                return this;
            }

            public List setSupportsTeamDrives(Boolean bl) {
                this.supportsTeamDrives = bl;
                return this;
            }

            public List setTeamDriveId(String string2) {
                this.teamDriveId = string2;
                return this;
            }

            public List setUserIp(String string2) {
                return (List)super.setUserIp(string2);
            }
        }

        public class Update
        extends DriveRequest<File> {
            private static final String REST_PATH = "files/{fileId}";
            @Key
            private String addParents;
            @Key
            private String fileId;
            @Key
            private Boolean keepRevisionForever;
            @Key
            private String ocrLanguage;
            @Key
            private String removeParents;
            @Key
            private Boolean supportsTeamDrives;
            @Key
            private Boolean useContentAsIndexableText;

            protected Update(String string2, File file) {
                super(Drive.this, "PATCH", REST_PATH, (Object)file, File.class);
                this.fileId = (String)Preconditions.checkNotNull((Object)string2, (Object)"Required parameter fileId must be specified.");
            }

            protected Update(String string2, File file, AbstractInputStreamContent abstractInputStreamContent) {
                Drive drive = Drive.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("/upload/");
                stringBuilder.append(Drive.this.getServicePath());
                stringBuilder.append(REST_PATH);
                super(drive, "PATCH", stringBuilder.toString(), (Object)file, File.class);
                this.fileId = (String)Preconditions.checkNotNull((Object)string2, (Object)"Required parameter fileId must be specified.");
                this.initializeMediaUpload(abstractInputStreamContent);
            }

            public String getAddParents() {
                return this.addParents;
            }

            public String getFileId() {
                return this.fileId;
            }

            public Boolean getKeepRevisionForever() {
                return this.keepRevisionForever;
            }

            public String getOcrLanguage() {
                return this.ocrLanguage;
            }

            public String getRemoveParents() {
                return this.removeParents;
            }

            public Boolean getSupportsTeamDrives() {
                return this.supportsTeamDrives;
            }

            public Boolean getUseContentAsIndexableText() {
                return this.useContentAsIndexableText;
            }

            public boolean isKeepRevisionForever() {
                Boolean bl = this.keepRevisionForever;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.keepRevisionForever;
                }
                return false;
            }

            public boolean isSupportsTeamDrives() {
                Boolean bl = this.supportsTeamDrives;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.supportsTeamDrives;
                }
                return false;
            }

            public boolean isUseContentAsIndexableText() {
                Boolean bl = this.useContentAsIndexableText;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.useContentAsIndexableText;
                }
                return false;
            }

            public Update set(String string2, Object object) {
                return (Update)super.set(string2, object);
            }

            public Update setAddParents(String string2) {
                this.addParents = string2;
                return this;
            }

            public Update setAlt(String string2) {
                return (Update)super.setAlt(string2);
            }

            public Update setFields(String string2) {
                return (Update)super.setFields(string2);
            }

            public Update setFileId(String string2) {
                this.fileId = string2;
                return this;
            }

            public Update setKeepRevisionForever(Boolean bl) {
                this.keepRevisionForever = bl;
                return this;
            }

            public Update setKey(String string2) {
                return (Update)super.setKey(string2);
            }

            public Update setOauthToken(String string2) {
                return (Update)super.setOauthToken(string2);
            }

            public Update setOcrLanguage(String string2) {
                this.ocrLanguage = string2;
                return this;
            }

            public Update setPrettyPrint(Boolean bl) {
                return (Update)super.setPrettyPrint(bl);
            }

            public Update setQuotaUser(String string2) {
                return (Update)super.setQuotaUser(string2);
            }

            public Update setRemoveParents(String string2) {
                this.removeParents = string2;
                return this;
            }

            public Update setSupportsTeamDrives(Boolean bl) {
                this.supportsTeamDrives = bl;
                return this;
            }

            public Update setUseContentAsIndexableText(Boolean bl) {
                this.useContentAsIndexableText = bl;
                return this;
            }

            public Update setUserIp(String string2) {
                return (Update)super.setUserIp(string2);
            }
        }

        public class Watch
        extends DriveRequest<Channel> {
            private static final String REST_PATH = "files/{fileId}/watch";
            @Key
            private Boolean acknowledgeAbuse;
            @Key
            private String fileId;
            @Key
            private Boolean supportsTeamDrives;

            protected Watch(String string2, Channel channel) {
                super(Drive.this, "POST", REST_PATH, (Object)channel, Channel.class);
                this.fileId = (String)Preconditions.checkNotNull((Object)string2, (Object)"Required parameter fileId must be specified.");
                this.initializeMediaDownload();
            }

            public GenericUrl buildHttpRequestUrl() {
                String string2;
                if ("media".equals(this.get((Object)"alt")) && this.getMediaHttpUploader() == null) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(Drive.this.getRootUrl());
                    stringBuilder.append("download/");
                    stringBuilder.append(Drive.this.getServicePath());
                    string2 = stringBuilder.toString();
                } else {
                    string2 = Drive.this.getBaseUrl();
                }
                return new GenericUrl(UriTemplate.expand(string2, this.getUriTemplate(), (Object)this, true));
            }

            public HttpResponse executeMedia() throws IOException {
                return super.executeMedia();
            }

            public void executeMediaAndDownloadTo(OutputStream outputStream) throws IOException {
                super.executeMediaAndDownloadTo(outputStream);
            }

            public InputStream executeMediaAsInputStream() throws IOException {
                return super.executeMediaAsInputStream();
            }

            public Boolean getAcknowledgeAbuse() {
                return this.acknowledgeAbuse;
            }

            public String getFileId() {
                return this.fileId;
            }

            public Boolean getSupportsTeamDrives() {
                return this.supportsTeamDrives;
            }

            public boolean isAcknowledgeAbuse() {
                Boolean bl = this.acknowledgeAbuse;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.acknowledgeAbuse;
                }
                return false;
            }

            public boolean isSupportsTeamDrives() {
                Boolean bl = this.supportsTeamDrives;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.supportsTeamDrives;
                }
                return false;
            }

            public Watch set(String string2, Object object) {
                return (Watch)super.set(string2, object);
            }

            public Watch setAcknowledgeAbuse(Boolean bl) {
                this.acknowledgeAbuse = bl;
                return this;
            }

            public Watch setAlt(String string2) {
                return (Watch)super.setAlt(string2);
            }

            public Watch setFields(String string2) {
                return (Watch)super.setFields(string2);
            }

            public Watch setFileId(String string2) {
                this.fileId = string2;
                return this;
            }

            public Watch setKey(String string2) {
                return (Watch)super.setKey(string2);
            }

            public Watch setOauthToken(String string2) {
                return (Watch)super.setOauthToken(string2);
            }

            public Watch setPrettyPrint(Boolean bl) {
                return (Watch)super.setPrettyPrint(bl);
            }

            public Watch setQuotaUser(String string2) {
                return (Watch)super.setQuotaUser(string2);
            }

            public Watch setSupportsTeamDrives(Boolean bl) {
                this.supportsTeamDrives = bl;
                return this;
            }

            public Watch setUserIp(String string2) {
                return (Watch)super.setUserIp(string2);
            }
        }

    }

    public class Permissions {
        public Create create(String string2, Permission permission) throws IOException {
            Create create = new Create(string2, permission);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)create);
            return create;
        }

        public Delete delete(String string2, String string3) throws IOException {
            Delete delete = new Delete(string2, string3);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)delete);
            return delete;
        }

        public Get get(String string2, String string3) throws IOException {
            Get get = new Get(string2, string3);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)get);
            return get;
        }

        public List list(String string2) throws IOException {
            List list = new List(string2);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)list);
            return list;
        }

        public Update update(String string2, String string3, Permission permission) throws IOException {
            Update update = new Update(string2, string3, permission);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)update);
            return update;
        }

        public class Create
        extends DriveRequest<Permission> {
            private static final String REST_PATH = "files/{fileId}/permissions";
            @Key
            private String emailMessage;
            @Key
            private String fileId;
            @Key
            private Boolean sendNotificationEmail;
            @Key
            private Boolean supportsTeamDrives;
            @Key
            private Boolean transferOwnership;
            @Key
            private Boolean useDomainAdminAccess;

            protected Create(String string2, Permission permission) {
                super(Drive.this, "POST", REST_PATH, (Object)permission, Permission.class);
                this.fileId = (String)Preconditions.checkNotNull((Object)string2, (Object)"Required parameter fileId must be specified.");
                this.checkRequiredParameter((Object)permission, "content");
                this.checkRequiredParameter((Object)permission.getRole(), "Permission.getRole()");
                this.checkRequiredParameter((Object)permission, "content");
                this.checkRequiredParameter((Object)permission.getType(), "Permission.getType()");
            }

            public String getEmailMessage() {
                return this.emailMessage;
            }

            public String getFileId() {
                return this.fileId;
            }

            public Boolean getSendNotificationEmail() {
                return this.sendNotificationEmail;
            }

            public Boolean getSupportsTeamDrives() {
                return this.supportsTeamDrives;
            }

            public Boolean getTransferOwnership() {
                return this.transferOwnership;
            }

            public Boolean getUseDomainAdminAccess() {
                return this.useDomainAdminAccess;
            }

            public boolean isSupportsTeamDrives() {
                Boolean bl = this.supportsTeamDrives;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.supportsTeamDrives;
                }
                return false;
            }

            public boolean isTransferOwnership() {
                Boolean bl = this.transferOwnership;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.transferOwnership;
                }
                return false;
            }

            public boolean isUseDomainAdminAccess() {
                Boolean bl = this.useDomainAdminAccess;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.useDomainAdminAccess;
                }
                return false;
            }

            public Create set(String string2, Object object) {
                return (Create)super.set(string2, object);
            }

            public Create setAlt(String string2) {
                return (Create)super.setAlt(string2);
            }

            public Create setEmailMessage(String string2) {
                this.emailMessage = string2;
                return this;
            }

            public Create setFields(String string2) {
                return (Create)super.setFields(string2);
            }

            public Create setFileId(String string2) {
                this.fileId = string2;
                return this;
            }

            public Create setKey(String string2) {
                return (Create)super.setKey(string2);
            }

            public Create setOauthToken(String string2) {
                return (Create)super.setOauthToken(string2);
            }

            public Create setPrettyPrint(Boolean bl) {
                return (Create)super.setPrettyPrint(bl);
            }

            public Create setQuotaUser(String string2) {
                return (Create)super.setQuotaUser(string2);
            }

            public Create setSendNotificationEmail(Boolean bl) {
                this.sendNotificationEmail = bl;
                return this;
            }

            public Create setSupportsTeamDrives(Boolean bl) {
                this.supportsTeamDrives = bl;
                return this;
            }

            public Create setTransferOwnership(Boolean bl) {
                this.transferOwnership = bl;
                return this;
            }

            public Create setUseDomainAdminAccess(Boolean bl) {
                this.useDomainAdminAccess = bl;
                return this;
            }

            public Create setUserIp(String string2) {
                return (Create)super.setUserIp(string2);
            }
        }

        public class Delete
        extends DriveRequest<Void> {
            private static final String REST_PATH = "files/{fileId}/permissions/{permissionId}";
            @Key
            private String fileId;
            @Key
            private String permissionId;
            @Key
            private Boolean supportsTeamDrives;
            @Key
            private Boolean useDomainAdminAccess;

            protected Delete(String string2, String string3) {
                super(Drive.this, "DELETE", REST_PATH, null, Void.class);
                this.fileId = (String)Preconditions.checkNotNull((Object)string2, (Object)"Required parameter fileId must be specified.");
                this.permissionId = (String)Preconditions.checkNotNull((Object)string3, (Object)"Required parameter permissionId must be specified.");
            }

            public String getFileId() {
                return this.fileId;
            }

            public String getPermissionId() {
                return this.permissionId;
            }

            public Boolean getSupportsTeamDrives() {
                return this.supportsTeamDrives;
            }

            public Boolean getUseDomainAdminAccess() {
                return this.useDomainAdminAccess;
            }

            public boolean isSupportsTeamDrives() {
                Boolean bl = this.supportsTeamDrives;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.supportsTeamDrives;
                }
                return false;
            }

            public boolean isUseDomainAdminAccess() {
                Boolean bl = this.useDomainAdminAccess;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.useDomainAdminAccess;
                }
                return false;
            }

            public Delete set(String string2, Object object) {
                return (Delete)super.set(string2, object);
            }

            public Delete setAlt(String string2) {
                return (Delete)super.setAlt(string2);
            }

            public Delete setFields(String string2) {
                return (Delete)super.setFields(string2);
            }

            public Delete setFileId(String string2) {
                this.fileId = string2;
                return this;
            }

            public Delete setKey(String string2) {
                return (Delete)super.setKey(string2);
            }

            public Delete setOauthToken(String string2) {
                return (Delete)super.setOauthToken(string2);
            }

            public Delete setPermissionId(String string2) {
                this.permissionId = string2;
                return this;
            }

            public Delete setPrettyPrint(Boolean bl) {
                return (Delete)super.setPrettyPrint(bl);
            }

            public Delete setQuotaUser(String string2) {
                return (Delete)super.setQuotaUser(string2);
            }

            public Delete setSupportsTeamDrives(Boolean bl) {
                this.supportsTeamDrives = bl;
                return this;
            }

            public Delete setUseDomainAdminAccess(Boolean bl) {
                this.useDomainAdminAccess = bl;
                return this;
            }

            public Delete setUserIp(String string2) {
                return (Delete)super.setUserIp(string2);
            }
        }

        public class Get
        extends DriveRequest<Permission> {
            private static final String REST_PATH = "files/{fileId}/permissions/{permissionId}";
            @Key
            private String fileId;
            @Key
            private String permissionId;
            @Key
            private Boolean supportsTeamDrives;
            @Key
            private Boolean useDomainAdminAccess;

            protected Get(String string2, String string3) {
                super(Drive.this, "GET", REST_PATH, null, Permission.class);
                this.fileId = (String)Preconditions.checkNotNull((Object)string2, (Object)"Required parameter fileId must be specified.");
                this.permissionId = (String)Preconditions.checkNotNull((Object)string3, (Object)"Required parameter permissionId must be specified.");
            }

            public HttpRequest buildHttpRequestUsingHead() throws IOException {
                return super.buildHttpRequestUsingHead();
            }

            public HttpResponse executeUsingHead() throws IOException {
                return super.executeUsingHead();
            }

            public String getFileId() {
                return this.fileId;
            }

            public String getPermissionId() {
                return this.permissionId;
            }

            public Boolean getSupportsTeamDrives() {
                return this.supportsTeamDrives;
            }

            public Boolean getUseDomainAdminAccess() {
                return this.useDomainAdminAccess;
            }

            public boolean isSupportsTeamDrives() {
                Boolean bl = this.supportsTeamDrives;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.supportsTeamDrives;
                }
                return false;
            }

            public boolean isUseDomainAdminAccess() {
                Boolean bl = this.useDomainAdminAccess;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.useDomainAdminAccess;
                }
                return false;
            }

            public Get set(String string2, Object object) {
                return (Get)super.set(string2, object);
            }

            public Get setAlt(String string2) {
                return (Get)super.setAlt(string2);
            }

            public Get setFields(String string2) {
                return (Get)super.setFields(string2);
            }

            public Get setFileId(String string2) {
                this.fileId = string2;
                return this;
            }

            public Get setKey(String string2) {
                return (Get)super.setKey(string2);
            }

            public Get setOauthToken(String string2) {
                return (Get)super.setOauthToken(string2);
            }

            public Get setPermissionId(String string2) {
                this.permissionId = string2;
                return this;
            }

            public Get setPrettyPrint(Boolean bl) {
                return (Get)super.setPrettyPrint(bl);
            }

            public Get setQuotaUser(String string2) {
                return (Get)super.setQuotaUser(string2);
            }

            public Get setSupportsTeamDrives(Boolean bl) {
                this.supportsTeamDrives = bl;
                return this;
            }

            public Get setUseDomainAdminAccess(Boolean bl) {
                this.useDomainAdminAccess = bl;
                return this;
            }

            public Get setUserIp(String string2) {
                return (Get)super.setUserIp(string2);
            }
        }

        public class List
        extends DriveRequest<PermissionList> {
            private static final String REST_PATH = "files/{fileId}/permissions";
            @Key
            private String fileId;
            @Key
            private Integer pageSize;
            @Key
            private String pageToken;
            @Key
            private Boolean supportsTeamDrives;
            @Key
            private Boolean useDomainAdminAccess;

            protected List(String string2) {
                super(Drive.this, "GET", REST_PATH, null, PermissionList.class);
                this.fileId = (String)Preconditions.checkNotNull((Object)string2, (Object)"Required parameter fileId must be specified.");
            }

            public HttpRequest buildHttpRequestUsingHead() throws IOException {
                return super.buildHttpRequestUsingHead();
            }

            public HttpResponse executeUsingHead() throws IOException {
                return super.executeUsingHead();
            }

            public String getFileId() {
                return this.fileId;
            }

            public Integer getPageSize() {
                return this.pageSize;
            }

            public String getPageToken() {
                return this.pageToken;
            }

            public Boolean getSupportsTeamDrives() {
                return this.supportsTeamDrives;
            }

            public Boolean getUseDomainAdminAccess() {
                return this.useDomainAdminAccess;
            }

            public boolean isSupportsTeamDrives() {
                Boolean bl = this.supportsTeamDrives;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.supportsTeamDrives;
                }
                return false;
            }

            public boolean isUseDomainAdminAccess() {
                Boolean bl = this.useDomainAdminAccess;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.useDomainAdminAccess;
                }
                return false;
            }

            public List set(String string2, Object object) {
                return (List)super.set(string2, object);
            }

            public List setAlt(String string2) {
                return (List)super.setAlt(string2);
            }

            public List setFields(String string2) {
                return (List)super.setFields(string2);
            }

            public List setFileId(String string2) {
                this.fileId = string2;
                return this;
            }

            public List setKey(String string2) {
                return (List)super.setKey(string2);
            }

            public List setOauthToken(String string2) {
                return (List)super.setOauthToken(string2);
            }

            public List setPageSize(Integer n2) {
                this.pageSize = n2;
                return this;
            }

            public List setPageToken(String string2) {
                this.pageToken = string2;
                return this;
            }

            public List setPrettyPrint(Boolean bl) {
                return (List)super.setPrettyPrint(bl);
            }

            public List setQuotaUser(String string2) {
                return (List)super.setQuotaUser(string2);
            }

            public List setSupportsTeamDrives(Boolean bl) {
                this.supportsTeamDrives = bl;
                return this;
            }

            public List setUseDomainAdminAccess(Boolean bl) {
                this.useDomainAdminAccess = bl;
                return this;
            }

            public List setUserIp(String string2) {
                return (List)super.setUserIp(string2);
            }
        }

        public class Update
        extends DriveRequest<Permission> {
            private static final String REST_PATH = "files/{fileId}/permissions/{permissionId}";
            @Key
            private String fileId;
            @Key
            private String permissionId;
            @Key
            private Boolean removeExpiration;
            @Key
            private Boolean supportsTeamDrives;
            @Key
            private Boolean transferOwnership;
            @Key
            private Boolean useDomainAdminAccess;

            protected Update(String string2, String string3, Permission permission) {
                super(Drive.this, "PATCH", REST_PATH, (Object)permission, Permission.class);
                this.fileId = (String)Preconditions.checkNotNull((Object)string2, (Object)"Required parameter fileId must be specified.");
                this.permissionId = (String)Preconditions.checkNotNull((Object)string3, (Object)"Required parameter permissionId must be specified.");
            }

            public String getFileId() {
                return this.fileId;
            }

            public String getPermissionId() {
                return this.permissionId;
            }

            public Boolean getRemoveExpiration() {
                return this.removeExpiration;
            }

            public Boolean getSupportsTeamDrives() {
                return this.supportsTeamDrives;
            }

            public Boolean getTransferOwnership() {
                return this.transferOwnership;
            }

            public Boolean getUseDomainAdminAccess() {
                return this.useDomainAdminAccess;
            }

            public boolean isRemoveExpiration() {
                Boolean bl = this.removeExpiration;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.removeExpiration;
                }
                return false;
            }

            public boolean isSupportsTeamDrives() {
                Boolean bl = this.supportsTeamDrives;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.supportsTeamDrives;
                }
                return false;
            }

            public boolean isTransferOwnership() {
                Boolean bl = this.transferOwnership;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.transferOwnership;
                }
                return false;
            }

            public boolean isUseDomainAdminAccess() {
                Boolean bl = this.useDomainAdminAccess;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.useDomainAdminAccess;
                }
                return false;
            }

            public Update set(String string2, Object object) {
                return (Update)super.set(string2, object);
            }

            public Update setAlt(String string2) {
                return (Update)super.setAlt(string2);
            }

            public Update setFields(String string2) {
                return (Update)super.setFields(string2);
            }

            public Update setFileId(String string2) {
                this.fileId = string2;
                return this;
            }

            public Update setKey(String string2) {
                return (Update)super.setKey(string2);
            }

            public Update setOauthToken(String string2) {
                return (Update)super.setOauthToken(string2);
            }

            public Update setPermissionId(String string2) {
                this.permissionId = string2;
                return this;
            }

            public Update setPrettyPrint(Boolean bl) {
                return (Update)super.setPrettyPrint(bl);
            }

            public Update setQuotaUser(String string2) {
                return (Update)super.setQuotaUser(string2);
            }

            public Update setRemoveExpiration(Boolean bl) {
                this.removeExpiration = bl;
                return this;
            }

            public Update setSupportsTeamDrives(Boolean bl) {
                this.supportsTeamDrives = bl;
                return this;
            }

            public Update setTransferOwnership(Boolean bl) {
                this.transferOwnership = bl;
                return this;
            }

            public Update setUseDomainAdminAccess(Boolean bl) {
                this.useDomainAdminAccess = bl;
                return this;
            }

            public Update setUserIp(String string2) {
                return (Update)super.setUserIp(string2);
            }
        }

    }

    public class Replies {
        public Create create(String string2, String string3, Reply reply) throws IOException {
            Create create = new Create(string2, string3, reply);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)create);
            return create;
        }

        public Delete delete(String string2, String string3, String string4) throws IOException {
            Delete delete = new Delete(string2, string3, string4);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)delete);
            return delete;
        }

        public Get get(String string2, String string3, String string4) throws IOException {
            Get get = new Get(string2, string3, string4);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)get);
            return get;
        }

        public List list(String string2, String string3) throws IOException {
            List list = new List(string2, string3);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)list);
            return list;
        }

        public Update update(String string2, String string3, String string4, Reply reply) throws IOException {
            Update update = new Update(string2, string3, string4, reply);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)update);
            return update;
        }

        public class Create
        extends DriveRequest<Reply> {
            private static final String REST_PATH = "files/{fileId}/comments/{commentId}/replies";
            @Key
            private String commentId;
            @Key
            private String fileId;

            protected Create(String string2, String string3, Reply reply) {
                super(Drive.this, "POST", REST_PATH, (Object)reply, Reply.class);
                this.fileId = (String)Preconditions.checkNotNull((Object)string2, (Object)"Required parameter fileId must be specified.");
                this.commentId = (String)Preconditions.checkNotNull((Object)string3, (Object)"Required parameter commentId must be specified.");
            }

            public String getCommentId() {
                return this.commentId;
            }

            public String getFileId() {
                return this.fileId;
            }

            public Create set(String string2, Object object) {
                return (Create)super.set(string2, object);
            }

            public Create setAlt(String string2) {
                return (Create)super.setAlt(string2);
            }

            public Create setCommentId(String string2) {
                this.commentId = string2;
                return this;
            }

            public Create setFields(String string2) {
                return (Create)super.setFields(string2);
            }

            public Create setFileId(String string2) {
                this.fileId = string2;
                return this;
            }

            public Create setKey(String string2) {
                return (Create)super.setKey(string2);
            }

            public Create setOauthToken(String string2) {
                return (Create)super.setOauthToken(string2);
            }

            public Create setPrettyPrint(Boolean bl) {
                return (Create)super.setPrettyPrint(bl);
            }

            public Create setQuotaUser(String string2) {
                return (Create)super.setQuotaUser(string2);
            }

            public Create setUserIp(String string2) {
                return (Create)super.setUserIp(string2);
            }
        }

        public class Delete
        extends DriveRequest<Void> {
            private static final String REST_PATH = "files/{fileId}/comments/{commentId}/replies/{replyId}";
            @Key
            private String commentId;
            @Key
            private String fileId;
            @Key
            private String replyId;

            protected Delete(String string2, String string3, String string4) {
                super(Drive.this, "DELETE", REST_PATH, null, Void.class);
                this.fileId = (String)Preconditions.checkNotNull((Object)string2, (Object)"Required parameter fileId must be specified.");
                this.commentId = (String)Preconditions.checkNotNull((Object)string3, (Object)"Required parameter commentId must be specified.");
                this.replyId = (String)Preconditions.checkNotNull((Object)string4, (Object)"Required parameter replyId must be specified.");
            }

            public String getCommentId() {
                return this.commentId;
            }

            public String getFileId() {
                return this.fileId;
            }

            public String getReplyId() {
                return this.replyId;
            }

            public Delete set(String string2, Object object) {
                return (Delete)super.set(string2, object);
            }

            public Delete setAlt(String string2) {
                return (Delete)super.setAlt(string2);
            }

            public Delete setCommentId(String string2) {
                this.commentId = string2;
                return this;
            }

            public Delete setFields(String string2) {
                return (Delete)super.setFields(string2);
            }

            public Delete setFileId(String string2) {
                this.fileId = string2;
                return this;
            }

            public Delete setKey(String string2) {
                return (Delete)super.setKey(string2);
            }

            public Delete setOauthToken(String string2) {
                return (Delete)super.setOauthToken(string2);
            }

            public Delete setPrettyPrint(Boolean bl) {
                return (Delete)super.setPrettyPrint(bl);
            }

            public Delete setQuotaUser(String string2) {
                return (Delete)super.setQuotaUser(string2);
            }

            public Delete setReplyId(String string2) {
                this.replyId = string2;
                return this;
            }

            public Delete setUserIp(String string2) {
                return (Delete)super.setUserIp(string2);
            }
        }

        public class Get
        extends DriveRequest<Reply> {
            private static final String REST_PATH = "files/{fileId}/comments/{commentId}/replies/{replyId}";
            @Key
            private String commentId;
            @Key
            private String fileId;
            @Key
            private Boolean includeDeleted;
            @Key
            private String replyId;

            protected Get(String string2, String string3, String string4) {
                super(Drive.this, "GET", REST_PATH, null, Reply.class);
                this.fileId = (String)Preconditions.checkNotNull((Object)string2, (Object)"Required parameter fileId must be specified.");
                this.commentId = (String)Preconditions.checkNotNull((Object)string3, (Object)"Required parameter commentId must be specified.");
                this.replyId = (String)Preconditions.checkNotNull((Object)string4, (Object)"Required parameter replyId must be specified.");
            }

            public HttpRequest buildHttpRequestUsingHead() throws IOException {
                return super.buildHttpRequestUsingHead();
            }

            public HttpResponse executeUsingHead() throws IOException {
                return super.executeUsingHead();
            }

            public String getCommentId() {
                return this.commentId;
            }

            public String getFileId() {
                return this.fileId;
            }

            public Boolean getIncludeDeleted() {
                return this.includeDeleted;
            }

            public String getReplyId() {
                return this.replyId;
            }

            public boolean isIncludeDeleted() {
                Boolean bl = this.includeDeleted;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.includeDeleted;
                }
                return false;
            }

            public Get set(String string2, Object object) {
                return (Get)super.set(string2, object);
            }

            public Get setAlt(String string2) {
                return (Get)super.setAlt(string2);
            }

            public Get setCommentId(String string2) {
                this.commentId = string2;
                return this;
            }

            public Get setFields(String string2) {
                return (Get)super.setFields(string2);
            }

            public Get setFileId(String string2) {
                this.fileId = string2;
                return this;
            }

            public Get setIncludeDeleted(Boolean bl) {
                this.includeDeleted = bl;
                return this;
            }

            public Get setKey(String string2) {
                return (Get)super.setKey(string2);
            }

            public Get setOauthToken(String string2) {
                return (Get)super.setOauthToken(string2);
            }

            public Get setPrettyPrint(Boolean bl) {
                return (Get)super.setPrettyPrint(bl);
            }

            public Get setQuotaUser(String string2) {
                return (Get)super.setQuotaUser(string2);
            }

            public Get setReplyId(String string2) {
                this.replyId = string2;
                return this;
            }

            public Get setUserIp(String string2) {
                return (Get)super.setUserIp(string2);
            }
        }

        public class List
        extends DriveRequest<ReplyList> {
            private static final String REST_PATH = "files/{fileId}/comments/{commentId}/replies";
            @Key
            private String commentId;
            @Key
            private String fileId;
            @Key
            private Boolean includeDeleted;
            @Key
            private Integer pageSize;
            @Key
            private String pageToken;

            protected List(String string2, String string3) {
                super(Drive.this, "GET", REST_PATH, null, ReplyList.class);
                this.fileId = (String)Preconditions.checkNotNull((Object)string2, (Object)"Required parameter fileId must be specified.");
                this.commentId = (String)Preconditions.checkNotNull((Object)string3, (Object)"Required parameter commentId must be specified.");
            }

            public HttpRequest buildHttpRequestUsingHead() throws IOException {
                return super.buildHttpRequestUsingHead();
            }

            public HttpResponse executeUsingHead() throws IOException {
                return super.executeUsingHead();
            }

            public String getCommentId() {
                return this.commentId;
            }

            public String getFileId() {
                return this.fileId;
            }

            public Boolean getIncludeDeleted() {
                return this.includeDeleted;
            }

            public Integer getPageSize() {
                return this.pageSize;
            }

            public String getPageToken() {
                return this.pageToken;
            }

            public boolean isIncludeDeleted() {
                Boolean bl = this.includeDeleted;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.includeDeleted;
                }
                return false;
            }

            public List set(String string2, Object object) {
                return (List)super.set(string2, object);
            }

            public List setAlt(String string2) {
                return (List)super.setAlt(string2);
            }

            public List setCommentId(String string2) {
                this.commentId = string2;
                return this;
            }

            public List setFields(String string2) {
                return (List)super.setFields(string2);
            }

            public List setFileId(String string2) {
                this.fileId = string2;
                return this;
            }

            public List setIncludeDeleted(Boolean bl) {
                this.includeDeleted = bl;
                return this;
            }

            public List setKey(String string2) {
                return (List)super.setKey(string2);
            }

            public List setOauthToken(String string2) {
                return (List)super.setOauthToken(string2);
            }

            public List setPageSize(Integer n2) {
                this.pageSize = n2;
                return this;
            }

            public List setPageToken(String string2) {
                this.pageToken = string2;
                return this;
            }

            public List setPrettyPrint(Boolean bl) {
                return (List)super.setPrettyPrint(bl);
            }

            public List setQuotaUser(String string2) {
                return (List)super.setQuotaUser(string2);
            }

            public List setUserIp(String string2) {
                return (List)super.setUserIp(string2);
            }
        }

        public class Update
        extends DriveRequest<Reply> {
            private static final String REST_PATH = "files/{fileId}/comments/{commentId}/replies/{replyId}";
            @Key
            private String commentId;
            @Key
            private String fileId;
            @Key
            private String replyId;

            protected Update(String string2, String string3, String string4, Reply reply) {
                super(Drive.this, "PATCH", REST_PATH, (Object)reply, Reply.class);
                this.fileId = (String)Preconditions.checkNotNull((Object)string2, (Object)"Required parameter fileId must be specified.");
                this.commentId = (String)Preconditions.checkNotNull((Object)string3, (Object)"Required parameter commentId must be specified.");
                this.replyId = (String)Preconditions.checkNotNull((Object)string4, (Object)"Required parameter replyId must be specified.");
                this.checkRequiredParameter((Object)reply, "content");
                this.checkRequiredParameter((Object)reply.getContent(), "Reply.getContent()");
            }

            public String getCommentId() {
                return this.commentId;
            }

            public String getFileId() {
                return this.fileId;
            }

            public String getReplyId() {
                return this.replyId;
            }

            public Update set(String string2, Object object) {
                return (Update)super.set(string2, object);
            }

            public Update setAlt(String string2) {
                return (Update)super.setAlt(string2);
            }

            public Update setCommentId(String string2) {
                this.commentId = string2;
                return this;
            }

            public Update setFields(String string2) {
                return (Update)super.setFields(string2);
            }

            public Update setFileId(String string2) {
                this.fileId = string2;
                return this;
            }

            public Update setKey(String string2) {
                return (Update)super.setKey(string2);
            }

            public Update setOauthToken(String string2) {
                return (Update)super.setOauthToken(string2);
            }

            public Update setPrettyPrint(Boolean bl) {
                return (Update)super.setPrettyPrint(bl);
            }

            public Update setQuotaUser(String string2) {
                return (Update)super.setQuotaUser(string2);
            }

            public Update setReplyId(String string2) {
                this.replyId = string2;
                return this;
            }

            public Update setUserIp(String string2) {
                return (Update)super.setUserIp(string2);
            }
        }

    }

    public class Revisions {
        public Delete delete(String string2, String string3) throws IOException {
            Delete delete = new Delete(string2, string3);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)delete);
            return delete;
        }

        public Get get(String string2, String string3) throws IOException {
            Get get = new Get(string2, string3);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)get);
            return get;
        }

        public List list(String string2) throws IOException {
            List list = new List(string2);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)list);
            return list;
        }

        public Update update(String string2, String string3, Revision revision) throws IOException {
            Update update = new Update(string2, string3, revision);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)update);
            return update;
        }

        public class Delete
        extends DriveRequest<Void> {
            private static final String REST_PATH = "files/{fileId}/revisions/{revisionId}";
            @Key
            private String fileId;
            @Key
            private String revisionId;

            protected Delete(String string2, String string3) {
                super(Drive.this, "DELETE", REST_PATH, null, Void.class);
                this.fileId = (String)Preconditions.checkNotNull((Object)string2, (Object)"Required parameter fileId must be specified.");
                this.revisionId = (String)Preconditions.checkNotNull((Object)string3, (Object)"Required parameter revisionId must be specified.");
            }

            public String getFileId() {
                return this.fileId;
            }

            public String getRevisionId() {
                return this.revisionId;
            }

            public Delete set(String string2, Object object) {
                return (Delete)super.set(string2, object);
            }

            public Delete setAlt(String string2) {
                return (Delete)super.setAlt(string2);
            }

            public Delete setFields(String string2) {
                return (Delete)super.setFields(string2);
            }

            public Delete setFileId(String string2) {
                this.fileId = string2;
                return this;
            }

            public Delete setKey(String string2) {
                return (Delete)super.setKey(string2);
            }

            public Delete setOauthToken(String string2) {
                return (Delete)super.setOauthToken(string2);
            }

            public Delete setPrettyPrint(Boolean bl) {
                return (Delete)super.setPrettyPrint(bl);
            }

            public Delete setQuotaUser(String string2) {
                return (Delete)super.setQuotaUser(string2);
            }

            public Delete setRevisionId(String string2) {
                this.revisionId = string2;
                return this;
            }

            public Delete setUserIp(String string2) {
                return (Delete)super.setUserIp(string2);
            }
        }

        public class Get
        extends DriveRequest<Revision> {
            private static final String REST_PATH = "files/{fileId}/revisions/{revisionId}";
            @Key
            private Boolean acknowledgeAbuse;
            @Key
            private String fileId;
            @Key
            private String revisionId;

            protected Get(String string2, String string3) {
                super(Drive.this, "GET", REST_PATH, null, Revision.class);
                this.fileId = (String)Preconditions.checkNotNull((Object)string2, (Object)"Required parameter fileId must be specified.");
                this.revisionId = (String)Preconditions.checkNotNull((Object)string3, (Object)"Required parameter revisionId must be specified.");
                this.initializeMediaDownload();
            }

            public GenericUrl buildHttpRequestUrl() {
                String string2;
                if ("media".equals(this.get((Object)"alt")) && this.getMediaHttpUploader() == null) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(Drive.this.getRootUrl());
                    stringBuilder.append("download/");
                    stringBuilder.append(Drive.this.getServicePath());
                    string2 = stringBuilder.toString();
                } else {
                    string2 = Drive.this.getBaseUrl();
                }
                return new GenericUrl(UriTemplate.expand(string2, this.getUriTemplate(), (Object)this, true));
            }

            public HttpRequest buildHttpRequestUsingHead() throws IOException {
                return super.buildHttpRequestUsingHead();
            }

            public HttpResponse executeMedia() throws IOException {
                return super.executeMedia();
            }

            public void executeMediaAndDownloadTo(OutputStream outputStream) throws IOException {
                super.executeMediaAndDownloadTo(outputStream);
            }

            public InputStream executeMediaAsInputStream() throws IOException {
                return super.executeMediaAsInputStream();
            }

            public HttpResponse executeUsingHead() throws IOException {
                return super.executeUsingHead();
            }

            public Boolean getAcknowledgeAbuse() {
                return this.acknowledgeAbuse;
            }

            public String getFileId() {
                return this.fileId;
            }

            public String getRevisionId() {
                return this.revisionId;
            }

            public boolean isAcknowledgeAbuse() {
                Boolean bl = this.acknowledgeAbuse;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.acknowledgeAbuse;
                }
                return false;
            }

            public Get set(String string2, Object object) {
                return (Get)super.set(string2, object);
            }

            public Get setAcknowledgeAbuse(Boolean bl) {
                this.acknowledgeAbuse = bl;
                return this;
            }

            public Get setAlt(String string2) {
                return (Get)super.setAlt(string2);
            }

            public Get setFields(String string2) {
                return (Get)super.setFields(string2);
            }

            public Get setFileId(String string2) {
                this.fileId = string2;
                return this;
            }

            public Get setKey(String string2) {
                return (Get)super.setKey(string2);
            }

            public Get setOauthToken(String string2) {
                return (Get)super.setOauthToken(string2);
            }

            public Get setPrettyPrint(Boolean bl) {
                return (Get)super.setPrettyPrint(bl);
            }

            public Get setQuotaUser(String string2) {
                return (Get)super.setQuotaUser(string2);
            }

            public Get setRevisionId(String string2) {
                this.revisionId = string2;
                return this;
            }

            public Get setUserIp(String string2) {
                return (Get)super.setUserIp(string2);
            }
        }

        public class List
        extends DriveRequest<RevisionList> {
            private static final String REST_PATH = "files/{fileId}/revisions";
            @Key
            private String fileId;
            @Key
            private Integer pageSize;
            @Key
            private String pageToken;

            protected List(String string2) {
                super(Drive.this, "GET", REST_PATH, null, RevisionList.class);
                this.fileId = (String)Preconditions.checkNotNull((Object)string2, (Object)"Required parameter fileId must be specified.");
            }

            public HttpRequest buildHttpRequestUsingHead() throws IOException {
                return super.buildHttpRequestUsingHead();
            }

            public HttpResponse executeUsingHead() throws IOException {
                return super.executeUsingHead();
            }

            public String getFileId() {
                return this.fileId;
            }

            public Integer getPageSize() {
                return this.pageSize;
            }

            public String getPageToken() {
                return this.pageToken;
            }

            public List set(String string2, Object object) {
                return (List)super.set(string2, object);
            }

            public List setAlt(String string2) {
                return (List)super.setAlt(string2);
            }

            public List setFields(String string2) {
                return (List)super.setFields(string2);
            }

            public List setFileId(String string2) {
                this.fileId = string2;
                return this;
            }

            public List setKey(String string2) {
                return (List)super.setKey(string2);
            }

            public List setOauthToken(String string2) {
                return (List)super.setOauthToken(string2);
            }

            public List setPageSize(Integer n2) {
                this.pageSize = n2;
                return this;
            }

            public List setPageToken(String string2) {
                this.pageToken = string2;
                return this;
            }

            public List setPrettyPrint(Boolean bl) {
                return (List)super.setPrettyPrint(bl);
            }

            public List setQuotaUser(String string2) {
                return (List)super.setQuotaUser(string2);
            }

            public List setUserIp(String string2) {
                return (List)super.setUserIp(string2);
            }
        }

        public class Update
        extends DriveRequest<Revision> {
            private static final String REST_PATH = "files/{fileId}/revisions/{revisionId}";
            @Key
            private String fileId;
            @Key
            private String revisionId;

            protected Update(String string2, String string3, Revision revision) {
                super(Drive.this, "PATCH", REST_PATH, (Object)revision, Revision.class);
                this.fileId = (String)Preconditions.checkNotNull((Object)string2, (Object)"Required parameter fileId must be specified.");
                this.revisionId = (String)Preconditions.checkNotNull((Object)string3, (Object)"Required parameter revisionId must be specified.");
            }

            public String getFileId() {
                return this.fileId;
            }

            public String getRevisionId() {
                return this.revisionId;
            }

            public Update set(String string2, Object object) {
                return (Update)super.set(string2, object);
            }

            public Update setAlt(String string2) {
                return (Update)super.setAlt(string2);
            }

            public Update setFields(String string2) {
                return (Update)super.setFields(string2);
            }

            public Update setFileId(String string2) {
                this.fileId = string2;
                return this;
            }

            public Update setKey(String string2) {
                return (Update)super.setKey(string2);
            }

            public Update setOauthToken(String string2) {
                return (Update)super.setOauthToken(string2);
            }

            public Update setPrettyPrint(Boolean bl) {
                return (Update)super.setPrettyPrint(bl);
            }

            public Update setQuotaUser(String string2) {
                return (Update)super.setQuotaUser(string2);
            }

            public Update setRevisionId(String string2) {
                this.revisionId = string2;
                return this;
            }

            public Update setUserIp(String string2) {
                return (Update)super.setUserIp(string2);
            }
        }

    }

    public class Teamdrives {
        public Create create(String string2, TeamDrive teamDrive) throws IOException {
            Create create = new Create(string2, teamDrive);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)create);
            return create;
        }

        public Delete delete(String string2) throws IOException {
            Delete delete = new Delete(string2);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)delete);
            return delete;
        }

        public Get get(String string2) throws IOException {
            Get get = new Get(string2);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)get);
            return get;
        }

        public List list() throws IOException {
            List list = new List();
            Drive.this.initialize((AbstractGoogleClientRequest<?>)list);
            return list;
        }

        public Update update(String string2, TeamDrive teamDrive) throws IOException {
            Update update = new Update(string2, teamDrive);
            Drive.this.initialize((AbstractGoogleClientRequest<?>)update);
            return update;
        }

        public class Create
        extends DriveRequest<TeamDrive> {
            private static final String REST_PATH = "teamdrives";
            @Key
            private String requestId;

            protected Create(String string2, TeamDrive teamDrive) {
                super(Drive.this, "POST", REST_PATH, (Object)teamDrive, TeamDrive.class);
                this.requestId = (String)Preconditions.checkNotNull((Object)string2, (Object)"Required parameter requestId must be specified.");
            }

            public String getRequestId() {
                return this.requestId;
            }

            public Create set(String string2, Object object) {
                return (Create)super.set(string2, object);
            }

            public Create setAlt(String string2) {
                return (Create)super.setAlt(string2);
            }

            public Create setFields(String string2) {
                return (Create)super.setFields(string2);
            }

            public Create setKey(String string2) {
                return (Create)super.setKey(string2);
            }

            public Create setOauthToken(String string2) {
                return (Create)super.setOauthToken(string2);
            }

            public Create setPrettyPrint(Boolean bl) {
                return (Create)super.setPrettyPrint(bl);
            }

            public Create setQuotaUser(String string2) {
                return (Create)super.setQuotaUser(string2);
            }

            public Create setRequestId(String string2) {
                this.requestId = string2;
                return this;
            }

            public Create setUserIp(String string2) {
                return (Create)super.setUserIp(string2);
            }
        }

        public class Delete
        extends DriveRequest<Void> {
            private static final String REST_PATH = "teamdrives/{teamDriveId}";
            @Key
            private String teamDriveId;

            protected Delete(String string2) {
                super(Drive.this, "DELETE", REST_PATH, null, Void.class);
                this.teamDriveId = (String)Preconditions.checkNotNull((Object)string2, (Object)"Required parameter teamDriveId must be specified.");
            }

            public String getTeamDriveId() {
                return this.teamDriveId;
            }

            public Delete set(String string2, Object object) {
                return (Delete)super.set(string2, object);
            }

            public Delete setAlt(String string2) {
                return (Delete)super.setAlt(string2);
            }

            public Delete setFields(String string2) {
                return (Delete)super.setFields(string2);
            }

            public Delete setKey(String string2) {
                return (Delete)super.setKey(string2);
            }

            public Delete setOauthToken(String string2) {
                return (Delete)super.setOauthToken(string2);
            }

            public Delete setPrettyPrint(Boolean bl) {
                return (Delete)super.setPrettyPrint(bl);
            }

            public Delete setQuotaUser(String string2) {
                return (Delete)super.setQuotaUser(string2);
            }

            public Delete setTeamDriveId(String string2) {
                this.teamDriveId = string2;
                return this;
            }

            public Delete setUserIp(String string2) {
                return (Delete)super.setUserIp(string2);
            }
        }

        public class Get
        extends DriveRequest<TeamDrive> {
            private static final String REST_PATH = "teamdrives/{teamDriveId}";
            @Key
            private String teamDriveId;
            @Key
            private Boolean useDomainAdminAccess;

            protected Get(String string2) {
                super(Drive.this, "GET", REST_PATH, null, TeamDrive.class);
                this.teamDriveId = (String)Preconditions.checkNotNull((Object)string2, (Object)"Required parameter teamDriveId must be specified.");
            }

            public HttpRequest buildHttpRequestUsingHead() throws IOException {
                return super.buildHttpRequestUsingHead();
            }

            public HttpResponse executeUsingHead() throws IOException {
                return super.executeUsingHead();
            }

            public String getTeamDriveId() {
                return this.teamDriveId;
            }

            public Boolean getUseDomainAdminAccess() {
                return this.useDomainAdminAccess;
            }

            public boolean isUseDomainAdminAccess() {
                Boolean bl = this.useDomainAdminAccess;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.useDomainAdminAccess;
                }
                return false;
            }

            public Get set(String string2, Object object) {
                return (Get)super.set(string2, object);
            }

            public Get setAlt(String string2) {
                return (Get)super.setAlt(string2);
            }

            public Get setFields(String string2) {
                return (Get)super.setFields(string2);
            }

            public Get setKey(String string2) {
                return (Get)super.setKey(string2);
            }

            public Get setOauthToken(String string2) {
                return (Get)super.setOauthToken(string2);
            }

            public Get setPrettyPrint(Boolean bl) {
                return (Get)super.setPrettyPrint(bl);
            }

            public Get setQuotaUser(String string2) {
                return (Get)super.setQuotaUser(string2);
            }

            public Get setTeamDriveId(String string2) {
                this.teamDriveId = string2;
                return this;
            }

            public Get setUseDomainAdminAccess(Boolean bl) {
                this.useDomainAdminAccess = bl;
                return this;
            }

            public Get setUserIp(String string2) {
                return (Get)super.setUserIp(string2);
            }
        }

        public class List
        extends DriveRequest<TeamDriveList> {
            private static final String REST_PATH = "teamdrives";
            @Key
            private Integer pageSize;
            @Key
            private String pageToken;
            @Key
            private String q;
            @Key
            private Boolean useDomainAdminAccess;

            protected List() {
                super(Drive.this, "GET", REST_PATH, null, TeamDriveList.class);
            }

            public HttpRequest buildHttpRequestUsingHead() throws IOException {
                return super.buildHttpRequestUsingHead();
            }

            public HttpResponse executeUsingHead() throws IOException {
                return super.executeUsingHead();
            }

            public Integer getPageSize() {
                return this.pageSize;
            }

            public String getPageToken() {
                return this.pageToken;
            }

            public String getQ() {
                return this.q;
            }

            public Boolean getUseDomainAdminAccess() {
                return this.useDomainAdminAccess;
            }

            public boolean isUseDomainAdminAccess() {
                Boolean bl = this.useDomainAdminAccess;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.useDomainAdminAccess;
                }
                return false;
            }

            public List set(String string2, Object object) {
                return (List)super.set(string2, object);
            }

            public List setAlt(String string2) {
                return (List)super.setAlt(string2);
            }

            public List setFields(String string2) {
                return (List)super.setFields(string2);
            }

            public List setKey(String string2) {
                return (List)super.setKey(string2);
            }

            public List setOauthToken(String string2) {
                return (List)super.setOauthToken(string2);
            }

            public List setPageSize(Integer n2) {
                this.pageSize = n2;
                return this;
            }

            public List setPageToken(String string2) {
                this.pageToken = string2;
                return this;
            }

            public List setPrettyPrint(Boolean bl) {
                return (List)super.setPrettyPrint(bl);
            }

            public List setQ(String string2) {
                this.q = string2;
                return this;
            }

            public List setQuotaUser(String string2) {
                return (List)super.setQuotaUser(string2);
            }

            public List setUseDomainAdminAccess(Boolean bl) {
                this.useDomainAdminAccess = bl;
                return this;
            }

            public List setUserIp(String string2) {
                return (List)super.setUserIp(string2);
            }
        }

        public class Update
        extends DriveRequest<TeamDrive> {
            private static final String REST_PATH = "teamdrives/{teamDriveId}";
            @Key
            private String teamDriveId;
            @Key
            private Boolean useDomainAdminAccess;

            protected Update(String string2, TeamDrive teamDrive) {
                super(Drive.this, "PATCH", REST_PATH, (Object)teamDrive, TeamDrive.class);
                this.teamDriveId = (String)Preconditions.checkNotNull((Object)string2, (Object)"Required parameter teamDriveId must be specified.");
            }

            public String getTeamDriveId() {
                return this.teamDriveId;
            }

            public Boolean getUseDomainAdminAccess() {
                return this.useDomainAdminAccess;
            }

            public boolean isUseDomainAdminAccess() {
                Boolean bl = this.useDomainAdminAccess;
                if (bl != null && bl != Data.NULL_BOOLEAN) {
                    return this.useDomainAdminAccess;
                }
                return false;
            }

            public Update set(String string2, Object object) {
                return (Update)super.set(string2, object);
            }

            public Update setAlt(String string2) {
                return (Update)super.setAlt(string2);
            }

            public Update setFields(String string2) {
                return (Update)super.setFields(string2);
            }

            public Update setKey(String string2) {
                return (Update)super.setKey(string2);
            }

            public Update setOauthToken(String string2) {
                return (Update)super.setOauthToken(string2);
            }

            public Update setPrettyPrint(Boolean bl) {
                return (Update)super.setPrettyPrint(bl);
            }

            public Update setQuotaUser(String string2) {
                return (Update)super.setQuotaUser(string2);
            }

            public Update setTeamDriveId(String string2) {
                this.teamDriveId = string2;
                return this;
            }

            public Update setUseDomainAdminAccess(Boolean bl) {
                this.useDomainAdminAccess = bl;
                return this;
            }

            public Update setUserIp(String string2) {
                return (Update)super.setUserIp(string2);
            }
        }

    }

}


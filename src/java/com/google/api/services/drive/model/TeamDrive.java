/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.util.DateTime
 *  java.lang.Boolean
 *  java.lang.CloneNotSupportedException
 *  java.lang.Float
 *  java.lang.Object
 *  java.lang.String
 */
package com.google.api.services.drive.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.DateTime;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;

public final class TeamDrive
extends GenericJson {
    @Key
    private BackgroundImageFile backgroundImageFile;
    @Key
    private String backgroundImageLink;
    @Key
    private Capabilities capabilities;
    @Key
    private String colorRgb;
    @Key
    private DateTime createdTime;
    @Key
    private String id;
    @Key
    private String kind;
    @Key
    private String name;
    @Key
    private Restrictions restrictions;
    @Key
    private String themeId;

    @Override
    public TeamDrive clone() {
        return (TeamDrive)super.clone();
    }

    public BackgroundImageFile getBackgroundImageFile() {
        return this.backgroundImageFile;
    }

    public String getBackgroundImageLink() {
        return this.backgroundImageLink;
    }

    public Capabilities getCapabilities() {
        return this.capabilities;
    }

    public String getColorRgb() {
        return this.colorRgb;
    }

    public DateTime getCreatedTime() {
        return this.createdTime;
    }

    public String getId() {
        return this.id;
    }

    public String getKind() {
        return this.kind;
    }

    public String getName() {
        return this.name;
    }

    public Restrictions getRestrictions() {
        return this.restrictions;
    }

    public String getThemeId() {
        return this.themeId;
    }

    @Override
    public TeamDrive set(String string, Object object) {
        return (TeamDrive)super.set(string, object);
    }

    public TeamDrive setBackgroundImageFile(BackgroundImageFile backgroundImageFile) {
        this.backgroundImageFile = backgroundImageFile;
        return this;
    }

    public TeamDrive setBackgroundImageLink(String string) {
        this.backgroundImageLink = string;
        return this;
    }

    public TeamDrive setCapabilities(Capabilities capabilities) {
        this.capabilities = capabilities;
        return this;
    }

    public TeamDrive setColorRgb(String string) {
        this.colorRgb = string;
        return this;
    }

    public TeamDrive setCreatedTime(DateTime dateTime) {
        this.createdTime = dateTime;
        return this;
    }

    public TeamDrive setId(String string) {
        this.id = string;
        return this;
    }

    public TeamDrive setKind(String string) {
        this.kind = string;
        return this;
    }

    public TeamDrive setName(String string) {
        this.name = string;
        return this;
    }

    public TeamDrive setRestrictions(Restrictions restrictions) {
        this.restrictions = restrictions;
        return this;
    }

    public TeamDrive setThemeId(String string) {
        this.themeId = string;
        return this;
    }

    public static final class BackgroundImageFile
    extends GenericJson {
        @Key
        private String id;
        @Key
        private Float width;
        @Key
        private Float xCoordinate;
        @Key
        private Float yCoordinate;

        @Override
        public BackgroundImageFile clone() {
            return (BackgroundImageFile)super.clone();
        }

        public String getId() {
            return this.id;
        }

        public Float getWidth() {
            return this.width;
        }

        public Float getXCoordinate() {
            return this.xCoordinate;
        }

        public Float getYCoordinate() {
            return this.yCoordinate;
        }

        @Override
        public BackgroundImageFile set(String string, Object object) {
            return (BackgroundImageFile)super.set(string, object);
        }

        public BackgroundImageFile setId(String string) {
            this.id = string;
            return this;
        }

        public BackgroundImageFile setWidth(Float f2) {
            this.width = f2;
            return this;
        }

        public BackgroundImageFile setXCoordinate(Float f2) {
            this.xCoordinate = f2;
            return this;
        }

        public BackgroundImageFile setYCoordinate(Float f2) {
            this.yCoordinate = f2;
            return this;
        }
    }

    public static final class Capabilities
    extends GenericJson {
        @Key
        private Boolean canAddChildren;
        @Key
        private Boolean canChangeCopyRequiresWriterPermissionRestriction;
        @Key
        private Boolean canChangeDomainUsersOnlyRestriction;
        @Key
        private Boolean canChangeTeamDriveBackground;
        @Key
        private Boolean canChangeTeamMembersOnlyRestriction;
        @Key
        private Boolean canComment;
        @Key
        private Boolean canCopy;
        @Key
        private Boolean canDeleteChildren;
        @Key
        private Boolean canDeleteTeamDrive;
        @Key
        private Boolean canDownload;
        @Key
        private Boolean canEdit;
        @Key
        private Boolean canListChildren;
        @Key
        private Boolean canManageMembers;
        @Key
        private Boolean canReadRevisions;
        @Key
        private Boolean canRemoveChildren;
        @Key
        private Boolean canRename;
        @Key
        private Boolean canRenameTeamDrive;
        @Key
        private Boolean canShare;
        @Key
        private Boolean canTrashChildren;

        @Override
        public Capabilities clone() {
            return (Capabilities)super.clone();
        }

        public Boolean getCanAddChildren() {
            return this.canAddChildren;
        }

        public Boolean getCanChangeCopyRequiresWriterPermissionRestriction() {
            return this.canChangeCopyRequiresWriterPermissionRestriction;
        }

        public Boolean getCanChangeDomainUsersOnlyRestriction() {
            return this.canChangeDomainUsersOnlyRestriction;
        }

        public Boolean getCanChangeTeamDriveBackground() {
            return this.canChangeTeamDriveBackground;
        }

        public Boolean getCanChangeTeamMembersOnlyRestriction() {
            return this.canChangeTeamMembersOnlyRestriction;
        }

        public Boolean getCanComment() {
            return this.canComment;
        }

        public Boolean getCanCopy() {
            return this.canCopy;
        }

        public Boolean getCanDeleteChildren() {
            return this.canDeleteChildren;
        }

        public Boolean getCanDeleteTeamDrive() {
            return this.canDeleteTeamDrive;
        }

        public Boolean getCanDownload() {
            return this.canDownload;
        }

        public Boolean getCanEdit() {
            return this.canEdit;
        }

        public Boolean getCanListChildren() {
            return this.canListChildren;
        }

        public Boolean getCanManageMembers() {
            return this.canManageMembers;
        }

        public Boolean getCanReadRevisions() {
            return this.canReadRevisions;
        }

        public Boolean getCanRemoveChildren() {
            return this.canRemoveChildren;
        }

        public Boolean getCanRename() {
            return this.canRename;
        }

        public Boolean getCanRenameTeamDrive() {
            return this.canRenameTeamDrive;
        }

        public Boolean getCanShare() {
            return this.canShare;
        }

        public Boolean getCanTrashChildren() {
            return this.canTrashChildren;
        }

        @Override
        public Capabilities set(String string, Object object) {
            return (Capabilities)super.set(string, object);
        }

        public Capabilities setCanAddChildren(Boolean bl) {
            this.canAddChildren = bl;
            return this;
        }

        public Capabilities setCanChangeCopyRequiresWriterPermissionRestriction(Boolean bl) {
            this.canChangeCopyRequiresWriterPermissionRestriction = bl;
            return this;
        }

        public Capabilities setCanChangeDomainUsersOnlyRestriction(Boolean bl) {
            this.canChangeDomainUsersOnlyRestriction = bl;
            return this;
        }

        public Capabilities setCanChangeTeamDriveBackground(Boolean bl) {
            this.canChangeTeamDriveBackground = bl;
            return this;
        }

        public Capabilities setCanChangeTeamMembersOnlyRestriction(Boolean bl) {
            this.canChangeTeamMembersOnlyRestriction = bl;
            return this;
        }

        public Capabilities setCanComment(Boolean bl) {
            this.canComment = bl;
            return this;
        }

        public Capabilities setCanCopy(Boolean bl) {
            this.canCopy = bl;
            return this;
        }

        public Capabilities setCanDeleteChildren(Boolean bl) {
            this.canDeleteChildren = bl;
            return this;
        }

        public Capabilities setCanDeleteTeamDrive(Boolean bl) {
            this.canDeleteTeamDrive = bl;
            return this;
        }

        public Capabilities setCanDownload(Boolean bl) {
            this.canDownload = bl;
            return this;
        }

        public Capabilities setCanEdit(Boolean bl) {
            this.canEdit = bl;
            return this;
        }

        public Capabilities setCanListChildren(Boolean bl) {
            this.canListChildren = bl;
            return this;
        }

        public Capabilities setCanManageMembers(Boolean bl) {
            this.canManageMembers = bl;
            return this;
        }

        public Capabilities setCanReadRevisions(Boolean bl) {
            this.canReadRevisions = bl;
            return this;
        }

        public Capabilities setCanRemoveChildren(Boolean bl) {
            this.canRemoveChildren = bl;
            return this;
        }

        public Capabilities setCanRename(Boolean bl) {
            this.canRename = bl;
            return this;
        }

        public Capabilities setCanRenameTeamDrive(Boolean bl) {
            this.canRenameTeamDrive = bl;
            return this;
        }

        public Capabilities setCanShare(Boolean bl) {
            this.canShare = bl;
            return this;
        }

        public Capabilities setCanTrashChildren(Boolean bl) {
            this.canTrashChildren = bl;
            return this;
        }
    }

    public static final class Restrictions
    extends GenericJson {
        @Key
        private Boolean adminManagedRestrictions;
        @Key
        private Boolean copyRequiresWriterPermission;
        @Key
        private Boolean domainUsersOnly;
        @Key
        private Boolean teamMembersOnly;

        @Override
        public Restrictions clone() {
            return (Restrictions)super.clone();
        }

        public Boolean getAdminManagedRestrictions() {
            return this.adminManagedRestrictions;
        }

        public Boolean getCopyRequiresWriterPermission() {
            return this.copyRequiresWriterPermission;
        }

        public Boolean getDomainUsersOnly() {
            return this.domainUsersOnly;
        }

        public Boolean getTeamMembersOnly() {
            return this.teamMembersOnly;
        }

        @Override
        public Restrictions set(String string, Object object) {
            return (Restrictions)super.set(string, object);
        }

        public Restrictions setAdminManagedRestrictions(Boolean bl) {
            this.adminManagedRestrictions = bl;
            return this;
        }

        public Restrictions setCopyRequiresWriterPermission(Boolean bl) {
            this.copyRequiresWriterPermission = bl;
            return this;
        }

        public Restrictions setDomainUsersOnly(Boolean bl) {
            this.domainUsersOnly = bl;
            return this;
        }

        public Restrictions setTeamMembersOnly(Boolean bl) {
            this.teamMembersOnly = bl;
            return this;
        }
    }

}


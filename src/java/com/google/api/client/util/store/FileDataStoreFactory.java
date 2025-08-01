/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.util.IOUtils
 *  com.google.api.client.util.Maps
 *  com.google.api.client.util.store.AbstractDataStoreFactory
 *  com.google.api.client.util.store.DataStore
 *  com.google.api.client.util.store.DataStoreFactory
 *  com.google.common.base.StandardSystemProperty
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableSet
 *  java.io.File
 *  java.io.FileInputStream
 *  java.io.FileOutputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.io.Serializable
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.SecurityException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.nio.file.Files
 *  java.nio.file.LinkOption
 *  java.nio.file.Path
 *  java.nio.file.Paths
 *  java.nio.file.attribute.AclEntry
 *  java.nio.file.attribute.AclEntry$Builder
 *  java.nio.file.attribute.AclEntryPermission
 *  java.nio.file.attribute.AclEntryType
 *  java.nio.file.attribute.AclFileAttributeView
 *  java.nio.file.attribute.FileOwnerAttributeView
 *  java.nio.file.attribute.PosixFilePermission
 *  java.nio.file.attribute.UserPrincipal
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.List
 *  java.util.Locale
 *  java.util.Set
 */
package com.google.api.client.util.store;

import com.google.api.client.util.IOUtils;
import com.google.api.client.util.Maps;
import com.google.api.client.util.store.AbstractDataStoreFactory;
import com.google.api.client.util.store.AbstractMemoryDataStore;
import com.google.api.client.util.store.DataStore;
import com.google.api.client.util.store.DataStoreFactory;
import com.google.common.base.StandardSystemProperty;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.AclEntry;
import java.nio.file.attribute.AclEntryPermission;
import java.nio.file.attribute.AclEntryType;
import java.nio.file.attribute.AclFileAttributeView;
import java.nio.file.attribute.FileOwnerAttributeView;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.UserPrincipal;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class FileDataStoreFactory
extends AbstractDataStoreFactory {
    private static final boolean IS_WINDOWS = StandardSystemProperty.OS_NAME.value().toLowerCase(Locale.ENGLISH).startsWith("windows");
    private final File dataDirectory;

    public FileDataStoreFactory(File file) throws IOException {
        File file2 = file.getCanonicalFile();
        if (!IOUtils.isSymbolicLink((File)file2)) {
            if (!file2.exists() && !file2.mkdirs()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("unable to create directory: ");
                stringBuilder.append((Object)file2);
                throw new IOException(stringBuilder.toString());
            }
            this.dataDirectory = file2;
            if (IS_WINDOWS) {
                FileDataStoreFactory.setPermissionsToOwnerOnlyWindows(file2);
                return;
            }
            FileDataStoreFactory.setPermissionsToOwnerOnly(file2);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("unable to use a symbolic link: ");
        stringBuilder.append((Object)file2);
        throw new IOException(stringBuilder.toString());
    }

    private static void setPermissionsToOwnerOnly(File file) throws IOException {
        HashSet hashSet = new HashSet();
        hashSet.add((Object)PosixFilePermission.OWNER_READ);
        hashSet.add((Object)PosixFilePermission.OWNER_WRITE);
        hashSet.add((Object)PosixFilePermission.OWNER_EXECUTE);
        try {
            Files.setPosixFilePermissions((Path)Paths.get((String)file.getAbsolutePath(), (String[])new String[0]), (Set)hashSet);
            return;
        }
        catch (RuntimeException runtimeException) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to set permissions for ");
            stringBuilder.append((Object)file);
            throw new IOException(stringBuilder.toString(), (Throwable)runtimeException);
        }
    }

    private static void setPermissionsToOwnerOnlyWindows(File file) throws IOException {
        Path path = Paths.get((String)file.getAbsolutePath(), (String[])new String[0]);
        UserPrincipal userPrincipal = ((FileOwnerAttributeView)Files.getFileAttributeView((Path)path, FileOwnerAttributeView.class, (LinkOption[])new LinkOption[0])).getOwner();
        AclFileAttributeView aclFileAttributeView = (AclFileAttributeView)Files.getFileAttributeView((Path)path, AclFileAttributeView.class, (LinkOption[])new LinkOption[0]);
        AclEntryPermission aclEntryPermission = AclEntryPermission.APPEND_DATA;
        AclEntryPermission aclEntryPermission2 = AclEntryPermission.DELETE;
        AclEntryPermission aclEntryPermission3 = AclEntryPermission.DELETE_CHILD;
        AclEntryPermission aclEntryPermission4 = AclEntryPermission.READ_ACL;
        AclEntryPermission aclEntryPermission5 = AclEntryPermission.READ_ATTRIBUTES;
        AclEntryPermission aclEntryPermission6 = AclEntryPermission.READ_DATA;
        Object[] arrobject = new AclEntryPermission[]{AclEntryPermission.READ_NAMED_ATTRS, AclEntryPermission.SYNCHRONIZE, AclEntryPermission.WRITE_ACL, AclEntryPermission.WRITE_ATTRIBUTES, AclEntryPermission.WRITE_DATA, AclEntryPermission.WRITE_NAMED_ATTRS, AclEntryPermission.WRITE_OWNER};
        ImmutableSet immutableSet = ImmutableSet.of((Object)aclEntryPermission, (Object)aclEntryPermission2, (Object)aclEntryPermission3, (Object)aclEntryPermission4, (Object)aclEntryPermission5, (Object)aclEntryPermission6, (Object[])arrobject);
        AclEntry aclEntry = AclEntry.newBuilder().setType(AclEntryType.ALLOW).setPrincipal(userPrincipal).setPermissions((Set)immutableSet).build();
        try {
            aclFileAttributeView.setAcl((List)ImmutableList.of((Object)aclEntry));
            return;
        }
        catch (SecurityException securityException) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to set permissions for ");
            stringBuilder.append((Object)file);
            throw new IOException(stringBuilder.toString(), (Throwable)securityException);
        }
    }

    protected <V extends Serializable> DataStore<V> createDataStore(String string) throws IOException {
        return new FileDataStore(this, this.dataDirectory, string);
    }

    public final File getDataDirectory() {
        return this.dataDirectory;
    }

    static class FileDataStore<V extends Serializable>
    extends AbstractMemoryDataStore<V> {
        private final File dataFile;

        FileDataStore(FileDataStoreFactory fileDataStoreFactory, File file, String string) throws IOException {
            File file2;
            super((DataStoreFactory)fileDataStoreFactory, string);
            this.dataFile = file2 = new File(file, string);
            if (!IOUtils.isSymbolicLink((File)file2)) {
                if (file2.createNewFile()) {
                    this.keyValueMap = Maps.newHashMap();
                    this.save();
                    return;
                }
                this.keyValueMap = (HashMap)IOUtils.deserialize((InputStream)new FileInputStream(file2));
                return;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unable to use a symbolic link: ");
            stringBuilder.append((Object)file2);
            throw new IOException(stringBuilder.toString());
        }

        public FileDataStoreFactory getDataStoreFactory() {
            return (FileDataStoreFactory)super.getDataStoreFactory();
        }

        @Override
        public void save() throws IOException {
            IOUtils.serialize((Object)this.keyValueMap, (OutputStream)new FileOutputStream(this.dataFile));
        }
    }

}


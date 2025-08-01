/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  io.opencensus.tags.TagContext
 *  io.opencensus.tags.propagation.TagContextDeserializationException
 *  io.opencensus.tags.propagation.TagContextSerializationException
 *  java.lang.Object
 */
package io.opencensus.tags.propagation;

import io.opencensus.tags.TagContext;
import io.opencensus.tags.propagation.TagContextDeserializationException;
import io.opencensus.tags.propagation.TagContextSerializationException;

public abstract class TagContextBinarySerializer {
    public abstract TagContext fromByteArray(byte[] var1) throws TagContextDeserializationException;

    public abstract byte[] toByteArray(TagContext var1) throws TagContextSerializationException;
}


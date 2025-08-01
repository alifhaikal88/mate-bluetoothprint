/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.util.LoggingByteArrayOutputStream
 *  com.google.api.client.util.StreamingContent
 *  java.io.IOException
 *  java.io.OutputStream
 *  java.lang.Object
 *  java.util.logging.Level
 *  java.util.logging.Logger
 */
package com.google.api.client.util;

import com.google.api.client.util.LoggingByteArrayOutputStream;
import com.google.api.client.util.LoggingOutputStream;
import com.google.api.client.util.StreamingContent;
import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class LoggingStreamingContent
implements StreamingContent {
    private final StreamingContent content;
    private final int contentLoggingLimit;
    private final Logger logger;
    private final Level loggingLevel;

    public LoggingStreamingContent(StreamingContent streamingContent, Logger logger, Level level, int n2) {
        this.content = streamingContent;
        this.logger = logger;
        this.loggingLevel = level;
        this.contentLoggingLimit = n2;
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        LoggingOutputStream loggingOutputStream = new LoggingOutputStream(outputStream, this.logger, this.loggingLevel, this.contentLoggingLimit);
        try {
            this.content.writeTo((OutputStream)loggingOutputStream);
            outputStream.flush();
            return;
        }
        finally {
            loggingOutputStream.getLogStream().close();
        }
    }
}


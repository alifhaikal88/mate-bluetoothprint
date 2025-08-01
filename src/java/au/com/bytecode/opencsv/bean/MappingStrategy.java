/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.beans.IntrospectionException
 *  java.beans.PropertyDescriptor
 *  java.io.IOException
 *  java.lang.IllegalAccessException
 *  java.lang.InstantiationException
 *  java.lang.Object
 */
package au.com.bytecode.opencsv.bean;

import au.com.bytecode.opencsv.CSVReader;
import java.beans.IntrospectionException;
import java.beans.PropertyDescriptor;
import java.io.IOException;

public interface MappingStrategy<T> {
    public void captureHeader(CSVReader var1) throws IOException;

    public T createBean() throws InstantiationException, IllegalAccessException;

    public PropertyDescriptor findDescriptor(int var1) throws IntrospectionException;
}


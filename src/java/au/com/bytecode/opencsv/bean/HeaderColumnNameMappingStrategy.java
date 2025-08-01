/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  au.com.bytecode.opencsv.bean.MappingStrategy
 *  java.beans.IntrospectionException
 *  java.beans.Introspector
 *  java.beans.PropertyDescriptor
 *  java.io.IOException
 *  java.lang.Class
 *  java.lang.IllegalAccessException
 *  java.lang.InstantiationException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 */
package au.com.bytecode.opencsv.bean;

import au.com.bytecode.opencsv.CSVReader;
import au.com.bytecode.opencsv.bean.MappingStrategy;
import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class HeaderColumnNameMappingStrategy<T>
implements MappingStrategy<T> {
    protected Map<String, PropertyDescriptor> descriptorMap = null;
    protected String[] header;
    protected Class<T> type;

    private PropertyDescriptor[] loadDescriptors(Class<T> class_) throws IntrospectionException {
        return Introspector.getBeanInfo(class_).getPropertyDescriptors();
    }

    public void captureHeader(CSVReader cSVReader) throws IOException {
        this.header = cSVReader.readNext();
    }

    public T createBean() throws InstantiationException, IllegalAccessException {
        return (T)this.type.newInstance();
    }

    public PropertyDescriptor findDescriptor(int n2) throws IntrospectionException {
        String string = this.getColumnName(n2);
        if (string != null && string.trim().length() > 0) {
            return this.findDescriptor(string);
        }
        return null;
    }

    protected PropertyDescriptor findDescriptor(String string) throws IntrospectionException {
        if (this.descriptorMap == null) {
            this.descriptorMap = this.loadDescriptorMap(this.getType());
        }
        return (PropertyDescriptor)this.descriptorMap.get((Object)string.toUpperCase().trim());
    }

    protected String getColumnName(int n2) {
        String[] arrstring = this.header;
        if (arrstring != null && n2 < arrstring.length) {
            return arrstring[n2];
        }
        return null;
    }

    public Class<T> getType() {
        return this.type;
    }

    protected Map<String, PropertyDescriptor> loadDescriptorMap(Class<T> class_) throws IntrospectionException {
        HashMap hashMap = new HashMap();
        for (PropertyDescriptor propertyDescriptor : this.loadDescriptors(this.getType())) {
            hashMap.put((Object)propertyDescriptor.getName().toUpperCase().trim(), (Object)propertyDescriptor);
        }
        return hashMap;
    }

    protected boolean matches(String string, PropertyDescriptor propertyDescriptor) {
        return propertyDescriptor.getName().equals((Object)string.trim());
    }

    public void setType(Class<T> class_) {
        this.type = class_;
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.beans.IntrospectionException
 *  java.beans.PropertyDescriptor
 *  java.beans.PropertyEditor
 *  java.beans.PropertyEditorManager
 *  java.io.Reader
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.IllegalAccessException
 *  java.lang.InstantiationException
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.reflect.InvocationTargetException
 *  java.lang.reflect.Method
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 */
package au.com.bytecode.opencsv.bean;

import au.com.bytecode.opencsv.CSVReader;
import au.com.bytecode.opencsv.bean.MappingStrategy;
import java.beans.IntrospectionException;
import java.beans.PropertyDescriptor;
import java.beans.PropertyEditor;
import java.beans.PropertyEditorManager;
import java.io.Reader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CsvToBean<T> {
    private Map<Class<?>, PropertyEditor> editorMap = null;

    private void addEditorToMap(Class<?> class_, PropertyEditor propertyEditor) {
        if (propertyEditor != null) {
            this.editorMap.put(class_, (Object)propertyEditor);
        }
    }

    private String checkForTrim(String string, PropertyDescriptor propertyDescriptor) {
        if (this.trimmableProperty(propertyDescriptor)) {
            string = string.trim();
        }
        return string;
    }

    private PropertyEditor getPropertyEditorValue(Class<?> class_) {
        PropertyEditor propertyEditor;
        if (this.editorMap == null) {
            this.editorMap = new HashMap();
        }
        if ((propertyEditor = (PropertyEditor)this.editorMap.get(class_)) == null) {
            propertyEditor = PropertyEditorManager.findEditor(class_);
            this.addEditorToMap(class_, propertyEditor);
        }
        return propertyEditor;
    }

    private boolean trimmableProperty(PropertyDescriptor propertyDescriptor) {
        return true ^ propertyDescriptor.getPropertyType().getName().contains((CharSequence)"String");
    }

    protected Object convertValue(String object, PropertyDescriptor propertyDescriptor) throws InstantiationException, IllegalAccessException {
        PropertyEditor propertyEditor = this.getPropertyEditor(propertyDescriptor);
        if (propertyEditor != null) {
            propertyEditor.setAsText((String)object);
            object = propertyEditor.getValue();
        }
        return object;
    }

    protected PropertyEditor getPropertyEditor(PropertyDescriptor propertyDescriptor) throws InstantiationException, IllegalAccessException {
        Class class_ = propertyDescriptor.getPropertyEditorClass();
        if (class_ != null) {
            return (PropertyEditor)class_.newInstance();
        }
        return this.getPropertyEditorValue(propertyDescriptor.getPropertyType());
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public List<T> parse(MappingStrategy<T> mappingStrategy, CSVReader cSVReader) {
        try {
            String[] arrstring;
            mappingStrategy.captureHeader(cSVReader);
            ArrayList arrayList = new ArrayList();
            while ((arrstring = cSVReader.readNext()) != null) {
                arrayList.add(this.processLine(mappingStrategy, arrstring));
            }
            return arrayList;
        }
        catch (Exception exception) {
            RuntimeException runtimeException = new RuntimeException("Error parsing CSV!", (Throwable)exception);
            throw runtimeException;
        }
    }

    public List<T> parse(MappingStrategy<T> mappingStrategy, Reader reader) {
        return this.parse(mappingStrategy, new CSVReader(reader));
    }

    protected T processLine(MappingStrategy<T> mappingStrategy, String[] arrstring) throws IllegalAccessException, InvocationTargetException, InstantiationException, IntrospectionException {
        T t2 = mappingStrategy.createBean();
        for (int i2 = 0; i2 < arrstring.length; ++i2) {
            PropertyDescriptor propertyDescriptor = mappingStrategy.findDescriptor(i2);
            if (propertyDescriptor == null) continue;
            Object object = this.convertValue(this.checkForTrim(arrstring[i2], propertyDescriptor), propertyDescriptor);
            propertyDescriptor.getWriteMethod().invoke(t2, new Object[]{object});
        }
        return t2;
    }
}


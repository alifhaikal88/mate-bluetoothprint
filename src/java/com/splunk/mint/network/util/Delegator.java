/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.Byte
 *  java.lang.Character
 *  java.lang.Class
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.Float
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.NoSuchMethodException
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.Short
 *  java.lang.StackTraceElement
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.reflect.Constructor
 *  java.lang.reflect.Field
 *  java.lang.reflect.Method
 */
package com.splunk.mint.network.util;

import com.splunk.mint.network.util.DelegationException;
import com.splunk.mint.network.util.ReflectionUtil;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class Delegator {
    private final Object delegate;
    private final Object source;
    private final Class superclass;

    public Delegator(Object object, Class class_, Object object2) {
        this.source = object;
        this.superclass = class_;
        this.delegate = object2;
    }

    public Delegator(Object object, Class class_, String string2) {
        try {
            this.source = object;
            this.superclass = class_;
            Constructor constructor = Class.forName((String)string2).getDeclaredConstructor(new Class[0]);
            constructor.setAccessible(true);
            this.delegate = constructor.newInstance(new Object[0]);
            return;
        }
        catch (Exception exception) {
            throw new DelegationException("Could not make delegate object", exception);
        }
        catch (RuntimeException runtimeException) {
            throw runtimeException;
        }
    }

    private Class<?> convertPrimitiveClass(Class<?> object) {
        if (object.isPrimitive()) {
            if (object == Integer.TYPE) {
                return Integer.class;
            }
            if (object == Boolean.TYPE) {
                return Boolean.class;
            }
            if (object == Float.TYPE) {
                return Float.class;
            }
            if (object == Long.TYPE) {
                return Long.class;
            }
            if (object == Double.TYPE) {
                return Double.class;
            }
            if (object == Short.TYPE) {
                return Short.class;
            }
            if (object == Byte.TYPE) {
                return Byte.class;
            }
            if (object == Character.TYPE) {
                object = Character.class;
            }
        }
        return object;
    }

    private String extractMethodName() {
        return new Throwable().getStackTrace()[2].getMethodName();
    }

    private Method findMethod(String string2, Object[] arrobject) throws NoSuchMethodException {
        DelegationException delegationException;
        Class class_ = this.superclass;
        if (arrobject.length == 0) {
            return class_.getDeclaredMethod(string2, new Class[0]);
        }
        Method method = null;
        block0 : for (Method method2 : ReflectionUtil.getAllMethods(class_)) {
            Class[] arrclass;
            if (!method2.getName().equals((Object)string2) || (arrclass = method2.getParameterTypes()).length != arrobject.length) continue;
            for (int i = 0; i < arrclass.length; ++i) {
                if (!this.convertPrimitiveClass(arrclass[i]).isInstance(arrobject[i])) continue block0;
            }
            if (method == null) {
                method = method2;
                continue;
            }
            throw new DelegationException("Duplicate matches");
        }
        if (method != null) {
            return method;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Could not find method: ");
        stringBuilder.append(string2);
        delegationException = new DelegationException(stringBuilder.toString());
        throw delegationException;
    }

    private Object invoke0(Method method, Object[] arrobject) throws Exception {
        this.writeFields(this.superclass, this.source, this.delegate);
        method.setAccessible(true);
        Object object = method.invoke(this.delegate, arrobject);
        this.writeFields(this.superclass, this.delegate, this.source);
        return object;
    }

    private void writeFields(Class class_, Object object, Object object2) throws Exception {
        for (Field field : class_.getDeclaredFields()) {
            field.setAccessible(true);
            field.set(object2, field.get(object));
        }
    }

    public /* varargs */ DelegatorMethodFinder delegateTo(String string2, Class<?> ... arrclass) {
        return new DelegatorMethodFinder(string2, arrclass);
    }

    public final /* varargs */ <T> T invoke(Object ... arrobject) throws Exception {
        return (T)this.invoke0(this.findMethod(this.extractMethodName(), arrobject), arrobject);
    }

    public class DelegatorMethodFinder {
        private final Method method;

        public /* varargs */ DelegatorMethodFinder(String string2, Class<?> ... arrclass) {
            try {
                this.method = Delegator.this.superclass.getDeclaredMethod(string2, arrclass);
                return;
            }
            catch (Exception exception) {
                throw new DelegationException(exception);
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
            }
        }

        public /* varargs */ <T> T invoke(Object ... arrobject) throws Exception {
            return (T)Delegator.this.invoke0(this.method, arrobject);
        }
    }

}


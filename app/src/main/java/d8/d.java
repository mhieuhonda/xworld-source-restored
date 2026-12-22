package d8;

import com.nineoldandroids.util.NoSuchPropertyException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
public class d extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Method f24052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Method f24053d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Field f24054e;

    public d(Class<Object> cls, Class<Object> cls2, String str) {
        super(cls2, str);
        String str2 = Character.toUpperCase(str.charAt(0)) + str.substring(1);
        String str3 = "get" + str2;
        try {
            try {
                this.f24053d = cls.getMethod(str3, null);
            } catch (NoSuchMethodException unused) {
                String str4 = "is" + str2;
                try {
                    try {
                        try {
                            this.f24053d = cls.getMethod(str4, null);
                        } catch (NoSuchFieldException unused2) {
                            throw new NoSuchPropertyException("No accessor method or field found for property with name " + str);
                        }
                    } catch (NoSuchMethodException unused3) {
                        Field field = cls.getField(str);
                        this.f24054e = field;
                        Class<?> type = field.getType();
                        if (a(cls2, type)) {
                            return;
                        }
                        throw new NoSuchPropertyException("Underlying type (" + type + ") does not match Property type (" + cls2 + ")");
                    }
                } catch (NoSuchMethodException unused4) {
                    Method declaredMethod = cls.getDeclaredMethod(str4, null);
                    this.f24053d = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
            }
        } catch (NoSuchMethodException unused5) {
            Method declaredMethod2 = cls.getDeclaredMethod(str3, null);
            this.f24053d = declaredMethod2;
            declaredMethod2.setAccessible(true);
        }
        Class<?> returnType = this.f24053d.getReturnType();
        if (a(cls2, returnType)) {
            try {
                Method declaredMethod3 = cls.getDeclaredMethod("set" + str2, returnType);
                this.f24052c = declaredMethod3;
                declaredMethod3.setAccessible(true);
                return;
            } catch (NoSuchMethodException unused6) {
                return;
            }
        }
        throw new NoSuchPropertyException("Underlying type (" + returnType + ") does not match Property type (" + cls2 + ")");
    }

    public final boolean a(Class cls, Class cls2) {
        if (cls2 != cls) {
            return cls2.isPrimitive() && ((cls2 == Float.TYPE && cls == Float.class) || ((cls2 == Integer.TYPE && cls == Integer.class) || ((cls2 == Boolean.TYPE && cls == Boolean.class) || ((cls2 == Long.TYPE && cls == Long.class) || ((cls2 == Double.TYPE && cls == Double.class) || ((cls2 == Short.TYPE && cls == Short.class) || ((cls2 == Byte.TYPE && cls == Byte.class) || (cls2 == Character.TYPE && cls == Character.class))))))));
        }
        return true;
    }

    @Override // d8.c
    public Object get(Object obj) {
        Method method = this.f24053d;
        if (method != null) {
            try {
                return method.invoke(obj, null);
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            } catch (InvocationTargetException e10) {
                throw new RuntimeException(e10.getCause());
            }
        }
        Field field = this.f24054e;
        if (field == null) {
            throw new AssertionError();
        }
        try {
            return field.get(obj);
        } catch (IllegalAccessException unused2) {
            throw new AssertionError();
        }
    }

    @Override // d8.c
    public boolean isReadOnly() {
        return this.f24052c == null && this.f24054e == null;
    }

    @Override // d8.c
    public void set(Object obj, Object obj2) {
        Method method = this.f24052c;
        if (method != null) {
            try {
                method.invoke(obj, obj2);
                return;
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            } catch (InvocationTargetException e10) {
                throw new RuntimeException(e10.getCause());
            }
        }
        Field field = this.f24054e;
        if (field != null) {
            try {
                field.set(obj, obj2);
            } catch (IllegalAccessException unused2) {
                throw new AssertionError();
            }
        } else {
            throw new UnsupportedOperationException("Property " + getName() + " is read-only");
        }
    }
}

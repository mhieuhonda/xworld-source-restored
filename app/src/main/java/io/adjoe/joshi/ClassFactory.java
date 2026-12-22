package io.adjoe.joshi;

import io.adjoe.joshi.internal.Util;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\b \u0018\u0000 \u0006*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0006B\u0005¢\u0006\u0002\u0010\u0003J\r\u0010\u0004\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0005¨\u0006\u0007"}, d2 = {"Lio/adjoe/joshi/ClassFactory;", o5.a.GPS_DIRECTION_TRUE, "", "()V", "newInstance", "()Ljava/lang/Object;", "Companion", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class ClassFactory<T> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0001\u0010\u00052\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0007¨\u0006\b"}, d2 = {"Lio/adjoe/joshi/ClassFactory$Companion;", "", "()V", "get", "Lio/adjoe/joshi/ClassFactory;", o5.a.GPS_DIRECTION_TRUE, "rawType", "Ljava/lang/Class;", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final <T> ClassFactory<T> get(@NotNull final Class<?> rawType) {
            Intrinsics.checkNotNullParameter(rawType, "rawType");
            try {
                final Constructor<?> declaredConstructor = rawType.getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                return new ClassFactory<T>() { // from class: io.adjoe.joshi.ClassFactory$Companion$get$1
                    @Override // io.adjoe.joshi.ClassFactory
                    public T newInstance() {
                        return (T) declaredConstructor.newInstance(null);
                    }

                    public String toString() {
                        return rawType.getName();
                    }
                };
            } catch (NoSuchMethodException unused) {
                try {
                    Class<?> cls = Class.forName("sun.misc.Unsafe");
                    Field declaredField = cls.getDeclaredField("theUnsafe");
                    declaredField.setAccessible(true);
                    final Object obj = declaredField.get(null);
                    final Method method = cls.getMethod("allocateInstance", Class.class);
                    return new ClassFactory<T>() { // from class: io.adjoe.joshi.ClassFactory$Companion$get$2
                        @Override // io.adjoe.joshi.ClassFactory
                        public T newInstance() {
                            return (T) method.invoke(obj, rawType);
                        }

                        public String toString() {
                            return rawType.getName();
                        }
                    };
                } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused2) {
                    try {
                        try {
                            Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                            declaredMethod.setAccessible(true);
                            Object objInvoke = declaredMethod.invoke(null, Object.class);
                            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                            final int iIntValue = ((Integer) objInvoke).intValue();
                            final Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                            declaredMethod2.setAccessible(true);
                            return new ClassFactory<T>() { // from class: io.adjoe.joshi.ClassFactory$Companion$get$3
                                @Override // io.adjoe.joshi.ClassFactory
                                public T newInstance() {
                                    return (T) declaredMethod2.invoke(null, rawType, Integer.valueOf(iIntValue));
                                }

                                public String toString() {
                                    return rawType.getName();
                                }
                            };
                        } catch (Exception unused3) {
                            throw new IllegalArgumentException("cannot construct instances of " + rawType.getName());
                        }
                    } catch (IllegalAccessException unused4) {
                        throw new AssertionError();
                    } catch (NoSuchMethodException unused5) {
                        final Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                        declaredMethod3.setAccessible(true);
                        return new ClassFactory<T>() { // from class: io.adjoe.joshi.ClassFactory$Companion$get$4
                            @Override // io.adjoe.joshi.ClassFactory
                            public T newInstance() {
                                return (T) declaredMethod3.invoke(null, rawType, Object.class);
                            }

                            public String toString() {
                                return rawType.getName();
                            }
                        };
                    } catch (InvocationTargetException e10) {
                        throw Util.rethrowCause(e10);
                    }
                } catch (IllegalAccessException unused6) {
                    throw new AssertionError();
                }
            }
        }

        private Companion() {
        }
    }

    @NotNull
    public static final <T> ClassFactory<T> get(@NotNull Class<?> cls) {
        return INSTANCE.get(cls);
    }

    public abstract T newInstance();
}

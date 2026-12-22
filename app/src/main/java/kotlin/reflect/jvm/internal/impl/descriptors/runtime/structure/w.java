package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class w extends r implements hc.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f31038a;

    public w(@NotNull Object recordComponent) {
        Intrinsics.checkNotNullParameter(recordComponent, "recordComponent");
        this.f31038a = recordComponent;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.r
    @NotNull
    public Member getMember() throws IllegalAccessException, InvocationTargetException {
        Method methodLoadGetAccessor = a.INSTANCE.loadGetAccessor(this.f31038a);
        if (methodLoadGetAccessor != null) {
            return methodLoadGetAccessor;
        }
        throw new NoSuchMethodError("Can't find `getAccessor` method");
    }

    @Override // hc.w
    @NotNull
    public hc.x getType() throws IllegalAccessException, InvocationTargetException {
        Class<?> clsLoadGetType = a.INSTANCE.loadGetType(this.f31038a);
        if (clsLoadGetType != null) {
            return new l(clsLoadGetType);
        }
        throw new NoSuchMethodError("Can't find `getType` method");
    }

    @Override // hc.w
    public boolean isVararg() {
        return false;
    }
}

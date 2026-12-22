package ja;

import fa.e;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements e.a {
    @Override // fa.e.a
    @NotNull
    public e create(@NotNull Type type, @NotNull Annotation[] annotations) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Class<?> rawType = com.tinder.scarlet.utils.e.getRawType(type);
        if (Intrinsics.areEqual(rawType, String.class)) {
            return new c();
        }
        if (Intrinsics.areEqual(rawType, byte[].class)) {
            return new b();
        }
        throw new IllegalArgumentException("Type is not supported by this MessageAdapterFactory: " + type);
    }
}

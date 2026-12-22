package s5;

import androidx.lifecycle.m1;
import androidx.lifecycle.q1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f {
    @NotNull
    public static final <VM extends m1> VM createViewModel(@NotNull q1.c factory, @NotNull kotlin.reflect.d modelClass, @NotNull a extras) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        try {
            try {
                return (VM) factory.create(modelClass, extras);
            } catch (AbstractMethodError unused) {
                return (VM) factory.create(tb.a.getJavaClass(modelClass));
            }
        } catch (AbstractMethodError unused2) {
            return (VM) factory.create(tb.a.getJavaClass(modelClass), extras);
        }
    }
}

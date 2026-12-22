package kotlin.reflect.jvm.internal.impl.load.java.components;

import hc.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.n0;
import kotlin.reflect.jvm.internal.impl.resolve.constants.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface c {

    public static final class a implements c {

        @NotNull
        public static final a INSTANCE = new a();

        @Override // kotlin.reflect.jvm.internal.impl.load.java.components.c
        public g getInitializerConstant(@NotNull n field, @NotNull n0 descriptor) {
            Intrinsics.checkNotNullParameter(field, "field");
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            return null;
        }
    }

    g getInitializerConstant(@NotNull n nVar, @NotNull n0 n0Var);
}

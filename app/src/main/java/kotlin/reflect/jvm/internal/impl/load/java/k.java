package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface k {

    public static final class a implements k {

        @NotNull
        public static final a INSTANCE = new a();

        @Override // kotlin.reflect.jvm.internal.impl.load.java.k
        public void reportClass(@NotNull kotlin.reflect.jvm.internal.impl.load.java.descriptors.c classDescriptor) {
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        }
    }

    void reportClass(@NotNull kotlin.reflect.jvm.internal.impl.load.java.descriptors.c cVar);
}

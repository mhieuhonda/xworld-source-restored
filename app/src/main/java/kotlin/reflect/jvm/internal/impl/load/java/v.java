package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.collections.c1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface v {

    @NotNull
    public static final a Companion = a.f31354a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f31354a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final v f31355b = new NullabilityAnnotationStatesImpl(c1.emptyMap());

        @NotNull
        public final v getEMPTY() {
            return f31355b;
        }
    }

    Object get(@NotNull kotlin.reflect.jvm.internal.impl.name.c cVar);
}

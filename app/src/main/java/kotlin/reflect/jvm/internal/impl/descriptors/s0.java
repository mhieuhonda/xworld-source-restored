package kotlin.reflect.jvm.internal.impl.descriptors;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface s0 {
    public static final s0 NO_SOURCE = new a();

    public static class a implements s0 {
        public static /* synthetic */ void a(int i10) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/descriptors/SourceElement$1", "getContainingFile"));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.s0
        @NotNull
        public t0 getContainingFile() {
            t0 t0Var = t0.NO_SOURCE_FILE;
            if (t0Var == null) {
                a(0);
            }
            return t0Var;
        }

        public String toString() {
            return "NO_SOURCE";
        }
    }

    @NotNull
    t0 getContainingFile();
}

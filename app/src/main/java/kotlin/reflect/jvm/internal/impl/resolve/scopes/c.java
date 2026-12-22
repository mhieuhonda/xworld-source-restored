package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import kotlin.reflect.jvm.internal.impl.resolve.scopes.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c {

    public static final class a extends c {

        @NotNull
        public static final a INSTANCE = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int f31963a;

        static {
            d.a aVar = d.Companion;
            f31963a = (~(aVar.getVARIABLES_MASK() | aVar.getFUNCTIONS_MASK())) & aVar.getALL_KINDS_MASK();
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.c
        public int getFullyExcludedDescriptorKinds() {
            return f31963a;
        }
    }

    public static final class b extends c {

        @NotNull
        public static final b INSTANCE = new b();

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.c
        public int getFullyExcludedDescriptorKinds() {
            return 0;
        }
    }

    public abstract int getFullyExcludedDescriptorKinds();

    public String toString() {
        return getClass().getSimpleName();
    }
}

package dc;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.n;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class l implements gc.b {

    @NotNull
    public static final l INSTANCE = new l();

    public static final class a implements gc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final n f24123a;

        public a(@NotNull n javaElement) {
            Intrinsics.checkNotNullParameter(javaElement, "javaElement");
            this.f24123a = javaElement;
        }

        @Override // gc.a, kotlin.reflect.jvm.internal.impl.descriptors.s0
        @NotNull
        public t0 getContainingFile() {
            t0 NO_SOURCE_FILE = t0.NO_SOURCE_FILE;
            Intrinsics.checkNotNullExpressionValue(NO_SOURCE_FILE, "NO_SOURCE_FILE");
            return NO_SOURCE_FILE;
        }

        @NotNull
        public String toString() {
            return a.class.getName() + ": " + getJavaElement();
        }

        @Override // gc.a
        @NotNull
        public n getJavaElement() {
            return this.f24123a;
        }
    }

    @Override // gc.b
    @NotNull
    public gc.a source(@NotNull hc.l javaElement) {
        Intrinsics.checkNotNullParameter(javaElement, "javaElement");
        return new a((n) javaElement);
    }
}

package androidx.compose.runtime;

import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class s3 extends e2 {
    public static final int $stable = 0;

    public s3(@NotNull Function0<Object> function0) {
        super(function0);
    }

    @Override // androidx.compose.runtime.e2
    @NotNull
    public f2 defaultProvidedValue$runtime_release(Object obj) {
        return new f2(this, obj, obj == null, null, null, null, false);
    }
}

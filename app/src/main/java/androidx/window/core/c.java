package androidx.window.core;

import androidx.window.core.SpecificationComputer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    @NotNull
    public static final c INSTANCE = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SpecificationComputer.VerificationMode f15649a = SpecificationComputer.VerificationMode.QUIET;

    @NotNull
    public final SpecificationComputer.VerificationMode getVerificationMode() {
        return f15649a;
    }
}

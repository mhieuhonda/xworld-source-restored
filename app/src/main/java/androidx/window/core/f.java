package androidx.window.core;

import androidx.window.core.SpecificationComputer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends SpecificationComputer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f15656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SpecificationComputer.VerificationMode f15658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f15659d;

    public f(@NotNull Object value, @NotNull String tag, @NotNull SpecificationComputer.VerificationMode verificationMode, @NotNull e logger) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(verificationMode, "verificationMode");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.f15656a = value;
        this.f15657b = tag;
        this.f15658c = verificationMode;
        this.f15659d = logger;
    }

    @Override // androidx.window.core.SpecificationComputer
    @NotNull
    public Object compute() {
        return this.f15656a;
    }

    @NotNull
    public final e getLogger() {
        return this.f15659d;
    }

    @NotNull
    public final String getTag() {
        return this.f15657b;
    }

    @NotNull
    public final Object getValue() {
        return this.f15656a;
    }

    @NotNull
    public final SpecificationComputer.VerificationMode getVerificationMode() {
        return this.f15658c;
    }

    @Override // androidx.window.core.SpecificationComputer
    @NotNull
    public SpecificationComputer require(@NotNull String message, @NotNull Function1<Object, Boolean> condition) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(condition, "condition");
        return condition.invoke(this.f15656a).booleanValue() ? this : new d(this.f15656a, this.f15657b, message, this.f15659d, this.f15658c);
    }
}

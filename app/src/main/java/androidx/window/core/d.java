package androidx.window.core;

import androidx.window.core.SpecificationComputer;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.z;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends SpecificationComputer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f15650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f15653d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SpecificationComputer.VerificationMode f15654e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final WindowStrictModeException f15655f;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SpecificationComputer.VerificationMode.values().length];
            iArr[SpecificationComputer.VerificationMode.STRICT.ordinal()] = 1;
            iArr[SpecificationComputer.VerificationMode.LOG.ordinal()] = 2;
            iArr[SpecificationComputer.VerificationMode.QUIET.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public d(@NotNull Object value, @NotNull String tag, @NotNull String message, @NotNull e logger, @NotNull SpecificationComputer.VerificationMode verificationMode) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(verificationMode, "verificationMode");
        this.f15650a = value;
        this.f15651b = tag;
        this.f15652c = message;
        this.f15653d = logger;
        this.f15654e = verificationMode;
        WindowStrictModeException windowStrictModeException = new WindowStrictModeException(createMessage(value, message));
        StackTraceElement[] stackTrace = windowStrictModeException.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "stackTrace");
        Object[] array = z.drop(stackTrace, 2).toArray(new StackTraceElement[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        windowStrictModeException.setStackTrace((StackTraceElement[]) array);
        this.f15655f = windowStrictModeException;
    }

    @Override // androidx.window.core.SpecificationComputer
    public Object compute() throws WindowStrictModeException {
        int i10 = a.$EnumSwitchMapping$0[this.f15654e.ordinal()];
        if (i10 == 1) {
            throw this.f15655f;
        }
        if (i10 == 2) {
            this.f15653d.debug(this.f15651b, createMessage(this.f15650a, this.f15652c));
            return null;
        }
        if (i10 == 3) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final WindowStrictModeException getException() {
        return this.f15655f;
    }

    @NotNull
    public final e getLogger() {
        return this.f15653d;
    }

    @NotNull
    public final String getMessage() {
        return this.f15652c;
    }

    @NotNull
    public final String getTag() {
        return this.f15651b;
    }

    @NotNull
    public final Object getValue() {
        return this.f15650a;
    }

    @NotNull
    public final SpecificationComputer.VerificationMode getVerificationMode() {
        return this.f15654e;
    }

    @Override // androidx.window.core.SpecificationComputer
    @NotNull
    public SpecificationComputer require(@NotNull String message, @NotNull Function1<Object, Boolean> condition) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(condition, "condition");
        return this;
    }
}
